// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftbquests.block;

import com.feed_the_beast.ftbquests.quest.QuestFile;
import com.feed_the_beast.ftbquests.tile.TileTaskScreenCore;
import com.feed_the_beast.ftbquests.FTBQuests;
import net.minecraft.world.IBlockAccess;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.BlockHorizontal;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.block.Block;
import net.minecraft.item.ItemBlock;

public class ItemBlockTaskScreen extends ItemBlock
{
    public ItemBlockTaskScreen(final Block block) {
        super(block);
    }
    
    public boolean placeBlockAt(final ItemStack stack, final EntityPlayer player, final World world, final BlockPos pos, final EnumFacing side, final float hitX, final float hitY, final float hitZ, final IBlockState newState) {
        final TileTaskScreenCore t = BlockTaskScreen.getStatic();
        t.resetData();
        t.readFromItem(stack);
        if (t.size > 0) {
            final boolean xaxis = ((EnumFacing)newState.func_177229_b((IProperty)BlockHorizontal.field_185512_D)).func_176740_k() == EnumFacing.Axis.X;
            for (int y = 0; y < t.size * 2 + 1; ++y) {
                for (int x = -t.size; x <= t.size; ++x) {
                    if (x != 0 || y != 0) {
                        final int offX = xaxis ? 0 : x;
                        final int offZ = xaxis ? x : 0;
                        final BlockPos pos2 = new BlockPos(pos.func_177958_n() + offX, pos.func_177956_o() + y, pos.func_177952_p() + offZ);
                        final IBlockState state1 = world.func_180495_p(pos2);
                        if (!state1.func_177230_c().func_176200_f((IBlockAccess)world, pos2)) {
                            return false;
                        }
                    }
                }
            }
        }
        BlockTaskScreen.currentTask = null;
        final QuestFile file = FTBQuests.PROXY.getQuestFile(world);
        if (file != null) {
            BlockTaskScreen.currentTask = file.getTask(t.task);
        }
        return super.placeBlockAt(stack, player, world, pos, side, hitX, hitY, hitZ, newState);
    }
}
