package com.gasharaujo.gashscompactmultiblocks.item;

import com.gasharaujo.gashscompactmultiblocks.block.CompactSandboxBlock;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.network.chat.Component;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.player.Player;

/** Item de bloco do Compact Sandbox. Shift+clique direito entra na Sandbox. */
public class BlockItemMod extends BlockItem {
    public BlockItemMod(Block block, Properties props) {
        super(block, props);
    }

    @Override
    public InteractionResult useOn(UseOnContext context) {
        Player player = context.getPlayer();
        if (player != null && player.isShiftKeyDown()) {
            Level level = context.getLevel();
            BlockPos pos = context.getClickedPos();
            BlockState state = level.getBlockState(pos);
            Block block = state.getBlock();
            if (block instanceof CompactSandboxBlock) {
                if (!level.isClientSide) {
                    com.gasharaujo.gashscompactmultiblocks.screen.CompactSandboxScreen.openSandbox(player, pos);
                }
                return InteractionResult.SUCCESS;
            }
        }
        return super.useOn(context);
    }
}
