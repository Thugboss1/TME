// 
// Decompiled by Procyon v0.6.0
// 

package com.blamejared.compat.actuallyaddition;

import com.blamejared.mtlib.utils.BaseListRemoval;
import com.blamejared.mtlib.helpers.LogHelper;
import de.ellpeck.actuallyadditions.api.ActuallyAdditionsAPI;
import java.util.List;
import com.blamejared.mtlib.utils.BaseListAddition;
import stanhebben.zenscript.annotations.ZenMethod;
import crafttweaker.IAction;
import java.util.Collections;
import de.ellpeck.actuallyadditions.api.recipe.TreasureChestLoot;
import com.blamejared.mtlib.helpers.InputHelper;
import com.blamejared.ModTweaker;
import crafttweaker.api.item.IItemStack;
import crafttweaker.annotations.ZenRegister;
import crafttweaker.annotations.ModOnly;
import stanhebben.zenscript.annotations.ZenClass;

@ZenClass("mods.actuallyadditions.TreasureChest")
@ModOnly("actuallyadditions")
@ZenRegister
public class TreasureChest
{
    @ZenMethod
    public static void addLoot(final IItemStack returnItem, final int chance, final int minAmount, final int maxAmount) {
        ModTweaker.LATE_ADDITIONS.add((IAction)new Add(Collections.singletonList(new TreasureChestLoot(InputHelper.toStack(returnItem), chance, minAmount, maxAmount))));
    }
    
    @ZenMethod
    public static void removeLoot(final IItemStack returnItem) {
        ModTweaker.LATE_REMOVALS.add((IAction)new Remove(returnItem));
    }
    
    private static class Add extends BaseListAddition<TreasureChestLoot>
    {
        protected Add(final List<TreasureChestLoot> recipes) {
            super("Treasure Chest", ActuallyAdditionsAPI.TREASURE_CHEST_LOOT, (List)recipes);
        }
        
        protected String getRecipeInfo(final TreasureChestLoot recipe) {
            return LogHelper.getStackDescription((Object)recipe.returnItem);
        }
    }
    
    private static class Remove extends BaseListRemoval<TreasureChestLoot>
    {
        private IItemStack output;
        
        protected Remove(final IItemStack output) {
            super("Treasure Chest", ActuallyAdditionsAPI.TREASURE_CHEST_LOOT);
            this.output = output;
        }
        
        public void apply() {
            ActuallyAdditionsAPI.TREASURE_CHEST_LOOT.forEach(recipe -> {
                if (this.output.matches(InputHelper.toIItemStack(recipe.returnItem))) {
                    this.recipes.add(recipe);
                }
                return;
            });
            super.apply();
        }
        
        protected String getRecipeInfo(final TreasureChestLoot recipe) {
            return LogHelper.getStackDescription((Object)recipe.returnItem);
        }
    }
}
