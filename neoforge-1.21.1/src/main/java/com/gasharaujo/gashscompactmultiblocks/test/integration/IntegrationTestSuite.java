package com.gasharaujo.gashscompactmultiblocks.test.integration;

import com.gasharaujo.gashscompactmultiblocks.block.CompactSandboxBlock;
import com.gasharaujo.gashscompactmultiblocks.common.config.ModConfig;
import com.gasharaujo.gashscompactmultiblocks.common.recipe.RecipeProjection;
import com.gasharaujo.gashscompactmultiblocks.common.simulation.SimulationLogic;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;

import java.util.ArrayList;
import java.util.List;

/**
 * Suite de testes de integração para Gash's Compact Multiblocks.
 * 
 * Estes testes são projetados para serem executados dentro do Minecraft
 * com o mod carregado. Eles validam o funcionamento real do mod no jogo.
 * 
 * NOTA: Estas classes estão no pacote .test. e são EXCLUÍDAS do JAR de produção
 * via configuração no build.gradle.
 */
public class IntegrationTestSuite {

    private static int passed = 0;
    private static int failed = 0;
    private static final List<String> failures = new ArrayList<>();

    /**
     * Executa todos os testes de integração.
     * 
     * @return true se todos os testes passaram
     */
    public static boolean runAllTests() {
        passed = 0;
        failed = 0;
        failures.clear();

        System.out.println("=== Iniciando Testes de Integração - Gash's Compact Multiblocks ===");

        testBlockCreation();
        testRecipeProjection();
        testSimulationLogic();
        testModConfig();

        System.out.println("=== Resumo dos Testes de Integração ===");
        System.out.println("Total: " + (passed + failed));
        System.out.println("Passou: " + passed);
        System.out.println("Falhou: " + failed);
        System.out.printf("Taxa de sucesso: %.1f%%%n", (double) passed / (passed + failed) * 100);

        if (!failures.isEmpty()) {
            System.out.println("Falhas:");
            for (String f : failures) {
                System.out.println("  - " + f);
            }
        }

        return failed == 0;
    }

    private static void test(String name, boolean condition, String detail) {
        if (condition) {
            passed++;
            System.out.println("[PASS] " + name);
        } else {
            failed++;
            failures.add(name + ": " + detail);
            System.out.println("[FAIL] " + name + " - " + detail);
        }
    }

    private static void testBlockCreation() {
        Block block = new CompactSandboxBlock(BlockBehaviour.Properties.of()
            .mapColor(MapColor.METAL)
            .strength(3.5f, 6.0f)
            .noOcclusion()
            .requiresCorrectToolForDrops());

        test("Bloco criado com sucesso", block != null, "Bloco é null");
    }

    private static void testRecipeProjection() {
        RecipeProjection proj = new RecipeProjection("test", false, "minecraft:iron_ingot", null, 1);

        test("Face de entrada padrão é TOP",
            proj.getInputFace() == RecipeProjection.FACE_TOP,
            "Face: " + proj.getInputFace());

        test("Face de saída padrão é BOTTOM",
            proj.getOutputFace() == RecipeProjection.FACE_BOTTOM,
            "Face: " + proj.getOutputFace());

        proj.cycleFace();
        test("Cicla face de entrada", proj.getInputFace() == RecipeProjection.FACE_BOTTOM,
            "Face: " + proj.getInputFace());

        proj.toggleInOut();
        test("Alterna entrada/saída", !proj.isInput(),
            "Estado de entrada: " + proj.isInput());
    }

    private static void testSimulationLogic() {
        SimulationLogic logic = new SimulationLogic();
        SimulationLogic.SimulationSession session = logic.newSession();

        test("Sessão de simulação criada", session != null, "Sessão é null");
        test("Bateria inicia carregando", session.isCharging(), "Não está carregando");

        // Passa pelo carregamento (100 ticks)
        for (int i = 0; i < 150; i++) {
            session.tick();
        }

        test("Termina carregamento após 150 ticks", !session.isCharging(),
            "Ainda está carregando");
        test("Ticks decorridos: 50", session.getTicksElapsed() == 50,
            "Ticks: " + session.getTicksElapsed());

        session.consumeFe(1000L);
        test("Consome 1000 FE", session.getFeConsumed() == 1000L,
            "FE consumido: " + session.getFeConsumed());
    }

    private static void testModConfig() {
        ModConfig config = ModConfig.INSTANCE;

        test("Quantidade padrão de simulações: 20", config.simulationCount == 20,
            "Valor: " + config.simulationCount);
        test("Ticks máximos: 72000 (1 hora)", config.maxSimulationTicks == 72000,
            "Valor: " + config.maxSimulationTicks);
        test("Ticks de carregamento: 100 (5s)", config.creativeBatteryChargeTicks == 100,
            "Valor: " + config.creativeBatteryChargeTicks);
        test("Capacidade de energia: 100k FE", config.faceEnergyCapacity == 100_000,
            "Valor: " + config.faceEnergyCapacity);
        test("Slots de item: 9", config.faceItemSlots == 9,
            "Valor: " + config.faceItemSlots);
        test("Baldes de fluido: 16", config.faceFluidBuckets == 16,
            "Valor: " + config.faceFluidBuckets);
        test("Inventário principal: 54 slots", config.mainInventorySize == 54,
            "Valor: " + config.mainInventorySize);

        test("Ender chest proibida", config.isBlocked("enderchest:ender_chest"),
            "Não está na lista de proibidos");
        test("Baú normal não proibido", !config.isBlocked("minecraft:chest"),
            "Está incorretamente na lista de proibidos");
    }
}
