// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.raytracer;

import net.minecraft.util.math.BlockPos;
import net.minecraft.util.EnumFacing;
import com.zeitheron.hammercore.utils.math.vec.Vector3;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.RayTraceResult;

public class DistanceRayTraceResult extends RayTraceResult implements Comparable<DistanceRayTraceResult>
{
    public double dist;
    
    public DistanceRayTraceResult(final Entity entity, final Vector3 hit, final Object data, final double dist) {
        super(entity, hit.vec3());
        this.setData(data);
        this.dist = dist;
    }
    
    public DistanceRayTraceResult(final Vector3 hit, final EnumFacing side, final Object data, final double dist) {
        super(hit.vec3(), side);
        this.dist = dist;
        this.setData(data);
    }
    
    public DistanceRayTraceResult(final Vector3 hit, final BlockPos pos, final EnumFacing side, final Object data, final double dist) {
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
    
    public void offsetHit(final BlockPos pos) {
        this.field_72307_f = this.field_72307_f.func_72441_c((double)pos.func_177958_n(), (double)pos.func_177956_o(), (double)pos.func_177952_p());
    }
    
    public int compareTo(final DistanceRayTraceResult o) {
        return (this.dist == o.dist) ? 0 : ((this.dist < o.dist) ? -1 : 1);
    }
    
    public String toString() {
        return super.toString().replace("}", "") + ", subHit=" + this.subHit + ", sqDist: " + this.dist + "}";
    }
}
