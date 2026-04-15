// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.entity.converted;

import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.math.MathHelper;
import java.util.Random;
import net.minecraft.entity.SharedMonsterAttributes;
import de.teamlapen.vampirism.config.Balance;
import net.minecraft.entity.ai.EntityAINearestAttackableTarget;
import net.minecraft.entity.ai.EntityAIHurtByTarget;
import net.minecraft.entity.ai.EntityAIRestrictSun;
import net.minecraft.entity.ai.EntityAIBase;
import com.google.common.base.Predicate;
import net.minecraft.entity.ai.EntityAIAvoidEntity;
import de.teamlapen.vampirism.api.entity.factions.IFaction;
import de.teamlapen.vampirism.entity.EntitySoulOrb;
import net.minecraft.item.ItemStack;
import de.teamlapen.vampirism.api.items.IVampireFinisher;
import net.minecraft.entity.player.EntityPlayer;
import de.teamlapen.vampirism.entity.EntityCrossbowArrow;
import net.minecraft.util.DamageSource;
import de.teamlapen.vampirism.api.entity.vampire.IVampire;
import de.teamlapen.vampirism.entity.DamageHandler;
import de.teamlapen.vampirism.core.ModPotions;
import net.minecraft.entity.Entity;
import de.teamlapen.vampirism.util.Helper;
import net.minecraft.potion.PotionEffect;
import net.minecraft.init.MobEffects;
import de.teamlapen.vampirism.api.VampirismAPI;
import de.teamlapen.vampirism.api.entity.convertible.IConvertingHandler;
import net.minecraft.entity.EntityCreature;
import net.minecraft.entity.EnumCreatureType;
import de.teamlapen.lib.lib.util.UtilLib;
import net.minecraft.entity.EntityLivingBase;
import de.teamlapen.vampirism.api.VReference;
import net.minecraft.entity.EnumCreatureAttribute;
import net.minecraft.world.World;
import de.teamlapen.vampirism.api.EnumStrength;
import de.teamlapen.vampirism.api.entity.convertible.IConvertedCreature;
import net.minecraft.entity.passive.EntityHorse;

public class EntityConvertedHorse extends EntityHorse implements IConvertedCreature<EntityHorse>
{
    private EnumStrength garlicCache;
    private EntityHorse entityCreature;
    private boolean sundamageCache;
    private boolean dropSoul;
    protected boolean vulnerableToFire;
    
    public EntityConvertedHorse(final World world) {
        super(world);
        this.garlicCache = EnumStrength.NONE;
        this.dropSoul = false;
        this.vulnerableToFire = true;
    }
    
    public EnumCreatureAttribute func_70668_bt() {
        return VReference.VAMPIRE_CREATURE_ATTRIBUTE;
    }
    
    public float func_70047_e() {
        return this.field_70131_O * 0.875f;
    }
    
    public EntityLivingBase getRepresentingEntity() {
        return (EntityLivingBase)this;
    }
    
    public String func_70005_c_() {
        return UtilLib.translate("entity.vampirism.vampire.name") + " " + UtilLib.translate("entity.Horse.name");
    }
    
    public boolean isCreatureType(final EnumCreatureType type, final boolean forSpawnCount) {
        return forSpawnCount || super.isCreatureType(type, forSpawnCount);
    }
    
    protected void func_70628_a(final boolean wasRecentlyHit, final int lootingModifier) {
        this.getConvertedHelper().dropConvertedItems((EntityCreature)this, (EntityCreature)this.entityCreature, wasRecentlyHit, lootingModifier);
    }
    
    protected IConvertingHandler.IDefaultHelper getConvertedHelper() {
        final IConvertingHandler handler = VampirismAPI.entityRegistry().getEntry((EntityCreature)this.entityCreature).convertingHandler;
        if (handler instanceof ConvertingHandler) {
            return ((ConvertingHandler)handler).getHelper();
        }
        return null;
    }
    
    protected boolean func_70692_ba() {
        return !this.func_110248_bS();
    }
    
    public boolean doesResistGarlic(final EnumStrength strength) {
        return !strength.isStrongerThan(EnumStrength.NONE);
    }
    
    public void drinkBlood(final int amt, final float saturationMod, final boolean useRemaining) {
        this.func_70690_d(new PotionEffect(MobEffects.field_76428_l, amt * 20));
    }
    
    public EnumStrength isGettingGarlicDamage(final boolean forceRefresh) {
        if (forceRefresh) {
            this.garlicCache = Helper.getGarlicStrength((Entity)this);
        }
        return this.garlicCache;
    }
    
    public boolean isGettingSundamage(final boolean forceRefresh) {
        if (!forceRefresh) {
            return this.sundamageCache;
        }
        return this.sundamageCache = Helper.gettingSundamge((EntityLivingBase)this);
    }
    
    public boolean isIgnoringSundamage() {
        return this.func_70644_a(ModPotions.sunscreen);
    }
    
    public boolean useBlood(final int amt, final boolean allowPartial) {
        this.func_70690_d(new PotionEffect(MobEffects.field_76437_t, amt * 20));
        return true;
    }
    
    public boolean wantsBlood() {
        return false;
    }
    
    public void func_70636_d() {
        if (this.field_70173_aa % 40 == 1) {
            this.isGettingGarlicDamage(true);
        }
        if (this.field_70173_aa % 8 == 2) {
            this.isGettingSundamage(true);
        }
        if (!this.field_70170_p.field_72995_K) {
            if (this.isGettingSundamage() && this.field_70173_aa % 40 == 11) {
                final double dmg = this.func_110148_a(VReference.sunDamage).func_111126_e();
                if (dmg > 0.0) {
                    this.func_70097_a(VReference.SUNDAMAGE, (float)dmg);
                }
            }
            if (this.isGettingGarlicDamage() != EnumStrength.NONE) {
                DamageHandler.affectVampireGarlicAmbient(this, this.isGettingGarlicDamage(), this.field_70173_aa);
            }
            if (this.func_70089_S() && this.func_70090_H()) {
                this.func_70050_g(300);
                if (this.field_70173_aa % 16 == 4) {
                    this.func_70690_d(new PotionEffect(MobEffects.field_76437_t, 80, 0));
                }
            }
        }
        super.func_70636_d();
    }
    
