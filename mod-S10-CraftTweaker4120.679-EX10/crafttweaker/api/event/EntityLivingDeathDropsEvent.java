// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.api.event;

import stanhebben.zenscript.annotations.ZenSetter;
import java.util.List;
import crafttweaker.api.entity.IEntityItem;
import stanhebben.zenscript.annotations.ZenMethod;
import crafttweaker.api.item.IItemStack;
import stanhebben.zenscript.annotations.ZenGetter;
import crafttweaker.api.damage.IDamageSource;
import stanhebben.zenscript.annotations.ZenClass;
import crafttweaker.annotations.ZenRegister;

@ZenRegister
@ZenClass("crafttweaker.event.EntityLivingDeathDropsEvent")
public interface EntityLivingDeathDropsEvent extends ILivingEvent, IEventCancelable
{
    @ZenGetter("damageSource")
    IDamageSource getDamageSource();
    
    @ZenMethod
    void addItem(final IItemStack p0);
    
    @ZenMethod
    void addItem(final IEntityItem p0);
    
    @ZenGetter("lootingLevel")
    int getLootingLevel();
    
    @ZenGetter("isRecentlyHit")
    boolean getIsRecentlyHit();
    
    @ZenGetter("drops")
    List<IEntityItem> getDrops();
    
    @ZenSetter("drops")
    void setDrops(final List<IEntityItem> p0);
}
