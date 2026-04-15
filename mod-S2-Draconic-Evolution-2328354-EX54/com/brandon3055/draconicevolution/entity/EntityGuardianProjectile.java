// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.entity;

import net.minecraft.network.datasync.EntityDataManager;
import net.minecraft.network.datasync.DataSerializers;
import net.minecraft.nbt.NBTTagCompound;
import java.util.Arrays;
import net.minecraft.entity.projectile.EntityArrow;
import java.util.Iterator;
import cofh.redstoneflux.api.IEnergyContainerItem;
import net.minecraft.item.ItemStack;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.Vec3d;
import java.util.List;
import com.brandon3055.brandonscore.utils.FilterUtils;
import com.brandon3055.brandonscore.client.particle.BCEffectHandler;
import com.brandon3055.draconicevolution.client.DEParticles;
import com.brandon3055.brandonscore.utils.Teleporter;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.MultiPartEntityPart;
import net.minecraft.entity.MoverType;
import com.brandon3055.brandonscore.utils.Utils;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import com.brandon3055.draconicevolution.DEConfig;
import net.minecraft.util.math.MathHelper;
import com.brandon3055.draconicevolution.lib.DESoundHandler;
import net.minecraft.util.SoundCategory;
import net.minecraft.init.SoundEvents;
import net.minecraft.world.World;
import net.minecraft.util.DamageSource;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.network.datasync.DataParameter;
import net.minecraft.entity.Entity;

public class EntityGuardianProjectile extends Entity
{
    protected static final DataParameter<Byte> TYPE;
    public int type;
    public EntityLivingBase target;
    public Entity shooter;
    public float power;
    public boolean isChaser;
    private double lastTickTargetDistance;
    private float heath;
    private DamageSource damageFireball;
    private DamageSource damageEnergy;
    private DamageSource damageChaos;
    public static final int FIREBOMB = 1;
    public static final int TELEPORT = 2;
    public static final int FIRE_CHASER = 3;
    public static final int ENERGY_CHASER = 4;
    public static final int CHAOS_CHASER = 5;
    public static final int MINI_CHAOS_CHASER = 6;
    public static final int IGNITION_CHARGE = 7;
    
    public EntityGuardianProjectile(final World world) {
        this(world, 0, null, 10.0f, null);
    }
    
    public EntityGuardianProjectile(final World world, final int type, final EntityLivingBase target, final float power, final Entity shooter) {
        super(world);
        this.type = 0;
        this.lastTickTargetDistance = 100.0;
        this.heath = 5.0f;
        this.damageFireball = new DamageSource("de.GuardianFireball").func_82726_p().func_94540_d();
        this.damageEnergy = new DamageSource("de.GuardianEnergyBall").func_76348_h();
        this.damageChaos = new DamageSource("de.GuardianChaosBall").func_76348_h().func_151518_m();
        this.type = type;
        this.target = target;
        this.shooter = shooter;
        this.power = power;
        this.isChaser = (type == 3 || type == 4 || type == 5 || type == 6 || type == 7);
        this.func_70105_a(1.0f, 1.0f);
        if (shooter != null) {
            if (!world.field_72995_K) {
                DESoundHandler.playSoundFromServer(world, shooter.field_70165_t + 0.5, shooter.field_70163_u + 0.5, shooter.field_70161_v + 0.5, SoundEvents.field_187527_aQ, SoundCategory.HOSTILE, 10.0f, this.field_70146_Z.nextFloat() * 0.3f + 0.85f, false, 256.0);
            }
            this.field_70177_z = ((shooter instanceof EntityChaosGuardian) ? (shooter.field_70177_z + 180.0f) : shooter.field_70177_z);
            this.field_70125_A = shooter.field_70125_A;
            if (type == 1 || type == 2) {
                this.field_70125_A += (this.field_70146_Z.nextFloat() - 0.5f) * 20.0f;
                this.field_70177_z += (this.field_70146_Z.nextFloat() - 0.5f) * 20.0f;
            }
            this.field_70159_w = -MathHelper.func_76126_a(this.field_70177_z / 180.0f * 3.1415927f) * MathHelper.func_76134_b(this.field_70125_A / 180.0f * 3.1415927f);
            this.field_70179_y = MathHelper.func_76134_b(this.field_70177_z / 180.0f * 3.1415927f) * MathHelper.func_76134_b(this.field_70125_A / 180.0f * 3.1415927f);
            this.field_70181_x = -MathHelper.func_76126_a(this.field_70125_A / 180.0f * 3.1415927f);
            final double speed = 5.0;
            this.field_70159_w *= speed;
            this.field_70181_x *= speed;
            this.field_70179_y *= speed;
        }
        if (DEConfig.guardianCanKillCreative) {
            this.damageFireball.func_76359_i();
            this.damageEnergy.func_76359_i();
            this.damageChaos.func_76359_i();
        }
    }
    
