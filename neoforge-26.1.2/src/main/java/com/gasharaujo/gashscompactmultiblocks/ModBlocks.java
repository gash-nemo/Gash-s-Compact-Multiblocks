package com.gasharaujo.gashscompactmultiblocks;

import com.gasharaujo.gashscompactmultiblocks.block.CompactSandboxBlock;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredBlock; // verificar no MDK
import net.neoforged.bus.api.IEventBus;

import java.util.function.Supplier;

public class ModBlocks {
    public static final DeferredRegister<Block> BLOCKS = DeferredRegister.create(Registries.BLOCK, GashsCompactMultiblocks.MOD_ID);

    public static final DeferredHolder<Block, CompactSandboxBlock> COMPACT_SANDBOX = BLOCKS.register("compact_sandbox",
        () -> new CompactSandboxBlock(BlockBehaviour.Properties.of()
            .mapColor(MapColor.METAL)
            .strength(3.5f, 6.0f)
            .noOcclusion()
            .requiresCorrectToolForDrops()));

    public static void register(IEventBus eventBus) {
        BLOCKS.register(eventBus);
    }
}
