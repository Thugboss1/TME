// 
// Decompiled by Procyon v0.6.0
// 

package mezz.jei.plugins.jei.debug;

import mezz.jei.api.recipe.IRecipeWrapper;
import java.util.Collections;
import mezz.jei.api.gui.IGuiIngredientGroup;
import java.util.List;
import mezz.jei.api.gui.IGuiFluidStackGroup;
import mezz.jei.api.gui.IGuiItemStackGroup;
import mezz.jei.plugins.jei.ingredients.DebugIngredient;
import net.minecraftforge.fluids.FluidStack;
import net.minecraft.item.ItemStack;
import net.minecraft.init.Items;
import mezz.jei.api.ingredients.IIngredients;
import mezz.jei.api.gui.IRecipeLayout;
import mezz.jei.api.ingredients.IIngredientHelper;
import mezz.jei.api.ingredients.IIngredientRegistry;
import mezz.jei.api.IIngredientListOverlay;
import mezz.jei.api.IIngredientFilter;
import mezz.jei.api.IJeiRuntime;
import mezz.jei.plugins.jei.JEIInternalPlugin;
import net.minecraft.client.Minecraft;
import net.minecraft.util.ResourceLocation;
import mezz.jei.config.Constants;
import mezz.jei.api.IGuiHelper;
import mezz.jei.api.gui.IDrawable;
import mezz.jei.api.recipe.IRecipeCategory;

public class DebugRecipeCategory implements IRecipeCategory<DebugRecipe>
{
    public static final int RECIPE_WIDTH = 160;
    public static final int RECIPE_HEIGHT = 60;
    private final IDrawable background;
    private final String localizedName;
    private final IDrawable tankBackground;
    private final IDrawable tankOverlay;
    
    public DebugRecipeCategory(final IGuiHelper guiHelper) {
        this.background = guiHelper.createBlankDrawable(160, 60);
        this.localizedName = "debug";
        final ResourceLocation backgroundTexture = new ResourceLocation(Constants.RESOURCE_DOMAIN, "textures/gui/debug.png");
        this.tankBackground = guiHelper.drawableBuilder(backgroundTexture, 220, 196, 18, 60).addPadding(-1, -1, -1, -1).build();
        this.tankOverlay = guiHelper.drawableBuilder(backgroundTexture, 238, 196, 18, 60).addPadding(-1, -1, -1, -1).build();
    }
    
    @Override
    public String getUid() {
        return "debug";
    }
    
    @Override
    public String getTitle() {
        return this.localizedName;
    }
    
    @Override
    public String getModName() {
        return "Just Enough Items";
    }
    
    @Override
    public IDrawable getBackground() {
        return this.background;
    }
    
    @Override
    public void drawExtras(final Minecraft minecraft) {
        final IJeiRuntime runtime = JEIInternalPlugin.jeiRuntime;
        if (runtime != null) {
            final IIngredientFilter ingredientFilter = runtime.getIngredientFilter();
            minecraft.field_71466_p.func_78276_b(ingredientFilter.getFilterText(), 20, 52, 0);
            final IIngredientListOverlay ingredientListOverlay = runtime.getIngredientListOverlay();
            final Object ingredientUnderMouse = ingredientListOverlay.getIngredientUnderMouse();
            if (ingredientUnderMouse != null) {
                this.drawIngredientName(minecraft, ingredientUnderMouse);
            }
        }
    }
    
    private <T> void drawIngredientName(final Minecraft minecraft, final T ingredient) {
        final IIngredientRegistry ingredientRegistry = JEIInternalPlugin.ingredientRegistry;
        if (ingredientRegistry != null) {
            final IIngredientHelper<T> ingredientHelper = ingredientRegistry.getIngredientHelper(ingredient);
            final String jeiUid = ingredientHelper.getUniqueId(ingredient);
            minecraft.field_71466_p.func_78276_b(jeiUid, 50, 52, 0);
        }
    }
    
    @Override
    public void setRecipe(final IRecipeLayout recipeLayout, final DebugRecipe recipeWrapper, final IIngredients ingredients) {
        final IGuiItemStackGroup guiItemStacks = recipeLayout.getItemStacks();
        guiItemStacks.addTooltipCallback((slotIndex, input, ingredient, tooltip) -> {
            if (input) {
                tooltip.add(slotIndex + " Input itemStack");
            }
            else {
                tooltip.add(slotIndex + " Output itemStack");
            }
            return;
        });
        guiItemStacks.init(0, false, 70, 0);
        guiItemStacks.init(1, true, 110, 0);
        guiItemStacks.set(0, new ItemStack(Items.field_151131_as));
        guiItemStacks.set(1, new ItemStack(Items.field_151129_at));
        final IGuiFluidStackGroup guiFluidStacks = recipeLayout.getFluidStacks();
        guiFluidStacks.addTooltipCallback((slotIndex, input, ingredient, tooltip) -> {
            if (input) {
                tooltip.add(slotIndex + " Input fluidStack");
            }
            else {
                tooltip.add(slotIndex + " Output fluidStack");
            }
            return;
        });
        guiFluidStacks.init(0, false, 90, 0, 16, 58, 16000, false, this.tankOverlay);
        guiFluidStacks.init(1, true, 24, 0, 12, 47, 2000, true, null);
        guiFluidStacks.setBackground(0, this.tankBackground);
        final List<FluidStack> fluidInputs = recipeWrapper.getFluidInputs();
        guiFluidStacks.set(0, (FluidStack)fluidInputs.get(0));
        guiFluidStacks.set(1, (FluidStack)fluidInputs.get(1));
        final IGuiIngredientGroup<DebugIngredient> debugIngredientsGroup = recipeLayout.getIngredientsGroup(DebugIngredient.TYPE);
        debugIngredientsGroup.addTooltipCallback((slotIndex, input, ingredient, tooltip) -> {
            if (input) {
                tooltip.add(slotIndex + " Input DebugIngredient");
            }
            else {
                tooltip.add(slotIndex + " Output DebugIngredient");
            }
            return;
        });
        debugIngredientsGroup.init(0, true, 40, 0);
        debugIngredientsGroup.init(1, false, 40, 16);
        debugIngredientsGroup.init(2, false, 40, 32);
        debugIngredientsGroup.set(ingredients);
    }
    
    @Override
    public List<String> getTooltipStrings(final int mouseX, final int mouseY) {
        return Collections.singletonList("Debug Recipe Category Tooltip");
    }
}
