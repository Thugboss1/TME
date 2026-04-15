// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalexpansion.plugins.jei.machine.furnace;

import javax.annotation.Nonnull;
import cofh.core.util.helpers.StringHelper;
import cofh.thermalexpansion.util.managers.machine.FurnaceManager;
import java.util.ArrayList;
import java.util.List;
import mezz.jei.api.IGuiHelper;
import mezz.jei.api.IJeiHelpers;
import cofh.thermalexpansion.block.machine.BlockMachine;
import cofh.thermalexpansion.item.ItemAugment;
import java.util.Collection;
import mezz.jei.api.IModRegistry;

public class FurnaceRecipeCategoryFood extends FurnaceRecipeCategory
{
    public static void initialize(final IModRegistry registry) {
        final IJeiHelpers jeiHelpers = registry.getJeiHelpers();
        final IGuiHelper guiHelper = jeiHelpers.getGuiHelper();
        registry.addRecipes((Collection)getRecipes(guiHelper), "thermalexpansion.furnace_food");
        registry.addRecipeCatalyst((Object)ItemAugment.machineFurnaceFood, new String[] { "thermalexpansion.furnace_food" });
        registry.addRecipeCatalyst((Object)BlockMachine.machineFurnace, new String[] { "thermalexpansion.furnace_food" });
    }
    
    public static List<FurnaceRecipeWrapper> getRecipes(final IGuiHelper guiHelper) {
        final List<FurnaceRecipeWrapper> recipes = new ArrayList<FurnaceRecipeWrapper>();
        for (final FurnaceManager.FurnaceRecipe recipe : FurnaceManager.getRecipeList(false)) {
            if (FurnaceManager.isFood(recipe.getInput())) {
                recipes.add(new FurnaceRecipeWrapper(guiHelper, recipe, "thermalexpansion.furnace_food"));
            }
        }
        return recipes;
    }
    
    public FurnaceRecipeCategoryFood(final IGuiHelper guiHelper) {
        super(guiHelper);
        this.localizedName = StringHelper.localize("item.thermalexpansion.augment.machineFurnaceFood.name");
    }
    
    @Nonnull
    @Override
    public String getUid() {
        return "thermalexpansion.furnace_food";
    }
}
