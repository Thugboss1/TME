// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalexpansion.plugins.jei.machine.crucible;

import javax.annotation.Nonnull;
import cofh.core.util.helpers.StringHelper;
import cofh.thermalexpansion.util.managers.machine.CrucibleManager;
import java.util.ArrayList;
import java.util.List;
import mezz.jei.api.IGuiHelper;
import mezz.jei.api.IJeiHelpers;
import cofh.thermalexpansion.block.machine.BlockMachine;
import cofh.thermalexpansion.item.ItemAugment;
import java.util.Collection;
import mezz.jei.api.IModRegistry;

public class CrucibleRecipeCategoryLava extends CrucibleRecipeCategory
{
    public static void initialize(final IModRegistry registry) {
        final IJeiHelpers jeiHelpers = registry.getJeiHelpers();
        final IGuiHelper guiHelper = jeiHelpers.getGuiHelper();
        registry.addRecipes((Collection)getRecipes(guiHelper), "thermalexpansion.crucible_lava");
        registry.addRecipeCatalyst((Object)ItemAugment.machineCrucibleLava, new String[] { "thermalexpansion.crucible_lava" });
        registry.addRecipeCatalyst((Object)BlockMachine.machineCrucible, new String[] { "thermalexpansion.crucible_lava" });
    }
    
    public static List<CrucibleRecipeWrapper> getRecipes(final IGuiHelper guiHelper) {
        final List<CrucibleRecipeWrapper> recipes = new ArrayList<CrucibleRecipeWrapper>();
        for (final CrucibleManager.CrucibleRecipe recipe : CrucibleManager.getRecipeList()) {
            if (CrucibleManager.isLava(recipe.getInput())) {
                recipes.add(new CrucibleRecipeWrapper(guiHelper, recipe, "thermalexpansion.crucible_lava"));
            }
        }
        return recipes;
    }
    
    public CrucibleRecipeCategoryLava(final IGuiHelper guiHelper) {
        super(guiHelper);
        this.localizedName = StringHelper.localize("item.thermalexpansion.augment.machineCrucibleLava.name");
    }
    
    @Nonnull
    @Override
    public String getUid() {
        return "thermalexpansion.crucible_lava";
    }
}
