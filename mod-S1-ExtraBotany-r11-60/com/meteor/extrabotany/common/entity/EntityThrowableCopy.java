// 
// Decompiled by Procyon v0.6.0
// 

package com.meteor.extrabotany.common.entity;

import javax.annotation.Nullable;
import java.util.UUID;
import net.minecraft.world.WorldServer;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.ResourceLocation;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.datafix.DataFixer;
import net.minecraft.util.math.AxisAlignedBB;
import java.util.List;
import net.minecraft.util.EnumParticleTypes;
import net.minecraftforge.event.ForgeEventFactory;
import net.minecraft.init.Blocks;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.world.World;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.block.Block;
import net.minecraft.entity.IProjectile;
import net.minecraft.entity.Entity;

public abstract class EntityThrowableCopy extends Entity implements IProjectile
{
    private int xTile;
    private int yTile;
    private int zTile;
    private Block inTile;
    protected boolean inGround;
    public int throwableShake;
    protected EntityLivingBase thrower;
    private String throwerName;
    private int ticksInGround;
    private int ticksInAir;
    public Entity ignoreEntity;
    private int ignoreTime;
    
    public EntityThrowableCopy(final World worldIn) {
        super(worldIn);
        this.xTile = -1;
        this.yTile = -1;
        this.zTile = -1;
        this.func_70105_a(0.25f, 0.25f);
    }
    
    public EntityThrowableCopy(final World worldIn, final double x, final double y, final double z) {
        this(worldIn);
        this.func_70107_b(x, y, z);
    }
    
    public EntityThrowableCopy(final World worldIn, final EntityLivingBase throwerIn) {
        this(worldIn, throwerIn.field_70165_t, throwerIn.field_70163_u + throwerIn.func_70047_e() - 0.10000000149011612, throwerIn.field_70161_v);
        this.thrower = throwerIn;
    }
    
    protected void func_70088_a() {
    }
    
    @SideOnly(Side.CLIENT)
    public boolean func_70112_a(final double distance) {
        double d0 = this.func_174813_aQ().func_72320_b() * 4.0;
        if (Double.isNaN(d0)) {
            d0 = 4.0;
        }
        d0 *= 64.0;
        return distance < d0 * d0;
    }
    
    public void shoot(final Entity entityThrower, final float rotationPitchIn, final float rotationYawIn, final float pitchOffset, final float velocity, final float inaccuracy) {
        final float f = -MathHelper.func_76126_a(rotationYawIn * 0.017453292f) * MathHelper.func_76134_b(rotationPitchIn * 0.017453292f);
        final float f2 = -MathHelper.func_76126_a((rotationPitchIn + pitchOffset) * 0.017453292f);
        final float f3 = MathHelper.func_76134_b(rotationYawIn * 0.017453292f) * MathHelper.func_76134_b(rotationPitchIn * 0.017453292f);
        this.func_70186_c(f, f2, f3, velocity, inaccuracy);
        this.field_70159_w += entityThrower.field_70159_w;
        this.field_70179_y += entityThrower.field_70179_y;
        if (!entityThrower.field_70122_E) {
            this.field_70181_x += entityThrower.field_70181_x;
        }
    }
    
    public void func_70186_c(double x, double y, double z, final float velocity, final float inaccuracy) {
        final float f = MathHelper.func_76133_a(x * x + y * y + z * z);
        x /= f;
        y /= f;
        z /= f;
        x += this.field_70146_Z.nextGaussian() * 0.007499999832361937 * inaccuracy;
        y += this.field_70146_Z.nextGaussian() * 0.007499999832361937 * inaccuracy;
        z += this.field_70146_Z.nextGaussian() * 0.007499999832361937 * inaccuracy;
        x *= velocity;
        y *= velocity;
        z *= velocity;
        this.field_70159_w = x;
        this.field_70181_x = y;
        this.field_70179_y = z;
        final float f2 = MathHelper.func_76133_a(x * x + z * z);
        this.field_70177_z = (float)(MathHelper.func_181159_b(x, z) * 57.29577951308232);
        this.field_70125_A = (float)(MathHelper.func_181159_b(y, (double)f2) * 57.29577951308232);
        this.field_70126_B = this.field_70177_z;
        this.field_70127_C = this.field_70125_A;
        this.ticksInGround = 0;
    }
    
