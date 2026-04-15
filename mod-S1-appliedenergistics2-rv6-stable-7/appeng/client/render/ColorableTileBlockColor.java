// 
// Decompiled by Procyon v0.6.0
// 

package appeng.client.render;

import net.minecraft.tileentity.TileEntity;
import appeng.api.implementations.tiles.IColorableTile;
import appeng.api.util.AEColor;
import net.minecraft.util.math.BlockPos;
import javax.annotation.Nullable;
import net.minecraft.world.IBlockAccess;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.renderer.color.IBlockColor;

public class ColorableTileBlockColor implements IBlockColor
{
    public static final ColorableTileBlockColor INSTANCE;
    
    public int func_186720_a(final IBlockState state, @Nullable final IBlockAccess worldIn, @Nullable final BlockPos pos, final int tintIndex) {
        AEColor color = AEColor.TRANSPARENT;
        if (worldIn != null && pos != null) {
            final TileEntity te = worldIn.func_175625_s(pos);
            if (te instanceof IColorableTile) {
                color = ((IColorableTile)te).getColor();
            }
        }
        return color.getVariantByTintIndex(tintIndex);
    }
    
    static {
        INSTANCE = new ColorableTileBlockColor();
    }
}
