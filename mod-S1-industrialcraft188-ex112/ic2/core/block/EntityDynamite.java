// 
// Decompiled by Procyon v0.6.0
// 

package ic2.core.block;

import ic2.core.PointExplosion;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.EnumParticleTypes;
import ic2.core.util.Vector3;
import ic2.core.util.Util;
import net.minecraft.world.World;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.math.BlockPos;
import net.minecraft.entity.IProjectile;
import net.minecraft.entity.Entity;

public class EntityDynamite extends Entity implements IProjectile
{
    public boolean sticky;
    public static final int netId = 142;
    public BlockPos stickPos;
    public int fuse;
    private boolean inGround;
    public EntityLivingBase owner;
    private int ticksInGround;
    
    public EntityDynamite(final World world, final double x, final double y, final double z) {
        super(world);
        this.sticky = false;
        this.fuse = 100;
        this.inGround = false;
        this.func_70105_a(0.5f, 0.5f);
        this.func_70107_b(x, y, z);
    }
    
    public EntityDynamite(final World world) {
        this(world, 0.0, 0.0, 0.0);
    }
    
    public EntityDynamite(final World world, final EntityLivingBase owner) {
        super(world);
        this.sticky = false;
        this.fuse = 100;
        this.inGround = false;
        this.owner = owner;
        this.func_70105_a(0.5f, 0.5f);
        final Vector3 eyePos = Util.getEyePosition((Entity)owner);
        this.func_70012_b(eyePos.x, eyePos.y, eyePos.z, owner.field_70177_z, owner.field_70125_A);
        this.field_70165_t -= Math.cos(Math.toRadians(this.field_70177_z)) * 0.16;
        this.field_70163_u -= 0.1;
        this.field_70161_v -= Math.sin(Math.toRadians(this.field_70177_z)) * 0.16;
        this.func_70107_b(this.field_70165_t, this.field_70163_u, this.field_70161_v);
        this.field_70159_w = -Math.sin(Math.toRadians(this.field_70177_z)) * Math.cos(Math.toRadians(this.field_70125_A));
        this.field_70179_y = Math.cos(Math.toRadians(this.field_70177_z)) * Math.cos(Math.toRadians(this.field_70125_A));
        this.field_70181_x = -Math.sin(Math.toRadians(this.field_70125_A));
        this.func_70186_c(this.field_70159_w, this.field_70181_x, this.field_70179_y, 1.0f, 1.0f);
    }
    
    protected void func_70088_a() {
    }
    
    public void func_70186_c(double x, double y, double z, final float velocity, final float inaccuracy) {
        final double len = Math.sqrt(x * x + y * y + z * z);
        x /= len;
        y /= len;
        z /= len;
        x += this.field_70146_Z.nextGaussian() * 0.0075 * inaccuracy;
        y += this.field_70146_Z.nextGaussian() * 0.0075 * inaccuracy;
        z += this.field_70146_Z.nextGaussian() * 0.0075 * inaccuracy;
        x *= velocity;
        y *= velocity;
        z *= velocity;
        this.field_70159_w = x;
        this.field_70181_x = y;
        this.field_70179_y = z;
        final double hLen = Math.sqrt(x * x + z * z);
        final float n = (float)(Math.atan2(x, z) * 180.0 / 3.141592653589793);
        this.field_70177_z = n;
        this.field_70126_B = n;
        final float n2 = (float)(Math.atan2(y, hLen) * 180.0 / 3.141592653589793);
        this.field_70125_A = n2;
        this.field_70127_C = n2;
        this.ticksInGround = 0;
    }
    
    public void func_70016_h(final double x, final double y, final double z) {
        this.field_70159_w = x;
        this.field_70181_x = y;
        this.field_70179_y = z;
        if (this.field_70127_C == 0.0f && this.field_70126_B == 0.0f) {
            final double h = Math.sqrt(x * x + z * z);
            final float n = (float)(Math.atan2(x, z) * 180.0 / 3.141592653589793);
            this.field_70177_z = n;
            this.field_70126_B = n;
            final float n2 = (float)(Math.atan2(y, h) * 180.0 / 3.141592653589793);
            this.field_70125_A = n2;
            this.field_70127_C = n2;
            this.field_70127_C = this.field_70125_A;
            this.field_70126_B = this.field_70177_z;
            this.func_70012_b(this.field_70165_t, this.field_70163_u, this.field_70161_v, this.field_70177_z, this.field_70125_A);
            this.ticksInGround = 0;
        }
    }
    
