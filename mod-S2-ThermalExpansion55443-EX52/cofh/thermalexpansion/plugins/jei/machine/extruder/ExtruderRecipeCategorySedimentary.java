// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalexpansion.plugins.jei.machine.extruder;

import javax.annotation.Nonnull;
import cofh.core.util.helpers.StringHelper;
import cofh.thermalexpansion.util.managers.machine.ExtruderManager;
import java.util.ArrayList;
import java.util.List;
import mezz.jei.api.IGuiHelper;
import mezz.jei.api.IJeiHelpers;
import cofh.thermalexpansion.block.machine.BlockMachine;
import cofh.thermalexpansion.item.ItemAugment;
import java.util.Collection;
import mezz.jei.api.IModRegistry;

public class ExtruderRecipeCategorySedimentary extends ExtruderRecipeCategory
{
    public static void initialize(final IModRegistry registry) {
        final IJeiHelpers jeiHelpers = registry.getJeiHelpers();
        final IGuiHelper guiHelper = jeiHelpers.getGuiHelper();
        registry.addRecipes((Collection)getRecipes(guiHelper), "thermalexpansion.extruder_sedimentary");
        registry.addRecipeCatalyst((Object)ItemAugment.machineExtruderSedimentary, new String[] { "thermalexpansion.extruder_sedimentary" });
        registry.addRecipeCatalyst((Object)BlockMachine.machineExtruder, new String[] { "thermalexpansion.extruder_sedimentary" });
    }
    
    public static List<ExtruderRecipeWrapper> getRecipes(final IGuiHelper guiHelper) {
        final List<ExtruderRecipeWrapper> recipes = new ArrayList<ExtruderRecipeWrapper>();
        for (final ExtruderManager.ExtruderRecipe recipe : ExtruderManager.getRecipeList(true)) {
            recipes.add(new ExtruderRecipeWrapper(guiHelper, recipe, "thermalexpansion.extruder_sedimentary"));
        }
        return recipes;
    }
    
    public ExtruderRecipeCategorySedimentary(final IGuiHelper guiHelper) {
        super(guiHelper);
        this.localizedName = StringHelper.localize("item.thermalexpansion.augment.machineExtruderSedimentary.name");
    }
    
    @Nonnull
    @Override
    public String getUid() {
        return "thermalexpansion.extruder_sedimentary";
    }
}
