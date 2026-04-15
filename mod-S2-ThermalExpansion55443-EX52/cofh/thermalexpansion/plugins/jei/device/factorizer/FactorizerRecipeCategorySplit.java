// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalexpansion.plugins.jei.device.factorizer;

import javax.annotation.Nonnull;
import cofh.core.util.helpers.StringHelper;
import cofh.thermalexpansion.util.managers.device.FactorizerManager;
import java.util.ArrayList;
import java.util.List;
import mezz.jei.api.IGuiHelper;
import mezz.jei.api.IJeiHelpers;
import cofh.thermalexpansion.block.device.BlockDevice;
import java.util.Collection;
import mezz.jei.api.IModRegistry;

public class FactorizerRecipeCategorySplit extends FactorizerRecipeCategory
{
    public static void initialize(final IModRegistry registry) {
        final IJeiHelpers jeiHelpers = registry.getJeiHelpers();
        final IGuiHelper guiHelper = jeiHelpers.getGuiHelper();
        registry.addRecipes((Collection)getRecipes(guiHelper), "thermalexpansion.factorizer_split");
        registry.addRecipeCatalyst((Object)BlockDevice.deviceFactorizer, new String[] { "thermalexpansion.factorizer_split" });
    }
    
    public static List<FactorizerRecipeWrapper> getRecipes(final IGuiHelper guiHelper) {
        final List<FactorizerRecipeWrapper> recipes = new ArrayList<FactorizerRecipeWrapper>();
        for (final FactorizerManager.FactorizerRecipe recipe : FactorizerManager.getRecipeList(true)) {
            recipes.add(new FactorizerRecipeWrapper(guiHelper, recipe, "thermalexpansion.factorizer_split"));
        }
        return recipes;
    }
    
    public FactorizerRecipeCategorySplit(final IGuiHelper guiHelper) {
        super(guiHelper);
        this.localizedName = this.localizedName + " - " + StringHelper.localize("gui.thermalexpansion.jei.factorizer.modeSplit");
    }
    
    @Nonnull
    public String getUid() {
        return "thermalexpansion.factorizer_split";
    }
}
