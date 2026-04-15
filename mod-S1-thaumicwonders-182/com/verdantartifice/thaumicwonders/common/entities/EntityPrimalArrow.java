// 
// Decompiled by Procyon v0.6.0
// 

package com.verdantartifice.thaumicwonders.common.entities;

import net.minecraft.network.datasync.EntityDataManager;
import net.minecraft.network.datasync.DataSerializers;
import com.google.common.base.Predicates;
import javax.annotation.Nullable;
import net.minecraft.util.EntitySelectors;
import net.minecraft.entity.MoverType;
import net.minecraft.util.ResourceLocation;
import net.minecraft.nbt.NBTTagCompound;
import java.util.Iterator;
import java.util.List;
import net.minecraft.potion.PotionEffect;
import net.minecraft.init.MobEffects;
import net.minecraft.init.SoundEvents;
import net.minecraft.network.Packet;
import net.minecraft.network.play.server.SPacketChangeGameState;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.entity.monster.EntityEnderman;
import net.minecraft.util.EntityDamageSourceIndirect;
import net.minecraft.util.DamageSource;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.EnumParticleTypes;
import net.minecraftforge.event.ForgeEventFactory;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.IBlockAccess;
import net.minecraft.block.material.Material;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import com.verdantartifice.thaumicwonders.common.items.ItemsTW;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.init.Blocks;
import net.minecraft.world.World;
import net.minecraft.block.Block;
import net.minecraft.network.datasync.DataParameter;
import net.minecraft.entity.Entity;
import com.google.common.base.Predicate;
import net.minecraft.entity.projectile.EntityArrow;

public class EntityPrimalArrow extends EntityArrow
{
    private static final Predicate<Entity> ARROW_TARGETS;
    private static final DataParameter<Integer> ARROW_TYPE;
    private int knockbackStrength;
    private int ticksInAir;
    private int ticksInGround;
    private int xTile;
    private int yTile;
    private int zTile;
    private Block inTile;
    private int inData;
    
    public EntityPrimalArrow(final World worldIn) {
        super(worldIn);
        this.ticksInAir = 0;
        this.ticksInGround = 0;
        this.xTile = -1;
        this.yTile = -1;
        this.zTile = -1;
        this.inTile = Blocks.field_150350_a;
        this.inData = 0;
        this.field_70251_a = EntityArrow.PickupStatus.CREATIVE_ONLY;
    }
    
    public EntityPrimalArrow(final World worldIn, final double x, final double y, final double z) {
        super(worldIn, x, y, z);
        this.ticksInAir = 0;
        this.ticksInGround = 0;
        this.xTile = -1;
        this.yTile = -1;
        this.zTile = -1;
        this.inTile = Blocks.field_150350_a;
        this.inData = 0;
        this.field_70251_a = EntityArrow.PickupStatus.CREATIVE_ONLY;
    }
    
    public EntityPrimalArrow(final World worldIn, final EntityLivingBase shooter) {
        super(worldIn, shooter);
        this.ticksInAir = 0;
        this.ticksInGround = 0;
        this.xTile = -1;
        this.yTile = -1;
        this.zTile = -1;
        this.inTile = Blocks.field_150350_a;
        this.inData = 0;
        this.field_70251_a = EntityArrow.PickupStatus.CREATIVE_ONLY;
    }
    
    protected void func_70088_a() {
        super.func_70088_a();
        this.field_70180_af.func_187214_a((DataParameter)EntityPrimalArrow.ARROW_TYPE, (Object)0);
    }
    
    public int getArrowType() {
        return (int)this.field_70180_af.func_187225_a((DataParameter)EntityPrimalArrow.ARROW_TYPE);
    }
    
    public void setArrowType(final int type) {
        this.field_70180_af.func_187227_b((DataParameter)EntityPrimalArrow.ARROW_TYPE, (Object)type);
    }
    
    public void func_70240_a(final int knockbackStrength) {
        this.knockbackStrength = knockbackStrength;
    }
    
    protected ItemStack func_184550_j() {
        return new ItemStack(ItemsTW.PRIMAL_ARROW, 1, this.getArrowType());
    }
    
