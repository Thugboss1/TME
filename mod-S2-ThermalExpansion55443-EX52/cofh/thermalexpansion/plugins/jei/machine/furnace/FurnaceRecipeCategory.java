// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalexpansion.plugins.jei.machine.furnace;

import mezz.jei.api.recipe.IRecipeWrapper;
import mezz.jei.api.gui.IGuiItemStackGroup;
import net.minecraft.item.ItemStack;
import mezz.jei.api.ingredients.IIngredients;
import mezz.jei.api.gui.IRecipeLayout;
import net.minecraft.client.Minecraft;
import javax.annotation.Nonnull;
import cofh.core.util.helpers.StringHelper;
import cofh.thermalexpansion.plugins.jei.Drawables;
import cofh.thermalexpansion.util.managers.machine.FurnaceManager;
import java.util.ArrayList;
import java.util.List;
import cofh.thermalexpansion.block.machine.BlockMachine;
import cofh.thermalexpansion.gui.client.machine.GuiFurnace;
import java.util.Collection;
import mezz.jei.api.IModRegistry;
import mezz.jei.api.IGuiHelper;
import mezz.jei.api.IJeiHelpers;
import mezz.jei.api.recipe.IRecipeCategory;
import cofh.thermalexpansion.ThermalExpansion;
import mezz.jei.api.recipe.IRecipeCategoryRegistration;
import mezz.jei.api.gui.IDrawableStatic;
import cofh.thermalexpansion.plugins.jei.machine.BaseRecipeCategory;

public class FurnaceRecipeCategory extends BaseRecipeCategory<FurnaceRecipeWrapper>
{
    public static boolean enable;
    protected IDrawableStatic progress;
    protected IDrawableStatic speed;
    
    public static void register(final IRecipeCategoryRegistration registry) {
        final String category = "Plugins.JEI";
        if (!(FurnaceRecipeCategory.enable = ThermalExpansion.CONFIG_CLIENT.get(category, "Machine.Furnace", FurnaceRecipeCategory.enable))) {
            return;
        }
        final IJeiHelpers jeiHelpers = registry.getJeiHelpers();
        final IGuiHelper guiHelper = jeiHelpers.getGuiHelper();
        registry.addRecipeCategories(new IRecipeCategory[] { (IRecipeCategory)new FurnaceRecipeCategory(guiHelper) });
        registry.addRecipeCategories(new IRecipeCategory[] { (IRecipeCategory)new FurnaceRecipeCategoryFood(guiHelper) });
        registry.addRecipeCategories(new IRecipeCategory[] { (IRecipeCategory)new FurnaceRecipeCategoryOre(guiHelper) });
        registry.addRecipeCategories(new IRecipeCategory[] { (IRecipeCategory)new FurnaceRecipeCategoryPyrolysis(guiHelper) });
    }
    
    public static void initialize(final IModRegistry registry) {
        if (!FurnaceRecipeCategory.enable) {
            return;
        }
        final IJeiHelpers jeiHelpers = registry.getJeiHelpers();
        final IGuiHelper guiHelper = jeiHelpers.getGuiHelper();
        registry.addRecipes((Collection)getRecipes(guiHelper), "thermalexpansion.furnace");
        registry.addRecipeClickArea((Class)GuiFurnace.class, 79, 34, 24, 16, new String[] { "thermalexpansion.furnace", "thermalexpansion.furnace_food", "thermalexpansion.furnace_ore", "thermalexpansion.furnace_pyrolysis" });
        registry.addRecipeCatalyst((Object)BlockMachine.machineFurnace, new String[] { "thermalexpansion.furnace" });
        FurnaceRecipeCategoryFood.initialize(registry);
        FurnaceRecipeCategoryOre.initialize(registry);
        FurnaceRecipeCategoryPyrolysis.initialize(registry);
    }
    
    public static List<FurnaceRecipeWrapper> getRecipes(final IGuiHelper guiHelper) {
        final List<FurnaceRecipeWrapper> recipes = new ArrayList<FurnaceRecipeWrapper>();
        for (final FurnaceManager.FurnaceRecipe recipe : FurnaceManager.getRecipeList(false)) {
            recipes.add(new FurnaceRecipeWrapper(guiHelper, recipe));
        }
        return recipes;
    }
    
    public FurnaceRecipeCategory(final IGuiHelper guiHelper) {
        this.background = guiHelper.createDrawable(GuiFurnace.TEXTURE, 26, 11, 124, 62, 0, 0, 16, 24);
        this.energyMeter = Drawables.getDrawables(guiHelper).getEnergyEmpty();
        this.localizedName = StringHelper.localize("tile.thermalexpansion.machine.furnace.name");
        this.progress = Drawables.getDrawables(guiHelper).getProgress(0);
        this.speed = Drawables.getDrawables(guiHelper).getScale(4);
    }
    
    @Nonnull
    public String getUid() {
        return "thermalexpansion.furnace";
    }
    
    public void drawExtras(@Nonnull final Minecraft minecraft) {
        this.progress.draw(minecraft, 69, 23);
        this.speed.draw(minecraft, 43, 33);
        this.energyMeter.draw(minecraft, 2, 8);
    }
    
    public void setRecipe(final IRecipeLayout recipeLayout, final FurnaceRecipeWrapper recipeWrapper, final IIngredients ingredients) {
        final List<List<ItemStack>> inputs = ingredients.getInputs((Class)ItemStack.class);
        final List<List<ItemStack>> outputs = ingredients.getOutputs((Class)ItemStack.class);
        final IGuiItemStackGroup guiItemStacks = recipeLayout.getItemStacks();
        guiItemStacks.init(0, true, 42, 14);
        guiItemStacks.init(1, false, 105, 23);
        guiItemStacks.set(0, (List)inputs.get(0));
        guiItemStacks.set(1, (List)outputs.get(0));
    }
    
    static {
        FurnaceRecipeCategory.enable = true;
    }
}