    @SideOnly(Side.CLIENT)
    public void func_70016_h(final double x, final double y, final double z) {
        this.field_70159_w = x;
        this.field_70181_x = y;
        this.field_70179_y = z;
        if (this.field_70127_C == 0.0f && this.field_70126_B == 0.0f) {
            final float f = MathHelper.func_76133_a(x * x + z * z);
            this.field_70177_z = (float)(MathHelper.func_181159_b(x, z) * 57.29577951308232);
            this.field_70125_A = (float)(MathHelper.func_181159_b(y, (double)f) * 57.29577951308232);
            this.field_70126_B = this.field_70177_z;
            this.field_70127_C = this.field_70125_A;
        }
    }
    
    public void func_70071_h_() {
        this.field_70142_S = this.field_70165_t;
        this.field_70137_T = this.field_70163_u;
        this.field_70136_U = this.field_70161_v;
        super.func_70071_h_();
        if (this.throwableShake > 0) {
            --this.throwableShake;
        }
        if (this.inGround) {
            if (this.field_70170_p.func_180495_p(new BlockPos(this.xTile, this.yTile, this.zTile)).func_177230_c() == this.inTile) {
                ++this.ticksInGround;
                if (this.ticksInGround == 1200) {
                    this.func_70106_y();
                }
                return;
            }
            this.inGround = false;
            this.field_70159_w *= this.field_70146_Z.nextFloat() * 0.2f;
            this.field_70181_x *= this.field_70146_Z.nextFloat() * 0.2f;
            this.field_70179_y *= this.field_70146_Z.nextFloat() * 0.2f;
            this.ticksInGround = 0;
            this.ticksInAir = 0;
        }
        else {
            ++this.ticksInAir;
        }
        Vec3d vec3d = new Vec3d(this.field_70165_t, this.field_70163_u, this.field_70161_v);
        Vec3d vec3d2 = new Vec3d(this.field_70165_t + this.field_70159_w, this.field_70163_u + this.field_70181_x, this.field_70161_v + this.field_70179_y);
        RayTraceResult raytraceresult = this.field_70170_p.func_72933_a(vec3d, vec3d2);
        vec3d = new Vec3d(this.field_70165_t, this.field_70163_u, this.field_70161_v);
        vec3d2 = new Vec3d(this.field_70165_t + this.field_70159_w, this.field_70163_u + this.field_70181_x, this.field_70161_v + this.field_70179_y);
        if (raytraceresult != null) {
            vec3d2 = new Vec3d(raytraceresult.field_72307_f.field_72450_a, raytraceresult.field_72307_f.field_72448_b, raytraceresult.field_72307_f.field_72449_c);
        }
        Entity entity = null;
        final List<Entity> list = this.field_70170_p.func_72839_b((Entity)this, this.func_174813_aQ().func_72321_a(this.field_70159_w, this.field_70181_x, this.field_70179_y).func_186662_g(1.0));
        double d0 = 0.0;
        boolean flag = false;
        for (int i = 0; i < list.size(); ++i) {
            final Entity entity2 = list.get(i);
            if (entity2.func_70067_L()) {
                if (entity2 == this.ignoreEntity) {
                    flag = true;
                }
                else if (this.thrower != null && this.field_70173_aa < 2 && this.ignoreEntity == null) {
                    this.ignoreEntity = entity2;
                    flag = true;
                }
                else {
                    flag = false;
                    final AxisAlignedBB axisalignedbb = entity2.func_174813_aQ().func_186662_g(0.30000001192092896);
                    final RayTraceResult raytraceresult2 = axisalignedbb.func_72327_a(vec3d, vec3d2);
                    if (raytraceresult2 != null) {
                        final double d2 = vec3d.func_72436_e(raytraceresult2.field_72307_f);
                        if (d2 < d0 || d0 == 0.0) {
                            entity = entity2;
                            d0 = d2;
                        }
                    }
                }
            }
        }
        if (this.ignoreEntity != null) {
            if (flag) {
                this.ignoreTime = 2;
            }
            else if (this.ignoreTime-- <= 0) {
                this.ignoreEntity = null;
            }
        }
        if (entity != null) {
            raytraceresult = new RayTraceResult(entity);
        }
        if (raytraceresult != null) {
            if (raytraceresult.field_72313_a == RayTraceResult.Type.BLOCK && this.field_70170_p.func_180495_p(raytraceresult.func_178782_a()).func_177230_c() == Blocks.field_150427_aO) {
                this.func_181015_d(raytraceresult.func_178782_a());
            }
            else if (!ForgeEventFactory.onProjectileImpact((Entity)this, raytraceresult)) {
                this.onImpact(raytraceresult);
            }
        }
        this.field_70165_t += this.field_70159_w;
        this.field_70163_u += this.field_70181_x;
        this.field_70161_v += this.field_70179_y;
        final float f = MathHelper.func_76133_a(this.field_70159_w * this.field_70159_w + this.field_70179_y * this.field_70179_y);
        this.field_70177_z = (float)(MathHelper.func_181159_b(this.field_70159_w, this.field_70179_y) * 57.29577951308232);
        this.field_70125_A = (float)(MathHelper.func_181159_b(this.field_70181_x, (double)f) * 57.29577951308232);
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
        float f2 = 0.99f;
        final float f3 = this.getGravityVelocity();
        if (this.func_70090_H()) {
            for (int j = 0; j < 4; ++j) {
                final float f4 = 0.25f;
                this.field_70170_p.func_175688_a(EnumParticleTypes.WATER_BUBBLE, this.field_70165_t - this.field_70159_w * 0.25, this.field_70163_u - this.field_70181_x * 0.25, this.field_70161_v - this.field_70179_y * 0.25, this.field_70159_w, this.field_70181_x, this.field_70179_y, new int[0]);
            }
            f2 = 0.8f;
        }
        this.field_70159_w *= f2;
        this.field_70181_x *= f2;
        this.field_70179_y *= f2;
        if (!this.func_189652_ae()) {
            this.field_70181_x -= f3;
        }
        this.func_70107_b(this.field_70165_t, this.field_70163_u, this.field_70161_v);
    }
    
