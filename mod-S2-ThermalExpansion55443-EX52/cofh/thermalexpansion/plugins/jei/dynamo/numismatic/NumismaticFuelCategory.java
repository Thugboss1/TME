// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalexpansion.plugins.jei.dynamo.numismatic;

import mezz.jei.api.recipe.IRecipeWrapper;
import mezz.jei.api.gui.IGuiItemStackGroup;
import mezz.jei.api.ingredients.IIngredients;
import mezz.jei.api.gui.IRecipeLayout;
import javax.annotation.Nonnull;
import cofh.core.util.helpers.StringHelper;
import cofh.thermalexpansion.plugins.jei.Drawables;
import net.minecraft.item.ItemStack;
import java.util.Iterator;
import cofh.core.inventory.ComparableItemStack;
import cofh.thermalexpansion.util.managers.dynamo.NumismaticManager;
import java.util.ArrayList;
import java.util.List;
import cofh.thermalexpansion.block.dynamo.BlockDynamo;
import cofh.thermalexpansion.gui.client.dynamo.GuiDynamoNumismatic;
import java.util.Collection;
import mezz.jei.api.IModRegistry;
import mezz.jei.api.IGuiHelper;
import mezz.jei.api.IJeiHelpers;
import mezz.jei.api.recipe.IRecipeCategory;
import cofh.thermalexpansion.ThermalExpansion;
import mezz.jei.api.recipe.IRecipeCategoryRegistration;
import cofh.thermalexpansion.plugins.jei.dynamo.BaseFuelCategory;

public class NumismaticFuelCategory extends BaseFuelCategory<NumismaticFuelWrapper>
{
    public static boolean enable;
    
    public static void register(final IRecipeCategoryRegistration registry) {
        final String category = "Plugins.JEI";
        if (!(NumismaticFuelCategory.enable = ThermalExpansion.CONFIG_CLIENT.get(category, "Dynamo.Numismatic", NumismaticFuelCategory.enable))) {
            return;
        }
        final IJeiHelpers jeiHelpers = registry.getJeiHelpers();
        final IGuiHelper guiHelper = jeiHelpers.getGuiHelper();
        registry.addRecipeCategories(new IRecipeCategory[] { (IRecipeCategory)new NumismaticFuelCategory(guiHelper) });
        registry.addRecipeCategories(new IRecipeCategory[] { (IRecipeCategory)new NumismaticFuelCategoryGem(guiHelper) });
    }
    
    public static void initialize(final IModRegistry registry) {
        if (!NumismaticFuelCategory.enable) {
            return;
        }
        final IJeiHelpers jeiHelpers = registry.getJeiHelpers();
        final IGuiHelper guiHelper = jeiHelpers.getGuiHelper();
        registry.addRecipes((Collection)getRecipes(guiHelper), "thermalexpansion.numismatic");
        registry.addRecipeClickArea((Class)GuiDynamoNumismatic.class, 115, 35, 16, 16, new String[] { "thermalexpansion.numismatic", "thermalexpansion.numismatic_gem" });
        registry.addRecipeCatalyst((Object)BlockDynamo.dynamoNumismatic, new String[] { "thermalexpansion.numismatic" });
        NumismaticFuelCategoryGem.initialize(registry);
    }
    
    public static List<NumismaticFuelWrapper> getRecipes(final IGuiHelper guiHelper) {
        final List<NumismaticFuelWrapper> recipes = new ArrayList<NumismaticFuelWrapper>();
        for (final ComparableItemStack fuel : NumismaticManager.getFuels()) {
            final ItemStack fuelStack = fuel.toItemStack();
            recipes.add(new NumismaticFuelWrapper(guiHelper, fuelStack, NumismaticManager.getFuelEnergy(fuelStack)));
        }
        return recipes;
    }
    
    public NumismaticFuelCategory(final IGuiHelper guiHelper) {
        this.background = guiHelper.createDrawable(GuiDynamoNumismatic.TEXTURE, 26, 11, 70, 62, 0, 0, 16, 78);
        this.energyMeter = Drawables.getDrawables(guiHelper).getEnergyEmpty();
        this.durationEmpty = Drawables.getDrawables(guiHelper).getScale(0);
        this.localizedName = StringHelper.localize("tile.thermalexpansion.dynamo.numismatic.name");
    }
    
    @Nonnull
    public String getUid() {
        return "thermalexpansion.numismatic";
    }
    
    public void setRecipe(final IRecipeLayout recipeLayout, final NumismaticFuelWrapper recipeWrapper, final IIngredients ingredients) {
        final List<List<ItemStack>> inputs = ingredients.getInputs((Class)ItemStack.class);
        final IGuiItemStackGroup guiItemStacks = recipeLayout.getItemStacks();
        guiItemStacks.init(0, true, 33, 23);
        guiItemStacks.set(0, (List)inputs.get(0));
    }
    
    static {
        NumismaticFuelCategory.enable = true;
    }
}