    public void func_70071_h_() {
        if (!this.field_70170_p.field_72995_K) {
            this.func_70052_a(6, this.func_184202_aL());
        }
        this.func_70030_z();
        if (this.field_70127_C == 0.0f && this.field_70126_B == 0.0f) {
            final float hVelocity = MathHelper.func_76133_a(this.field_70159_w * this.field_70159_w + this.field_70179_y * this.field_70179_y);
            this.field_70177_z = (float)(MathHelper.func_181159_b(this.field_70159_w, this.field_70179_y) * 57.29577951308232);
            this.field_70125_A = (float)(MathHelper.func_181159_b(this.field_70181_x, (double)hVelocity) * 57.29577951308232);
            this.field_70126_B = this.field_70177_z;
            this.field_70127_C = this.field_70125_A;
        }
        final BlockPos blockpos = new BlockPos(this.xTile, this.yTile, this.zTile);
        final IBlockState iblockstate = this.field_70170_p.func_180495_p(blockpos);
        final Block block = iblockstate.func_177230_c();
        if (iblockstate.func_185904_a() != Material.field_151579_a) {
            final AxisAlignedBB axisalignedbb = iblockstate.func_185890_d((IBlockAccess)this.field_70170_p, blockpos);
            if (axisalignedbb != Block.field_185506_k && axisalignedbb.func_186670_a(blockpos).func_72318_a(new Vec3d(this.field_70165_t, this.field_70163_u, this.field_70161_v))) {
                this.field_70254_i = true;
            }
        }
        if (this.field_70249_b > 0) {
            --this.field_70249_b;
        }
        if (this.field_70254_i) {
            if ((block != this.inTile || block.func_176201_c(iblockstate) != this.inData) && !this.field_70170_p.func_184143_b(this.func_174813_aQ().func_186662_g(0.05))) {
                this.field_70254_i = false;
                this.field_70159_w *= this.field_70146_Z.nextFloat() * 0.2f;
                this.field_70181_x *= this.field_70146_Z.nextFloat() * 0.2f;
                this.field_70179_y *= this.field_70146_Z.nextFloat() * 0.2f;
                this.ticksInGround = 0;
                this.ticksInAir = 0;
            }
            else {
                ++this.ticksInGround;
                if (this.ticksInGround >= 1200) {
                    this.func_70106_y();
                }
            }
            ++this.field_184552_b;
        }
        else {
            this.field_184552_b = 0;
            ++this.ticksInAir;
            Vec3d vec3d1 = new Vec3d(this.field_70165_t, this.field_70163_u, this.field_70161_v);
            Vec3d vec3d2 = new Vec3d(this.field_70165_t + this.field_70159_w, this.field_70163_u + this.field_70181_x, this.field_70161_v + this.field_70179_y);
            RayTraceResult raytraceresult = this.field_70170_p.func_147447_a(vec3d1, vec3d2, false, true, false);
            vec3d1 = new Vec3d(this.field_70165_t, this.field_70163_u, this.field_70161_v);
            vec3d2 = new Vec3d(this.field_70165_t + this.field_70159_w, this.field_70163_u + this.field_70181_x, this.field_70161_v + this.field_70179_y);
            if (raytraceresult != null) {
                vec3d2 = new Vec3d(raytraceresult.field_72307_f.field_72450_a, raytraceresult.field_72307_f.field_72448_b, raytraceresult.field_72307_f.field_72449_c);
            }
            final Entity entity = this.func_184551_a(vec3d1, vec3d2);
            if (entity != null) {
                raytraceresult = new RayTraceResult(entity);
            }
            if (raytraceresult != null && raytraceresult.field_72308_g instanceof EntityPlayer) {
                final EntityPlayer entityplayer = (EntityPlayer)raytraceresult.field_72308_g;
                if (this.field_70250_c instanceof EntityPlayer && !((EntityPlayer)this.field_70250_c).func_96122_a(entityplayer)) {
                    raytraceresult = null;
                }
            }
            if (raytraceresult != null && !ForgeEventFactory.onProjectileImpact((EntityArrow)this, raytraceresult)) {
                this.func_184549_a(raytraceresult);
            }
            if (this.func_70241_g()) {
                for (int k = 0; k < 4; ++k) {
                    this.field_70170_p.func_175688_a(EnumParticleTypes.CRIT, this.field_70165_t + this.field_70159_w * k / 4.0, this.field_70163_u + this.field_70181_x * k / 4.0, this.field_70161_v + this.field_70179_y * k / 4.0, -this.field_70159_w, -this.field_70181_x + 0.2, -this.field_70179_y, new int[0]);
                }
            }
            this.field_70165_t += this.field_70159_w;
            this.field_70163_u += this.field_70181_x;
            this.field_70161_v += this.field_70179_y;
            final float hVelocity2 = MathHelper.func_76133_a(this.field_70159_w * this.field_70159_w + this.field_70179_y * this.field_70179_y);
            this.field_70177_z = (float)(MathHelper.func_181159_b(this.field_70159_w, this.field_70179_y) * 57.29577951308232);
            this.field_70125_A = (float)(MathHelper.func_181159_b(this.field_70181_x, (double)hVelocity2) * 57.29577951308232);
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
            float motionMultiplier = 0.99f;
            if (this.func_70090_H()) {
                for (int i = 0; i < 4; ++i) {
                    this.field_70170_p.func_175688_a(EnumParticleTypes.WATER_BUBBLE, this.field_70165_t - this.field_70159_w * 0.25, this.field_70163_u - this.field_70181_x * 0.25, this.field_70161_v - this.field_70179_y * 0.25, this.field_70159_w, this.field_70181_x, this.field_70179_y, new int[0]);
                }
                if (this.getArrowType() != 3) {
                    motionMultiplier = 0.6f;
                }
            }
            if (this.func_70026_G()) {
                this.func_70066_B();
            }
            this.field_70159_w *= motionMultiplier;
            this.field_70181_x *= motionMultiplier;
            this.field_70179_y *= motionMultiplier;
            if (!this.func_189652_ae()) {
                this.field_70181_x -= 0.05;
            }
            this.func_70107_b(this.field_70165_t, this.field_70163_u, this.field_70161_v);
            this.func_145775_I();
        }
    }
    