    @SideOnly(Side.CLIENT)
    public boolean func_70112_a(final double distance) {
        double d0 = this.func_174813_aQ().func_72320_b();
        if (Double.isNaN(d0)) {
            d0 = 1.0;
        }
        d0 = d0 * 64.0 * 100.0;
        return distance < d0 * d0;
    }
    
    protected void func_70088_a() {
        if (this.type == 4 || this.type == 5 || this.type == 6 || this.type == 7 || this.field_70170_p.field_72995_K) {
            this.field_70145_X = true;
        }
        this.field_70180_af.func_187214_a((DataParameter)EntityGuardianProjectile.TYPE, (Object)(byte)this.type);
    }
    
    public void func_70071_h_() {
        super.func_70071_h_();
        if (!this.field_70170_p.field_72995_K && this.field_70173_aa == 1) {
            this.field_70180_af.func_187227_b((DataParameter)EntityGuardianProjectile.TYPE, (Object)(byte)this.type);
        }
        if (this.field_70170_p.field_72995_K) {
            if (this.type == 0) {
                this.type = (byte)this.field_70180_af.func_187225_a((DataParameter)EntityGuardianProjectile.TYPE);
            }
            this.spawnParticle();
        }
        if (this.target == null) {
            this.target = (EntityLivingBase)Utils.getClosestPlayer(this.field_70170_p, this.field_70165_t, this.field_70163_u, this.field_70161_v, 60.0, true);
            if (this.target == null) {
                if (!this.field_70170_p.field_72995_K) {
                    this.func_70106_y();
                }
                return;
            }
        }
        if (this.isChaser && !this.field_70170_p.field_72995_K) {
            double tDist = Utils.getDistanceAtoB(this.target.field_70165_t, this.target.field_70163_u, this.target.field_70161_v, this.field_70165_t, this.field_70163_u, this.field_70161_v);
            if (tDist <= 0.0) {
                tDist = 0.1;
            }
            final double x = (this.target.field_70165_t - this.field_70165_t) / tDist;
            final double y = (this.target.field_70163_u - this.field_70163_u + 1.0) / tDist;
            final double z = (this.target.field_70161_v - this.field_70161_v) / tDist;
            final double speed = (this.type == 5) ? 0.15 : 0.1;
            this.field_70159_w /= 1.1;
            this.field_70181_x /= 1.1;
            this.field_70179_y /= 1.1;
            this.field_70159_w += x * speed;
            this.field_70181_x += y * speed;
            this.field_70179_y += z * speed;
        }
        this.func_70091_d(MoverType.SELF, this.field_70159_w, this.field_70181_x, this.field_70179_y);
        this.checkTargetCondition();
    }
    
