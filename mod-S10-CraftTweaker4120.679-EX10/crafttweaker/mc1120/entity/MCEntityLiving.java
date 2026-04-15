// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.mc1120.entity;

import crafttweaker.api.entity.IEntity;
import crafttweaker.api.player.IPlayer;
import crafttweaker.api.entity.IEntityEquipmentSlot;
import crafttweaker.api.minecraft.CraftTweakerMC;
import crafttweaker.api.entity.IEntityLivingBase;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.EntityLiving;
import crafttweaker.api.entity.IEntityLiving;

public class MCEntityLiving extends MCEntityLivingBase implements IEntityLiving
{
    private final EntityLiving entityLiving;
    
    public MCEntityLiving(final EntityLiving entity) {
        super((EntityLivingBase)entity);
        this.entityLiving = entity;
    }
    
    @Override
    public IEntityLivingBase getAttackTarget() {
        return CraftTweakerMC.getIEntityLivingBase(this.entityLiving.func_70638_az());
    }
    
    @Override
    public void setAttackTarget(final IEntityLivingBase attackTarget) {
        this.entityLiving.func_70624_b(CraftTweakerMC.getEntityLivingBase(attackTarget));
    }
    
    @Override
    public int getTalkInterval() {
        return this.entityLiving.func_70627_aG();
    }
    
    @Override
    public void playLivingSound() {
        this.entityLiving.func_70642_aH();
    }
    
    @Override
    public void spawnExplosionParticle() {
        this.entityLiving.func_70656_aK();
    }
    
    @Override
    public boolean canSpawnHere() {
        return this.entityLiving.func_70601_bi();
    }
    
    @Override
    public boolean isColliding() {
        return !this.entityLiving.func_70058_J();
    }
    
    @Override
    public float getRenderSizeModifier() {
        return this.entityLiving.func_70603_bj();
    }
    
    @Override
    public int getMaxSpawnedInChunk() {
        return this.entityLiving.func_70641_bl();
    }
    
    @Override
    public boolean canBeSteered() {
        return this.entityLiving.func_82171_bF();
    }
    
    @Override
    public void setDropChance(final IEntityEquipmentSlot slot, final float chance) {
        this.entityLiving.func_184642_a(CraftTweakerMC.getEntityEquipmentSlot(slot), chance);
    }
    
    @Override
    public boolean canPickUpLoot() {
        return this.entityLiving.func_98052_bS();
    }
    
    @Override
    public void setCanPickUpLoot(final boolean canPickUpLoot) {
        this.entityLiving.func_98053_h(canPickUpLoot);
    }
    
    @Override
    public void enablePersistence() {
        this.entityLiving.func_110163_bv();
    }
    
    @Override
    public boolean isNoDespawnRequired() {
        return this.entityLiving.func_104002_bU();
    }
    
    @Override
    public void clearLeashed(final boolean sendPacket, final boolean dropLead) {
        this.entityLiving.func_110160_i(sendPacket, dropLead);
    }
    
    @Override
    public boolean canBeLeashedTo(final IPlayer player) {
        return this.entityLiving.func_184652_a(CraftTweakerMC.getPlayer(player));
    }
    
    @Override
    public boolean isLeashed() {
        return this.entityLiving.func_110167_bD();
    }
    
    @Override
    public IEntity getLeashedToEntity() {
        return CraftTweakerMC.getIEntity(this.entityLiving.func_110166_bE());
    }
    
    @Override
    public void setLeashedToEntity(final IEntity entity, final boolean sendAttachNotification) {
        this.entityLiving.func_110162_b(CraftTweakerMC.getEntity(entity), sendAttachNotification);
    }
    
    @Override
    public boolean isAIDisabled() {
        return this.entityLiving.func_175446_cd();
    }
    
    @Override
    public void setAIDisabled(final boolean isAIDisabled) {
        this.entityLiving.func_94061_f(isAIDisabled);
    }
    
    @Override
    public boolean isLeftHanded() {
        return this.entityLiving.func_184638_cS();
    }
    
    @Override
    public void setLeftHanded(final boolean isLeftHanded) {
        this.entityLiving.func_184641_n(isLeftHanded);
    }
}
