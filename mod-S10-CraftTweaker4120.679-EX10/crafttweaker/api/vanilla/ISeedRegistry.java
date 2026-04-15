// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.api.vanilla;

import stanhebben.zenscript.annotations.ZenGetter;
import java.util.List;
import crafttweaker.api.item.IIngredient;
import stanhebben.zenscript.annotations.ZenMethod;
import crafttweaker.api.item.WeightedItemStack;
import crafttweaker.annotations.ZenRegister;
import stanhebben.zenscript.annotations.ZenClass;

@ZenClass("vanilla.ISeedRegistry")
@ZenRegister
public interface ISeedRegistry
{
    @ZenMethod
    void addSeed(final WeightedItemStack p0);
    
    @ZenMethod
    void removeSeed(final IIngredient p0);
    
    @ZenGetter("seeds")
    List<WeightedItemStack> getSeeds();
}
