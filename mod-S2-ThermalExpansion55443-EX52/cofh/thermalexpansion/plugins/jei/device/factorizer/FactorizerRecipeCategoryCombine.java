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

public class FactorizerRecipeCategoryCombine extends FactorizerRecipeCategory
{
    public static void initialize(final IModRegistry registry) {
        final IJeiHelpers jeiHelpers = registry.getJeiHelpers();
        final IGuiHelper guiHelper = jeiHelpers.getGuiHelper();
        registry.addRecipes((Collection)getRecipes(guiHelper), "thermalexpansion.factorizer_combine");
        registry.addRecipeCatalyst((Object)BlockDevice.deviceFactorizer, new String[] { "thermalexpansion.factorizer_combine" });
    }
    
    public static List<FactorizerRecipeWrapper> getRecipes(final IGuiHelper guiHelper) {
        final List<FactorizerRecipeWrapper> recipes = new ArrayList<FactorizerRecipeWrapper>();
        for (final FactorizerManager.FactorizerRecipe recipe : FactorizerManager.getRecipeList(false)) {
            recipes.add(new FactorizerRecipeWrapper(guiHelper, recipe, "thermalexpansion.factorizer_combine"));
        }
        return recipes;
    }
    
    public FactorizerRecipeCategoryCombine(final IGuiHelper guiHelper) {
        super(guiHelper);
        this.localizedName = this.localizedName + " - " + StringHelper.localize("gui.thermalexpansion.jei.factorizer.modeCombine");
    }
    
    @Nonnull
    public String getUid() {
        return "thermalexpansion.factorizer_combine";
    }
}
