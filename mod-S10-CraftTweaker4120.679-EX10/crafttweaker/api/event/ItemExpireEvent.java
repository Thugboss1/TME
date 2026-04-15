// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.api.event;

import stanhebben.zenscript.annotations.ZenSetter;
import stanhebben.zenscript.annotations.ZenGetter;
import crafttweaker.api.entity.IEntityItem;
import crafttweaker.annotations.ZenRegister;
import stanhebben.zenscript.annotations.ZenClass;

@ZenClass("crafttweaker.event.ItemExpireEvent")
@ZenRegister
public interface ItemExpireEvent extends IEntityEvent, IEventCancelable
{
    @ZenGetter("item")
    IEntityItem getItem();
    
    @ZenGetter("extraLife")
    int getExtraLife();
    
    @ZenSetter("extraLife")
    void setExtraLife(final int p0);
}
