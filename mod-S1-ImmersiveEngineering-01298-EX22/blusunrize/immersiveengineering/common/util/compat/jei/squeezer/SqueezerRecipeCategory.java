// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.util.compat.jei.squeezer;

import mezz.jei.api.recipe.IRecipeWrapper;
import mezz.jei.api.gui.IGuiFluidStackGroup;
import mezz.jei.api.gui.IGuiItemStackGroup;
import blusunrize.immersiveengineering.common.util.compat.jei.JEIHelper;
import net.minecraftforge.fluids.FluidStack;
import mezz.jei.api.ingredients.VanillaTypes;
import java.util.List;
import mezz.jei.api.ingredients.IIngredients;
import mezz.jei.api.gui.IRecipeLayout;
import net.minecraft.block.Block;
import blusunrize.immersiveengineering.common.blocks.metal.BlockTypes_MetalMultiblock;
import blusunrize.immersiveengineering.common.IEContent;
import net.minecraft.item.ItemStack;
import mezz.jei.api.IGuiHelper;
import mezz.jei.api.gui.IDrawable;
import net.minecraft.util.ResourceLocation;
import blusunrize.immersiveengineering.api.crafting.SqueezerRecipe;
import blusunrize.immersiveengineering.common.util.compat.jei.IERecipeCategory;

public class SqueezerRecipeCategory extends IERecipeCategory<SqueezerRecipe, SqueezerRecipeWrapper>
{
    public static ResourceLocation background;
    private final IDrawable tankOverlay;
    
    public SqueezerRecipeCategory(final IGuiHelper helper) {
        super("squeezer", "tile.immersiveengineering.metal_multiblock.squeezer.name", (IDrawable)helper.createDrawable(SqueezerRecipeCategory.background, 6, 12, 164, 59), SqueezerRecipe.class, new ItemStack[] { new ItemStack((Block)IEContent.blockMetalMultiblock, 1, BlockTypes_MetalMultiblock.SQUEEZER.getMeta()) });
        this.tankOverlay = (IDrawable)helper.createDrawable(SqueezerRecipeCategory.background, 177, 31, 16, 47, -2, 2, -2, 2);
    }
    
    public void setRecipe(final IRecipeLayout recipeLayout, final SqueezerRecipeWrapper recipeWrapper, final IIngredients ingredients) {
        final IGuiItemStackGroup guiItemStacks = recipeLayout.getItemStacks();
        final IGuiFluidStackGroup guiFluidStacks = recipeLayout.getFluidStacks();
        guiItemStacks.init(0, true, 1, 22);
        guiItemStacks.init(1, false, 84, 40);
        guiItemStacks.set(0, (List)ingredients.getInputs(VanillaTypes.ITEM).get(0));
        if (ingredients.getOutputs(VanillaTypes.FLUID).size() > 0) {
            guiItemStacks.set(1, (List)ingredients.getOutputs(VanillaTypes.ITEM).get(0));
        }
        if (ingredients.getOutputs(VanillaTypes.FLUID).size() > 0) {
            final List<FluidStack> lfs = ingredients.getOutputs(VanillaTypes.FLUID).get(0);
            guiFluidStacks.init(0, false, 106, 9, 16, 47, lfs.get(0).amount * 4, false, this.tankOverlay);
            guiFluidStacks.set(0, (List)lfs);
            guiFluidStacks.addTooltipCallback(JEIHelper.fluidTooltipCallback);
        }
        else {
            guiFluidStacks.init(0, false, 106, 9, 16, 47, 4000, false, this.tankOverlay);
        }
    }
    
    public IRecipeWrapper getRecipeWrapper(final SqueezerRecipe recipe) {
        return (IRecipeWrapper)new SqueezerRecipeWrapper(recipe);
    }
    
    static {
        SqueezerRecipeCategory.background = new ResourceLocation("immersiveengineering:textures/gui/squeezer.png");
    }
}
