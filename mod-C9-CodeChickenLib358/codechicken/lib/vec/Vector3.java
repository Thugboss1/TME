// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.lib.vec;

import java.math.BigDecimal;
import java.math.MathContext;
import java.math.RoundingMode;
import codechicken.lib.math.MathHelper;
import net.minecraft.client.renderer.GlStateManager;
import javax.vecmath.Vector4f;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import javax.vecmath.Vector3f;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.Vec3i;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import codechicken.lib.util.Copyable;

public class Vector3 implements Copyable<Vector3>
{
    public static Vector3 zero;
    public static Vector3 one;
    public static Vector3 down;
    public static Vector3 center;
    public double x;
    public double y;
    public double z;
    
    public Vector3() {
    }
    
    public Vector3(final double d, final double d1, final double d2) {
        this.x = d;
        this.y = d1;
        this.z = d2;
    }
    
    public Vector3(final Vector3 vec) {
        this.x = vec.x;
        this.y = vec.y;
        this.z = vec.z;
    }
    
    public Vector3(final double[] da) {
        this(da[0], da[1], da[2]);
    }
    
    public Vector3(final float[] fa) {
        this(fa[0], fa[1], fa[2]);
    }
    
    public Vector3(final Vec3d vec) {
        this.x = vec.field_72450_a;
        this.y = vec.field_72448_b;
        this.z = vec.field_72449_c;
    }
    
    public static Vector3 fromBlockPos(final BlockPos pos) {
        return fromVec3i((Vec3i)pos);
    }
    
    public static Vector3 fromVec3i(final Vec3i pos) {
        return new Vector3(pos.func_177958_n(), pos.func_177956_o(), pos.func_177952_p());
    }
    
    public static Vector3 fromBlockPosCenter(final BlockPos pos) {
        return fromBlockPos(pos).add(0.5);
    }
    
    public static Vector3 fromEntity(final Entity e) {
        return new Vector3(e.field_70165_t, e.field_70163_u, e.field_70161_v);
    }
    
    public static Vector3 fromEntityCenter(final Entity e) {
        return new Vector3(e.field_70165_t, e.field_70163_u - e.func_70033_W() + e.field_70131_O / 2.0f, e.field_70161_v);
    }
    
    public static Vector3 fromTile(final TileEntity tile) {
        return fromBlockPos(tile.func_174877_v());
    }
    
    public static Vector3 fromTileCenter(final TileEntity tile) {
        return fromTile(tile).add(0.5);
    }
    
    public static Vector3 fromAxes(final double[] da) {
        return new Vector3(da[2], da[0], da[1]);
    }
    
    public static Vector3 fromAxes(final float[] fa) {
        return new Vector3(fa[2], fa[0], fa[1]);
    }
    
    public static Vector3 fromArray(final double[] da) {
        return new Vector3(da[0], da[1], da[2]);
    }
    
    public static Vector3 fromArray(final float[] fa) {
        return new Vector3(fa[0], fa[1], fa[2]);
    }
    
    public static Vector3 fromNBT(final NBTTagCompound tag) {
        return new Vector3(tag.func_74769_h("x"), tag.func_74769_h("y"), tag.func_74769_h("z"));
    }
    
    public Vec3d vec3() {
        return new Vec3d(this.x, this.y, this.z);
    }
    
    public BlockPos pos() {
        return new BlockPos(this.x, this.y, this.z);
    }
    
    public NBTTagCompound writeToNBT(final NBTTagCompound tag) {
        tag.func_74780_a("x", this.x);
        tag.func_74780_a("y", this.y);
        tag.func_74780_a("z", this.z);
        return tag;
    }
    
    @SideOnly(Side.CLIENT)
    public Vector3f vector3f() {
        return new Vector3f((float)this.x, (float)this.y, (float)this.z);
    }
    
    @SideOnly(Side.CLIENT)
    public Vector4f vector4f() {
        return new Vector4f((float)this.x, (float)this.y, (float)this.z, 1.0f);
    }
    
    @SideOnly(Side.CLIENT)
    public void glVertex() {
        GlStateManager.func_187435_e((float)this.x, (float)this.y, (float)this.z);
    }
    
    public double[] toArrayD() {
        return new double[] { this.x, this.y, this.z };
    }
    
    public float[] toArrayF() {
        return new float[] { (float)this.x, (float)this.y, (float)this.z };
    }
    
    public Vector3 set(final double x1, final double y1, final double z1) {
        this.x = x1;
        this.y = y1;
        this.z = z1;
        return this;
    }
    
    public Vector3 set(final double d) {
        return this.set(d, d, d);
    }
    
    public Vector3 set(final Vector3 vec) {
        return this.set(vec.x, vec.y, vec.z);
    }
    
    public Vector3 set(final Vec3i vec) {
        return this.set(vec.func_177958_n(), vec.func_177956_o(), vec.func_177952_p());
    }
    
