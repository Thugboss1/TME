// 
// Decompiled by Procyon v0.6.0
// 

package com.meteor.extrabotany.common.entity;

import net.minecraft.network.datasync.EntityDataManager;
import net.minecraft.network.datasync.DataSerializers;
import java.util.Iterator;
import java.util.List;
import vazkii.botania.common.Botania;
import net.minecraft.entity.monster.IMob;
import net.minecraft.util.math.AxisAlignedBB;
import javax.annotation.Nonnull;
import net.minecraft.util.DamageSource;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.world.World;
import net.minecraft.network.datasync.DataParameter;
import net.minecraft.potion.PotionEffect;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.EntityFlying;

public class EntityPetPixie extends EntityFlying
{
    private EntityLivingBase summoner;
    private float damage;
    private PotionEffect effect;
    private static final DataParameter<Integer> TYPE;
    
    public EntityPetPixie(final World world) {
        super(world);
        this.summoner = null;
        this.damage = 0.0f;
        this.effect = null;
        this.func_70105_a(0.0f, 0.0f);
    }
    
    protected void func_70088_a() {
        super.func_70088_a();
        this.field_70180_af.func_187214_a((DataParameter)EntityPetPixie.TYPE, (Object)0);
    }
    
    public void setType(final int type) {
        this.field_70180_af.func_187227_b((DataParameter)EntityPetPixie.TYPE, (Object)type);
    }
    
    public int getType() {
        return (int)this.field_70180_af.func_187225_a((DataParameter)EntityPetPixie.TYPE);
    }
    
    protected void func_110147_ax() {
        super.func_110147_ax();
        this.func_110148_a(SharedMonsterAttributes.field_111267_a).func_111128_a(16.0);
    }
    
    public void setProps(final EntityLivingBase summoner, final float damage) {
        this.summoner = summoner;
        this.damage = damage;
    }
    
    public void setApplyPotionEffect(final PotionEffect effect) {
        this.effect = effect;
    }
    
    protected void func_70619_bc() {
        final EntityLivingBase target = this.func_70638_az();
        if (target != null) {
            final double d0 = target.field_70165_t + target.field_70130_N / 2.0f - this.field_70165_t;
            final double d2 = target.field_70163_u + target.field_70131_O / 2.0f - this.field_70163_u;
            final double d3 = target.field_70161_v + target.field_70130_N / 2.0f - this.field_70161_v;
            final double d4 = d0 * d0 + d2 * d2 + d3 * d3;
            final float mod = 0.75f;
            this.field_70159_w += d0 / d4 * mod;
            this.field_70181_x += d2 / d4 * mod;
            this.field_70179_y += d3 / d4 * mod;
            if (Math.sqrt(d4) < 3.0) {
                if (this.summoner != null) {
                    if (this.summoner instanceof EntityPlayer) {
                        target.func_70097_a(DamageSource.func_76365_a((EntityPlayer)this.summoner), this.damage);
                    }
                    else {
                        target.func_70097_a(DamageSource.func_76358_a(this.summoner), this.damage);
                    }
                }
                else {
                    target.func_70097_a(DamageSource.func_76358_a((EntityLivingBase)this), this.damage);
                }
                if (this.effect != null && !(target instanceof EntityPlayer)) {
                    target.func_70690_d(this.effect);
                }
            }
        }
        final float n = -(float)Math.atan2(this.field_70159_w, this.field_70179_y) * 180.0f / 3.1415927f;
        this.field_70177_z = n;
        this.field_70761_aq = n;
    }
    
    public boolean func_70097_a(@Nonnull final DamageSource par1DamageSource, final float par2) {
        return par1DamageSource != DamageSource.field_76368_d && par1DamageSource.func_76346_g() != this.summoner && super.func_70097_a(par1DamageSource, par2 / 5.0f);
    }
    
    public void func_70030_z() {
        super.func_70030_z();
        if (!this.field_70170_p.field_72995_K && this.field_70173_aa > 1000) {
            this.func_70106_y();
        }
        final int RANGE = 24;
        if (this.summoner != null && this.summoner.func_110144_aD() != null && this.summoner.func_110144_aD().func_70089_S()) {
            this.func_70624_b(this.summoner.func_110144_aD());
        }
        final List<EntityLivingBase> livings = this.field_70170_p.func_72872_a((Class)EntityLivingBase.class, new AxisAlignedBB(this.func_180425_c().func_177982_a(-RANGE, -RANGE, -RANGE), this.func_180425_c().func_177982_a(RANGE + 1, RANGE + 1, RANGE + 1)));
        if (livings.size() > 1 && ((this.func_70638_az() != null && this.func_70638_az().field_70128_L) || this.func_70638_az() == null)) {
            for (final EntityLivingBase living : livings) {
                if (living == this.summoner) {
                    continue;
                }
                if (living instanceof IMob) {
                    this.func_70624_b(living);
                    break;
                }
                break;
            }
        }
        if (this.field_70170_p.field_72995_K) {
            Botania.proxy.sparkleFX(this.field_70165_t, this.field_70163_u, this.field_70161_v, 0.08f, 1.0f, 0.08f, 3.0f, 2);
            Botania.proxy.sparkleFX(this.field_70165_t + (Math.random() - 0.5) * 0.25, this.field_70163_u + 0.5 + (Math.random() - 0.5) * 0.25, this.field_70161_v + (Math.random() - 0.5) * 0.25, 0.08f, 1.0f, 0.08f, 0.01f + (float)Math.random() * 0.25f, 20);
        }
    }
    
    public void func_70106_y() {
        if (this.field_70170_p != null && this.field_70170_p.field_72995_K) {
            for (int i = 0; i < 12; ++i) {
                Botania.proxy.sparkleFX(this.field_70165_t + (Math.random() - 0.5) * 0.25, this.field_70163_u + 0.5 + (Math.random() - 0.5) * 0.25, this.field_70161_v + (Math.random() - 0.5) * 0.25, 0.08f, 1.0f, 0.08f, 1.0f + (float)Math.random() * 0.25f, 5);
            }
        }
        super.func_70106_y();
    }
    
    protected boolean func_70692_ba() {
        return false;
    }
    
    public boolean func_184652_a(final EntityPlayer player) {
        return false;
    }
    
    static {
        TYPE = EntityDataManager.func_187226_a((Class)EntityPetPixie.class, DataSerializers.field_187192_b);
    }
}
