// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.api.entity;

import crafttweaker.api.player.IPlayer;
import stanhebben.zenscript.annotations.ZenMethod;
import stanhebben.zenscript.annotations.ZenSetter;
import stanhebben.zenscript.annotations.ZenGetter;
import crafttweaker.annotations.ZenRegister;
import stanhebben.zenscript.annotations.ZenClass;

@ZenClass("crafttweaker.entity.IEntityLiving")
@ZenRegister
public interface IEntityLiving extends IEntityLivingBase
{
    @ZenGetter("attackTarget")
    IEntityLivingBase getAttackTarget();
    
    @ZenSetter("attackTarget")
    void setAttackTarget(final IEntityLivingBase p0);
    
    @ZenGetter("talkInterval")
    int getTalkInterval();
    
    @ZenMethod
    void playLivingSound();
    
    @ZenMethod
    void spawnExplosionParticle();
    
    @ZenGetter
    boolean canSpawnHere();
    
    @ZenGetter
    boolean isColliding();
    
    @ZenGetter("renderSizeModifier")
    float getRenderSizeModifier();
    
    @ZenGetter("maxSpawnedInChunk")
    int getMaxSpawnedInChunk();
    
    @ZenGetter
    boolean canBeSteered();
    
    @ZenMethod
    void setDropChance(final IEntityEquipmentSlot p0, final float p1);
    
    @ZenGetter
    boolean canPickUpLoot();
    
    @ZenSetter("canPickUpLoot")
    void setCanPickUpLoot(final boolean p0);
    
    @ZenMethod
    void enablePersistence();
    
    @ZenGetter
    boolean isNoDespawnRequired();
    
    @ZenMethod
    void clearLeashed(final boolean p0, final boolean p1);
    
    @ZenMethod
    boolean canBeLeashedTo(final IPlayer p0);
    
    @ZenGetter
    boolean isLeashed();
    
    @ZenGetter("leashedToEntity")
    IEntity getLeashedToEntity();
    
    @ZenMethod
    void setLeashedToEntity(final IEntity p0, final boolean p1);
    
    @ZenGetter
    boolean isAIDisabled();
    
    @ZenSetter("isAIDisabled")
    void setAIDisabled(final boolean p0);
    
    @ZenGetter
    boolean isLeftHanded();
    
    @ZenSetter("isLeftHanded")
    void setLeftHanded(final boolean p0);
}
