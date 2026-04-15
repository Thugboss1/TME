// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.brandonscore.lib;

import net.minecraft.util.math.BlockPos;

public class Vec3I
{
    public int x;
    public int y;
    public int z;
    
    public Vec3I() {
    }
    
    public Vec3I(final int x, final int y, final int z) {
        this.x = x;
        this.y = y;
        this.z = z;
    }
    
    public Vec3I(final Vec3I vec3I) {
        this.x = vec3I.x;
        this.y = vec3I.y;
        this.z = vec3I.z;
    }
    
    public Vec3I(final BlockPos pos) {
        this.x = pos.func_177958_n();
        this.y = pos.func_177956_o();
        this.z = pos.func_177952_p();
    }
    
    public void set(final int x, final int y, final int z) {
        this.x = x;
        this.y = y;
        this.z = z;
    }
    
    public void set(final Vec3I vec) {
        this.x = vec.x;
        this.y = vec.y;
        this.z = vec.z;
    }
    
    public void set(final BlockPos pos) {
        this.x = pos.func_177958_n();
        this.y = pos.func_177956_o();
        this.z = pos.func_177952_p();
    }
    
    public void add(final int x, final int y, final int z) {
        this.x += x;
        this.y += y;
        this.z += z;
    }
    
    public void add(final Vec3I vec) {
        this.x += vec.x;
        this.y += vec.y;
        this.z += vec.z;
    }
    
    public void add(final BlockPos pos) {
        this.x += pos.func_177958_n();
        this.y += pos.func_177956_o();
        this.z += pos.func_177952_p();
    }
    
    public void subtract(final BlockPos pos) {
        this.x -= pos.func_177958_n();
        this.y -= pos.func_177956_o();
        this.z -= pos.func_177952_p();
    }
    
    public void subtract(final Vec3I vec) {
        this.x -= vec.x;
        this.y -= vec.y;
        this.z -= vec.z;
    }
    
    public void subtract(final int x, final int y, final int z) {
        this.x -= x;
        this.y -= y;
        this.z -= z;
    }
    
    public Vec3I copy() {
        return new Vec3I(this);
    }
    
    public BlockPos getPos() {
        return new BlockPos(this.x, this.y, this.z);
    }
    
    @Override
    public String toString() {
        return String.format("Vec3I: [x: %s, y: %s, z: %s]", this.x, this.y, this.z);
    }
    
    @Override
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
        final Vec3I other = (Vec3I)obj;
        return this.x == other.x && this.y == other.y && this.z == other.z;
    }
    
    @Override
    public int hashCode() {
        return (this.y + this.z * 31) * 31 + this.x;
    }
    
    public int sum() {
        return Math.abs(this.x) + Math.abs(this.y) + Math.abs(this.z);
    }
}
