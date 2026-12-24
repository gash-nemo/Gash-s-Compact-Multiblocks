package com.gasharaujo.gashscompactmultiblocks;

import com.gasharaujo.gashscompactmultiblocks.item.BlockItemMod;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Item.Properties;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.bus.api.IEventBus;

public class ModItems {
    public static final DeferredRegister<Item> ITEMS = DeferredRegister.create(Registries.ITEM, GashsCompactMultiblocks.MOD_ID);

    public static final DeferredHolder<Item, BlockItem> COMPACT_SANDBOX = ITEMS.register("compact_sandbox",
        () -> new BlockItemMod(ModBlocks.COMPACT_SANDBOX.get(), new Properties()));

    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
    }
}
