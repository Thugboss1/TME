// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftbquests.integration.jei;

import com.feed_the_beast.ftbquests.tile.TileTaskScreenCore;
import com.feed_the_beast.ftbquests.block.BlockTaskScreen;
import com.feed_the_beast.ftbquests.tile.TileProgressScreenCore;
import com.feed_the_beast.ftbquests.block.BlockProgressScreen;
import mezz.jei.api.recipe.IRecipeWrapper;
import mezz.jei.api.recipe.IRecipeCategory;
import mezz.jei.api.recipe.IRecipeCategoryRegistration;
import net.minecraft.item.ItemStack;
import com.feed_the_beast.ftbquests.item.FTBQuestsItems;
import mezz.jei.api.ISubtypeRegistry;
import mezz.jei.api.IModRegistry;
import mezz.jei.api.IJeiRuntime;
import mezz.jei.api.JEIPlugin;
import mezz.jei.api.IModPlugin;

@JEIPlugin
public class FTBQuestsJEIIntegration implements IModPlugin
{
    public static IJeiRuntime runtime;
    public static IModRegistry registry;
    
    public void onRuntimeAvailable(final IJeiRuntime r) {
        FTBQuestsJEIIntegration.runtime = r;
    }
    
    public void registerItemSubtypes(final ISubtypeRegistry r) {
        r.registerSubtypeInterpreter(FTBQuestsItems.LOOTCRATE, stack -> stack.func_77942_o() ? stack.func_77978_p().func_74779_i("type") : "");
        r.registerSubtypeInterpreter(FTBQuestsItems.SCREEN, stack -> {
            if (stack.func_77942_o()) {
                final TileTaskScreenCore t = BlockTaskScreen.getStatic();
                t.resetData();
                t.readFromItem(stack);
                return Integer.toString(t.size);
            }
            return "";
        });
        r.registerSubtypeInterpreter(FTBQuestsItems.PROGRESS_SCREEN, stack -> {
            if (stack.func_77942_o()) {
                final TileProgressScreenCore t = BlockProgressScreen.getStatic();
                t.resetData();
                t.readFromItem(stack);
                return t.width + "x" + t.height;
            }
            return "";
        });
    }
    
    public void register(final IModRegistry r) {
        (FTBQuestsJEIIntegration.registry = r).handleRecipes((Class)QuestWrapper.class, recipe -> recipe, "ftbquests.quests");
        r.addRecipeCatalyst((Object)new ItemStack(FTBQuestsItems.BOOK), new String[] { "ftbquests.quests" });
        r.handleRecipes((Class)LootCrateWrapper.class, recipe -> recipe, "ftbquests.lootcrates");
        r.addRecipeCatalyst((Object)new ItemStack(FTBQuestsItems.BOOK), new String[] { "ftbquests.lootcrates" });
        r.addRecipeCatalyst((Object)new ItemStack(FTBQuestsItems.LOOTCRATE), new String[] { "ftbquests.lootcrates" });
    }
    
    public void registerCategories(final IRecipeCategoryRegistration r) {
        r.addRecipeCategories(new IRecipeCategory[] { (IRecipeCategory)new QuestCategory(r.getJeiHelpers().getGuiHelper()) });
        r.addRecipeCategories(new IRecipeCategory[] { (IRecipeCategory)new LootCrateCategory(r.getJeiHelpers().getGuiHelper()) });
    }
}
