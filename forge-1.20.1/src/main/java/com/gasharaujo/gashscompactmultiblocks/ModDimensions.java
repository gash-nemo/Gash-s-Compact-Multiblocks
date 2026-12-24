package com.gasharaujo.gashscompactmultiblocks;

import com.gasharaujo.gashscompactmultiblocks.dimension.SandboxDimension;
import com.gasharaujo.gashscompactmultiblocks.dimension.SimulationDimension;
import net.minecraft.core.registries.Registries;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.bus.api.IEventBus;

/**
 * Dimensoes do mod.
 * - Sandbox: client-side, 1 chunk construivel para simulacao de automacao.
 * - Simulation: onde eh emulada a execucao de receitas (bateria FE criativa).
 * Integracao data-driven: addons podem registrar novas dimensoes de simulacao.
 */
public class ModDimensions {
    public static final DeferredRegister<net.minecraft.core.Holder<net.minecraft.world.level.dimension.DimensionType>> DIMENSION_TYPES =
        DeferredRegister.create(Registries.DIMENSION_TYPE, GashsCompactMultiblocks.MOD_ID);
    public static final DeferredRegister<net.minecraft.core.Holder<net.minecraft.world.level.levelgen.structure.templatesystem.LevelStem>> LEVEL_STEMS =
        DeferredRegister.create(Registries.LEVEL_STEM, GashsCompactMultiblocks.MOD_ID);

    public static void register(IEventBus eventBus) {
        DIMENSION_TYPES.register(eventBus);
        LEVEL_STEMS.register(eventBus);
        SandboxDimension.register();
        SimulationDimension.register();
    }
}
