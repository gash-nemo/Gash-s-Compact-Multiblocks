package com.gasharaujo.gashscompactmultiblocks.common;

import com.gasharaujo.gashscompactmultiblocks.common.config.ModConfig;
import com.gasharaujo.gashscompactmultiblocks.common.recipe.RecipeProjection;
import com.gasharaujo.gashscompactmultiblocks.common.simulation.SimulationLogic;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Testes unitários para lógica pura do mod.
 * Não requerem o Minecraft em execução.
 */
public class SimulationLogicTest {

    @Test
    public void testSimulationSessionInitialState() {
        SimulationLogic logic = new SimulationLogic();
        SimulationLogic.SimulationSession session = logic.newSession();

        assertTrue(session.isCharging(), "Deveria estar carregando a bateria inicialmente");
        assertEquals(0, session.getTicksElapsed(), "Ticks iniciais devem ser zero");
        assertEquals(0, session.getFeConsumed(), "FE consumido inicial deve ser zero");
    }

    @Test
    public void testSimulationChargingPhase() {
        SimulationLogic logic = new SimulationLogic();
        SimulationLogic.SimulationSession session = logic.newSession();

        // Simula ticks durante a fase de carregamento (100 ticks = 5s)
        for (int i = 0; i < 50; i++) {
            session.tick();
        }

        assertTrue(session.isCharging(), "Ainda deveria estar carregando após 50 ticks");
        assertEquals(0, session.getFeConsumed(), "FE não deve ser consumido durante carregamento");
    }

    @Test
    public void testSimulationAfterCharging() {
        SimulationLogic logic = new SimulationLogic();
        SimulationLogic.SimulationSession session = logic.newSession();

        // Passa pela fase de carregamento (100 ticks)
        for (int i = 0; i < 150; i++) {
            session.tick();
        }

        assertFalse(session.isCharging(), "Não deveria estar carregando após 150 ticks");
        assertEquals(50, session.getTicksElapsed(), "Ticks decorridos após carregamento");
    }

    @Test
    public void testFeConsumptionAfterCharging() {
        SimulationLogic logic = new SimulationLogic();
        SimulationLogic.SimulationSession session = logic.newSession();

        // Passa pelo carregamento
        for (int i = 0; i < 150; i++) {
            session.tick();
        }

        // Consome FE após carregamento
        session.consumeFe(5000);
        assertEquals(5000, session.getFeConsumed(), "FE consumido deve ser 5000");
    }

    @Test
    public void testRecipeResultSuccess() {
        SimulationLogic.RecipeResult result = new SimulationLogic.RecipeResult(
            "test_recipe",
            true,
            100,
            1000L,
            java.util.List.of(new SimulationLogic.ItemStackSnapshot("minecraft:iron_ingot", 1, 0)),
            null
        );

        assertTrue(result.success());
        assertEquals(100, result.avgTicks());
        assertEquals(1000L, result.avgFeConsumed());
        assertEquals(1, result.outputs().size());
        assertEquals("minecraft:iron_ingot", result.outputs().get(0).id());
    }

    @Test
    public void testSimulationReportSuccessRate() {
        SimulationLogic.RecipeResult r1 = new SimulationLogic.RecipeResult("r1", true, 100, 1000L, java.util.List.of(), null);
        SimulationLogic.RecipeResult r2 = new SimulationLogic.RecipeResult("r2", false, 200, 2000L, java.util.List.of(), "failed");
        SimulationLogic.RecipeResult r3 = new SimulationLogic.RecipeResult("r3", true, 150, 1500L, java.util.List.of(), null);

        SimulationLogic.SimulationReport report = new SimulationLogic.SimulationReport(
            java.util.List.of(r1, r2, r3), 450, 4500L
        );

        assertEquals(2.0 / 3.0 * 100.0, report.successRate(), 0.01);
        assertEquals(125.0, report.avgTicksPerRecipe(), 0.01); // (100 + 150) / 2
    }

    @Test
    public void testRecipeProjectionDefaultFaces() {
        RecipeProjection proj = new RecipeProjection("test", false, "minecraft:iron_ingot", null, 1);

        assertEquals(RecipeProjection.FACE_TOP, proj.getInputFace(), "Face de entrada padrão deve ser TOP");
        assertEquals(RecipeProjection.FACE_BOTTOM, proj.getOutputFace(), "Face de saída padrão deve ser BOTTOM");
        assertTrue(proj.isInput(), "Deve ser entrada por padrão");
        assertFalse(proj.isFluid(), "Não deve ser fluido");
    }

    @Test
    public void testRecipeProjectionCycleFace() {
        RecipeProjection proj = new RecipeProjection("test", false, "minecraft:iron_ingot", null, 1);
        proj.setInput(true);

        proj.cycleFace();
        assertEquals(RecipeProjection.FACE_BOTTOM, proj.getInputFace(), "Face deve ciclar para BOTTOM");

        proj.cycleFace();
        assertEquals(RecipeProjection.FACE_NORTH, proj.getInputFace(), "Face deve ciclar para NORTH");
    }

    @Test
    public void testRecipeProjectionToggleInOut() {
        RecipeProjection proj = new RecipeProjection("test", false, "minecraft:iron_ingot", null, 1);
        proj.setInput(true);

        proj.toggleInOut();
        assertFalse(proj.isInput(), "Após toggle, não deve ser entrada");

        proj.toggleInOut();
        assertTrue(proj.isInput(), "Após segundo toggle, deve ser entrada novamente");
    }

    @Test
    public void testModConfigDefaults() {
        ModConfig config = ModConfig.INSTANCE;

        assertEquals(20, config.simulationCount, "Quantidade padrão de simulações deve ser 20");
        assertEquals(72000, config.maxSimulationTicks, "Ticks máximos padrão deve ser 72000 (1 hora)");
        assertEquals(100, config.creativeBatteryChargeTicks, "Ticks de carregamento padrão deve ser 100 (5s)");
        assertEquals(100_000, config.faceEnergyCapacity, "Capacidade de energia padrão deve ser 100k FE");
        assertEquals(9, config.faceItemSlots, "Slots de item padrão deve ser 9");
        assertEquals(16, config.faceFluidBuckets, "Baldes de fluido padrão deve ser 16");
        assertEquals(54, config.mainInventorySize, "Tamanho do inventário principal padrão deve ser 54");
    }

    @Test
    public void testModConfigBlockedBlocks() {
        ModConfig config = ModConfig.INSTANCE;

        assertTrue(config.isBlocked("enderchest:ender_chest"), "Ender chest deve estar proibida");
        assertTrue(config.isBlocked("enderstorage:ender_chest"), "EnderStorage chest deve estar proibida");
        assertTrue(config.isBlocked("linkedchests:linked_chest"), "Linked Chests deve estar proibido");
        assertTrue(config.isBlocked("dimstorage:dim_storage"), "DimStorage deve estar proibido");
        assertFalse(config.isBlocked("minecraft:chest"), "Baú normal não deve estar proibido");
    }
}
