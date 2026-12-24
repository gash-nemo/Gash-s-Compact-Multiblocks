package com.gasharaujo.gashscompactmultiblocks.dimension;

import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.dimension.DimensionType;

/**
 * Dimensao Simulation.
 * Emula a execucao de receitas do Compact Sandbox com uma bateria FE criativa
 * (carrega por 5s, depois contabiliza gasto). Valida outputs ate N simulacoes.
 */
public class SimulationDimension {
    public static final ResourceKey<DimensionType> TYPE =
        ResourceKey.create(Registries.DIMENSION_TYPE, new ResourceLocation("gashscompactmultiblocks", "simulation"));
    public static final ResourceKey<net.minecraft.world.level.Level> LEVEL =
        ResourceKey.create(Registries.LEVEL, new ResourceLocation("gashscompactmultiblocks", "simulation"));

    public static void register() {
        // Registro via DeferredRegister de DimensionType em ModDimensions.
        // Ajustar ao MDK do NeoForge.
    }
}
