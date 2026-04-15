// 
// Decompiled by Procyon v0.6.0
// 

package com.meteor.extrabotany.common.entity;

import net.minecraft.network.datasync.EntityDataManager;
import net.minecraft.network.datasync.DataSerializers;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.math.RayTraceResult;
import vazkii.botania.api.brew.Brew;
import net.minecraft.util.math.BlockPos;
import net.minecraft.entity.Entity;
import net.minecraft.potion.PotionEffect;
import net.minecraft.util.DamageSource;
import vazkii.botania.api.brew.IBrewItem;
import java.util.Iterator;
import java.util.List;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.entity.player.EntityPlayer;
import com.meteor.extrabotany.common.item.ModItems;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;
import net.minecraft.network.datasync.DataParameter;

public class EntitySplashGrenade extends EntityThrowableCopy
{
    private static final String TAG_EFFECT = "effect";
    private static final DataParameter<ItemStack> ITEM;
    
    public EntitySplashGrenade(final World world) {
        super(world);
    }
    
    public EntitySplashGrenade(final World world, final EntityLivingBase thrower) {
        super(world, thrower);
    }
    
    public float getGravityVelocity() {
        return 0.04f;
    }
    
    @Override
    protected void func_70088_a() {
        super.func_70088_a();
        this.field_70180_af.func_187214_a((DataParameter)EntitySplashGrenade.ITEM, (Object)new ItemStack(ModItems.infinitewine));
    }
    
    @Override
    public void func_70071_h_() {
        final EntityLivingBase thrower = this.getThrower();
        if (!this.field_70170_p.field_72995_K && (thrower == null || !(thrower instanceof EntityPlayer) || thrower.field_70128_L)) {
            this.func_70106_y();
            return;
        }
        final EntityPlayer player = (EntityPlayer)thrower;
        if (!this.field_70170_p.field_72995_K) {
            final AxisAlignedBB axis = new AxisAlignedBB(this.field_70165_t - 0.20000000298023224, this.field_70163_u - 0.20000000298023224, this.field_70161_v - 0.20000000298023224, this.field_70142_S + 0.20000000298023224, this.field_70137_T + 0.20000000298023224, this.field_70136_U + 0.20000000298023224);
            final List<EntityLivingBase> entities = this.field_70170_p.func_72872_a((Class)EntityLivingBase.class, axis);
            for (final EntityLivingBase living : entities) {
                if (living == thrower) {
                    continue;
                }
                this.onImpact();
                break;
            }
            if (this.field_70132_H) {
                this.onImpact();
            }
        }
        super.func_70071_h_();
    }
    
    public void onImpact() {
        if (this.getPotion().func_77973_b() instanceof IBrewItem) {
            final IBrewItem bi = (IBrewItem)this.getPotion().func_77973_b();
            final Brew brew = bi.getBrew(this.getPotion());
            final double range = 5.0;
            final AxisAlignedBB bounds = new AxisAlignedBB(this.field_70165_t - range, this.field_70163_u - range, this.field_70161_v - range, this.field_70165_t + range, this.field_70163_u + range, this.field_70161_v + range);
            final List<EntityLivingBase> entitiess = this.field_70170_p.func_72872_a((Class)EntityLivingBase.class, bounds);
            for (final EntityLivingBase living2 : entitiess) {
                if (!(living2 instanceof EntityPlayer)) {
                    living2.func_70097_a(DamageSource.field_76376_m, 10.0f);
                }
                for (final PotionEffect effect : brew.getPotionEffects(this.getPotion())) {
                    final PotionEffect newEffect = new PotionEffect(effect.func_188419_a(), (int)(effect.func_76459_b() * 0.6f), effect.func_76458_c(), true, true);
                    if (!(living2 instanceof EntityPlayer) && effect.func_188419_a().func_76398_f()) {
                        if (effect.func_188419_a().func_76403_b()) {
                            effect.func_188419_a().func_180793_a((Entity)living2, (Entity)living2, living2, newEffect.func_76458_c(), 1.0);
                        }
                        else {
                            living2.func_70690_d(newEffect);
                        }
                    }
                    else if (living2 instanceof EntityPlayer && !effect.func_188419_a().func_76398_f()) {
                        if (effect.func_188419_a().func_76403_b()) {
                            effect.func_188419_a().func_180793_a((Entity)living2, (Entity)living2, living2, newEffect.func_76458_c(), 1.0);
                        }
                        else {
                            living2.func_70690_d(newEffect);
                        }
                    }
                    final int i = effect.func_188419_a().func_76403_b() ? 2007 : 2002;
                    this.field_70170_p.func_175718_b(i, new BlockPos((Entity)this), brew.getColor(this.getPotion()));
                }
            }
        }
        this.func_70106_y();
    }
    
    @Override
    protected void onImpact(final RayTraceResult result) {
        if (result.field_72308_g != null) {
            result.field_72308_g.func_70097_a(DamageSource.func_76356_a((Entity)this, (Entity)this.getThrower()), 5.0f);
        }
        if (!this.field_70170_p.field_72995_K) {
            this.onImpact();
        }
    }
    
    public void setItem(final ItemStack stack) {
        this.func_184212_Q().func_187227_b((DataParameter)EntitySplashGrenade.ITEM, (Object)stack);
        this.func_184212_Q().func_187217_b((DataParameter)EntitySplashGrenade.ITEM);
    }
    
    public ItemStack getPotion() {
        final ItemStack itemstack = (ItemStack)this.func_184212_Q().func_187225_a((DataParameter)EntitySplashGrenade.ITEM);
        return itemstack;
    }
    
    @Override
    public void func_70014_b(final NBTTagCompound cmp) {
        super.func_70014_b(cmp);
        final ItemStack itemstack = this.getPotion();
        if (!itemstack.func_190926_b()) {
            cmp.func_74782_a("Potion", (NBTBase)itemstack.func_77955_b(new NBTTagCompound()));
        }
    }
    
    @Override
    public void func_70037_a(final NBTTagCompound cmp) {
        super.func_70037_a(cmp);
        final ItemStack itemstack = new ItemStack(cmp.func_74775_l("Potion"));
        if (itemstack.func_190926_b()) {
            this.func_70106_y();
        }
        else {
            this.setItem(itemstack);
        }
    }
    
    static {
        ITEM = EntityDataManager.func_187226_a((Class)EntitySplashGrenade.class, DataSerializers.field_187196_f);
    }
}
