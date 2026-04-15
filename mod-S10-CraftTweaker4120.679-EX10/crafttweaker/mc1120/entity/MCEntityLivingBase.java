// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.mc1120.entity;

import crafttweaker.api.entity.IEntityEquipmentSlot;
import crafttweaker.api.entity.IEntity;
import crafttweaker.api.damage.IDamageSource;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.function.Function;
import crafttweaker.api.potions.IPotionEffect;
import java.util.List;
import crafttweaker.mc1120.entity.attribute.MCEntityAttributeInstance;
import crafttweaker.api.entity.attribute.IEntityAttributeInstance;
import crafttweaker.api.item.IItemStack;
import crafttweaker.api.minecraft.CraftTweakerMC;
import crafttweaker.api.potions.IPotion;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import crafttweaker.api.entity.IEntityLivingBase;

public class MCEntityLivingBase extends MCEntity implements IEntityLivingBase
{
    private final EntityLivingBase entityLivingBase;
    
    public MCEntityLivingBase(final EntityLivingBase entity) {
        super((Entity)entity);
        this.entityLivingBase = entity;
    }
    
    @Override
    public boolean canBreatheUnderwater() {
        return this.entityLivingBase.func_70648_aU();
    }
    
    @Override
    public boolean isPotionActive(final IPotion potion) {
        return this.entityLivingBase.func_70644_a(CraftTweakerMC.getPotion(potion));
    }
    
    @Override
    public float getHealth() {
        return this.entityLivingBase.func_110143_aJ();
    }
    
    @Override
    public void setHealth(final float amount) {
        this.entityLivingBase.func_70606_j(amount);
    }
    
    @Override
    public boolean isChild() {
        return this.entityLivingBase.func_70631_g_();
    }
    
    @Override
    public void clearActivePotions() {
        this.entityLivingBase.func_70674_bp();
    }
    
    @Override
    public boolean isUndead() {
        return this.entityLivingBase.func_70662_br();
    }
    
    @Override
    public void heal(final float amount) {
        this.entityLivingBase.func_70691_i(amount);
    }
    
    @Override
    public float getMaxHealth() {
        return this.entityLivingBase.func_110138_aP();
    }
    
    @Override
    public IItemStack getHeldItemMainHand() {
        return CraftTweakerMC.getIItemStack(this.entityLivingBase.func_184614_ca());
    }
    
    @Override
    public IItemStack getHeldItemOffHand() {
        return CraftTweakerMC.getIItemStack(this.entityLivingBase.func_184592_cb());
    }
    
    @Override
    public IEntityAttributeInstance getAttribute(final String name) {
        return new MCEntityAttributeInstance(this.entityLivingBase.func_110140_aT().func_111152_a(name));
    }
    
    @Override
    public IEntityLivingBase getRevengeTarget() {
        return CraftTweakerMC.getIEntityLivingBase(this.entityLivingBase.func_70643_av());
    }
    
    @Override
    public void setRevengeTarger(final IEntityLivingBase target) {
        this.entityLivingBase.func_70604_c(CraftTweakerMC.getEntityLivingBase(target));
    }
    
    @Override
    public IEntityLivingBase getLastAttackedEntity() {
        return CraftTweakerMC.getIEntityLivingBase(this.entityLivingBase.func_110144_aD());
    }
    
    @Override
    public void setLastAttackedEntity(final IEntityLivingBase entity) {
        this.entityLivingBase.func_130011_c((Entity)CraftTweakerMC.getEntityLivingBase(entity));
    }
    
    @Override
    public int getLastAttackedEntityTime() {
        return this.entityLivingBase.func_142013_aG();
    }
    
    @Override
    public List<IPotionEffect> getActivePotionEffects() {
        return this.entityLivingBase.func_70651_bq().stream().map((Function<? super Object, ?>)CraftTweakerMC::getIPotionEffect).collect((Collector<? super Object, ?, List<IPotionEffect>>)Collectors.toList());
    }
    
    @Override
    public IPotionEffect getActivePotionEffect(final IPotion potion) {
        return CraftTweakerMC.getIPotionEffect(this.entityLivingBase.func_70660_b(CraftTweakerMC.getPotion(potion)));
    }
    
    @Override
    public boolean isPotionEffectApplicable(final IPotionEffect potionEffect) {
        return this.entityLivingBase.func_70687_e(CraftTweakerMC.getPotionEffect(potionEffect));
    }
    
    @Override
    public IDamageSource getLastDamageSource() {
        return CraftTweakerMC.getIDamageSource(this.entityLivingBase.func_189748_bU());
    }
    
    @Override
    public void onDeath(final IDamageSource source) {
        this.entityLivingBase.func_70645_a(CraftTweakerMC.getDamageSource(source));
    }
    
    @Override
    public void knockBack(final IEntity entity, final float strength, final double xRatio, final double zRatio) {
        this.entityLivingBase.func_70653_a(CraftTweakerMC.getEntity(entity), strength, xRatio, zRatio);
    }
    
    @Override
    public boolean isOnLadder() {
        return this.entityLivingBase.func_70617_f_();
    }
    
    @Override
    public int getTotalArmorValue() {
        return this.entityLivingBase.func_70658_aO();
    }
    
    @Override
    public IEntityLivingBase getAttackingEntity() {
        return CraftTweakerMC.getIEntityLivingBase(this.entityLivingBase.func_94060_bK());
    }
    
    @Override
    public int getArrowCountInEntity() {
        return this.entityLivingBase.func_85035_bI();
    }
    
    @Override
    public void setArrowCountInEntity(final int arrows) {
        this.entityLivingBase.func_85034_r(arrows);
    }
    
    @Override
    public float getAIMoveSpeed() {
        return this.entityLivingBase.func_70689_ay();
    }
    
    @Override
    public void setAIMoveSpeed(final float speed) {
        this.entityLivingBase.func_70659_e(speed);
    }
    
    @Override
    public void onLivingUpdate() {
        this.entityLivingBase.func_70636_d();
    }
    
    @Override
    public boolean canEntityBeSeen(final IEntity other) {
        return this.entityLivingBase.func_70685_l(CraftTweakerMC.getEntity(other));
    }
    
    @Override
    public void addPotionEffect(final IPotionEffect potionEffect) {
        this.entityLivingBase.func_70690_d(CraftTweakerMC.getPotionEffect(potionEffect));
    }
    
    @Override
    public void setItemToSlot(final IEntityEquipmentSlot slot, final IItemStack itemStack) {
        this.entityLivingBase.func_184201_a(CraftTweakerMC.getEntityEquipmentSlot(slot), CraftTweakerMC.getItemStack(itemStack));
    }
    
    @Override
    public boolean hasItemInSlot(final IEntityEquipmentSlot slot) {
        return this.entityLivingBase.func_190630_a(CraftTweakerMC.getEntityEquipmentSlot(slot));
    }
    
    @Override
    public IItemStack getItemInSlot(final IEntityEquipmentSlot slot) {
        return CraftTweakerMC.getIItemStack(this.entityLivingBase.func_184582_a(CraftTweakerMC.getEntityEquipmentSlot(slot)));
    }
}
