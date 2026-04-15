// 
// Decompiled by Procyon v0.6.0
// 

package appeng.api.util;

import net.minecraft.util.math.BlockPos;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.world.World;

public class DimensionalCoord extends WorldCoord
{
    private final World w;
    private final int dimId;
    
    public DimensionalCoord(final DimensionalCoord s) {
        super(s.x, s.y, s.z);
        this.w = s.w;
        this.dimId = s.dimId;
    }
    
    public DimensionalCoord(final TileEntity s) {
        super(s);
        this.w = s.func_145831_w();
        this.dimId = this.w.field_73011_w.getDimension();
    }
    
    public DimensionalCoord(final World _w, final int x, final int y, final int z) {
        super(x, y, z);
        this.w = _w;
        this.dimId = _w.field_73011_w.getDimension();
    }
    
    public DimensionalCoord(final World _w, final BlockPos pos) {
        super(pos);
        this.w = _w;
        this.dimId = _w.field_73011_w.getDimension();
    }
    
    @Override
    public DimensionalCoord copy() {
        return new DimensionalCoord(this);
    }
    
    @Override
    public int hashCode() {
        return super.hashCode() ^ this.dimId;
    }
    
    @Override
    public boolean equals(final Object obj) {
        return obj instanceof DimensionalCoord && this.isEqual((DimensionalCoord)obj);
    }
    
    public boolean isEqual(final DimensionalCoord c) {
        return this.x == c.x && this.y == c.y && this.z == c.z && c.w == this.w;
    }
    
    @Override
    public String toString() {
        return "dimension=" + this.dimId + ", " + super.toString();
    }
    
    public boolean isInWorld(final World world) {
        return this.w == world;
    }
    
    public World getWorld() {
        return this.w;
    }
}
