// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.brandonscore.lib;

import net.minecraft.util.math.MathHelper;
import net.minecraft.tileentity.TileEntity;
import com.brandon3055.brandonscore.utils.Utils;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import codechicken.lib.vec.Vector3;
import net.minecraft.entity.Entity;

public class Vec3D
{
    public double x;
    public double y;
    public double z;
    
    public Vec3D() {
    }
    
    public Vec3D(final Entity entity) {
        this.x = entity.field_70165_t;
        this.y = entity.field_70163_u;
        this.z = entity.field_70161_v;
    }
    
    public Vec3D(final double x, final double y, final double z) {
        this.x = x;
        this.y = y;
        this.z = z;
    }
    
    public Vec3D(final Vec3D vec3I) {
        this.x = vec3I.x;
        this.y = vec3I.y;
        this.z = vec3I.z;
    }
    
    public Vec3D(final Vector3 vector3) {
        this.x = vector3.x;
        this.y = vector3.y;
        this.z = vector3.z;
    }
    
    public Vec3D(final BlockPos pos) {
        this.x = pos.func_177958_n();
        this.y = pos.func_177956_o();
        this.z = pos.func_177952_p();
    }
    
    public Vec3D set(final double x, final double y, final double z) {
        this.x = x;
        this.y = y;
        this.z = z;
        return this;
    }
    
    public Vec3D set(final Vec3D vec) {
        this.x = vec.x;
        this.y = vec.y;
        this.z = vec.z;
        return this;
    }
    
    public Vec3D set(final BlockPos pos) {
        this.x = pos.func_177958_n();
        this.y = pos.func_177956_o();
        this.z = pos.func_177952_p();
        return this;
    }
    
    public Vec3D add(final double x, final double y, final double z) {
        this.x += x;
        this.y += y;
        this.z += z;
        return this;
    }
    
    public Vec3D add(final Vec3D vec) {
        this.x += vec.x;
        this.y += vec.y;
        this.z += vec.z;
        return this;
    }
    
    public Vec3D add(final BlockPos pos) {
        this.x += pos.func_177958_n();
        this.y += pos.func_177956_o();
        this.z += pos.func_177952_p();
        return this;
    }
    
    public Vec3D subtract(final BlockPos pos) {
        this.x -= pos.func_177958_n();
        this.y -= pos.func_177956_o();
        this.z -= pos.func_177952_p();
        return this;
    }
    
    public Vec3D subtract(final Vec3D vec) {
        this.x -= vec.x;
        this.y -= vec.y;
        this.z -= vec.z;
        return this;
    }
    
    public Vec3D subtract(final double x, final double y, final double z) {
        this.x -= x;
        this.y -= y;
        this.z -= z;
        return this;
    }
    
    public Vec3D multiply(final Vec3D vec) {
        this.x *= vec.x;
        this.y *= vec.y;
        this.z *= vec.z;
        return this;
    }
    
    public Vec3D multiply(final double x, final double y, final double z) {
        this.x *= x;
        this.y *= y;
        this.z *= z;
        return this;
    }
    
    public Vec3D copy() {
        return new Vec3D(this);
    }
    
    public BlockPos getPos() {
        return new BlockPos(this.x, this.y, this.z);
    }
    
    public Vector3 toVector3() {
        return new Vector3(this.x, this.y, this.z);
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
        final Vec3D other = (Vec3D)obj;
        return this.x == other.x && this.y == other.y && this.z == other.z;
    }
    
    @Override
    public int hashCode() {
        return ((int)this.y + (int)this.z * 31) * 31 + (int)this.x;
    }
    
    public Vec3D offset(final EnumFacing direction, final double offsetDistance) {
        this.x += direction.func_82601_c() * offsetDistance;
        this.y += direction.func_96559_d() * offsetDistance;
        this.z += direction.func_82599_e() * offsetDistance;
        return this;
    }
    
    public Vec3D offset(final Vec3D direction, final double offsetDistance) {
        this.x += direction.x * offsetDistance;
        this.y += direction.y * offsetDistance;
        this.z += direction.z * offsetDistance;
        return this;
    }
    
    public Vec3D radialOffset(final EnumFacing.Axis axis, final double sin, final double cos, final double offsetAmount) {
        this.x += ((axis == EnumFacing.Axis.X) ? 0.0 : ((axis == EnumFacing.Axis.Y) ? sin : sin)) * offsetAmount;
        this.y += ((axis == EnumFacing.Axis.X) ? sin : ((axis == EnumFacing.Axis.Y) ? 0.0 : cos)) * offsetAmount;
        this.z += ((axis == EnumFacing.Axis.X) ? cos : ((axis == EnumFacing.Axis.Y) ? cos : 0.0)) * offsetAmount;
        return this;
    }
    
    public static Vec3D getDirectionVec(final Vec3D vecFrom, final Vec3D vecTo) {
        double distance = Utils.getDistanceAtoB(vecFrom, vecTo);
        if (distance == 0.0) {
            distance = 0.1;
        }
        final Vec3D offset = vecTo.copy();
        offset.subtract(vecFrom);
        return new Vec3D(offset.x / distance, offset.y / distance, offset.z / distance);
    }
    
    public static Vector3 getDirectionVec(final Vector3 vecFrom, final Vector3 vecTo) {
        double distance = Utils.getDistanceAtoB(vecFrom.x, vecFrom.y, vecFrom.z, vecTo.x, vecTo.y, vecTo.z);
        if (distance == 0.0) {
            distance = 0.1;
        }
        final Vector3 offset = vecTo.copy();
        offset.subtract(vecFrom);
        return new Vector3(offset.x / distance, offset.y / distance, offset.z / distance);
    }
    
    public static Vec3D getCenter(final BlockPos pos) {
        return new Vec3D(pos).add(0.5, 0.5, 0.5);
    }
    
    public static Vec3D getCenter(final TileEntity tile) {
        return getCenter(tile.func_174877_v());
    }
    
    public double distXZ(final Vec3D vec3D) {
        return Utils.getDistanceAtoB(this.x, this.z, vec3D.x, vec3D.z);
    }
    
    public double distance(final Vec3D vec3D) {
        return Utils.getDistanceAtoB(this, vec3D);
    }
    
    public double distanceSq(final Vec3D v) {
        return Utils.getDistanceSq(this.x, this.y, this.z, v.x, v.y, v.z);
    }
    
    public int floorX() {
        return MathHelper.func_76128_c(this.x);
    }
    
    public int floorY() {
        return MathHelper.func_76128_c(this.y);
    }
    
    public int floorZ() {
        return MathHelper.func_76128_c(this.z);
    }
}
