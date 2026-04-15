// 
// Decompiled by Procyon v0.6.0
// 

package forestry.factory.recipes.jei.carpenter;

import forestry.core.render.ForestryResource;
import mezz.jei.api.recipe.IRecipeWrapper;
import net.minecraftforge.fluids.FluidStack;
import forestry.api.recipes.IDescriptiveRecipe;
import net.minecraft.item.ItemStack;
import mezz.jei.api.gui.IGuiFluidStackGroup;
import mezz.jei.api.gui.IGuiItemStackGroup;
import mezz.jei.api.gui.IGuiIngredientGroup;
import java.util.List;
import mezz.jei.api.ingredients.VanillaTypes;
import forestry.api.recipes.ICarpenterRecipe;
import mezz.jei.api.ingredients.IIngredients;
import mezz.jei.api.gui.IRecipeLayout;
import net.minecraft.client.Minecraft;
import mezz.jei.api.gui.IDrawableStatic;
import mezz.jei.api.IGuiHelper;
import mezz.jei.api.gui.IDrawable;
import mezz.jei.api.gui.IDrawableAnimated;
import mezz.jei.api.gui.ICraftingGridHelper;
import net.minecraft.util.ResourceLocation;
import forestry.core.recipes.jei.ForestryRecipeCategory;

public class CarpenterRecipeCategory extends ForestryRecipeCategory<CarpenterRecipeWrapper>
{
    private static final int boxSlot = 0;
    private static final int craftOutputSlot = 1;
    private static final int craftInputSlot = 2;
    private static final int inputTank = 0;
    private static final ResourceLocation guiTexture;
    private final ICraftingGridHelper craftingGridHelper;
    private final IDrawableAnimated arrow;
    private final IDrawable tankOverlay;
    
    public CarpenterRecipeCategory(final IGuiHelper guiHelper) {
        super((IDrawable)guiHelper.createDrawable(CarpenterRecipeCategory.guiTexture, 9, 16, 158, 61), "tile.for.carpenter.name");
        this.craftingGridHelper = guiHelper.createCraftingGridHelper(2, 1);
        final IDrawableStatic arrowDrawable = guiHelper.createDrawable(CarpenterRecipeCategory.guiTexture, 176, 59, 4, 17);
        this.arrow = guiHelper.createAnimatedDrawable(arrowDrawable, 200, IDrawableAnimated.StartDirection.BOTTOM, false);
        this.tankOverlay = (IDrawable)guiHelper.createDrawable(CarpenterRecipeCategory.guiTexture, 176, 0, 16, 58);
    }
    
    public String getUid() {
        return "forestry.carpenter";
    }
    
    public void drawExtras(final Minecraft minecraft) {
        this.arrow.draw(minecraft, 89, 34);
    }
    
    public void setRecipe(final IRecipeLayout recipeLayout, final CarpenterRecipeWrapper recipeWrapper, final IIngredients ingredients) {
        final IGuiItemStackGroup guiItemStacks = recipeLayout.getItemStacks();
        final IGuiFluidStackGroup guiFluidStacks = recipeLayout.getFluidStacks();
        guiItemStacks.init(0, true, 73, 3);
        guiItemStacks.init(1, false, 70, 34);
        for (int y = 0; y < 3; ++y) {
            for (int x = 0; x < 3; ++x) {
                final int index = 2 + x + y * 3;
                guiItemStacks.init(index, true, x * 18, 3 + y * 18);
            }
        }
        guiFluidStacks.init(0, true, 141, 1, 16, 58, 10000, false, this.tankOverlay);
        final ICarpenterRecipe recipe = recipeWrapper.getRecipe();
        final ItemStack box = recipe.getBox();
        if (!box.func_190926_b()) {
            guiItemStacks.set(0, box);
        }
        final List<List<ItemStack>> outputs = ingredients.getOutputs(VanillaTypes.ITEM);
        guiItemStacks.set(1, (List)outputs.get(0));
        final IDescriptiveRecipe craftingGridRecipe = recipe.getCraftingGridRecipe();
        final List<List<ItemStack>> craftingInputs = recipeWrapper.getInputStacks();
        this.craftingGridHelper.setInputs((IGuiIngredientGroup)guiItemStacks, (List)craftingInputs, craftingGridRecipe.getWidth(), craftingGridRecipe.getHeight());
        final List<List<FluidStack>> fluidInputs = ingredients.getInputs(VanillaTypes.FLUID);
        if (!fluidInputs.isEmpty()) {
            guiFluidStacks.set(0, (List)fluidInputs.get(0));
        }
    }
    
    static {
        guiTexture = new ForestryResource("textures/gui/carpenter.png");
    }
}