    private boolean checkTargetCondition() {
        if (this.field_70170_p.field_72995_K) {
            return false;
        }
        final double targetDistance = Utils.getDistanceAtoB(this.field_70165_t, this.field_70163_u, this.field_70161_v, this.target.field_70165_t, this.target.field_70163_u, this.target.field_70161_v);
        Entity entityHit = this.getHitEntity();
        if (entityHit instanceof MultiPartEntityPart) {
            entityHit = null;
        }
        final boolean genericHit = entityHit != null || targetDistance <= 1.0;
        switch (this.type) {
            case 1: {
                if (genericHit || (targetDistance > this.lastTickTargetDistance && targetDistance < this.power) || this.field_70132_H || this.field_70173_aa > 600 || this.heath <= 0.0f) {
                    this.func_70106_y();
                    this.field_70170_p.func_72885_a(this.shooter, this.field_70165_t, this.field_70163_u, this.field_70161_v, 2.0f, true, true);
                    this.damageEntitiesInRadius(this.damageFireball, this.power, this.power * 2.0f);
                    break;
                }
                break;
            }
            case 2: {
                if (genericHit) {
                    this.func_70106_y();
                    final Entity hit = (Entity)((entityHit != null) ? entityHit : this.target);
                    if (!(hit instanceof EntityPlayer)) {
                        break;
                    }
                    final int r = this.field_70146_Z.nextInt();
                    if (this.shooter != null) {
                        new Teleporter.TeleportLocation(this.shooter.field_70165_t + Math.cos(r) * 600.0, (double)this.field_70146_Z.nextInt(255), this.shooter.field_70161_v + Math.sin(r) * 600.0, hit.field_71093_bK).teleport(hit);
                    }
                    else {
                        new Teleporter.TeleportLocation(this.field_70165_t + Math.cos(r) * 600.0, (double)this.field_70146_Z.nextInt(255), this.field_70161_v + Math.sin(r) * 600.0, hit.field_71093_bK).teleport(hit);
                    }
                    hit.func_70097_a(DamageSource.field_76379_h, 10.0f);
                    break;
                }
                else {
                    if (this.field_70132_H || this.field_70173_aa > 400 || this.heath <= 0.0f) {
                        this.func_70106_y();
                        break;
                    }
                    break;
                }
                break;
            }
            case 3: {
                this.field_70145_X = (this.field_70173_aa < 60);
                if (genericHit || (targetDistance > this.lastTickTargetDistance && targetDistance < this.power / 2.0f) || (this.field_70132_H && this.field_70173_aa > 60) || this.field_70173_aa > 400 || this.heath <= 0.0f) {
                    this.func_70106_y();
                    this.field_70170_p.func_72885_a(this.shooter, this.field_70165_t, this.field_70163_u, this.field_70161_v, 2.0f, true, true);
                    this.damageEntitiesInRadius(this.damageFireball, this.power, this.power * 2.0f);
                    break;
                }
                break;
            }
            case 4: {
                if (genericHit || (targetDistance > this.lastTickTargetDistance && targetDistance < this.power) || this.field_70173_aa > 800 || this.heath <= 0.0f) {
                    this.func_70106_y();
                    BCEffectHandler.spawnFX(DEParticles.GUARDIAN_PROJECTILE, this.field_70170_p, this.field_70165_t, this.field_70163_u, this.field_70161_v, 0.0, 0.0, 0.0, new int[] { 256, this.func_145782_y(), 0, 255, 255 });
                    this.damageEntitiesInRadius(this.damageEnergy, this.power, this.power * 3.0f);
                    this.field_70170_p.func_184134_a(this.field_70165_t, this.field_70163_u, this.field_70161_v, SoundEvents.field_187539_bB, SoundCategory.HOSTILE, 4.0f, (1.0f + (this.field_70170_p.field_73012_v.nextFloat() - this.field_70170_p.field_73012_v.nextFloat()) * 0.2f) * 0.7f, false);
                    break;
                }
                break;
            }
            case 5: {
                if (genericHit || (targetDistance > this.lastTickTargetDistance && targetDistance < this.power) || this.field_70173_aa > 800 || this.heath <= 0.0f) {
                    this.func_70106_y();
                    BCEffectHandler.spawnFX(DEParticles.GUARDIAN_PROJECTILE, this.field_70170_p, this.field_70165_t, this.field_70163_u, this.field_70161_v, 0.0, 0.0, 0.0, new int[] { 256, this.func_145782_y(), 68, 0, 0 });
                    this.damageEntitiesInRadius(this.damageChaos, this.power, this.power * 3.0f);
                    this.field_70170_p.func_184134_a(this.field_70165_t, this.field_70163_u, this.field_70161_v, SoundEvents.field_187539_bB, SoundCategory.HOSTILE, 4.0f, (1.0f + (this.field_70170_p.field_73012_v.nextFloat() - this.field_70170_p.field_73012_v.nextFloat()) * 0.2f) * 0.7f, false);
                    int i = 3 + this.field_70146_Z.nextInt(3);
                    final List<Entity> list = this.field_70170_p.func_175674_a(this.shooter, this.func_174813_aQ().func_72314_b(60.0, 60.0, 60.0), FilterUtils.IS_PLAYER);
                    for (i = i; i > 0; --i) {
                        Entity target = (list.size() > 0) ? list.get(this.field_70146_Z.nextInt(list.size())) : null;
                        if (!(target instanceof EntityLivingBase)) {
                            target = null;
                        }
                        final EntityGuardianProjectile newProjectile = new EntityGuardianProjectile(this.field_70170_p, 6, (EntityLivingBase)target, this.power / 2.0f, this.shooter);
                        newProjectile.field_70181_x = 0.0;
                        final int randDir = this.field_70146_Z.nextInt();
                        final double speed = 1.0 + this.field_70146_Z.nextDouble() * 5.0;
                        newProjectile.field_70159_w = Math.sin(randDir) * speed;
                        newProjectile.field_70179_y = Math.cos(randDir) * speed;
                        newProjectile.func_70107_b(this.field_70165_t, this.field_70163_u, this.field_70161_v);
                        this.field_70170_p.func_72838_d((Entity)newProjectile);
                    }
                    break;
                }
                break;
            }
            case 6: {
                if ((genericHit || (targetDistance > this.lastTickTargetDistance && targetDistance < this.power) || this.field_70173_aa > 800 || this.heath <= 0.0f) && this.field_70173_aa > 5) {
                    this.func_70106_y();
                    BCEffectHandler.spawnFX(DEParticles.GUARDIAN_PROJECTILE, this.field_70170_p, this.field_70165_t, this.field_70163_u, this.field_70161_v, 0.0, 0.0, 0.0, new int[] { 256, this.func_145782_y(), 68, 0, 0 });
                    this.damageEntitiesInRadius(this.damageChaos, this.power, this.power * 3.0f);
                    this.field_70170_p.func_184134_a(this.field_70165_t, this.field_70163_u, this.field_70161_v, SoundEvents.field_187539_bB, SoundCategory.HOSTILE, 4.0f, (1.0f + (this.field_70170_p.field_73012_v.nextFloat() - this.field_70170_p.field_73012_v.nextFloat()) * 0.2f) * 0.7f, false);
                    break;
                }
                break;
            }
            case 7: {
                if (targetDistance < 1.0) {
                    if (this.target instanceof EntityGuardianCrystal) {
                        ((EntityGuardianCrystal)this.target).revive();
                    }
                    this.func_70106_y();
                    break;
                }
                break;
            }
        }
        this.lastTickTargetDistance = targetDistance;
        return false;
    }
    
