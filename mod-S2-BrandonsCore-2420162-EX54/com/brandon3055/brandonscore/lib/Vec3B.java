// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.brandonscore.lib;

import net.minecraft.util.math.BlockPos;

public class Vec3B
{
    public byte x;
    public byte y;
    public byte z;
    
    public Vec3B() {
    }
    
    public Vec3B(final Vec3B vec3B) {
        this.x = vec3B.x;
        this.y = vec3B.y;
        this.z = vec3B.z;
    }
    
    public Vec3B(final BlockPos pos) {
        this.x = (byte)pos.func_177958_n();
        this.y = (byte)pos.func_177956_o();
        this.z = (byte)pos.func_177952_p();
    }
    
    public Vec3B(final byte x, final byte y, final byte z) {
        this.x = x;
        this.y = y;
        this.z = z;
    }
    
    public Vec3B set(final byte x, final byte y, final byte z) {
        this.x = x;
        this.y = y;
        this.z = z;
        return this;
    }
    
    public BlockPos toPos() {
        return new BlockPos((int)this.x, (int)this.y, (int)this.z);
    }
    
    public Vec3B set(final Vec3B vec) {
        this.x = vec.x;
        this.y = vec.y;
        this.z = vec.z;
        return this;
    }
    
    public Vec3B add(final byte x, final byte y, final byte z) {
        this.x += x;
        this.y += y;
        this.z += z;
        return this;
    }
    
    public Vec3B add(final Vec3B vec) {
        this.x += vec.x;
        this.y += vec.y;
        this.z += vec.z;
        return this;
    }
    
    public Vec3B add(final BlockPos pos) {
        this.x += (byte)pos.func_177958_n();
        this.y += (byte)pos.func_177956_o();
        this.z += (byte)pos.func_177952_p();
        return this;
    }
    
    public Vec3B subtract(final BlockPos pos) {
        this.x -= (byte)pos.func_177958_n();
        this.y -= (byte)pos.func_177956_o();
        this.z -= (byte)pos.func_177952_p();
        return this;
    }
    
    public Vec3B subtract(final Vec3B vec) {
        this.x -= vec.x;
        this.y -= vec.y;
        this.z -= vec.z;
        return this;
    }
    
    public Vec3B subtract(final byte x, final byte y, final byte z) {
        this.x -= x;
        this.y -= y;
        this.z -= z;
        return this;
    }
    
    public Vec3B copy() {
        return new Vec3B(this);
    }
    
    public BlockPos getPos() {
        return new BlockPos((int)this.x, (int)this.y, (int)this.z);
    }
    
    @Override
    public String toString() {
        return String.format("Vec3D: [x: %s, y: %s, z: %s]", this.x, this.y, this.z);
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
        final Vec3B other = (Vec3B)obj;
        return this.x == other.x && this.y == other.y && this.z == other.z;
    }
    
    @Override
    public int hashCode() {
        return (this.y + this.z * 31) * 31 + this.x;
    }
}
