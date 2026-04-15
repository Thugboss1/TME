// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.raytracer;

import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import com.zeitheron.hammercore.utils.math.vec.Vector3;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.RayTraceResult;

public class ExtendedRayTraceResult extends RayTraceResult implements Comparable<ExtendedRayTraceResult>
{
    public double dist;
    
    public ExtendedRayTraceResult(final Entity entity, final Vector3 hit, final Object data, final double dist) {
        super(entity, hit.vec3());
        this.setData(data);
        this.dist = dist;
    }
    
    public ExtendedRayTraceResult(final Vector3 hit, final int side, final BlockPos pos, final Object data, final double dist) {
        super(hit.vec3(), EnumFacing.values()[side], pos);
        this.setData(data);
        this.dist = dist;
    }
    
    public ExtendedRayTraceResult(final Vector3 hit, final EnumFacing side, final BlockPos pos, final Object data, final double dist) {
        super(hit.vec3(), side, pos);
        this.setData(data);
        this.dist = dist;
    }
    
    public void setData(final Object data) {
        if (data instanceof Integer) {
            this.subHit = (int)data;
        }
        this.hitInfo = data;
    }
    
    public int compareTo(final ExtendedRayTraceResult o) {
        return (this.dist == o.dist) ? 0 : ((this.dist < o.dist) ? -1 : 1);
    }
}