    protected float computeTotalDamage() {
        final float motionMagnitude = MathHelper.func_76133_a(this.field_70159_w * this.field_70159_w + this.field_70181_x * this.field_70181_x + this.field_70179_y * this.field_70179_y);
        int baseDamage = MathHelper.func_76143_f(motionMagnitude * this.func_70242_d());
        if (this.func_70241_g()) {
            baseDamage += this.field_70146_Z.nextInt(baseDamage / 2 + 2);
        }
        double retVal = baseDamage;
        switch (this.getArrowType()) {
            case 1: {
                retVal *= 1.5;
                break;
            }
            case 4:
            case 5: {
                retVal *= 0.8;
                break;
            }
        }
        return (float)retVal;
    }
    
    protected DamageSource getDamageSource() {
        final Entity shooter = (Entity)((this.field_70250_c == null) ? this : this.field_70250_c);
        DamageSource damageSource = (DamageSource)new EntityDamageSourceIndirect("arrow", (Entity)this, shooter);
        switch (this.getArrowType()) {
            case 0:
            case 4: {
                damageSource = damageSource.func_76349_b().func_76348_h();
                break;
            }
            case 2: {
                damageSource = damageSource.func_76349_b().func_76361_j();
                break;
            }
            default: {
                damageSource = damageSource.func_76349_b();
                break;
            }
        }
        return damageSource;
    }
    
    protected int getFireDuration() {
        int duration = 0;
        if (this.func_70027_ad() && this.getArrowType() != 3) {
            duration += 5;
        }
        if (this.getArrowType() == 2) {
            duration += 5;
        }
        return duration;
    }
    
