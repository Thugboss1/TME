// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.api.event;

import crafttweaker.api.entity.IEntity;
import stanhebben.zenscript.annotations.ZenGetter;
import crafttweaker.api.entity.IEntityLivingBase;
import crafttweaker.annotations.ZenRegister;
import stanhebben.zenscript.annotations.ZenClass;

@ZenClass("crafttweaker.event.ILivingEvent")
@ZenRegister
public interface ILivingEvent extends IEntityEvent
{
    @ZenGetter("entityLivingBase")
    IEntityLivingBase getEntityLivingBase();
    
    default IEntity getEntity() {
        return this.getEntityLivingBase();
    }
}
