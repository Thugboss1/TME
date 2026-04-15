// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.api.entity;

import crafttweaker.api.damage.IDamageSource;
import crafttweaker.api.potions.IPotionEffect;
import java.util.List;
import crafttweaker.api.entity.attribute.IEntityAttributeInstance;
import crafttweaker.api.item.IItemStack;
import stanhebben.zenscript.annotations.ZenSetter;
import stanhebben.zenscript.annotations.ZenMethod;
import crafttweaker.api.potions.IPotion;
import stanhebben.zenscript.annotations.ZenGetter;
import crafttweaker.annotations.ZenRegister;
import stanhebben.zenscript.annotations.ZenClass;

@ZenClass("crafttweaker.entity.IEntityLivingBase")
@ZenRegister
public interface IEntityLivingBase extends IEntity
{
    @ZenGetter
    boolean canBreatheUnderwater();
    
    @ZenMethod
    boolean isPotionActive(final IPotion p0);
    
    @ZenGetter("health")
    float getHealth();
    
    @ZenSetter("health")
    void setHealth(final float p0);
    
    @ZenGetter
    boolean isChild();
    
    @ZenMethod
    void clearActivePotions();
    
    @ZenGetter
    boolean isUndead();
    
    @ZenMethod
    void heal(final float p0);
    
    @ZenGetter("maxHealth")
    float getMaxHealth();
    
    @ZenGetter("mainHandHeldItem")
    IItemStack getHeldItemMainHand();
    
    @ZenMethod
    @ZenGetter("offHandHeldItem")
    IItemStack getHeldItemOffHand();
    
    @ZenMethod
    IEntityAttributeInstance getAttribute(final String p0);
    
    @ZenGetter("revengeTarget")
    IEntityLivingBase getRevengeTarget();
    
    @ZenSetter("revengeTarget")
    void setRevengeTarger(final IEntityLivingBase p0);
    
    @ZenGetter("lastAttackedEntity")
    IEntityLivingBase getLastAttackedEntity();
    
    @ZenSetter("lastAttackedEntity")
    void setLastAttackedEntity(final IEntityLivingBase p0);
    
    @ZenGetter("lastAttackedEntityTime")
    int getLastAttackedEntityTime();
    
    @ZenGetter("activePotionEffects")
    List<IPotionEffect> getActivePotionEffects();
    
    @ZenMethod
    IPotionEffect getActivePotionEffect(final IPotion p0);
    
    @ZenMethod
    boolean isPotionEffectApplicable(final IPotionEffect p0);
    
    @ZenGetter("lastDamageSource")
    IDamageSource getLastDamageSource();
    
    @ZenMethod
    void onDeath(final IDamageSource p0);
    
    @ZenMethod
    void knockBack(final IEntity p0, final float p1, final double p2, final double p3);
    
    @ZenGetter
    boolean isOnLadder();
    
    @ZenGetter("totalArmorValue")
    int getTotalArmorValue();
    
    @ZenGetter("attackingEntity")
    IEntityLivingBase getAttackingEntity();
    
    @ZenGetter("arrowsInEntity")
    int getArrowCountInEntity();
    
    @ZenSetter("arrowsInEntity")
    void setArrowCountInEntity(final int p0);
    
    @ZenGetter("AIMovementSpeed")
    float getAIMoveSpeed();
    
    @ZenSetter("AIMovementSpeed")
    void setAIMoveSpeed(final float p0);
    
    @ZenMethod
    void onLivingUpdate();
    
    @ZenMethod
    boolean canEntityBeSeen(final IEntity p0);
    
    @ZenMethod
    void addPotionEffect(final IPotionEffect p0);
    
    @ZenMethod
    void setItemToSlot(final IEntityEquipmentSlot p0, final IItemStack p1);
    
    @ZenMethod
    boolean hasItemInSlot(final IEntityEquipmentSlot p0);
    
    @ZenMethod
    IItemStack getItemInSlot(final IEntityEquipmentSlot p0);
}
