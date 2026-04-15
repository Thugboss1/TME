// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftbquests.integration.jei;

import java.util.Iterator;
import com.feed_the_beast.ftbquests.quest.loot.RewardTable;
import com.feed_the_beast.ftbquests.client.ClientQuestFile;
import java.util.Collection;
import mezz.jei.api.ingredients.VanillaTypes;
import mezz.jei.api.recipe.IRecipeWrapper;
import net.minecraft.item.ItemStack;
import java.util.ArrayList;

public enum LootCrateRegistry
{
    INSTANCE;
    
    public final ArrayList<LootCrateWrapper> list;
    public final ArrayList<ItemStack> crates;
    
    private LootCrateRegistry() {
        this.list = new ArrayList<LootCrateWrapper>();
        this.crates = new ArrayList<ItemStack>();
    }
    
    public void refresh() {
        if (FTBQuestsJEIIntegration.runtime != null && !this.list.isEmpty()) {
            for (final LootCrateWrapper wrapper : this.list) {
                FTBQuestsJEIIntegration.runtime.getRecipeRegistry().removeRecipe((IRecipeWrapper)wrapper, "ftbquests.lootcrates");
            }
        }
        if (!this.crates.isEmpty()) {
            FTBQuestsJEIIntegration.registry.getIngredientRegistry().removeIngredientsAtRuntime(VanillaTypes.ITEM, (Collection)this.crates);
        }
        this.list.clear();
        this.crates.clear();
        if (ClientQuestFile.exists()) {
            for (final RewardTable table : ClientQuestFile.INSTANCE.rewardTables) {
                if (table.lootCrate != null) {
                    final LootCrateWrapper wrapper2 = new LootCrateWrapper(table.lootCrate);
                    this.list.add(wrapper2);
                    this.crates.add(table.lootCrate.createStack());
                    FTBQuestsJEIIntegration.runtime.getRecipeRegistry().addRecipe((IRecipeWrapper)wrapper2, "ftbquests.lootcrates");
                }
            }
        }
        if (!this.crates.isEmpty()) {
            FTBQuestsJEIIntegration.registry.getIngredientRegistry().addIngredientsAtRuntime(VanillaTypes.ITEM, (Collection)this.crates);
        }
    }
}
