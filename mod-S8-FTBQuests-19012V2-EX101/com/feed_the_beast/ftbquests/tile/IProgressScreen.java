// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftbquests.tile;

import com.feed_the_beast.ftblib.lib.util.BlockUtils;
import net.minecraft.util.math.BlockPos;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.BlockHorizontal;
import net.minecraft.util.EnumFacing;
import net.minecraft.block.state.IBlockState;
import javax.annotation.Nullable;

public interface IProgressScreen extends IScreen
{
    @Nullable
    TileProgressScreenCore getScreen();
    
    default void paint(final IBlockState paint, final EnumFacing facing, final boolean all) {
        final TileProgressScreenCore screen = this.getScreen();
        if (screen != null) {
            screen.skin = paint;
            final boolean xaxis = ((EnumFacing)screen.getBlockState().func_177229_b((IProperty)BlockHorizontal.field_185512_D)).func_176740_k() == EnumFacing.Axis.X;
            for (int y = 0; y < screen.height + 1; ++y) {
                for (int x = -screen.width; x <= screen.width; ++x) {
                    final int offX = xaxis ? 0 : x;
                    final int offZ = xaxis ? x : 0;
                    final BlockPos pos1 = new BlockPos(screen.func_174877_v().func_177958_n() + offX, screen.func_174877_v().func_177956_o() + y, screen.func_174877_v().func_177952_p() + offZ);
                    final IBlockState state1 = screen.func_145831_w().func_180495_p(pos1);
                    screen.func_145831_w().func_184138_a(pos1, state1, state1, 11);
                }
            }
        }
    }
    
    default IBlockState getPaint() {
        final TileProgressScreenCore core = this.getScreen();
        return (core == null) ? BlockUtils.AIR_STATE : core.skin;
    }
}
