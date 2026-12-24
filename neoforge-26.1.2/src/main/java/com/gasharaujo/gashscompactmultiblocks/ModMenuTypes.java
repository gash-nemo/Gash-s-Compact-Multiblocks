package com.gasharaujo.gashscompactmultiblocks;

import com.gasharaujo.gashscompactmultiblocks.block.entity.CompactSandboxBlockEntity;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.bus.api.IEventBus;

/**
 * Tipos de bloco-entidade e menus (containers) do mod.
 */
public class ModMenuTypes {
    public static final DeferredRegister<BlockEntityType<?>> BLOCK_ENTITIES =
        DeferredRegister.create(Registries.BLOCK_ENTITY_TYPE, GashsCompactMultiblocks.MOD_ID);
    public static final DeferredRegister<MenuType<?>> MENUS =
        DeferredRegister.create(Registries.MENU, GashsCompactMultiblocks.MOD_ID);

    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<CompactSandboxBlockEntity>> COMPACT_SANDBOX_BE =
        BLOCK_ENTITIES.register("compact_sandbox", () ->
            BlockEntityType.Builder.of(CompactSandboxBlockEntity::new,
                com.gasharaujo.gashscompactmultiblocks.ModBlocks.COMPACT_SANDBOX.get()).build(null));

    // NOTA: o factory do Menu deve receber o BlockPos do buffer de dados (extraData)
    // ao abrir via player.openMenu(menuType, pos). Ajustar ao MDK do NeoForge.
    public static final DeferredHolder<MenuType<?>, MenuType<com.gasharaujo.gashscompactmultiblocks.menu.CompactSandboxMenu>> COMPACT_SANDBOX_MENU =
        MENUS.register("compact_sandbox", () -> new MenuType<>((id, inv, data) -> {
            net.minecraft.core.BlockPos pos = data.readBlockPos();
            net.minecraft.world.level.block.entity.BlockEntity be =
                ((net.minecraft.world.level.Level) inv.player.level()).getBlockEntity(pos);
            if (be instanceof CompactSandboxBlockEntity) {
                return new com.gasharaujo.gashscompactmultiblocks.menu.CompactSandboxMenu(id, inv, (CompactSandboxBlockEntity) be);
            }
            return new com.gasharaujo.gashscompactmultiblocks.menu.CompactSandboxMenu(id, inv, null);
        }, null));

    public static void register(IEventBus eventBus) {
        BLOCK_ENTITIES.register(eventBus);
        MENUS.register(eventBus);
    }
}
