// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftbquests.block;

import com.feed_the_beast.ftbquests.tile.TileTaskScreenCore;
import net.minecraft.util.math.BlockPos;
import com.feed_the_beast.ftbquests.tile.TileTaskScreenPart;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.block.state.IBlockState;
import net.minecraft.world.World;

public class BlockTaskScreenPart extends BlockTaskScreen
{
    @Override
    public TileEntity createTileEntity(final World world, final IBlockState state) {
        return (TileEntity)((BlockTaskScreenPart.currentTask == null) ? new TileTaskScreenPart() : BlockTaskScreenPart.currentTask.createScreenPart(world));
    }
    
    public boolean func_176196_c(final World world, final BlockPos pos) {
        return false;
    }
    
    @Override
    public void func_180663_b(final World world, final BlockPos pos, final IBlockState state) {
        if (!BlockTaskScreenPart.BREAKING_SCREEN) {
            final TileEntity tileEntity = world.func_175625_s(pos);
            if (tileEntity instanceof TileTaskScreenPart) {
                final TileTaskScreenCore screen = ((TileTaskScreenPart)tileEntity).getScreen();
                if (screen != null) {
                    world.func_175698_g(screen.func_174877_v());
                }
            }
        }
        super.func_180663_b(world, pos, state);
    }
}
