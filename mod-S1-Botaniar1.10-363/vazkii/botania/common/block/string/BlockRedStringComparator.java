// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.block.string;

import net.minecraft.tileentity.TileEntity;
import vazkii.botania.common.block.tile.string.TileRedString;
import javax.annotation.Nonnull;
import vazkii.botania.common.block.tile.string.TileRedStringComparator;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.properties.IProperty;
import net.minecraft.util.EnumFacing;
import vazkii.botania.api.state.BotaniaStateProps;

public class BlockRedStringComparator extends BlockRedString
{
    public BlockRedStringComparator() {
        super("redStringComparator");
        this.func_180632_j(this.field_176227_L.func_177621_b().func_177226_a((IProperty)BotaniaStateProps.FACING, (Comparable)EnumFacing.DOWN));
    }
    
    public boolean func_149740_M(final IBlockState state) {
        return true;
    }
    
    public int func_180641_l(final IBlockState state, final World world, final BlockPos pos) {
        return ((TileRedStringComparator)world.func_175625_s(pos)).getComparatorValue();
    }
    
    @Nonnull
    public TileRedString createTileEntity(@Nonnull final World world, @Nonnull final IBlockState state) {
        return new TileRedStringComparator();
    }
}
