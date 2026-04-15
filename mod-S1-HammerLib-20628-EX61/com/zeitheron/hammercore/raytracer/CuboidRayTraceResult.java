// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.raytracer;

import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import com.zeitheron.hammercore.utils.math.vec.Vector3;
import net.minecraft.entity.Entity;

public class CuboidRayTraceResult extends DistanceRayTraceResult
{
    public IndexedCuboid6 cuboid6;
    
    public CuboidRayTraceResult(final Entity entity, final Vector3 hit, final IndexedCuboid6 cuboid, final double dist) {
        super(entity, hit, cuboid.data, dist);
        this.cuboid6 = cuboid;
    }
    
    public CuboidRayTraceResult(final Vector3 hit, final BlockPos pos, final EnumFacing side, final IndexedCuboid6 cuboid, final double dist) {
        super(hit, pos, side, cuboid.data, dist);
        this.cuboid6 = cuboid;
    }
    
    public CuboidRayTraceResult(final Vector3 hit, final EnumFacing side, final IndexedCuboid6 cuboid6, final double dist) {
        super(hit, side, cuboid6.data, dist);
        this.cuboid6 = cuboid6;
    }
    
    public DistanceRayTraceResult getAsTraceResult() {
        return new DistanceRayTraceResult(new Vector3(this.field_72307_f), this.field_178784_b, this.hitInfo, this.dist);
    }
    
    @Override
    public String toString() {
        return super.toString().replace("}", "") + ", cuboid=" + this.cuboid6.toString() + "}";
    }
}
