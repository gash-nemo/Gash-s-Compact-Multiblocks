package com.gasharaujo.gashscompactmultiblocks.dimension;

import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.dimension.DimensionType;
import net.minecraft.world.level.levelgen.FlatLevelSource;
import net.minecraft.world.level.levelgen.FlatLevelSettings;

/**
 * Dimensao Sandbox (client-side).
 * Mundo plano, 1 chunk construivel, usada para construir a automacao que sera
 * simulada na dimencao Simulation.
 */
public class SandboxDimension {
    public static final ResourceKey<DimensionType> TYPE =
        ResourceKey.create(Registries.DIMENSION_TYPE, new ResourceLocation("gashscompactmultiblocks", "sandbox"));
    public static final ResourceKey<net.minecraft.world.level.Level> LEVEL =
        ResourceKey.create(Registries.LEVEL, new ResourceLocation("gashscompactmultiblocks", "sandbox"));

    public static void register() {
        // Registro via DeferredRegister de DimensionType em ModDimensions (data-driven).
        // Ajustar ao MDK do NeoForge (LevelStem + DimensionType).
    }
}
