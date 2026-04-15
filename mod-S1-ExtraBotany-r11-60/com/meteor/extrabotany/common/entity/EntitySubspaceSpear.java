// 
// Decompiled by Procyon v0.6.0
// 

package com.meteor.extrabotany.common.entity;

import net.minecraft.network.datasync.EntityDataManager;
import net.minecraft.network.datasync.DataSerializers;
import javax.annotation.Nonnull;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.util.DamageSource;
import java.util.Iterator;
import java.util.List;
import com.meteor.extrabotany.api.ExtraBotanyAPI;
import net.minecraft.entity.Entity;
import com.gamerforea.eventhelper.util.EventUtils;
import com.meteor.extrabotany.ExtraBotany;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.world.World;
import net.minecraft.network.datasync.DataParameter;
import com.meteor.extrabotany.api.entity.IBossProjectile;

public class EntitySubspaceSpear extends EntityThrowableCopy implements IBossProjectile
{
    private static final String TAG_LIVE_TICKS = "liveTicks";
    private static final String TAG_ROTATION = "rotation";
    private static final String TAG_DAMAGE = "damage";
    private static final String TAG_LIFE = "life";
    private static final String TAG_PITCH = "pitch";
    private static final DataParameter<Integer> LIVE_TICKS;
    private static final DataParameter<Float> ROTATION;
    private static final DataParameter<Float> DAMAGE;
    private static final DataParameter<Integer> LIFE;
    private static final DataParameter<Float> PITCH;
    
    public EntitySubspaceSpear(final World worldIn) {
        super(worldIn);
    }
    
    public EntitySubspaceSpear(final World world, final EntityLivingBase thrower) {
        super(world, thrower);
    }
    
    @Override
    protected void func_70088_a() {
        super.func_70088_a();
        this.func_70105_a(0.0f, 0.0f);
        this.field_70180_af.func_187214_a((DataParameter)EntitySubspaceSpear.LIVE_TICKS, (Object)0);
        this.field_70180_af.func_187214_a((DataParameter)EntitySubspaceSpear.ROTATION, (Object)0.0f);
        this.field_70180_af.func_187214_a((DataParameter)EntitySubspaceSpear.DAMAGE, (Object)0.0f);
        this.field_70180_af.func_187214_a((DataParameter)EntitySubspaceSpear.LIFE, (Object)0);
        this.field_70180_af.func_187214_a((DataParameter)EntitySubspaceSpear.PITCH, (Object)0.0f);
    }
    
    public boolean func_180427_aV() {
        return true;
    }
    
    @Override
    protected float getGravityVelocity() {
        return 0.0f;
    }
    
    @Override
    public void func_70071_h_() {
        final EntityLivingBase thrower = this.getThrower();
        if (!this.field_70170_p.field_72995_K && (thrower == null || thrower.field_70128_L)) {
            this.func_70106_y();
            return;
        }
        final EntityLivingBase player = thrower;
        if (!this.field_70170_p.field_72995_K) {
            final AxisAlignedBB axis = new AxisAlignedBB(this.field_70165_t - 1.0, this.field_70163_u - 0.44999998807907104, this.field_70161_v - 1.0, this.field_70142_S + 1.0, this.field_70137_T + 0.44999998807907104, this.field_70136_U + 1.0);
            final List<EntityLivingBase> entities = this.field_70170_p.func_72872_a((Class)EntityLivingBase.class, axis);
            for (final EntityLivingBase living : entities) {
                if (living == thrower) {
                    continue;
                }
                if (thrower instanceof EntityPlayer && ExtraBotany.isTableclothServer && EventUtils.cantAttack((EntityPlayer)thrower, (Entity)living)) {
                    continue;
                }
                if (living.field_70172_ad != 0) {
                    continue;
                }
                ExtraBotanyAPI.dealTrueDamage(this.getThrower(), living, this.getDamage() * 0.4f);
                attackedFrom(living, player, (int)(this.getDamage() * 1.5f));
            }
        }
        super.func_70071_h_();
        if (this.field_70173_aa > this.getLife()) {
            this.func_70106_y();
        }
    }
    
