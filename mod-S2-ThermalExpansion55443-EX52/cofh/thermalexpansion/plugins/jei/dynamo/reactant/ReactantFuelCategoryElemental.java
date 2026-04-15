// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalexpansion.plugins.jei.dynamo.reactant;

import javax.annotation.Nonnull;
import cofh.core.util.helpers.StringHelper;
import cofh.thermalexpansion.util.managers.dynamo.ReactantManager;
import java.util.ArrayList;
import java.util.List;
import mezz.jei.api.IGuiHelper;
import mezz.jei.api.IJeiHelpers;
import cofh.thermalexpansion.block.dynamo.BlockDynamo;
import cofh.thermalexpansion.item.ItemAugment;
import java.util.Collection;
import mezz.jei.api.IModRegistry;

public class ReactantFuelCategoryElemental extends ReactantFuelCategory
{
    public static void initialize(final IModRegistry registry) {
        final IJeiHelpers jeiHelpers = registry.getJeiHelpers();
        final IGuiHelper guiHelper = jeiHelpers.getGuiHelper();
        registry.addRecipes((Collection)getRecipes(guiHelper), "thermalexpansion.reactant_elemental");
        registry.addRecipeCatalyst((Object)ItemAugment.dynamoReactantElemental, new String[] { "thermalexpansion.reactant_elemental" });
        registry.addRecipeCatalyst((Object)BlockDynamo.dynamoReactant, new String[] { "thermalexpansion.reactant_elemental" });
    }
    
    public static List<ReactantFuelWrapper> getRecipes(final IGuiHelper guiHelper) {
        final List<ReactantFuelWrapper> recipes = new ArrayList<ReactantFuelWrapper>();
        for (final ReactantManager.Reaction reaction : ReactantManager.getReactionList()) {
            if (ReactantManager.reactionExistsElemental(reaction.getReactant(), reaction.getFluid())) {
                recipes.add(new ReactantFuelWrapper(guiHelper, reaction, "thermalexpansion.reactant_elemental"));
            }
        }
        return recipes;
    }
    
    public ReactantFuelCategoryElemental(final IGuiHelper guiHelper) {
        super(guiHelper);
        this.localizedName = StringHelper.localize("item.thermalexpansion.augment.dynamoReactantElemental.name");
    }
    
    @Nonnull
    @Override
    public String getUid() {
        return "thermalexpansion.reactant_elemental";
    }
}
