package com.gasharaujo.gashscompactmultiblocks.screen;

import com.gasharaujo.gashscompactmultiblocks.menu.CompactSandboxMenu;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import com.mojang.blaze3d.platform.Lighting;
import com.mojang.blaze3d.systems.RenderSystem;

/**
 * Tela da GUI do Compact Sandbox (3 abas).
 * 0 = Principal (inventario 54 slots)
 * 1 = Funcional (por face: itens, fluidos, energia)
 * 2 = Receitas (grade 3x3 scrollavel, botoes de paginas, integracao JEI/EMI)
 */
public class CompactSandboxScreen extends AbstractContainerScreen<CompactSandboxMenu> {
    private static final ResourceLocation BACKGROUND =
        new ResourceLocation("gashscompactmultiblocks:textures/gui/container/compact_sandbox.png");
    private int tab = 0;

    public CompactSandboxScreen(CompactSandboxMenu menu, Inventory inv, Component title) {
        super(menu, inv, title);
        this.imageWidth = 176;
        this.imageHeight = 166;
    }

    public void setTab(int tab) { this.tab = tab; }
    public int getTab() { return tab; }

    @Override
    public void render(GuiGraphics graphics, int mouseX, int mouseY, float partialTicks) {
        renderBackground(graphics);
        super.render(graphics, mouseX, mouseY, partialTicks);
        renderTooltip(graphics, mouseX, mouseY);
        renderTabButtons(graphics);
    }

    @Override
    protected void renderBg(GuiGraphics graphics, float partialTicks, int mouseX, int mouseY) {
        RenderSystem.setShaderColor(1, 1, 1, 1);
        int x = (width - imageWidth) / 2;
        int y = (height - imageHeight) / 2;
        graphics.blit(BACKGROUND, x, y, 0, 0, imageWidth, imageHeight);
    }

    private void renderTabButtons(GuiGraphics graphics) {
        int x = (width - imageWidth) / 2 + 7;
        int y = (height - imageHeight) / 2 + 7;
        String[] tabs = {"Principal", "Funcional", "Receitas"};
        for (int i = 0; i < 3; i++) {
            graphics.fill(x + i * 44, y, x + i * 44 + 40, y + 18, tab == i ? 0xff555555 : 0xff222222);
            graphics.drawString(font, tabs[i], x + i * 44 + 4, y + 4, 0xffffffff, false);
        }
    }

    @Override
    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        int x = (width - imageWidth) / 2 + 7;
        int y = (height - imageHeight) / 2 + 7;
        for (int i = 0; i < 3; i++) {
            if (mouseX >= x + i * 44 && mouseX < x + i * 44 + 40 &&
                mouseY >= y && mouseY < y + 18) {
                setTab(i);
                menu.setTab(i);
                return true;
            }
        }
        return super.mouseClicked(mouseX, mouseY, button);
    }

    public static void openSandbox(Player player, net.minecraft.core.BlockPos pos) {
        // Abre a dimencao/chunk Sandbox (client-side) - placeholder de abertura de GUI
        player.openMenu(((com.gasharaujo.gashscompactmultiblocks.block.entity.CompactSandboxBlockEntity)
            player.level().getBlockEntity(pos)).getMenuType(), pos);
    }
}
