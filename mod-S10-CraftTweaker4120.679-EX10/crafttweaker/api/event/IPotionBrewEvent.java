// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.api.event;

import stanhebben.zenscript.annotations.ZenMethod;
import crafttweaker.api.item.IItemStack;
import stanhebben.zenscript.annotations.ZenGetter;
import crafttweaker.annotations.ZenRegister;
import stanhebben.zenscript.annotations.ZenClass;

@ZenClass("crafttweaker.event.PotionBrewEvent")
@ZenRegister
public interface IPotionBrewEvent
{
    @ZenGetter("length")
    int getLength();
    
    @ZenMethod
    IItemStack getItem(final int p0);
    
    @ZenMethod
    void setItem(final int p0, final IItemStack p1);
}
