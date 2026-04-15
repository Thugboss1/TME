// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.util.compat.jei.refinery;

import mezz.jei.api.recipe.IRecipeWrapper;
import mezz.jei.api.gui.IGuiFluidStackGroup;
import blusunrize.immersiveengineering.common.util.compat.jei.JEIHelper;
import net.minecraftforge.fluids.FluidStack;
import java.util.List;
import mezz.jei.api.ingredients.VanillaTypes;
import mezz.jei.api.ingredients.IIngredients;
import mezz.jei.api.gui.IRecipeLayout;
import net.minecraft.block.Block;
import blusunrize.immersiveengineering.common.blocks.metal.BlockTypes_MetalMultiblock;
import blusunrize.immersiveengineering.common.IEContent;
import net.minecraft.item.ItemStack;
import mezz.jei.api.IGuiHelper;
import mezz.jei.api.gui.IDrawable;
import net.minecraft.util.ResourceLocation;
import blusunrize.immersiveengineering.api.crafting.RefineryRecipe;
import blusunrize.immersiveengineering.common.util.compat.jei.IERecipeCategory;

public class RefineryRecipeCategory extends IERecipeCategory<RefineryRecipe, RefineryRecipeWrapper>
{
    public static ResourceLocation background;
    private final IDrawable tankOverlay;
    
    public RefineryRecipeCategory(final IGuiHelper helper) {
        super("refinery", "tile.immersiveengineering.metal_multiblock.refinery.name", (IDrawable)helper.createDrawable(RefineryRecipeCategory.background, 6, 10, 164, 62), RefineryRecipe.class, new ItemStack[] { new ItemStack((Block)IEContent.blockMetalMultiblock, 1, BlockTypes_MetalMultiblock.REFINERY.getMeta()) });
        this.tankOverlay = (IDrawable)helper.createDrawable(RefineryRecipeCategory.background, 177, 31, 16, 47, -2, 2, -2, 2);
    }
    
    public void setRecipe(final IRecipeLayout recipeLayout, final RefineryRecipeWrapper recipeWrapper, final IIngredients ingredients) {
        final List<List<FluidStack>> inputs = ingredients.getInputs(VanillaTypes.FLUID);
        final List<FluidStack> output = ingredients.getOutputs(VanillaTypes.FLUID).get(0);
        final int tankAmount = Math.max(inputs.get(0).get(0).amount, output.get(0).amount) * 4;
        final IGuiFluidStackGroup guiFluidStacks = recipeLayout.getFluidStacks();
        if (inputs.size() > 0) {
            guiFluidStacks.init(0, true, 7, 10, 16, 47, tankAmount, false, this.tankOverlay);
            guiFluidStacks.set(0, (List)inputs.get(0));
            if (inputs.size() > 1) {
                guiFluidStacks.init(1, true, 55, 10, 16, 47, tankAmount, false, this.tankOverlay);
                guiFluidStacks.set(1, (List)inputs.get(1));
            }
        }
        guiFluidStacks.init(2, false, 103, 10, 16, 47, tankAmount, false, this.tankOverlay);
        guiFluidStacks.set(2, (List)output);
        guiFluidStacks.addTooltipCallback(JEIHelper.fluidTooltipCallback);
    }
    
    public IRecipeWrapper getRecipeWrapper(final RefineryRecipe recipe) {
        return (IRecipeWrapper)new RefineryRecipeWrapper(recipe);
    }
    
    static {
        RefineryRecipeCategory.background = new ResourceLocation("immersiveengineering:textures/gui/refinery.png");
    }
}
