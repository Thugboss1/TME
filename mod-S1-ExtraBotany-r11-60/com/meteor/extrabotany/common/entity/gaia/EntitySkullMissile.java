// 
// Decompiled by Procyon v0.6.0
// 

package com.meteor.extrabotany.common.entity.gaia;

import net.minecraft.network.datasync.EntityDataManager;
import net.minecraft.network.datasync.DataSerializers;
import net.minecraft.block.Block;
import net.minecraft.block.BlockLeaves;
import net.minecraft.block.BlockBush;
import javax.annotation.Nonnull;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.util.math.BlockPos;
import java.util.List;
import com.meteor.extrabotany.common.core.config.ConfigHandler;
import net.minecraft.potion.PotionEffect;
import net.minecraft.init.MobEffects;
import com.meteor.extrabotany.api.ExtraBotanyAPI;
import net.minecraft.util.DamageSource;
import com.meteor.extrabotany.common.core.handler.StatHandler;
import com.meteor.extrabotany.common.lib.LibAdvancements;
import net.minecraft.util.math.AxisAlignedBB;
import vazkii.botania.common.Botania;
import vazkii.botania.common.core.helper.Vector3;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.world.World;
import net.minecraft.network.datasync.DataParameter;
import com.meteor.extrabotany.api.entity.IBossProjectile;
import com.meteor.extrabotany.common.entity.EntityThrowableCopy;

public class EntitySkullMissile extends EntityThrowableCopy implements IBossProjectile
{
    private static final String TAG_FIRE = "fire";
    private static final String TAG_EFFECT = "effect";
    private static final String TAG_DAMAGE = "damage";
    private static final String TAG_TRUEDAMAGE = "truedamage";
    private static final String TAG_TIME = "time";
    private static final DataParameter<Float> DAMAGE;
    private static final DataParameter<Float> TRUEDAMAGE;
    private static final DataParameter<Boolean> EFFECT;
    private static final DataParameter<Boolean> FIRE;
    private static final DataParameter<Integer> TARGET;
    int time;
    double lockX;
    double lockY;
    double lockZ;
    
    public EntitySkullMissile(final World world) {
        super(world);
        this.time = 0;
        this.lockY = -1.0;
    }
    
    public EntitySkullMissile(final EntityLivingBase thrower) {
        super(thrower.field_70170_p);
        this.time = 0;
        this.lockY = -1.0;
    }
    
    @Override
    protected void func_70088_a() {
        super.func_70088_a();
        this.field_70180_af.func_187214_a((DataParameter)EntitySkullMissile.DAMAGE, (Object)0.0f);
        this.field_70180_af.func_187214_a((DataParameter)EntitySkullMissile.TRUEDAMAGE, (Object)0.0f);
        this.field_70180_af.func_187214_a((DataParameter)EntitySkullMissile.EFFECT, (Object)false);
        this.field_70180_af.func_187214_a((DataParameter)EntitySkullMissile.FIRE, (Object)false);
        this.field_70180_af.func_187214_a((DataParameter)EntitySkullMissile.TARGET, (Object)0);
    }
    
    @Override
    public void func_70014_b(final NBTTagCompound cmp) {
        super.func_70014_b(cmp);
        cmp.func_74768_a("time", this.time);
        cmp.func_74776_a("damage", this.getDamage());
        cmp.func_74776_a("truedamage", this.getTrueDamage());
        cmp.func_74757_a("effect", this.getEffect());
        cmp.func_74757_a("fire", this.getFire());
    }
    
    @Override
    public void func_70037_a(final NBTTagCompound cmp) {
        super.func_70037_a(cmp);
        this.time = cmp.func_74762_e("time");
        this.setDamage(cmp.func_74760_g("damage"));
        this.setTrueDamage(cmp.func_74760_g("truedamage"));
        this.setFire(cmp.func_74767_n("fire"));
        this.setEffect(cmp.func_74767_n("effect"));
    }
    
    public float getDamage() {
        return (float)this.field_70180_af.func_187225_a((DataParameter)EntitySkullMissile.DAMAGE);
    }
    
    public void setDamage(final float dam) {
        this.field_70180_af.func_187227_b((DataParameter)EntitySkullMissile.DAMAGE, (Object)dam);
    }
    
    public float getTrueDamage() {
        return (float)this.field_70180_af.func_187225_a((DataParameter)EntitySkullMissile.TRUEDAMAGE);
    }
    