    protected void func_184549_a(final RayTraceResult raytraceResultIn) {
        final Entity entity = raytraceResultIn.field_72308_g;
        if (entity != null) {
            final int fireDuration = this.getFireDuration();
            if (fireDuration > 0 && !(entity instanceof EntityEnderman)) {
                entity.func_70015_d(fireDuration);
            }
            if (entity.func_70097_a(this.getDamageSource(), this.computeTotalDamage())) {
                if (entity instanceof EntityLivingBase) {
                    final EntityLivingBase entitylivingbase = (EntityLivingBase)entity;
                    if (!this.field_70170_p.field_72995_K) {
                        entitylivingbase.func_85034_r(entitylivingbase.func_85035_bI() + 1);
                    }
                    if (this.knockbackStrength > 0) {
                        final float hVelocity = MathHelper.func_76133_a(this.field_70159_w * this.field_70159_w + this.field_70179_y * this.field_70179_y);
                        if (hVelocity > 0.0f) {
                            entitylivingbase.func_70024_g(this.field_70159_w * this.knockbackStrength * 0.6 / hVelocity, 0.1, this.field_70179_y * this.knockbackStrength * 0.6 / hVelocity);
                        }
                    }
                    if (this.field_70250_c instanceof EntityLivingBase) {
                        EnchantmentHelper.func_151384_a(entitylivingbase, this.field_70250_c);
                        EnchantmentHelper.func_151385_b((EntityLivingBase)this.field_70250_c, (Entity)entitylivingbase);
                    }
                    this.func_184548_a(entitylivingbase);
                    if (this.field_70250_c != null && entitylivingbase != this.field_70250_c && entitylivingbase instanceof EntityPlayer && this.field_70250_c instanceof EntityPlayerMP) {
                        ((EntityPlayerMP)this.field_70250_c).field_71135_a.func_147359_a((Packet)new SPacketChangeGameState(6, 0.0f));
                    }
                }
                this.func_184185_a(SoundEvents.field_187731_t, 1.0f, 1.2f / (this.field_70146_Z.nextFloat() * 0.2f + 0.9f));
                if (!(entity instanceof EntityEnderman)) {
                    this.func_70106_y();
                }
            }
            else {
                this.field_70159_w *= -0.1;
                this.field_70181_x *= -0.1;
                this.field_70179_y *= -0.1;
                this.field_70177_z += 180.0f;
                this.field_70126_B += 180.0f;
                this.ticksInAir = 0;
                if (!this.field_70170_p.field_72995_K && this.field_70159_w * this.field_70159_w + this.field_70181_x * this.field_70181_x + this.field_70179_y * this.field_70179_y < 0.001) {
                    if (this.field_70251_a == EntityArrow.PickupStatus.ALLOWED) {
                        this.func_70099_a(this.func_184550_j(), 0.1f);
                    }
                    this.func_70106_y();
                }
            }
        }
        else {
            final BlockPos blockpos = raytraceResultIn.func_178782_a();
            this.xTile = blockpos.func_177958_n();
            this.yTile = blockpos.func_177956_o();
            this.zTile = blockpos.func_177952_p();
            final IBlockState iblockstate = this.field_70170_p.func_180495_p(blockpos);
            this.inTile = iblockstate.func_177230_c();
            this.inData = this.inTile.func_176201_c(iblockstate);
            this.field_70159_w = (float)(raytraceResultIn.field_72307_f.field_72450_a - this.field_70165_t);
            this.field_70181_x = (float)(raytraceResultIn.field_72307_f.field_72448_b - this.field_70163_u);
            this.field_70179_y = (float)(raytraceResultIn.field_72307_f.field_72449_c - this.field_70161_v);
            final float f2 = MathHelper.func_76133_a(this.field_70159_w * this.field_70159_w + this.field_70181_x * this.field_70181_x + this.field_70179_y * this.field_70179_y);
            this.field_70165_t -= this.field_70159_w / f2 * 0.05;
            this.field_70163_u -= this.field_70181_x / f2 * 0.05;
            this.field_70161_v -= this.field_70179_y / f2 * 0.05;
            this.func_184185_a(SoundEvents.field_187731_t, 1.0f, 1.2f / (this.field_70146_Z.nextFloat() * 0.2f + 0.9f));
            this.field_70254_i = true;
            this.field_70249_b = 7;
            this.func_70243_d(false);
            if (iblockstate.func_185904_a() != Material.field_151579_a) {
                this.inTile.func_180634_a(this.field_70170_p, blockpos, iblockstate, (Entity)this);
            }
        }
    }
    
