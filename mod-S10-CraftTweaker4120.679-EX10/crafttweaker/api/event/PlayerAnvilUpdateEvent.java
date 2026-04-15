// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.api.event;

import stanhebben.zenscript.annotations.ZenSetter;
import stanhebben.zenscript.annotations.ZenGetter;
import crafttweaker.api.item.IItemStack;
import crafttweaker.annotations.ZenRegister;
import stanhebben.zenscript.annotations.ZenClass;

@ZenClass("crafttweaker.event.PlayerAnvilUpdateEvent")
@ZenRegister
public interface PlayerAnvilUpdateEvent extends IEventCancelable
{
    @ZenGetter("leftItem")
    IItemStack getLeftItem();
    
    @ZenGetter("rightItem")
    IItemStack getRightItem();
    
    @ZenGetter("outputItem")
    IItemStack getOutputItem();
    
    @ZenSetter("outputItem")
    void setOutputItem(final IItemStack p0);
    
    @ZenGetter("itemName")
    String getItemName();
    
    @ZenGetter("xpCost")
    int getXPCost();
    
    @ZenSetter("xpCost")
    void setXPCost(final int p0);
    
    @ZenGetter("materialCost")
    int getMaterialCost();
    
    @ZenSetter("materialCost")
    void setMaterialCost(final int p0);
}