    public static void attackedFrom(final EntityLivingBase target, final EntityLivingBase player, final int i) {
        if (player != null && player instanceof EntityPlayer) {
            target.func_70097_a(DamageSource.func_76365_a((EntityPlayer)player), (float)i);
        }
        else {
            target.func_70097_a(DamageSource.func_76358_a(player), (float)i);
        }
    }
    
    @Override
    protected void onImpact(final RayTraceResult pos) {
        final EntityLivingBase thrower = this.getThrower();
        if (pos.field_72308_g == null || pos.field_72308_g != thrower) {}
    }
    
    @Override
    public void func_70014_b(@Nonnull final NBTTagCompound cmp) {
        super.func_70014_b(cmp);
        cmp.func_74768_a("liveTicks", this.getLiveTicks());
        cmp.func_74776_a("rotation", this.getRotation());
        cmp.func_74768_a("life", this.getLife());
        cmp.func_74776_a("damage", this.getDamage());
        cmp.func_74776_a("pitch", this.getPitch());
    }
    
    @Override
    public void func_70037_a(@Nonnull final NBTTagCompound cmp) {
        super.func_70037_a(cmp);
        this.setLiveTicks(cmp.func_74762_e("liveTicks"));
        this.setRotation(cmp.func_74760_g("rotation"));
        this.setLife(cmp.func_74762_e("life"));
        this.setDamage(cmp.func_74760_g("damage"));
        this.setPitch(cmp.func_74760_g("pitch"));
    }
    
    public int getLiveTicks() {
        return (int)this.field_70180_af.func_187225_a((DataParameter)EntitySubspaceSpear.LIVE_TICKS);
    }
    
    public void setLiveTicks(final int ticks) {
        this.field_70180_af.func_187227_b((DataParameter)EntitySubspaceSpear.LIVE_TICKS, (Object)ticks);
    }
    
    public float getRotation() {
        return (float)this.field_70180_af.func_187225_a((DataParameter)EntitySubspaceSpear.ROTATION);
    }
    
    public void setRotation(final float rot) {
        this.field_70180_af.func_187227_b((DataParameter)EntitySubspaceSpear.ROTATION, (Object)rot);
    }
    
    public float getPitch() {
        return (float)this.field_70180_af.func_187225_a((DataParameter)EntitySubspaceSpear.PITCH);
    }
    
    public void setPitch(final float rot) {
        this.field_70180_af.func_187227_b((DataParameter)EntitySubspaceSpear.PITCH, (Object)rot);
    }
    
    public int getLife() {
        return (int)this.field_70180_af.func_187225_a((DataParameter)EntitySubspaceSpear.LIFE);
    }
    
    public void setLife(final int delay) {
        this.field_70180_af.func_187227_b((DataParameter)EntitySubspaceSpear.LIFE, (Object)delay);
    }
    
    public float getDamage() {
        return (float)this.field_70180_af.func_187225_a((DataParameter)EntitySubspaceSpear.DAMAGE);
    }
    
    public void setDamage(final float delay) {
        this.field_70180_af.func_187227_b((DataParameter)EntitySubspaceSpear.DAMAGE, (Object)delay);
    }
    
    @Override
    public boolean isBoss(final Entity p) {
        return this.getLiveTicks() > 0;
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
        LIVE_TICKS = EntityDataManager.func_187226_a((Class)EntitySubspaceSpear.class, DataSerializers.field_187192_b);
        ROTATION = EntityDataManager.func_187226_a((Class)EntitySubspaceSpear.class, DataSerializers.field_187193_c);
        DAMAGE = EntityDataManager.func_187226_a((Class)EntitySubspaceSpear.class, DataSerializers.field_187193_c);
        LIFE = EntityDataManager.func_187226_a((Class)EntitySubspaceSpear.class, DataSerializers.field_187192_b);
        PITCH = EntityDataManager.func_187226_a((Class)EntitySubspaceSpear.class, DataSerializers.field_187193_c);
    }
}
