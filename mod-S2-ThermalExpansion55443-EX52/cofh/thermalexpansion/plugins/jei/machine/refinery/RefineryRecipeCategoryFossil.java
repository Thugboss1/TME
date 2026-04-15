// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalexpansion.plugins.jei.machine.refinery;

import javax.annotation.Nonnull;
import cofh.core.util.helpers.StringHelper;
import cofh.thermalexpansion.util.managers.machine.RefineryManager;
import java.util.ArrayList;
import java.util.List;
import mezz.jei.api.IGuiHelper;
import mezz.jei.api.IJeiHelpers;
import cofh.thermalexpansion.block.machine.BlockMachine;
import cofh.thermalexpansion.item.ItemAugment;
import java.util.Collection;
import mezz.jei.api.IModRegistry;

public class RefineryRecipeCategoryFossil extends RefineryRecipeCategory
{
    public static void initialize(final IModRegistry registry) {
        final IJeiHelpers jeiHelpers = registry.getJeiHelpers();
        final IGuiHelper guiHelper = jeiHelpers.getGuiHelper();
        registry.addRecipes((Collection)getRecipes(guiHelper), "thermalexpansion.refinery_fossil");
        registry.addRecipeCatalyst((Object)ItemAugment.machineRefineryFossil, new String[] { "thermalexpansion.refinery_fossil" });
        registry.addRecipeCatalyst((Object)BlockMachine.machineRefinery, new String[] { "thermalexpansion.refinery_fossil" });
    }
    
    public static List<RefineryRecipeWrapper> getRecipes(final IGuiHelper guiHelper) {
        final List<RefineryRecipeWrapper> recipes = new ArrayList<RefineryRecipeWrapper>();
        for (final RefineryManager.RefineryRecipe recipe : RefineryManager.getRecipeList()) {
            if (RefineryManager.isFossilFuel(recipe.getInput())) {
                recipes.add(new RefineryRecipeWrapper(guiHelper, recipe, "thermalexpansion.refinery_fossil"));
            }
        }
        return recipes;
    }
    
    public RefineryRecipeCategoryFossil(final IGuiHelper guiHelper) {
        super(guiHelper);
        this.localizedName = StringHelper.localize("item.thermalexpansion.augment.machineRefineryFossil.name");
    }
    
    @Nonnull
    @Override
    public String getUid() {
        return "thermalexpansion.refinery_fossil";
    }
}
