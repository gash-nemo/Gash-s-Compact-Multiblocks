package com.gasharaujo.gashscompactmultiblocks.menu;

import com.gasharaujo.gashscompactmultiblocks.block.entity.CompactSandboxBlockEntity;
import net.minecraft.world.Container;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import net.minecraft.core.BlockPos;

/**
 * Container da GUI do Compact Sandbox.
 * Abas: principal (54 slots), funcional (por face: itens/fluido/energia), receitas (projecoes).
 */
public class CompactSandboxMenu extends AbstractContainerMenu {
    private final CompactSandboxBlockEntity blockEntity;
    private final Container playerInventory;
    private final int tab; // 0=principal, 1=funcional, 2=receitas

    public CompactSandboxMenu(int id, Inventory playerInv, CompactSandboxBlockEntity be) {
        super(ModMenuTypes.BLOCK_ENTITY_TYPE.get(), id);
        this.blockEntity = be;
        this.playerInventory = playerInv;
        this.tab = 0;

        // Layout simplificado da aba principal: inventario do bloco (54 slots)
        int sx = 8, sy = 18;
        for (int y = 0; y < 6; y++) {
            for (int x = 0; x < 9; x++) {
                addSlot(new Slot(blockEntity, y * 9 + x, sx + x * 18, sy + y * 18));
            }
        }
        // Inventario do jogador
        for (int y = 0; y < 3; y++) {
            for (int x = 0; x < 9; x++) {
                addSlot(new Slot(playerInv, y * 9 + x + 9, sx + x * 18, 106 + y * 18 + 48));
            }
        }
        for (int x = 0; x < 9; x++) {
            addSlot(new Slot(playerInv, x, sx + x * 18, 164 + 48));
        }
    }

    public CompactSandboxBlockEntity getBlockEntity() { return blockEntity; }
    public int getTab() { return tab; }

    @Override
    public ItemStack quickMoveStack(Player player, int index) { return ItemStack.EMPTY; }

    @Override
    public boolean stillValid(Player player) {
        return blockEntity.stillValid(player);
    }
}