    public void setTrueDamage(final float dam) {
        this.field_70180_af.func_187227_b((DataParameter)EntitySkullMissile.TRUEDAMAGE, (Object)dam);
    }
    
    public boolean getFire() {
        return (boolean)this.field_70180_af.func_187225_a((DataParameter)EntitySkullMissile.FIRE);
    }
    
    public void setFire(final boolean b) {
        this.field_70180_af.func_187227_b((DataParameter)EntitySkullMissile.FIRE, (Object)b);
    }
    
    public boolean getEffect() {
        return (boolean)this.field_70180_af.func_187225_a((DataParameter)EntitySkullMissile.EFFECT);
    }
    
    public void setEffect(final boolean b) {
        this.field_70180_af.func_187227_b((DataParameter)EntitySkullMissile.EFFECT, (Object)b);
    }
    
    public void setTarget(final EntityPlayer e) {
        this.field_70180_af.func_187227_b((DataParameter)EntitySkullMissile.TARGET, (Object)((e == null) ? -1 : e.func_145782_y()));
    }
    
    public EntityPlayer getTargetEntity() {
        final int id = (int)this.field_70180_af.func_187225_a((DataParameter)EntitySkullMissile.TARGET);
        final Entity e = this.field_70170_p.func_73045_a(id);
        if (e instanceof EntityPlayer) {
            return (EntityPlayer)e;
        }
        return null;
    }
    
    @Override
    public void func_70071_h_() {
        final double lastTickPosX = this.field_70142_S;
        final double lastTickPosY = this.field_70137_T;
        final double lastTickPosZ = this.field_70136_U;
        super.func_70071_h_();
        if (!this.field_70170_p.field_72995_K && (!this.findTarget() || this.time > 100)) {
            this.func_70106_y();
            return;
        }
        final Vector3 thisVec = Vector3.fromEntityCenter((Entity)this);
        final Vector3 oldPos = new Vector3(lastTickPosX, lastTickPosY, lastTickPosZ);
        final Vector3 diff = thisVec.subtract(oldPos);
        final Vector3 step = diff.normalize().multiply(0.05);
        final int steps = (int)(diff.mag() / step.mag());
        Vector3 particlePos = oldPos;
        Botania.proxy.setSparkleFXCorrupt(true);
        for (int i = 0; i < steps; ++i) {
            Botania.proxy.sparkleFX(particlePos.x, particlePos.y, particlePos.z, 1.0f, 0.0f, 1.0f, 0.8f, 2);
            if (this.field_70170_p.field_73012_v.nextInt(steps) <= 1) {
                Botania.proxy.sparkleFX(particlePos.x + (Math.random() - 0.5) * 0.4, particlePos.y + (Math.random() - 0.5) * 0.4, particlePos.z + (Math.random() - 0.5) * 0.4, 1.0f, 0.0f, 1.0f, 0.8f, 2);
            }
            particlePos = particlePos.add(step);
        }
        Botania.proxy.setSparkleFXCorrupt(false);
        final EntityPlayer target = this.getTargetEntity();
        if (target != null) {
            if (this.lockY == -1.0) {
                this.lockX = target.field_70165_t;
                this.lockY = target.field_70163_u;
                this.lockZ = target.field_70161_v;
            }
            final Vector3 targetVec = new Vector3(this.lockX, this.lockY, this.lockZ);
            final Vector3 diffVec = targetVec.subtract(thisVec);
            final Vector3 motionVec = diffVec.normalize().multiply(0.6);
            this.field_70159_w = motionVec.x;
            this.field_70181_x = motionVec.y;
            if (this.time < 10) {
                this.field_70181_x = Math.abs(this.field_70181_x);
            }
            this.field_70179_y = motionVec.z;
            final List<EntityPlayer> targetList = this.field_70170_p.func_72872_a((Class)EntityPlayer.class, new AxisAlignedBB(this.field_70165_t - 1.0, this.field_70163_u - 1.0, this.field_70161_v - 1.0, this.field_70165_t + 1.0, this.field_70163_u + 1.0, this.field_70161_v + 1.0));
            if (targetList.contains(target)) {
                final float amplifier = StatHandler.hasStat(target, LibAdvancements.GAIA_DEFEAT_ID) ? 1.0f : 0.7f;
                target.func_70097_a(DamageSource.field_76377_j, this.getDamage() * amplifier);
                target.func_70097_a(DamageSource.field_76377_j.func_76348_h().func_151518_m(), 0.5f);
                if (!this.field_70170_p.field_72995_K) {
                    ExtraBotanyAPI.dealTrueDamage(this.getThrower(), (EntityLivingBase)target, this.getTrueDamage() * amplifier);
                }
                if (this.getFire()) {
                    target.func_70015_d(5);
                }
                if (this.getEffect()) {
                    target.func_70690_d(new PotionEffect(MobEffects.field_82731_v, 200, 1));
                }
                final float m = 0.35f;
                for (int j = 0; j < (int)(5.0 * ConfigHandler.PARTICLE); ++j) {
                    Botania.proxy.wispFX(this.field_70165_t, this.field_70163_u + 1.0, this.field_70161_v, (float)Math.random(), (float)Math.random(), (float)Math.random(), 0.5f, (float)(Math.random() - 0.5) * m, (float)(Math.random() - 0.5) * m, (float)(Math.random() - 0.5) * m);
                }
                this.func_70106_y();
            }
        }
        ++this.time;
    }
    
