// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.api.event;

import crafttweaker.api.damage.IDamageSource;
import stanhebben.zenscript.annotations.ZenMethod;
import crafttweaker.api.item.IItemStack;
import stanhebben.zenscript.annotations.ZenSetter;
import stanhebben.zenscript.annotations.ZenGetter;
import crafttweaker.api.entity.IEntityItem;
import java.util.List;
import crafttweaker.annotations.ZenRegister;
import stanhebben.zenscript.annotations.ZenClass;

@ZenClass("crafttweaker.event.PlayerDeathDropsEvent")
@ZenRegister
public interface PlayerDeathDropsEvent extends IPlayerEvent
{
    @ZenGetter("items")
    List<IEntityItem> getItems();
    
    @ZenSetter("items")
    void setItems(final List<IEntityItem> p0);
    
    @ZenMethod
    void addItem(final IItemStack p0);
    
    @ZenMethod
    void addItem(final IEntityItem p0);
    
    @ZenGetter("damageSource")
    IDamageSource getDamageSource();
}
