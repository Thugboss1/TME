// 
// Decompiled by Procyon v0.6.0
// 

package com.meteor.extrabotany.common.entity;

import net.minecraft.network.datasync.EntityDataManager;
import net.minecraft.network.datasync.DataSerializers;
import javax.annotation.Nonnull;
import net.minecraft.nbt.NBTTagCompound;
import java.util.Iterator;
import java.util.List;
import vazkii.botania.common.Botania;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.potion.PotionEffect;
import net.minecraft.init.MobEffects;
import net.minecraft.util.DamageSource;
import net.minecraft.util.math.AxisAlignedBB;
import vazkii.botania.common.core.helper.Vector3;
import net.minecraft.entity.Entity;
import vazkii.botania.common.item.equipment.tool.ToolCommons;
import net.minecraft.util.SoundCategory;
import vazkii.botania.common.core.handler.ModSounds;
import com.meteor.extrabotany.common.item.equipment.tool.ItemKingGarden;
import vazkii.botania.common.core.helper.PlayerHelper;
import com.meteor.extrabotany.common.item.ModItems;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.world.World;
import net.minecraft.network.datasync.DataParameter;

public class EntityFlowerWeapon extends EntityThrowableCopy
{
    private static final String TAG_CHARGING = "charging";
    private static final String TAG_VARIETY = "variety";
    private static final String TAG_CHARGE_TICKS = "chargeTicks";
    private static final String TAG_LIVE_TICKS = "liveTicks";
    private static final String TAG_DELAY = "delay";
    private static final String TAG_ROTATION = "rotation";
    private static final DataParameter<Boolean> CHARGING;
    private static final DataParameter<Integer> VARIETY;
    private static final DataParameter<Integer> CHARGE_TICKS;
    private static final DataParameter<Integer> LIVE_TICKS;
    private static final DataParameter<Integer> DELAY;
    private static final DataParameter<Float> ROTATION;
    
    public EntityFlowerWeapon(final World world) {
        super(world);
    }
    
    public EntityFlowerWeapon(final World world, final EntityLivingBase thrower) {
        super(world, thrower);
    }
    
    @Override
    protected void func_70088_a() {
        super.func_70088_a();
        this.func_70105_a(0.0f, 0.0f);
        this.field_70180_af.func_187214_a((DataParameter)EntityFlowerWeapon.CHARGING, (Object)false);
        this.field_70180_af.func_187214_a((DataParameter)EntityFlowerWeapon.VARIETY, (Object)0);
        this.field_70180_af.func_187214_a((DataParameter)EntityFlowerWeapon.CHARGE_TICKS, (Object)0);
        this.field_70180_af.func_187214_a((DataParameter)EntityFlowerWeapon.LIVE_TICKS, (Object)0);
        this.field_70180_af.func_187214_a((DataParameter)EntityFlowerWeapon.DELAY, (Object)0);
        this.field_70180_af.func_187214_a((DataParameter)EntityFlowerWeapon.ROTATION, (Object)0.0f);
    }
    
    public boolean func_180427_aV() {
        return true;
    }
    
