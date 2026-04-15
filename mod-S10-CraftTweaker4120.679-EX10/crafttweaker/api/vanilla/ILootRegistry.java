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

@ZenClass("vanilla.ILootRegistry")
@ZenRegister
public interface ILootRegistry
{
    @ZenMethod
    void addChestLoot(final String p0, final WeightedItemStack p1);
    
    @ZenMethod
    void addChestLoot(final String p0, final WeightedItemStack p1, final int p2, final int p3);
    
    @ZenMethod
    void removeChestLoot(final String p0, final IIngredient p1);
    
    @ZenMethod
    List<LootEntry> getLoot(final String p0);
    
    @ZenGetter("lootTypes")
    List<String> getLootTypes();
}
