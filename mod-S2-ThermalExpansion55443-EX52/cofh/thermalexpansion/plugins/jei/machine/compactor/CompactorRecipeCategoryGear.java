// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalexpansion.plugins.jei.machine.compactor;

import javax.annotation.Nonnull;
import cofh.core.util.helpers.StringHelper;
import cofh.thermalexpansion.util.managers.machine.CompactorManager;
import java.util.ArrayList;
import java.util.List;
import mezz.jei.api.IGuiHelper;
import mezz.jei.api.IJeiHelpers;
import cofh.thermalexpansion.block.machine.BlockMachine;
import cofh.thermalexpansion.item.ItemAugment;
import java.util.Collection;
import mezz.jei.api.IModRegistry;

public class CompactorRecipeCategoryGear extends CompactorRecipeCategory
{
    public static void initialize(final IModRegistry registry) {
        final IJeiHelpers jeiHelpers = registry.getJeiHelpers();
        final IGuiHelper guiHelper = jeiHelpers.getGuiHelper();
        registry.addRecipes((Collection)getRecipes(guiHelper), "thermalexpansion.compactor_gear");
        registry.addRecipeCatalyst((Object)ItemAugment.machineCompactorGear, new String[] { "thermalexpansion.compactor_gear" });
        registry.addRecipeCatalyst((Object)BlockMachine.machineCompactor, new String[] { "thermalexpansion.compactor_gear" });
    }
    
    public static List<CompactorRecipeWrapper> getRecipes(final IGuiHelper guiHelper) {
        final List<CompactorRecipeWrapper> recipes = new ArrayList<CompactorRecipeWrapper>();
        for (final CompactorManager.CompactorRecipe recipe : CompactorManager.getRecipeList(CompactorManager.Mode.GEAR)) {
            recipes.add(new CompactorRecipeWrapper(guiHelper, recipe, "thermalexpansion.compactor_gear"));
        }
        return recipes;
    }
    
    public CompactorRecipeCategoryGear(final IGuiHelper guiHelper) {
        super(guiHelper);
        this.localizedName = StringHelper.localize("item.thermalexpansion.augment.machineCompactorGear.name");
    }
    
    @Nonnull
    @Override
    public String getUid() {
        return "thermalexpansion.compactor_gear";
    }
}