    @Override
    public void func_70071_h_() {
        final EntityLivingBase thrower = this.getThrower();
        if (!this.field_70170_p.field_72995_K && (thrower == null || !(thrower instanceof EntityPlayer) || thrower.field_70128_L)) {
            this.func_70106_y();
            return;
        }
        final EntityPlayer player = (EntityPlayer)thrower;
        boolean charging = this.isCharging();
        if (!this.field_70170_p.field_72995_K) {
            final ItemStack stack = (player == null) ? ItemStack.field_190927_a : PlayerHelper.getFirstHeldItem(player, ModItems.kinggarden);
            final boolean newCharging = !stack.func_190926_b() && ItemKingGarden.isCharging(stack);
            if (charging != newCharging) {
                this.setCharging(newCharging);
                charging = newCharging;
            }
        }
        double x = this.field_70159_w;
        double y = this.field_70181_x;
        double z = this.field_70179_y;
        final int liveTime = this.getLiveTicks();
        final int delay = this.getDelay();
        charging &= (liveTime == 0);
        if (charging) {
            this.field_70159_w = 0.0;
            this.field_70181_x = 0.0;
            this.field_70179_y = 0.0;
            final int chargeTime = this.getChargeTicks();
            this.setChargeTicks(chargeTime + 1);
            if (this.field_70170_p.field_73012_v.nextInt(20) == 0) {
                this.field_70170_p.func_184148_a((EntityPlayer)null, this.field_70165_t, this.field_70163_u, this.field_70161_v, ModSounds.babylonSpawn, SoundCategory.PLAYERS, 0.1f, 1.0f + this.field_70170_p.field_73012_v.nextFloat() * 3.0f);
            }
        }
        else {
            if (liveTime < delay) {
                this.field_70159_w = 0.0;
                this.field_70181_x = 0.0;
                this.field_70179_y = 0.0;
            }
            else if (liveTime == delay && player != null) {
                final RayTraceResult lookat = ToolCommons.raytraceFromEntity(this.field_70170_p, (Entity)player, true, 64.0);
                Vector3 playerLook;
                if (lookat == null) {
                    playerLook = new Vector3(player.func_70040_Z()).multiply(64.0).add(Vector3.fromEntity((Entity)player));
                }
                else {
                    playerLook = new Vector3(lookat.func_178782_a().func_177958_n() + 0.5, lookat.func_178782_a().func_177956_o() + 0.5, lookat.func_178782_a().func_177952_p() + 0.5);
                }
                final Vector3 thisVec = Vector3.fromEntityCenter((Entity)this);
                final Vector3 motionVec = playerLook.subtract(thisVec).normalize().multiply(2.0);
                x = motionVec.x;
                y = motionVec.y;
                z = motionVec.z;
                this.field_70170_p.func_184148_a((EntityPlayer)null, this.field_70165_t, this.field_70163_u, this.field_70161_v, ModSounds.babylonAttack, SoundCategory.PLAYERS, 1.4f, 0.1f + this.field_70170_p.field_73012_v.nextFloat() * 3.0f);
            }
            this.setLiveTicks(liveTime + 1);
            if (!this.field_70170_p.field_72995_K) {
                final AxisAlignedBB axis = new AxisAlignedBB(this.field_70165_t, this.field_70163_u, this.field_70161_v, this.field_70142_S, this.field_70137_T, this.field_70136_U).func_186662_g(2.0);
                final List<EntityLivingBase> entities = this.field_70170_p.func_72872_a((Class)EntityLivingBase.class, axis);
                for (final EntityLivingBase living : entities) {
                    if (living == thrower) {
                        continue;
                    }
                    if (living.field_70172_ad == 0) {
                        switch (this.getVariety()) {
                            case 0: {
                                living.func_70097_a(DamageSource.field_76376_m, 9.0f);
                                break;
                            }
                            case 1: {
                                attackedFrom(living, player, 7);
                                living.func_70015_d(5);
                                break;
                            }
                            case 2: {
                                attackedFrom(living, player, 7);
                                living.func_70690_d(new PotionEffect(MobEffects.field_76440_q, 200, 1));
                                break;
                            }
                            case 3: {
                                living.func_70097_a(DamageSource.field_76376_m, 8.0f);
                                living.func_70690_d(new PotionEffect(MobEffects.field_76431_k, 200, 1));
                                break;
                            }
                            case 4: {
                                attackedFrom(living, player, 12);
                                break;
                            }
                            case 5: {
                                attackedFrom(living, player, 5);
                                break;
                            }
                            case 6: {
                                attackedFrom(living, player, 7);
                                living.func_70690_d(new PotionEffect(MobEffects.field_82731_v, 200, 0));
                                break;
                            }
                            case 7: {
                                attackedFrom(living, player, 7);
                                living.func_70690_d(new PotionEffect(MobEffects.field_76421_d, 200, 1));
                                break;
                            }
                            case 8: {
                                living.func_70097_a(DamageSource.field_76371_c, 10.0f);
                                break;
                            }
                            case 9: {
                                living.func_70097_a(DamageSource.field_76376_m, 6.0f);
                                living.func_70690_d(new PotionEffect(MobEffects.field_189112_A, 200, 1));
                                break;
                            }
                            case 10: {
                                attackedFrom(living, player, 6);
                                living.func_70690_d(new PotionEffect(MobEffects.field_76436_u, 200, 1));
                                break;
                            }
                            case 11: {
                                attackedFrom(living, player, 8);
                                living.func_70690_d(new PotionEffect(MobEffects.field_76437_t, 200, 1));
                                break;
                            }
                            case 12: {
                                attackedFrom(living, player, 9);
                                break;
                            }
                            case 13: {
                                living.func_70097_a(DamageSource.field_76376_m, 5.0f);
                                player.func_70690_d(new PotionEffect(MobEffects.field_76420_g, 200, 1));
                                break;
                            }
                            case 14: {
                                living.func_70097_a(DamageSource.field_76376_m, 5.0f);
                                player.func_70690_d(new PotionEffect(MobEffects.field_76444_x, 200, 1));
                                break;
                            }
                            case 15: {
                                attackedFrom(living, player, 8);
                                player.func_70690_d(new PotionEffect(MobEffects.field_76430_j, 200, 1));
                                break;
                            }
                            case 16: {
                                attackedFrom(living, player, 8);
                                player.func_70690_d(new PotionEffect(MobEffects.field_76424_c, 200, 1));
                                break;
                            }
                        }
                        this.onImpact(new RayTraceResult((Entity)living));
                        return;
                    }
                }
            }
        }
        super.func_70071_h_();
        this.field_70159_w = x;
        this.field_70181_x = y;
        this.field_70179_y = z;
        if (liveTime > delay) {
            Botania.proxy.wispFX(this.field_70165_t, this.field_70163_u, this.field_70161_v, 0.0f, 1.0f, 0.0f, 0.3f, 0.0f);
        }
        if (liveTime > 200 + delay) {
            this.func_70106_y();
        }
    }
    
