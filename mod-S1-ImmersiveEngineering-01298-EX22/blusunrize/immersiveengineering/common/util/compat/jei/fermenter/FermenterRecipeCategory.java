// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.util.compat.jei.fermenter;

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
import blusunrize.immersiveengineering.api.crafting.FermenterRecipe;
import blusunrize.immersiveengineering.common.util.compat.jei.IERecipeCategory;

public class FermenterRecipeCategory extends IERecipeCategory<FermenterRecipe, FermenterRecipeWrapper>
{
    public static ResourceLocation background;
    private final IDrawable tankOverlay;
    
    public FermenterRecipeCategory(final IGuiHelper helper) {
        super("fermenter", "tile.immersiveengineering.metal_multiblock.fermenter.name", (IDrawable)helper.createDrawable(FermenterRecipeCategory.background, 6, 12, 164, 59), FermenterRecipe.class, new ItemStack[] { new ItemStack((Block)IEContent.blockMetalMultiblock, 1, BlockTypes_MetalMultiblock.FERMENTER.getMeta()) });
        this.tankOverlay = (IDrawable)helper.createDrawable(FermenterRecipeCategory.background, 177, 31, 16, 47, -2, 2, -2, 2);
    }
    
    public void setRecipe(final IRecipeLayout recipeLayout, final FermenterRecipeWrapper recipeWrapper, final IIngredients ingredients) {
        final IGuiItemStackGroup guiItemStacks = recipeLayout.getItemStacks();
        guiItemStacks.init(0, true, 1, 6);
        guiItemStacks.init(1, false, 84, 40);
        guiItemStacks.set(0, (List)ingredients.getInputs(VanillaTypes.ITEM).get(0));
        if (ingredients.getOutputs(VanillaTypes.ITEM).size() > 0) {
            guiItemStacks.set(1, (List)ingredients.getOutputs(VanillaTypes.ITEM).get(0));
        }
        if (ingredients.getOutputs(VanillaTypes.FLUID).size() > 0) {
            final IGuiFluidStackGroup guiFluidStacks = recipeLayout.getFluidStacks();
            final List<FluidStack> lfs = ingredients.getOutputs(VanillaTypes.FLUID).get(0);
            guiFluidStacks.init(0, false, 106, 9, 16, 47, lfs.get(0).amount * 4, false, this.tankOverlay);
            guiFluidStacks.set(0, (List)lfs);
            guiFluidStacks.addTooltipCallback(JEIHelper.fluidTooltipCallback);
        }
    }
    
    public IRecipeWrapper getRecipeWrapper(final FermenterRecipe recipe) {
        return (IRecipeWrapper)new FermenterRecipeWrapper(recipe);
    }
    
    static {
        FermenterRecipeCategory.background = new ResourceLocation("immersiveengineering:textures/gui/fermenter.png");
    }
}