    protected void func_184548_a(final EntityLivingBase living) {
        super.func_184548_a(living);
        switch (this.getArrowType()) {
            case 3: {
                living.func_70690_d(new PotionEffect(MobEffects.field_76421_d, 200, 4));
                break;
            }
            case 4: {
                living.func_70690_d(new PotionEffect(MobEffects.field_76437_t, 200, 4));
                break;
            }
            case 5: {
                living.func_70690_d(new PotionEffect(MobEffects.field_82731_v, 100));
                break;
            }
        }
    }
    
    protected Entity func_184551_a(final Vec3d start, final Vec3d end) {
        Entity retVal = null;
        final List<Entity> list = this.field_70170_p.func_175674_a((Entity)this, this.func_174813_aQ().func_72321_a(this.field_70159_w, this.field_70181_x, this.field_70179_y).func_186662_g(1.0), (Predicate)EntityPrimalArrow.ARROW_TARGETS);
        double minDistSq = 0.0;
        for (final Entity entity : list) {
            if (entity != this.field_70250_c || this.ticksInAir >= 5) {
                final AxisAlignedBB axisalignedbb = entity.func_174813_aQ().func_186662_g(0.3);
                final RayTraceResult raytraceresult = axisalignedbb.func_72327_a(start, end);
                if (raytraceresult == null) {
                    continue;
                }
                final double distSq = start.func_72436_e(raytraceresult.field_72307_f);
                if (distSq >= minDistSq && minDistSq != 0.0) {
                    continue;
                }
                retVal = entity;
                minDistSq = distSq;
            }
        }
        return retVal;
    }
    
    public void func_70037_a(final NBTTagCompound compound) {
        super.func_70037_a(compound);
        this.xTile = compound.func_74762_e("xTile");
        this.yTile = compound.func_74762_e("yTile");
        this.zTile = compound.func_74762_e("zTile");
        this.ticksInGround = compound.func_74765_d("life");
        if (compound.func_150297_b("inTile", 8)) {
            this.inTile = Block.func_149684_b(compound.func_74779_i("inTile"));
        }
        else {
            this.inTile = Block.func_149729_e(compound.func_74771_c("inTile") & 0xFF);
        }
        this.inData = (compound.func_74771_c("inData") & 0xFF);
    }
    
    public void func_70014_b(final NBTTagCompound compound) {
        super.func_70014_b(compound);
        compound.func_74768_a("xTile", this.xTile);
        compound.func_74768_a("yTile", this.yTile);
        compound.func_74768_a("zTile", this.zTile);
        compound.func_74777_a("life", (short)this.ticksInGround);
        final ResourceLocation resourcelocation = (ResourceLocation)Block.field_149771_c.func_177774_c((Object)this.inTile);
        compound.func_74778_a("inTile", (resourcelocation == null) ? "" : resourcelocation.toString());
        compound.func_74774_a("inData", (byte)this.inData);
    }
    
    public void func_70016_h(final double x, final double y, final double z) {
        super.func_70016_h(x, y, z);
        if (this.field_70127_C == 0.0f && this.field_70126_B == 0.0f) {
            this.ticksInGround = 0;
        }
    }
    
    public void func_70186_c(final double x, final double y, final double z, final float velocity, final float inaccuracy) {
        super.func_70186_c(x, y, z, velocity, inaccuracy);
        this.ticksInGround = 0;
    }
    
    public void func_70091_d(final MoverType type, final double x, final double y, final double z) {
        super.func_70091_d(type, x, y, z);
        if (this.field_70254_i) {
            this.xTile = MathHelper.func_76128_c(this.field_70165_t);
            this.yTile = MathHelper.func_76128_c(this.field_70163_u);
            this.zTile = MathHelper.func_76128_c(this.field_70161_v);
        }
    }
    
    static {
        ARROW_TARGETS = Predicates.and(new Predicate[] { EntitySelectors.field_180132_d, EntitySelectors.field_94557_a, (Predicate)new Predicate<Entity>() {
                public boolean apply(@Nullable final Entity entity) {
                    return entity.func_70067_L();
                }
            } });
        ARROW_TYPE = EntityDataManager.func_187226_a((Class)EntityPrimalArrow.class, DataSerializers.field_187192_b);
    }
}
