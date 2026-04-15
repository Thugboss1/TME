// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.core.helper;

import java.util.Objects;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import org.lwjgl.opengl.GL11;
import org.lwjgl.util.vector.Vector4f;
import org.lwjgl.util.vector.Vector3f;
import net.minecraft.util.math.AxisAlignedBB;
import java.math.BigDecimal;
import java.math.MathContext;
import java.math.RoundingMode;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;

public class Vector3
{
    public static final Vector3 ZERO;
    public static final Vector3 ONE;
    public static final Vector3 CENTER;
    public final double x;
    public final double y;
    public final double z;
    
    public Vector3(final double d, final double d1, final double d2) {
        this.x = d;
        this.y = d1;
        this.z = d2;
    }
    
    public Vector3(final Vec3d vec) {
        this(vec.field_72450_a, vec.field_72448_b, vec.field_72449_c);
    }
    
    public static Vector3 fromBlockPos(final BlockPos pos) {
        return new Vector3(pos.func_177958_n(), pos.func_177956_o(), pos.func_177952_p());
    }
    
    public static Vector3 fromEntity(final Entity e) {
        return new Vector3(e.field_70165_t, e.field_70163_u, e.field_70161_v);
    }
    
    public static Vector3 fromEntityCenter(final Entity e) {
        return new Vector3(e.field_70165_t, e.field_70163_u - e.func_70033_W() + e.field_70131_O / 2.0f, e.field_70161_v);
    }
    
    public static Vector3 fromTileEntity(final TileEntity e) {
        return fromBlockPos(e.func_174877_v());
    }
    
    public static Vector3 fromTileEntityCenter(final TileEntity e) {
        return fromTileEntity(e).add(0.5);
    }
    
    public double dotProduct(final Vector3 vec) {
        double d = vec.x * this.x + vec.y * this.y + vec.z * this.z;
        if (d > 1.0 && d < 1.00001) {
            d = 1.0;
        }
        else if (d < -1.0 && d > -1.00001) {
            d = -1.0;
        }
        return d;
    }
    
    public double dotProduct(final double d, final double d1, final double d2) {
        return d * this.x + d1 * this.y + d2 * this.z;
    }
    
    public Vector3 crossProduct(final Vector3 vec) {
        final double d = this.y * vec.z - this.z * vec.y;
        final double d2 = this.z * vec.x - this.x * vec.z;
        final double d3 = this.x * vec.y - this.y * vec.x;
        return new Vector3(d, d2, d3);
    }
    
    public Vector3 add(final double d, final double d1, final double d2) {
        return new Vector3(this.x + d, this.y + d1, this.z + d2);
    }
    
    public Vector3 add(final Vector3 vec) {
        return this.add(vec.x, vec.y, vec.z);
    }
    
    public Vector3 add(final double d) {
        return this.add(d, d, d);
    }
    
    public Vector3 subtract(final Vector3 vec) {
        return new Vector3(this.x - vec.x, this.y - vec.y, this.z - vec.z);
    }
    
    public Vector3 multiply(final double d) {
        return this.multiply(d, d, d);
    }
    
    public Vector3 multiply(final Vector3 f) {
        return this.multiply(f.x, f.y, f.z);
    }
    
    public Vector3 multiply(final double fx, final double fy, final double fz) {
        return new Vector3(this.x * fx, this.y * fy, this.z * fz);
    }
    
    public double mag() {
        return Math.sqrt(this.x * this.x + this.y * this.y + this.z * this.z);
    }
    
    public double magSquared() {
        return this.x * this.x + this.y * this.y + this.z * this.z;
    }
    
    public Vector3 normalize() {
        final double d = this.mag();
        if (d != 0.0) {
            return this.multiply(1.0 / d);
        }
        return this;
    }
    
    @Override
    public String toString() {
        final MathContext cont = new MathContext(4, RoundingMode.HALF_UP);
        return "Vector3(" + new BigDecimal(this.x, cont) + ", " + new BigDecimal(this.y, cont) + ", " + new BigDecimal(this.z, cont) + ")";
    }
    
    public Vector3 perpendicular() {
        if (this.z == 0.0) {
            return this.zCrossProduct();
        }
        return this.xCrossProduct();
    }
    
    public Vector3 xCrossProduct() {
        final double d = this.z;
        final double d2 = -this.y;
        return new Vector3(0.0, d, d2);
    }
    
    public Vector3 zCrossProduct() {
        final double d = this.y;
        final double d2 = -this.x;
        return new Vector3(d, d2, 0.0);
    }
    
    public Vector3 yCrossProduct() {
        final double d = -this.z;
        final double d2 = this.x;
        return new Vector3(d, 0.0, d2);
    }
    
    public Vec3d toVec3D() {
        return new Vec3d(this.x, this.y, this.z);
    }
    
    public double angle(final Vector3 vec) {
        return Math.acos(this.normalize().dotProduct(vec.normalize()));
    }
    
    public boolean isInside(final AxisAlignedBB aabb) {
        return this.x >= aabb.field_72340_a && this.y >= aabb.field_72337_e && this.z >= aabb.field_72339_c && this.x < aabb.field_72336_d && this.y < aabb.field_72337_e && this.z < aabb.field_72334_f;
    }
    
    public boolean isZero() {
        return this.x == 0.0 && this.y == 0.0 && this.z == 0.0;
    }
    
    public boolean isAxial() {
        return (this.x == 0.0) ? (this.y == 0.0 || this.z == 0.0) : (this.y == 0.0 && this.z == 0.0);
    }
    
    public Vector3f vector3f() {
        return new Vector3f((float)this.x, (float)this.y, (float)this.z);
    }
    
    public Vector4f vector4f() {
        return new Vector4f((float)this.x, (float)this.y, (float)this.z, 1.0f);
    }
    
    @SideOnly(Side.CLIENT)
    public void glVertex() {
        GL11.glVertex3d(this.x, this.y, this.z);
    }
    
    public Vector3 negate() {
        return new Vector3(-this.x, -this.y, -this.z);
    }
    
    public double scalarProject(final Vector3 b) {
        final double l = b.mag();
        return (l == 0.0) ? 0.0 : (this.dotProduct(b) / l);
    }
    
    public Vector3 project(final Vector3 b) {
        final double l = b.magSquared();
        if (l == 0.0) {
            return Vector3.ZERO;
        }
        final double m = this.dotProduct(b) / l;
        return b.multiply(m);
    }
    
    public Vector3 rotate(final double angle, final Vector3 axis) {
        return Quat.aroundAxis(axis.normalize(), angle).rotate(this);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (!(o instanceof Vector3)) {
            return false;
        }
        final Vector3 v = (Vector3)o;
        return this.x == v.x && this.y == v.y && this.z == v.z;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.x, this.y, this.z);
    }
    
    static {
        ZERO = new Vector3(0.0, 0.0, 0.0);
        ONE = new Vector3(1.0, 1.0, 1.0);
        CENTER = new Vector3(0.5, 0.5, 0.5);
    }
}
