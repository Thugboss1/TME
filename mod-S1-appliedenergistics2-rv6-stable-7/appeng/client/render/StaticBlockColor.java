// 
// Decompiled by Procyon v0.6.0
// 

package appeng.client.render;

import net.minecraft.util.math.BlockPos;
import javax.annotation.Nullable;
import net.minecraft.world.IBlockAccess;
import net.minecraft.block.state.IBlockState;
import appeng.api.util.AEColor;
import net.minecraft.client.renderer.color.IBlockColor;

public class StaticBlockColor implements IBlockColor
{
    private final AEColor color;
    
    public StaticBlockColor(final AEColor color) {
        this.color = color;
    }
    
    public int func_186720_a(final IBlockState state, @Nullable final IBlockAccess worldIn, @Nullable final BlockPos pos, final int tintIndex) {
        return this.color.getVariantByTintIndex(tintIndex);
    }
}
