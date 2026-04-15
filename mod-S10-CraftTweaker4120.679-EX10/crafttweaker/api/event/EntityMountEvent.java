// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.api.event;

import crafttweaker.api.world.IWorld;
import stanhebben.zenscript.annotations.ZenGetter;
import crafttweaker.api.entity.IEntity;
import crafttweaker.annotations.ZenRegister;
import stanhebben.zenscript.annotations.ZenClass;

@ZenClass("crafttweaker.event.EntityMountEvent")
@ZenRegister
public interface EntityMountEvent extends IEntityEvent, IEventCancelable
{
    @ZenGetter("mountingEntity")
    IEntity getMountingEntity();
    
    @ZenGetter("mountedEntity")
    IEntity getMountedEntity();
    
    @ZenGetter("isMounting")
    boolean isMounting();
    
    @ZenGetter("isDismounting")
    boolean isDismounting();
    
    @ZenGetter("world")
    IWorld getWorld();
}
