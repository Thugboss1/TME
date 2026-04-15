// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalexpansion.plugins.jei.machine.enchanter;

import javax.annotation.Nonnull;
import cofh.core.util.helpers.StringHelper;
import cofh.thermalexpansion.util.managers.machine.EnchanterManager;
import java.util.ArrayList;
import java.util.List;
import mezz.jei.api.IGuiHelper;
import mezz.jei.api.IJeiHelpers;
import cofh.thermalexpansion.block.machine.BlockMachine;
import cofh.thermalexpansion.item.ItemAugment;
import java.util.Collection;
import mezz.jei.api.IModRegistry;

public class EnchanterRecipeCategoryEmpowered extends EnchanterRecipeCategory
{
    public static void initialize(final IModRegistry registry) {
        final IJeiHelpers jeiHelpers = registry.getJeiHelpers();
        final IGuiHelper guiHelper = jeiHelpers.getGuiHelper();
        registry.addRecipes((Collection)getRecipes(guiHelper), "thermalexpansion.enchanter_empowered");
        registry.addRecipeCatalyst((Object)ItemAugment.machineEnchanterEmpowered, new String[] { "thermalexpansion.enchanter_empowered" });
        registry.addRecipeCatalyst((Object)BlockMachine.machineEnchanter, new String[] { "thermalexpansion.enchanter_empowered" });
    }
    
    public static List<EnchanterRecipeWrapper> getRecipes(final IGuiHelper guiHelper) {
        final List<EnchanterRecipeWrapper> recipes = new ArrayList<EnchanterRecipeWrapper>();
        for (final EnchanterManager.EnchanterRecipe recipe : EnchanterManager.getRecipeList()) {
            if (recipe.getType() == EnchanterManager.Type.EMPOWERED) {
                recipes.add(new EnchanterRecipeWrapper(guiHelper, recipe, "thermalexpansion.enchanter_empowered"));
            }
        }
        return recipes;
    }
    
    public EnchanterRecipeCategoryEmpowered(final IGuiHelper guiHelper) {
        super(guiHelper);
        this.localizedName = StringHelper.localize("item.thermalexpansion.augment.machineEnchanterEmpowered.name");
    }
    
    @Nonnull
    @Override
    public String getUid() {
        return "thermalexpansion.enchanter_empowered";
    }
}