    public void func_70071_h_() {
        super.func_70071_h_();
        if (this.field_70127_C == 0.0f && this.field_70126_B == 0.0f) {
            final double hLen = Math.sqrt(this.field_70159_w * this.field_70159_w + this.field_70179_y * this.field_70179_y);
            final float n = (float)Math.toDegrees(Math.atan2(this.field_70159_w, this.field_70179_y));
            this.field_70177_z = n;
            this.field_70126_B = n;
            final float n2 = (float)Math.toDegrees(Math.atan2(this.field_70181_x, hLen));
            this.field_70125_A = n2;
            this.field_70127_C = n2;
        }
        final World world = this.func_130014_f_();
        if (this.fuse-- <= 0) {
            this.func_70106_y();
            if (!world.field_72995_K) {
                this.explode();
            }
        }
        else if (this.fuse < 100 && this.fuse % 2 == 0) {
            world.func_175688_a(EnumParticleTypes.SMOKE_NORMAL, this.field_70165_t, this.field_70163_u + 0.5, this.field_70161_v, 0.0, 0.0, 0.0, new int[0]);
        }
        if (this.inGround) {
            ++this.ticksInGround;
            if (this.ticksInGround >= 200) {
                this.func_70106_y();
            }
            if (this.sticky) {
                this.fuse -= 3;
                this.field_70159_w = 0.0;
                this.field_70181_x = 0.0;
                this.field_70179_y = 0.0;
                if (!world.func_175623_d(this.stickPos)) {
                    return;
                }
            }
        }
        final Vec3d start = this.func_174791_d();
        final Vec3d end = new Vec3d(this.field_70165_t + this.field_70159_w, this.field_70163_u + this.field_70181_x, this.field_70161_v + this.field_70179_y);
        final RayTraceResult result = world.func_147447_a(start, end, false, true, false);
        if (result != null) {
            final float remainX = (float)(result.field_72307_f.field_72450_a - this.field_70165_t);
            final float remainY = (float)(result.field_72307_f.field_72448_b - this.field_70163_u);
            final float remainZ = (float)(result.field_72307_f.field_72449_c - this.field_70161_v);
            final double remDist = Math.sqrt(remainX * remainX + remainY * remainY + remainZ * remainZ);
            this.stickPos = result.func_178782_a();
            this.field_70165_t -= remainX / remDist * 0.05;
            this.field_70163_u -= remainY / remDist * 0.05;
            this.field_70161_v -= remainZ / remDist * 0.05;
            this.field_70165_t += remainX;
            this.field_70163_u += remainY;
            this.field_70161_v += remainZ;
            this.field_70159_w *= 0.75f - this.field_70146_Z.nextFloat();
            this.field_70181_x *= -0.30000001192092896;
            this.field_70179_y *= 0.75f - this.field_70146_Z.nextFloat();
            this.inGround = true;
        }
        else {
            this.field_70165_t += this.field_70159_w;
            this.field_70163_u += this.field_70181_x;
            this.field_70161_v += this.field_70179_y;
            this.inGround = false;
        }
        final double hMotion = Math.sqrt(this.field_70159_w * this.field_70159_w + this.field_70179_y * this.field_70179_y);
        this.field_70177_z = (float)Math.toDegrees(Math.atan2(this.field_70159_w, this.field_70179_y));
        this.field_70125_A = (float)Math.toDegrees(Math.atan2(this.field_70181_x, hMotion));
        while (this.field_70125_A - this.field_70127_C < -180.0f) {
            this.field_70127_C -= 360.0f;
        }
        while (this.field_70125_A - this.field_70127_C >= 180.0f) {
            this.field_70127_C += 360.0f;
        }
        while (this.field_70177_z - this.field_70126_B < -180.0f) {
            this.field_70126_B -= 360.0f;
        }
        while (this.field_70177_z - this.field_70126_B >= 180.0f) {
            this.field_70126_B += 360.0f;
        }
        this.field_70125_A = this.field_70127_C + (this.field_70125_A - this.field_70127_C) * 0.2f;
        this.field_70177_z = this.field_70126_B + (this.field_70177_z - this.field_70126_B) * 0.2f;
        float f3 = 0.98f;
        final float f4 = 0.04f;
        if (this.func_70090_H()) {
            this.fuse += 2000;
            for (int i1 = 0; i1 < 4; ++i1) {
                final float f5 = 0.25f;
                world.func_175688_a(EnumParticleTypes.WATER_BUBBLE, this.field_70165_t - this.field_70159_w * f5, this.field_70163_u - this.field_70181_x * f5, this.field_70161_v - this.field_70179_y * f5, this.field_70159_w, this.field_70181_x, this.field_70179_y, new int[0]);
            }
            f3 = 0.75f;
        }
        this.field_70159_w *= f3;
        this.field_70181_x *= f3;
        this.field_70179_y *= f3;
        this.field_70181_x -= f4;
        this.func_70107_b(this.field_70165_t, this.field_70163_u, this.field_70161_v);
    }
    
    public void func_70014_b(final NBTTagCompound nbttagcompound) {
        nbttagcompound.func_74774_a("inGround", (byte)(byte)(this.inGround ? 1 : 0));
    }
    
    public void func_70037_a(final NBTTagCompound nbttagcompound) {
        this.inGround = (nbttagcompound.func_74771_c("inGround") == 1);
    }
    
    public void explode() {
        final PointExplosion explosion = new PointExplosion(this.func_130014_f_(), this, this.owner, this.field_70165_t, this.field_70163_u, this.field_70161_v, 1.0f, 1.0f, 20);
        explosion.func_77278_a();
        explosion.func_77279_a(true);
    }
}
