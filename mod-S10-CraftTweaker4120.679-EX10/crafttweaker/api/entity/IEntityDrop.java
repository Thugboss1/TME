// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.api.entity;

import crafttweaker.util.IntegerRange;
import stanhebben.zenscript.annotations.ZenGetter;
import crafttweaker.api.item.IItemStack;
import crafttweaker.annotations.ZenRegister;
import stanhebben.zenscript.annotations.ZenClass;

@ZenClass("crafttweaker.entity.IEntityDrop")
@ZenRegister
public interface IEntityDrop
{
    @ZenGetter("stack")
    IItemStack getItemStack();
    
    @ZenGetter("min")
    int getMin();
    
    @ZenGetter("max")
    int getMax();
    
    IntegerRange getRange();
    
    @ZenGetter("chance")
    float getChance();
    
    @ZenGetter("playerOnly")
    boolean isPlayerOnly();
}
