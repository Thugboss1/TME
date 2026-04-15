// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.api.event;

import stanhebben.zenscript.annotations.ZenSetter;
import stanhebben.zenscript.annotations.ZenGetter;
import crafttweaker.api.item.IItemStack;
import crafttweaker.annotations.ZenRegister;
import stanhebben.zenscript.annotations.ZenClass;

@ZenClass("crafttweaker.event.PlayerAnvilRepairEvent")
@ZenRegister
public interface PlayerAnvilRepairEvent extends IPlayerEvent
{
    @ZenGetter("itemResult")
    IItemStack getItemResult();
    
    @ZenGetter("itemIngredient")
    IItemStack getItemIngredient();
    
    @ZenGetter("itemInput")
    IItemStack getItemInput();
    
    @ZenGetter("breakChance")
    float getBreakChance();
    
    @ZenSetter("breakChance")
    void setBreakChance(final float p0);
}