    public Vector3 set(final double[] da) {
        return this.set(da[0], da[1], da[2]);
    }
    
    public Vector3 set(final float[] fa) {
        return this.set(fa[0], fa[1], fa[2]);
    }
    
    public Vector3 add(final double dx, final double dy, final double dz) {
        this.x += dx;
        this.y += dy;
        this.z += dz;
        return this;
    }
    
    public Vector3 add(final double d) {
        return this.add(d, d, d);
    }
    
    public Vector3 add(final Vector3 vec) {
        return this.add(vec.x, vec.y, vec.z);
    }
    
    public Vector3 add(final BlockPos pos) {
        return this.add(pos.func_177958_n(), pos.func_177956_o(), pos.func_177952_p());
    }
    
    public Vector3 subtract(final double dx, final double dy, final double dz) {
        this.x -= dx;
        this.y -= dy;
        this.z -= dz;
        return this;
    }
    
    public Vector3 subtract(final double d) {
        return this.subtract(d, d, d);
    }
    
    public Vector3 subtract(final Vector3 vec) {
        return this.subtract(vec.x, vec.y, vec.z);
    }
    
    public Vector3 subtract(final BlockPos pos) {
        return this.subtract(pos.func_177958_n(), pos.func_177956_o(), pos.func_177952_p());
    }
    
    public Vector3 multiply(final double fx, final double fy, final double fz) {
        this.x *= fx;
        this.y *= fy;
        this.z *= fz;
        return this;
    }
    
    public Vector3 multiply(final double f) {
        return this.multiply(f, f, f);
    }
    
    public Vector3 multiply(final Vector3 f) {
        return this.multiply(f.x, f.y, f.z);
    }
    
    public Vector3 divide(final double fx, final double fy, final double fz) {
        this.x /= fx;
        this.y /= fy;
        this.z /= fz;
        return this;
    }
    
    public Vector3 divide(final double f) {
        return this.divide(f, f, f);
    }
    
    public Vector3 divide(final Vector3 vec) {
        return this.divide(vec.x, vec.y, vec.z);
    }
    
    public Vector3 divide(final BlockPos pos) {
        return this.divide(pos.func_177958_n(), pos.func_177956_o(), pos.func_177952_p());
    }
    
    public Vector3 floor() {
        this.x = MathHelper.floor(this.x);
        this.y = MathHelper.floor(this.y);
        this.z = MathHelper.floor(this.z);
        return this;
    }
    
    public Vector3 ceil() {
        this.x = MathHelper.ceil(this.x);
        this.y = MathHelper.ceil(this.y);
        this.z = MathHelper.ceil(this.z);
        return this;
    }
    
    public double mag() {
        return Math.sqrt(this.x * this.x + this.y * this.y + this.z * this.z);
    }
    
    public double magSquared() {
        return this.x * this.x + this.y * this.y + this.z * this.z;
    }
    
    public Vector3 negate() {
        this.x = -this.x;
        this.y = -this.y;
        this.z = -this.z;
        return this;
    }
    
    public Vector3 normalize() {
        final double d = this.mag();
        if (d != 0.0) {
            this.multiply(1.0 / d);
        }
        return this;
    }
    
