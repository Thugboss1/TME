// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.api.event;

import stanhebben.zenscript.annotations.ZenSetter;
import crafttweaker.api.entity.IEntityLivingBase;
import stanhebben.zenscript.annotations.ZenGetter;
import crafttweaker.api.entity.IEntity;
import crafttweaker.annotations.ZenRegister;
import stanhebben.zenscript.annotations.ZenClass;

@ZenClass("crafttweaker.event.ProjectileImpactFireballEvent")
@ZenRegister
public interface ProjectileImpactFireballEvent extends IProjectileImpactEvent, IEventCancelable
{
    @ZenGetter("fireball")
    IEntity getFireball();
    
    @ZenGetter("shooter")
    IEntityLivingBase getShooter();
    
    @ZenGetter("accelerationX")
    double getAccelerationX();
    
    @ZenSetter("accelerationX")
    void setAccelerationX(final double p0);
    
    @ZenGetter("accelerationY")
    double getAccelerationY();
    
    @ZenSetter("accelerationY")
    void setAccelerationY(final double p0);
    
    @ZenGetter("accelerationZ")
    double getAccelerationZ();
    
    @ZenSetter("accelerationZ")
    void setAccelerationZ(final double p0);
}
