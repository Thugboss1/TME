// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalexpansion.plugins.jei.device.factorizer;

import mezz.jei.api.recipe.IRecipeWrapper;
import mezz.jei.api.gui.IGuiItemStackGroup;
import java.util.List;
import net.minecraft.item.ItemStack;
import mezz.jei.api.ingredients.IIngredients;
import mezz.jei.api.gui.IRecipeLayout;
import cofh.core.util.helpers.StringHelper;
import cofh.thermalexpansion.gui.client.device.GuiFactorizer;
import mezz.jei.api.IModRegistry;
import mezz.jei.api.IGuiHelper;
import mezz.jei.api.IJeiHelpers;
import mezz.jei.api.recipe.IRecipeCategory;
import cofh.thermalexpansion.ThermalExpansion;
import mezz.jei.api.recipe.IRecipeCategoryRegistration;
import cofh.thermalexpansion.plugins.jei.machine.BaseRecipeCategory;

public abstract class FactorizerRecipeCategory extends BaseRecipeCategory<FactorizerRecipeWrapper>
{
    public static boolean enable;
    
    public static void register(final IRecipeCategoryRegistration registry) {
        final String category = "Plugins.JEI";
        if (!(FactorizerRecipeCategory.enable = ThermalExpansion.CONFIG_CLIENT.get(category, "Device.Factorizer", FactorizerRecipeCategory.enable))) {
            return;
        }
        final IJeiHelpers jeiHelpers = registry.getJeiHelpers();
        final IGuiHelper guiHelper = jeiHelpers.getGuiHelper();
        registry.addRecipeCategories(new IRecipeCategory[] { (IRecipeCategory)new FactorizerRecipeCategoryCombine(guiHelper) });
        registry.addRecipeCategories(new IRecipeCategory[] { (IRecipeCategory)new FactorizerRecipeCategorySplit(guiHelper) });
    }
    
    public static void initialize(final IModRegistry registry) {
        if (!FactorizerRecipeCategory.enable) {
            return;
        }
        FactorizerRecipeCategoryCombine.initialize(registry);
        FactorizerRecipeCategorySplit.initialize(registry);
        registry.addRecipeClickArea((Class)GuiFactorizer.class, 79, 25, 24, 16, new String[] { "thermalexpansion.factorizer_combine", "thermalexpansion.factorizer_split" });
    }
    
    public FactorizerRecipeCategory(final IGuiHelper guiHelper) {
        this.background = guiHelper.createDrawable(GuiFactorizer.TEXTURE, 26, 11, 124, 62, 0, 0, 16, 24);
        this.localizedName = StringHelper.localize("tile.thermalexpansion.device.factorizer.name");
    }
    
    public void setRecipe(final IRecipeLayout recipeLayout, final FactorizerRecipeWrapper recipeWrapper, final IIngredients ingredients) {
        final List<List<ItemStack>> inputs = ingredients.getInputs((Class)ItemStack.class);
        final List<List<ItemStack>> outputs = ingredients.getOutputs((Class)ItemStack.class);
        final IGuiItemStackGroup guiItemStacks = recipeLayout.getItemStacks();
        guiItemStacks.init(0, true, 33, 14);
        guiItemStacks.init(1, false, 105, 14);
        guiItemStacks.set(0, (List)inputs.get(0));
        guiItemStacks.set(1, (List)outputs.get(0));
    }
    
    static {
        FactorizerRecipeCategory.enable = true;
    }
}