    public void func_70645_a(final DamageSource cause) {
        super.func_70645_a(cause);
        if (cause.func_76364_f() instanceof EntityCrossbowArrow && Helper.isHunter(cause.func_76346_g())) {
            this.dropSoul = true;
        }
        else if (cause.func_76364_f() instanceof EntityPlayer && Helper.isHunter(cause.func_76364_f())) {
            final ItemStack weapon = ((EntityPlayer)cause.func_76364_f()).func_184614_ca();
            if (!weapon.func_190926_b() && weapon.func_77973_b() instanceof IVampireFinisher) {
                this.dropSoul = true;
            }
        }
        else {
            this.dropSoul = false;
        }
    }
    
    protected void func_70609_aI() {
        if (this.field_70725_aQ == 19 && !this.field_70170_p.field_72995_K && this.dropSoul && this.field_70170_p.func_82736_K().func_82766_b("doMobLoot")) {
            this.field_70170_p.func_72838_d((Entity)new EntitySoulOrb(this.field_70170_p, this.field_70165_t, this.field_70163_u, this.field_70161_v, EntitySoulOrb.TYPE.VAMPIRE));
        }
        super.func_70609_aI();
    }
    
    public boolean func_70097_a(final DamageSource damageSource, final float amount) {
        if (this.vulnerableToFire) {
            if (DamageSource.field_76372_a.equals(damageSource)) {
                return this.func_70097_a(VReference.VAMPIRE_IN_FIRE, this.calculateFireDamage(amount));
            }
            if (DamageSource.field_76370_b.equals(damageSource)) {
                return this.func_70097_a(VReference.VAMPIRE_ON_FIRE, this.calculateFireDamage(amount));
            }
        }
        return super.func_70097_a(damageSource, amount);
    }
    
    protected float calculateFireDamage(final float amount) {
        return amount;
    }
    
    protected void func_184651_r() {
        super.func_184651_r();
        this.field_70714_bg.func_75776_a(1, (EntityAIBase)new EntityAIAvoidEntity((EntityCreature)this, (Class)EntityCreature.class, (Predicate)VampirismAPI.factionRegistry().getPredicate(this.getFaction(), false, true, false, false, VReference.HUNTER_FACTION), 10.0f, 1.0, 1.1));
        this.field_70714_bg.func_75776_a(4, (EntityAIBase)new EntityAIRestrictSun((EntityCreature)this));
        this.field_70728_aV = 2;
        this.field_70715_bh.func_75776_a(1, (EntityAIBase)new EntityAIHurtByTarget((EntityCreature)this, false, new Class[0]));
        this.field_70715_bh.func_75776_a(2, (EntityAIBase)new EntityAINearestAttackableTarget((EntityCreature)this, (Class)EntityPlayer.class, 5, true, false, (Predicate)VampirismAPI.factionRegistry().getPredicate(this.getFaction(), true, false, true, false, null)));
        this.field_70715_bh.func_75776_a(3, (EntityAIBase)new EntityAINearestAttackableTarget((EntityCreature)this, (Class)EntityCreature.class, 5, true, false, (Predicate)VampirismAPI.factionRegistry().getPredicate(this.getFaction(), false, true, false, false, null)));
    }
    
    protected void func_110147_ax() {
        super.func_110147_ax();
        this.func_110140_aT().func_111150_b(VReference.sunDamage).func_111128_a(Balance.mobProps.VAMPIRE_MOB_SUN_DAMAGE);
    }
    
    protected void updateEnttityAttributes() {
        final IConvertingHandler.IDefaultHelper helper = this.getConvertedHelper();
        this.func_110148_a(SharedMonsterAttributes.field_111267_a).func_111128_a(helper.getConvertedMaxHealth((EntityCreature)this.entityCreature));
        this.func_110148_a(SharedMonsterAttributes.field_111266_c).func_111128_a(helper.getConvertedKnockbackResistance((EntityCreature)this.entityCreature));
        this.func_110148_a(SharedMonsterAttributes.field_111263_d).func_111128_a(helper.getConvertedSpeed((EntityCreature)this.entityCreature));
    }
    
    protected void setEntityCreature(final EntityHorse creature) {
        this.entityCreature = creature;
    }
    
    public static class ConvertingHandler extends DefaultConvertingHandler<EntityHorse>
    {
        public ConvertingHandler() {
            super(null);
        }
        
        @Override
        public IConvertedCreature<EntityHorse> createFrom(final EntityHorse entity) {
            final EntityConvertedHorse converted = new EntityConvertedHorse(entity.field_70170_p);
            this.copyImportantStuff(converted, entity);
            converted.func_184221_a(MathHelper.func_180182_a(converted.field_70146_Z));
            converted.func_70690_d(new PotionEffect(MobEffects.field_76437_t, 200, 2));
            return converted;
        }
        
        protected void copyImportantStuff(final EntityConvertedHorse converted, final EntityHorse entity) {
            final NBTTagCompound nbt = new NBTTagCompound();
            entity.func_189511_e(nbt);
            converted.func_70020_e(nbt);
            converted.setEntityCreature(entity);
            converted.updateEnttityAttributes();
            converted.func_70606_j(converted.func_110138_aP() / 3.0f * 2.0f);
        }
    }
}
