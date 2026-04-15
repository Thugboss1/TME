// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.api;

import javax.annotation.Nonnull;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.world.World;
import net.minecraft.util.math.BlockPos;

public class DimensionBlockPos extends BlockPos
{
    public int dimension;
    
    public DimensionBlockPos(final int x, final int y, final int z, final int dim) {
        super(x, y, z);
        this.dimension = dim;
    }
    
    public DimensionBlockPos(final int x, final int y, final int z, final World w) {
        this(x, y, z, w.field_73011_w.getDimension());
    }
    
    public DimensionBlockPos(final BlockPos pos, final World w) {
        this(pos.func_177958_n(), pos.func_177956_o(), pos.func_177952_p(), w.field_73011_w.getDimension());
    }
    
    public DimensionBlockPos(final BlockPos pos, final int dim) {
        this(pos.func_177958_n(), pos.func_177956_o(), pos.func_177952_p(), dim);
    }
    
    public DimensionBlockPos(final TileEntity te) {
        this(te.func_174877_v(), te.func_145831_w());
    }
    
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = 31 * result + this.dimension;
        result = 31 * result + this.func_177958_n();
        result = 31 * result + this.func_177956_o();
        result = 31 * result + this.func_177952_p();
        return result;
    }
    
    public boolean equals(final Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        if (this.getClass() != obj.getClass()) {
            return false;
        }
        final DimensionBlockPos other = (DimensionBlockPos)obj;
        return this.dimension == other.dimension && this.func_177958_n() == other.func_177958_n() && this.func_177956_o() == other.func_177956_o() && this.func_177952_p() == other.func_177952_p();
    }
    
    @Nonnull
    public String toString() {
        return "Dimension: " + this.dimension + " Pos: " + super.toString();
    }
}
