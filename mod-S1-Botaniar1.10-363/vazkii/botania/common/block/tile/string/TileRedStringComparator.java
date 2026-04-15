// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.block.tile.string;

import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;

public class TileRedStringComparator extends TileRedString
{
    private int comparatorValue;
    
    public TileRedStringComparator() {
        this.comparatorValue = 0;
    }
    
    @Override
    public void func_73660_a() {
        super.func_73660_a();
        final BlockPos binding = this.getBinding();
        final IBlockState state = this.getStateAtBinding();
        final int origVal = this.comparatorValue;
        if (state.func_185912_n()) {
            this.comparatorValue = state.func_185888_a(this.field_145850_b, binding);
        }
        else {
            this.comparatorValue = 0;
        }
        if (origVal != this.comparatorValue) {
            this.field_145850_b.func_175666_e(this.field_174879_c, this.field_145850_b.func_180495_p(this.field_174879_c).func_177230_c());
        }
    }
    
    public int getComparatorValue() {
        return this.comparatorValue;
    }
    
    @Override
    public boolean acceptBlock(final BlockPos pos) {
        return this.field_145850_b.func_180495_p(pos).func_185912_n();
    }
}