    private List<EntityPlayer> getPlayersAround() {
        final BlockPos source = this.func_180425_c();
        final float range = 15.0f;
        return this.field_70170_p.func_72872_a((Class)EntityPlayer.class, new AxisAlignedBB(source.func_177958_n() + 0.5 - range, source.func_177956_o() + 0.5 - range, source.func_177952_p() + 0.5 - range, source.func_177958_n() + 0.5 + range, source.func_177956_o() + 0.5 + range, source.func_177952_p() + 0.5 + range));
    }
    
    public boolean findTarget() {
        EntityPlayer target = this.getTargetEntity();
        if (target != null && target.func_110143_aJ() > 0.0f && !target.field_70128_L && this.field_70170_p.field_72996_f.contains(target)) {
            return true;
        }
        if (target != null) {
            this.setTarget(null);
        }
        final double range = 15.0;
        final AxisAlignedBB bounds = new AxisAlignedBB(this.field_70165_t - range, this.field_70163_u - range, this.field_70161_v - range, this.field_70165_t + range, this.field_70163_u + range, this.field_70161_v + range);
        final List entities = this.field_70170_p.func_72872_a((Class)EntityPlayer.class, bounds);
        while (entities.size() > 0) {
            final Entity e = entities.get(this.field_70170_p.field_73012_v.nextInt(entities.size()));
            if (e instanceof EntityLivingBase && !e.field_70128_L) {
                target = (EntityPlayer)e;
                this.setTarget(target);
                break;
            }
            entities.remove(e);
        }
        return target != null;
    }
    
    @Override
    protected void onImpact(@Nonnull final RayTraceResult pos) {
        switch (pos.field_72313_a) {
            case BLOCK: {
                final Block block = this.field_70170_p.func_180495_p(pos.func_178782_a()).func_177230_c();
                if (block instanceof BlockBush || block instanceof BlockLeaves) {
                    return;
                }
                this.func_70106_y();
                break;
            }
            case ENTITY: {
                if (pos.field_72308_g == this.getTargetEntity()) {
                    this.func_70106_y();
                    break;
                }
                break;
            }
            default: {
                this.func_70106_y();
                break;
            }
        }
    }
    
    @Override
    public boolean isBoss(final Entity p) {
        return true;
    }
    
    public boolean func_70067_L() {
        return false;
    }
    
    public boolean func_70104_M() {
        return false;
    }
    
    public boolean func_96092_aw() {
        return false;
    }
    
    static {
        DAMAGE = EntityDataManager.func_187226_a((Class)EntitySkullMissile.class, DataSerializers.field_187193_c);
        TRUEDAMAGE = EntityDataManager.func_187226_a((Class)EntitySkullMissile.class, DataSerializers.field_187193_c);
        EFFECT = EntityDataManager.func_187226_a((Class)EntitySkullMissile.class, DataSerializers.field_187198_h);
        FIRE = EntityDataManager.func_187226_a((Class)EntitySkullMissile.class, DataSerializers.field_187198_h);
        TARGET = EntityDataManager.func_187226_a((Class)EntitySkullMissile.class, DataSerializers.field_187192_b);
    }
}