    protected float getGravityVelocity() {
        return 0.03f;
    }
    
    protected abstract void onImpact(final RayTraceResult p0);
    
    public static void registerFixesThrowable(final DataFixer fixer, final String name) {
    }
    
    public void func_70014_b(final NBTTagCompound compound) {
        compound.func_74768_a("xTile", this.xTile);
        compound.func_74768_a("yTile", this.yTile);
        compound.func_74768_a("zTile", this.zTile);
        final ResourceLocation resourcelocation = (ResourceLocation)Block.field_149771_c.func_177774_c((Object)this.inTile);
        compound.func_74778_a("inTile", (resourcelocation == null) ? "" : resourcelocation.toString());
        compound.func_74774_a("shake", (byte)this.throwableShake);
        compound.func_74774_a("inGround", (byte)(byte)(this.inGround ? 1 : 0));
        if ((this.throwerName == null || this.throwerName.isEmpty()) && this.thrower instanceof EntityPlayer) {
            this.throwerName = this.thrower.func_70005_c_();
        }
        compound.func_74778_a("ownerName", (this.throwerName == null) ? "" : this.throwerName);
    }
    
    public void func_70037_a(final NBTTagCompound compound) {
        this.xTile = compound.func_74762_e("xTile");
        this.yTile = compound.func_74762_e("yTile");
        this.zTile = compound.func_74762_e("zTile");
        if (compound.func_150297_b("inTile", 8)) {
            this.inTile = Block.func_149684_b(compound.func_74779_i("inTile"));
        }
        else {
            this.inTile = Block.func_149729_e(compound.func_74771_c("inTile") & 0xFF);
        }
        this.throwableShake = (compound.func_74771_c("shake") & 0xFF);
        this.inGround = (compound.func_74771_c("inGround") == 1);
        this.thrower = null;
        this.throwerName = compound.func_74779_i("ownerName");
        if (this.throwerName != null && this.throwerName.isEmpty()) {
            this.throwerName = null;
        }
        this.thrower = this.getThrower();
    }
    
    @Nullable
    public EntityLivingBase getThrower() {
        if (this.thrower == null && this.throwerName != null && !this.throwerName.isEmpty()) {
            this.thrower = (EntityLivingBase)this.field_70170_p.func_72924_a(this.throwerName);
            if (this.thrower == null && this.field_70170_p instanceof WorldServer) {
                try {
                    final Entity entity = ((WorldServer)this.field_70170_p).func_175733_a(UUID.fromString(this.throwerName));
                    if (entity instanceof EntityLivingBase) {
                        this.thrower = (EntityLivingBase)entity;
                    }
                }
                catch (final Throwable var2) {
                    this.thrower = null;
                }
            }
        }
        return this.thrower;
    }
}