    public double dotProduct(final double x1, final double y1, final double z1) {
        return x1 * this.x + y1 * this.y + z1 * this.z;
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
    
    public Vector3 crossProduct(final Vector3 vec) {
        final double d = this.y * vec.z - this.z * vec.y;
        final double d2 = this.z * vec.x - this.x * vec.z;
        final double d3 = this.x * vec.y - this.y * vec.x;
        this.x = d;
        this.y = d2;
        this.z = d3;
        return this;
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
        this.x = 0.0;
        this.y = d;
        this.z = d2;
        return this;
    }
    
    public Vector3 zCrossProduct() {
        final double d = this.y;
        final double d2 = -this.x;
        this.x = d;
        this.y = d2;
        this.z = 0.0;
        return this;
    }
    
    public Vector3 yCrossProduct() {
        final double d = -this.z;
        final double d2 = this.x;
        this.x = d;
        this.y = 0.0;
        this.z = d2;
        return this;
    }
    
    public double scalarProject(final Vector3 b) {
        final double l = b.mag();
        return (l == 0.0) ? 0.0 : (this.dotProduct(b) / l);
    }
    
    public Vector3 project(final Vector3 b) {
        final double l = b.magSquared();
        if (l == 0.0) {
            this.set(0.0, 0.0, 0.0);
            return this;
        }
        final double m = this.dotProduct(b) / l;
        this.set(b).multiply(m);
        return this;
    }
    
    public Vector3 rotate(final double angle, final Vector3 axis) {
        Quat.aroundAxis(axis.copy().normalize(), angle).rotate(this);
        return this;
    }
    
    public Vector3 rotate(final Quat rotator) {
        rotator.rotate(this);
        return this;
    }
    
    public double angle(final Vector3 vec) {
        return Math.acos(this.copy().normalize().dotProduct(vec.copy().normalize()));
    }
    
    public Vector3 YZintercept(final Vector3 end, final double px) {
        final double dx = end.x - this.x;
        final double dy = end.y - this.y;
        final double dz = end.z - this.z;
        if (dx == 0.0) {
            return null;
        }
        final double d = (px - this.x) / dx;
        if (MathHelper.between(-1.0E-5, d, 1.0E-5)) {
            return this;
        }
        if (!MathHelper.between(0.0, d, 1.0)) {
            return null;
        }
        this.x = px;
        this.y += d * dy;
        this.z += d * dz;
        return this;
    }
    
    public Vector3 XZintercept(final Vector3 end, final double py) {
        final double dx = end.x - this.x;
        final double dy = end.y - this.y;
        final double dz = end.z - this.z;
        if (dy == 0.0) {
            return null;
        }
        final double d = (py - this.y) / dy;
        if (MathHelper.between(-1.0E-5, d, 1.0E-5)) {
            return this;
        }
        if (!MathHelper.between(0.0, d, 1.0)) {
            return null;
        }
        this.x += d * dx;
        this.y = py;
        this.z += d * dz;
        return this;
    }
    
    public Vector3 XYintercept(final Vector3 end, final double pz) {
        final double dx = end.x - this.x;
        final double dy = end.y - this.y;
        final double dz = end.z - this.z;
        if (dz == 0.0) {
            return null;
        }
        final double d = (pz - this.z) / dz;
        if (MathHelper.between(-1.0E-5, d, 1.0E-5)) {
            return this;
        }
        if (!MathHelper.between(0.0, d, 1.0)) {
            return null;
        }
        this.x += d * dx;
        this.y += d * dy;
        this.z = pz;
        return this;
    }
    
    public boolean isZero() {
        return this.x == 0.0 && this.y == 0.0 && this.z == 0.0;
    }
    
    public boolean isAxial() {
        return (this.x == 0.0) ? (this.y == 0.0 || this.z == 0.0) : (this.y == 0.0 && this.z == 0.0);
    }
    
    public double getSide(final int side) {
        switch (side) {
            case 0:
            case 1: {
                return this.y;
            }
            case 2:
            case 3: {
                return this.z;
            }
            case 4:
            case 5: {
                return this.x;
            }
            default: {
                throw new IndexOutOfBoundsException("Switch Falloff");
            }
        }
    }
    
    public Vector3 setSide(final int s, final double v) {
        switch (s) {
            case 0:
            case 1: {
                this.y = v;
                break;
            }
            case 2:
            case 3: {
                this.z = v;
                break;
            }
            case 4:
            case 5: {
                this.x = v;
                break;
            }
            default: {
                throw new IndexOutOfBoundsException("Switch Falloff");
            }
        }
        return this;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (!(o instanceof Vector3)) {
            return false;
        }
        final Vector3 v = (Vector3)o;
        return this.x == v.x && this.y == v.y && this.z == v.z;
    }
    
    public boolean equalsT(final Vector3 v) {
        return MathHelper.between(this.x - 1.0E-5, v.x, this.x + 1.0E-5) && MathHelper.between(this.y - 1.0E-5, v.y, this.y + 1.0E-5) && MathHelper.between(this.z - 1.0E-5, v.z, this.z + 1.0E-5);
    }
    
    @Override
    public Vector3 copy() {
        return new Vector3(this);
    }
    
    @Override
    public String toString() {
        final MathContext cont = new MathContext(4, RoundingMode.HALF_UP);
        return "Vector3(" + new BigDecimal(this.x, cont) + ", " + new BigDecimal(this.y, cont) + ", " + new BigDecimal(this.z, cont) + ")";
    }
    
    public Translation translation() {
        return new Translation(this);
    }
    
    public Vector3 apply(final Transformation t) {
        ((ITransformation<Vector3, Transformation>)t).apply(this);
        return this;
    }
    
    public Vector3 $tilde() {
        return this.normalize();
    }
    
    public Vector3 unary_$tilde() {
        return this.normalize();
    }
    
    public Vector3 $plus(final Vector3 v) {
        return this.add(v);
    }
    
    public Vector3 $minus(final Vector3 v) {
        return this.subtract(v);
    }
    
    public Vector3 $times(final double d) {
        return this.multiply(d);
    }
    
    public Vector3 $div(final double d) {
        return this.multiply(1.0 / d);
    }
    
    public Vector3 $times(final Vector3 v) {
        return this.crossProduct(v);
    }
    
    public double $dot$times(final Vector3 v) {
        return this.dotProduct(v);
    }
    
    static {
        Vector3.zero = new Vector3();
        Vector3.one = new Vector3(1.0, 1.0, 1.0);
        Vector3.down = new Vector3(0.0, -1.0, 0.0);
        Vector3.center = new Vector3(0.5, 0.5, 0.5);
    }
}
