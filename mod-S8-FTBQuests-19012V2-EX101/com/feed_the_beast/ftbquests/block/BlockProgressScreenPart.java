// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftbquests.block;

import com.feed_the_beast.ftbquests.tile.TileProgressScreenCore;
import net.minecraft.util.math.BlockPos;
import com.feed_the_beast.ftbquests.tile.TileProgressScreenPart;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.block.state.IBlockState;
import net.minecraft.world.World;

public class BlockProgressScreenPart extends BlockProgressScreen
{
    @Override
    public TileEntity createTileEntity(final World world, final IBlockState state) {
        return (TileEntity)new TileProgressScreenPart();
    }
    
    public boolean func_176196_c(final World world, final BlockPos pos) {
        return false;
    }
    
    @Override
    public void func_180663_b(final World world, final BlockPos pos, final IBlockState state) {
        if (!BlockTaskScreen.BREAKING_SCREEN) {
            final TileEntity tileEntity = world.func_175625_s(pos);
            if (tileEntity instanceof TileProgressScreenPart) {
                final TileProgressScreenCore screen = ((TileProgressScreenPart)tileEntity).getScreen();
                if (screen != null) {
                    world.func_175698_g(screen.func_174877_v());
                }
            }
        }
        super.func_180663_b(world, pos, state);
    }
}