    private Entity getHitEntity() {
        final Vec3d vec31 = new Vec3d(this.field_70165_t, this.field_70163_u, this.field_70161_v);
        final Vec3d vec32 = new Vec3d(this.field_70165_t + this.field_70159_w, this.field_70163_u + this.field_70181_x, this.field_70161_v + this.field_70179_y);
        Entity entityHit = null;
        final List list = this.field_70170_p.func_72839_b((Entity)this, this.func_174813_aQ().func_72314_b(this.field_70159_w, this.field_70181_x, this.field_70179_y).func_72314_b(1.0, 1.0, 1.0));
        double d0 = 0.0;
        for (int i = 0; i < list.size(); ++i) {
            final Entity entity1 = list.get(i);
            if (entity1.func_70067_L() && (entity1 != this.shooter || this.field_70173_aa >= 5)) {
                final float f1 = 1.0f;
                final AxisAlignedBB axisalignedbb1 = entity1.func_174813_aQ().func_72314_b((double)f1, (double)f1, (double)f1);
                final RayTraceResult traceResult = axisalignedbb1.func_72327_a(vec31, vec32);
                if (traceResult != null) {
                    final double d2 = vec31.func_72438_d(traceResult.field_72307_f);
                    if (d2 < d0 || d0 == 0.0) {
                        entityHit = entity1;
                        d0 = d2;
                    }
                }
            }
        }
        return (entityHit instanceof EntityGuardianProjectile) ? null : entityHit;
    }
    
