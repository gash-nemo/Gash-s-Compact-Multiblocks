package com.gasharaujo.gashscompactmultiblocks;

import com.gasharaujo.gashscompactmultiblocks.block.entity.CompactSandboxBlockEntity;
import com.gasharaujo.gashscompactmultiblocks.menu.CompactSandboxMenu;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.level.block.entity.BlockEntityType;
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

    public static final DeferredHolder<MenuType<?>, MenuType<CompactSandboxMenu>> COMPACT_SANDBOX_MENU =
        MENUS.register("compact_sandbox", () -> new MenuType<>((id, inv, data) -> {
            if (data != null) {
                BlockPos pos = data.readBlockPos();
                net.minecraft.world.level.Level level = inv.player.level();
                net.minecraft.world.level.block.entity.BlockEntity be = level.getBlockEntity(pos);
                if (be instanceof CompactSandboxBlockEntity) {
                    return new CompactSandboxMenu(id, inv, (CompactSandboxBlockEntity) be);
                }
            }
            return new CompactSandboxMenu(id, inv, null);
        }, null));

    public static void register(IEventBus eventBus) {
        BLOCK_ENTITIES.register(eventBus);
        MENUS.register(eventBus);
    }
}
