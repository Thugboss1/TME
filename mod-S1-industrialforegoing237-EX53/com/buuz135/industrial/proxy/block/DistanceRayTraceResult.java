// 
// Decompiled by Procyon v0.6.0
// 

package com.buuz135.industrial.proxy.block;

import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.RayTraceResult;

public class DistanceRayTraceResult extends RayTraceResult implements Comparable<DistanceRayTraceResult>
{
    public double dist;
    
    public DistanceRayTraceResult(final Vec3d hitVecIn, final BlockPos blockPosIn, final EnumFacing sideHitIn, final Cuboid box, final double dist) {
        super(hitVecIn, sideHitIn, blockPosIn);
        this.hitInfo = box;
        this.dist = dist;
    }
    
    public int compareTo(final DistanceRayTraceResult o) {
        return Double.compare(this.dist, o.dist);
    }
}
