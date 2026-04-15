// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalexpansion.plugins.jei.machine.compactor;

import mezz.jei.api.recipe.IRecipeWrapper;
import mezz.jei.api.gui.IGuiItemStackGroup;
import net.minecraft.item.ItemStack;
import mezz.jei.api.ingredients.IIngredients;
import mezz.jei.api.gui.IRecipeLayout;
import net.minecraft.client.Minecraft;
import javax.annotation.Nonnull;
import cofh.core.util.helpers.StringHelper;
import cofh.thermalexpansion.plugins.jei.Drawables;
import cofh.thermalexpansion.util.managers.machine.CompactorManager;
import java.util.ArrayList;
import java.util.List;
import cofh.thermalexpansion.block.machine.BlockMachine;
import cofh.thermalexpansion.gui.client.machine.GuiCompactor;
import java.util.Collection;
import mezz.jei.api.IModRegistry;
import mezz.jei.api.IGuiHelper;
import mezz.jei.api.IJeiHelpers;
import mezz.jei.api.recipe.IRecipeCategory;
import cofh.thermalexpansion.ThermalExpansion;
import mezz.jei.api.recipe.IRecipeCategoryRegistration;
import mezz.jei.api.gui.IDrawableStatic;
import cofh.thermalexpansion.plugins.jei.machine.BaseRecipeCategory;

public class CompactorRecipeCategory extends BaseRecipeCategory<CompactorRecipeWrapper>
{
    public static boolean enable;
    protected IDrawableStatic progress;
    protected IDrawableStatic speed;
    
    public static void register(final IRecipeCategoryRegistration registry) {
        final String category = "Plugins.JEI";
        if (!(CompactorRecipeCategory.enable = ThermalExpansion.CONFIG_CLIENT.get(category, "Machine.Compactor", CompactorRecipeCategory.enable))) {
            return;
        }
        final IJeiHelpers jeiHelpers = registry.getJeiHelpers();
        final IGuiHelper guiHelper = jeiHelpers.getGuiHelper();
        registry.addRecipeCategories(new IRecipeCategory[] { (IRecipeCategory)new CompactorRecipeCategory(guiHelper) });
        registry.addRecipeCategories(new IRecipeCategory[] { (IRecipeCategory)new CompactorRecipeCategoryCoin(guiHelper) });
        registry.addRecipeCategories(new IRecipeCategory[] { (IRecipeCategory)new CompactorRecipeCategoryGear(guiHelper) });
    }
    
    public static void initialize(final IModRegistry registry) {
        if (!CompactorRecipeCategory.enable) {
            return;
        }
        final IJeiHelpers jeiHelpers = registry.getJeiHelpers();
        final IGuiHelper guiHelper = jeiHelpers.getGuiHelper();
        registry.addRecipes((Collection)getRecipes(guiHelper), "thermalexpansion.compactor");
        registry.addRecipeClickArea((Class)GuiCompactor.class, 79, 34, 24, 16, new String[] { "thermalexpansion.compactor", "thermalexpansion.compactor_mint", "thermalexpansion.compactor_gear" });
        registry.addRecipeCatalyst((Object)BlockMachine.machineCompactor, new String[] { "thermalexpansion.compactor" });
        CompactorRecipeCategoryCoin.initialize(registry);
        CompactorRecipeCategoryGear.initialize(registry);
    }
    
    public static List<CompactorRecipeWrapper> getRecipes(final IGuiHelper guiHelper) {
        final List<CompactorRecipeWrapper> recipes = new ArrayList<CompactorRecipeWrapper>();
        for (final CompactorManager.CompactorRecipe recipe : CompactorManager.getRecipeList(CompactorManager.Mode.ALL)) {
            recipes.add(new CompactorRecipeWrapper(guiHelper, recipe, "thermalexpansion.compactor"));
        }
        for (final CompactorManager.CompactorRecipe recipe : CompactorManager.getRecipeList(CompactorManager.Mode.PLATE)) {
            recipes.add(new CompactorRecipeWrapper(guiHelper, recipe, "thermalexpansion.compactor"));
        }
        return recipes;
    }
    
    public CompactorRecipeCategory(final IGuiHelper guiHelper) {
        this.background = guiHelper.createDrawable(GuiCompactor.TEXTURE, 26, 11, 124, 62, 0, 0, 16, 24);
        this.energyMeter = Drawables.getDrawables(guiHelper).getEnergyEmpty();
        this.localizedName = StringHelper.localize("tile.thermalexpansion.machine.compactor.name");
        this.progress = Drawables.getDrawables(guiHelper).getProgress(0);
        this.speed = Drawables.getDrawables(guiHelper).getScale(2);
    }
    
    @Nonnull
    public String getUid() {
        return "thermalexpansion.compactor";
    }
    
    public void drawExtras(@Nonnull final Minecraft minecraft) {
        this.progress.draw(minecraft, 69, 23);
        this.speed.draw(minecraft, 43, 33);
        this.energyMeter.draw(minecraft, 2, 8);
    }
    
    public void setRecipe(final IRecipeLayout recipeLayout, final CompactorRecipeWrapper recipeWrapper, final IIngredients ingredients) {
        final List<List<ItemStack>> inputs = ingredients.getInputs((Class)ItemStack.class);
        final List<List<ItemStack>> outputs = ingredients.getOutputs((Class)ItemStack.class);
        final IGuiItemStackGroup guiItemStacks = recipeLayout.getItemStacks();
        guiItemStacks.init(0, true, 42, 14);
        guiItemStacks.init(1, false, 105, 23);
        guiItemStacks.set(0, (List)inputs.get(0));
        guiItemStacks.set(1, (List)outputs.get(0));
    }
    
    static {
        CompactorRecipeCategory.enable = true;
    }
}
