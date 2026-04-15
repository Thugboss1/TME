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

public class CompactorRecipeCategoryCoin extends CompactorRecipeCategory
{
    public static void initialize(final IModRegistry registry) {
        final IJeiHelpers jeiHelpers = registry.getJeiHelpers();
        final IGuiHelper guiHelper = jeiHelpers.getGuiHelper();
        registry.addRecipes((Collection)getRecipes(guiHelper), "thermalexpansion.compactor_mint");
        registry.addRecipeCatalyst((Object)ItemAugment.machineCompactorCoin, new String[] { "thermalexpansion.compactor_mint" });
        registry.addRecipeCatalyst((Object)BlockMachine.machineCompactor, new String[] { "thermalexpansion.compactor_mint" });
    }
    
    public static List<CompactorRecipeWrapper> getRecipes(final IGuiHelper guiHelper) {
        final List<CompactorRecipeWrapper> recipes = new ArrayList<CompactorRecipeWrapper>();
        for (final CompactorManager.CompactorRecipe recipe : CompactorManager.getRecipeList(CompactorManager.Mode.COIN)) {
            recipes.add(new CompactorRecipeWrapper(guiHelper, recipe, "thermalexpansion.compactor_mint"));
        }
        return recipes;
    }
    
    public CompactorRecipeCategoryCoin(final IGuiHelper guiHelper) {
        super(guiHelper);
        this.localizedName = StringHelper.localize("item.thermalexpansion.augment.machineCompactorCoin.name");
    }
    
    @Nonnull
    @Override
    public String getUid() {
        return "thermalexpansion.compactor_mint";
    }
}
