// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalexpansion.plugins.jei.machine.insolator;

import javax.annotation.Nonnull;
import cofh.core.util.helpers.StringHelper;
import cofh.thermalexpansion.util.managers.machine.InsolatorManager;
import java.util.ArrayList;
import java.util.List;
import mezz.jei.api.IGuiHelper;
import mezz.jei.api.IJeiHelpers;
import cofh.thermalexpansion.block.machine.BlockMachine;
import cofh.thermalexpansion.item.ItemAugment;
import java.util.Collection;
import mezz.jei.api.IModRegistry;

public class InsolatorRecipeCategoryTree extends InsolatorRecipeCategory
{
    public static void initialize(final IModRegistry registry) {
        final IJeiHelpers jeiHelpers = registry.getJeiHelpers();
        final IGuiHelper guiHelper = jeiHelpers.getGuiHelper();
        registry.addRecipes((Collection)getRecipes(guiHelper), "thermalexpansion.insolator_tree");
        registry.addRecipeCatalyst((Object)ItemAugment.machineInsolatorTree, new String[] { "thermalexpansion.insolator_tree" });
        registry.addRecipeCatalyst((Object)BlockMachine.machineInsolator, new String[] { "thermalexpansion.insolator_tree" });
    }
    
    public static List<InsolatorRecipeWrapper> getRecipes(final IGuiHelper guiHelper) {
        final List<InsolatorRecipeWrapper> recipes = new ArrayList<InsolatorRecipeWrapper>();
        for (final InsolatorManager.InsolatorRecipe recipe : InsolatorManager.getRecipeList()) {
            if (recipe.getType() == InsolatorManager.Type.TREE) {
                recipes.add(new InsolatorRecipeWrapper(guiHelper, recipe, "thermalexpansion.insolator_tree"));
            }
        }
        return recipes;
    }
    
    public InsolatorRecipeCategoryTree(final IGuiHelper guiHelper) {
        super(guiHelper);
        this.localizedName = StringHelper.localize("item.thermalexpansion.augment.machineInsolatorTree.name");
    }
    
    @Nonnull
    @Override
    public String getUid() {
        return "thermalexpansion.insolator_tree";
    }
}