    private void damageEntitiesInRadius(final DamageSource source, final double radius, final float damage) {
        if (this.field_70170_p.field_72995_K) {
            return;
        }
        final List<EntityLivingBase> entities = this.field_70170_p.func_72872_a((Class)EntityLivingBase.class, new AxisAlignedBB(this.field_70165_t, this.field_70163_u, this.field_70161_v, this.field_70165_t, this.field_70163_u, this.field_70161_v).func_72314_b(radius, radius, radius));
        for (final EntityLivingBase entityLivingBase : entities) {
            if (entityLivingBase == this.shooter) {
                continue;
            }
            entityLivingBase.field_70172_ad = 0;
            entityLivingBase.func_70097_a(source, damage / (float)(Utils.getDistanceAtoB(entityLivingBase.field_70165_t, entityLivingBase.field_70163_u, entityLivingBase.field_70161_v, this.field_70165_t, this.field_70163_u, this.field_70161_v) / radius));
            if (source != this.damageChaos || !(entityLivingBase instanceof EntityPlayer)) {
                continue;
            }
            for (final ItemStack stack : ((EntityPlayer)entityLivingBase).field_71071_by.field_70460_b) {
                if (stack.func_77973_b() instanceof IEnergyContainerItem) {
                    ((IEnergyContainerItem)stack.func_77973_b()).extractEnergy(stack, 30000 + this.field_70146_Z.nextInt(10000), false);
                }
            }
        }
    }
    
    public boolean func_70097_a(final DamageSource source, final float dmg) {
        if (this.heath <= 0.0f) {
            return false;
        }
        if ((source.func_76346_g() instanceof EntityPlayer || source.func_76346_g() instanceof EntityArrow) && this.field_70173_aa > 5) {
            this.heath -= dmg;
        }
        if (source.func_76364_f() instanceof EntityArrow) {
            source.func_76364_f().func_70106_y();
        }
        if (this.heath <= 0.0f) {
            this.field_70170_p.func_72885_a((Entity)this, this.field_70165_t, this.field_70163_u, this.field_70161_v, 2.0f, false, false);
            this.func_70106_y();
        }
        return true;
    }
    
    @SideOnly(Side.CLIENT)
    private void spawnParticle() {
        final int[] colour = this.getParticleColour();
        if (Arrays.equals(colour, new int[] { 0, 0, 0 })) {
            return;
        }
        BCEffectHandler.spawnFX(DEParticles.GUARDIAN_PROJECTILE, this.field_70170_p, this.field_70165_t, this.field_70163_u, this.field_70161_v, 0.0, 0.0, 0.0, 256.0, new int[] { this.func_145782_y(), colour[0], colour[1], colour[2] });
    }
    
    public int[] getParticleColour() {
        switch (this.type) {
            case 1: {
                return new int[] { 255, 102, 0 };
            }
            case 2: {
                return new int[] { 0, 0, 0 };
            }
            case 3: {
                return new int[] { 255, 102, 0 };
            }
            case 4: {
                return new int[] { 0, 255, 255 };
            }
            case 5: {
                return new int[] { 68, 0, 0 };
            }
            case 6: {
                return new int[] { 68, 0, 0 };
            }
            case 7: {
                return new int[] { 255, 255, 255 };
            }
            default: {
                return new int[] { 0, 0, 0 };
            }
        }
    }
    
    public void func_70030_z() {
        super.func_70030_z();
    }
    
    public boolean func_70067_L() {
        return true;
    }
    
    public float func_70111_Y() {
        return 1.0f;
    }
    
    protected void func_70037_a(final NBTTagCompound compound) {
        this.type = compound.func_74762_e("Type");
        if (!this.field_70170_p.field_72995_K) {
            this.field_70180_af.func_187227_b((DataParameter)EntityGuardianProjectile.TYPE, (Object)(byte)this.type);
        }
        this.field_70145_X = (this.type == 4 || this.type == 5 || this.type == 6 || this.type == 7);
        this.isChaser = (this.type == 3 || this.type == 4 || this.type == 5 || this.type == 6 || this.type == 7);
    }
    
    protected void func_70014_b(final NBTTagCompound compound) {
        compound.func_74768_a("Type", this.type);
    }
    
    static {
        TYPE = EntityDataManager.func_187226_a((Class)EntityGuardianProjectile.class, DataSerializers.field_187191_a);
    }
}
