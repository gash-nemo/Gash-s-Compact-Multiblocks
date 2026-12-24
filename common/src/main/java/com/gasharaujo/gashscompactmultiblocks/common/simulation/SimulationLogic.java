package com.gasharaujo.gashscompactmultiblocks.common.simulation;

import com.gasharaujo.gashscompactmultiblocks.common.config.ModConfig;
import com.gasharaujo.gashscompactmultiblocks.common.recipe.RecipeProjection;

import java.util.*;

/**
 * Logica de simulacao de receitas.
 * Executa na dimencao "Simulation" (emulada).
 * - Carrega a bateria FE criativa por 5s antes de começar a contabilizar gasto.
 * - Roda ate N simulacoes (configuravel), valida se os outputs batem com o registrado.
 * - Calcula o tempo medio por receita e salva para uso na maquina real.
 */
public class SimulationLogic {
    private final ModConfig cfg = ModConfig.INSTANCE;

    public record RecipeResult(
        String recipeId,
        boolean success,
        int avgTicks,
        long avgFeConsumed,
        List<ItemStackSnapshot> outputs,
        String failureReason
    ) {}

    public record ItemStackSnapshot(String id, int count, int meta) {}

    public SimulationSession newSession() {
        return new SimulationSession(this);
    }

    public static class SimulationSession {
        private final SimulationLogic logic;
        private final List<RecipeResult> results = new ArrayList<>();
        private int ticksElapsed;
        private long feConsumed;
        private boolean batteryCharging = true;
        private int chargeTick;

        public SimulationSession(SimulationLogic logic) { this.logic = logic; }

        public void tick() {
            if (batteryCharging) {
                chargeTick++;
                if (chargeTick >= logic.cfg.creativeBatteryChargeTicks) {
                    batteryCharging = false;
                    chargeTick = 0;
                }
                return;
            }
            ticksElapsed++;
        }

        public boolean isCharging() { return batteryCharging; }
        public int getTicksElapsed() { return ticksElapsed; }
        public long getFeConsumed() { return feConsumed; }

        public void consumeFe(long amount) {
            if (!batteryCharging) feConsumed += amount;
        }

        public void addResult(RecipeResult r) { results.add(r); }
        public List<RecipeResult> getResults() { return Collections.unmodifiableList(results); }

        public boolean isFinished() {
            return results.size() >= logic.cfg.simulationCount || ticksElapsed >= logic.cfg.maxSimulationTicks;
        }

        public SimulationReport buildReport() {
            return new SimulationReport(results, ticksElapsed, feConsumed);
        }
    }

    public record SimulationReport(
        List<RecipeResult> results,
        int totalTicks,
        long totalFeConsumed
    ) {
        public double successRate() {
            if (results.isEmpty()) return 0;
            long ok = results.stream().filter(RecipeResult::success).count();
            return (double) ok / results.size() * 100.0;
        }
        public double avgTicksPerRecipe() {
            List<Integer> ts = results.stream().filter(RecipeResult::success).map(RecipeResult::avgTicks).toList();
            if (ts.isEmpty()) return 0;
            return ts.stream().mapToInt(Integer::intValue).average().orElse(0);
        }
    }
}