    public static void attackedFrom(final EntityLivingBase target, final EntityPlayer player, final int i) {
        if (player != null) {
            target.func_70097_a(DamageSource.func_76365_a(player), (float)i);
        }
        else {
            target.func_70097_a(DamageSource.field_76377_j, (float)i);
        }
    }
    
    @Override
    protected void onImpact(final RayTraceResult pos) {
        final EntityLivingBase thrower = this.getThrower();
        if (pos.field_72308_g == null || pos.field_72308_g != thrower) {
            if (this.getVariety() == 5) {
                this.field_70170_p.func_72876_a((Entity)this, this.field_70165_t, this.field_70163_u, this.field_70161_v, 2.0f, false);
            }
            this.func_70106_y();
        }
    }
    
    @Override
    public void func_70014_b(@Nonnull final NBTTagCompound cmp) {
        super.func_70014_b(cmp);
        cmp.func_74757_a("charging", this.isCharging());
        cmp.func_74768_a("variety", this.getVariety());
        cmp.func_74768_a("chargeTicks", this.getChargeTicks());
        cmp.func_74768_a("liveTicks", this.getLiveTicks());
        cmp.func_74768_a("delay", this.getDelay());
        cmp.func_74776_a("rotation", this.getRotation());
    }
    
    @Override
    public void func_70037_a(@Nonnull final NBTTagCompound cmp) {
        super.func_70037_a(cmp);
        this.setCharging(cmp.func_74767_n("charging"));
        this.setVariety(cmp.func_74762_e("variety"));
        this.setChargeTicks(cmp.func_74762_e("chargeTicks"));
        this.setLiveTicks(cmp.func_74762_e("liveTicks"));
        this.setDelay(cmp.func_74762_e("delay"));
        this.setRotation(cmp.func_74760_g("rotation"));
    }
    
    public boolean isCharging() {
        return (boolean)this.field_70180_af.func_187225_a((DataParameter)EntityFlowerWeapon.CHARGING);
    }
    
    public void setCharging(final boolean charging) {
        this.field_70180_af.func_187227_b((DataParameter)EntityFlowerWeapon.CHARGING, (Object)charging);
    }
    
    public int getVariety() {
        return (int)this.field_70180_af.func_187225_a((DataParameter)EntityFlowerWeapon.VARIETY);
    }
    
    public void setVariety(final int var) {
        this.field_70180_af.func_187227_b((DataParameter)EntityFlowerWeapon.VARIETY, (Object)var);
    }
    
    public int getChargeTicks() {
        return (int)this.field_70180_af.func_187225_a((DataParameter)EntityFlowerWeapon.CHARGE_TICKS);
    }
    
    public void setChargeTicks(final int ticks) {
        this.field_70180_af.func_187227_b((DataParameter)EntityFlowerWeapon.CHARGE_TICKS, (Object)ticks);
    }
    
    public int getLiveTicks() {
        return (int)this.field_70180_af.func_187225_a((DataParameter)EntityFlowerWeapon.LIVE_TICKS);
    }
    
    public void setLiveTicks(final int ticks) {
        this.field_70180_af.func_187227_b((DataParameter)EntityFlowerWeapon.LIVE_TICKS, (Object)ticks);
    }
    
    public int getDelay() {
        return (int)this.field_70180_af.func_187225_a((DataParameter)EntityFlowerWeapon.DELAY);
    }
    
    public void setDelay(final int delay) {
        this.field_70180_af.func_187227_b((DataParameter)EntityFlowerWeapon.DELAY, (Object)delay);
    }
    
    public float getRotation() {
        return (float)this.field_70180_af.func_187225_a((DataParameter)EntityFlowerWeapon.ROTATION);
    }
    
    public void setRotation(final float rot) {
        this.field_70180_af.func_187227_b((DataParameter)EntityFlowerWeapon.ROTATION, (Object)rot);
    }
    
    static {
        CHARGING = EntityDataManager.func_187226_a((Class)EntityFlowerWeapon.class, DataSerializers.field_187198_h);
        VARIETY = EntityDataManager.func_187226_a((Class)EntityFlowerWeapon.class, DataSerializers.field_187192_b);
        CHARGE_TICKS = EntityDataManager.func_187226_a((Class)EntityFlowerWeapon.class, DataSerializers.field_187192_b);
        LIVE_TICKS = EntityDataManager.func_187226_a((Class)EntityFlowerWeapon.class, DataSerializers.field_187192_b);
        DELAY = EntityDataManager.func_187226_a((Class)EntityFlowerWeapon.class, DataSerializers.field_187192_b);
        ROTATION = EntityDataManager.func_187226_a((Class)EntityFlowerWeapon.class, DataSerializers.field_187193_c);
    }
}
