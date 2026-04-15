// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.util.compat.jei.cokeoven;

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
import blusunrize.immersiveengineering.common.blocks.stone.BlockTypes_StoneDevices;
import blusunrize.immersiveengineering.common.IEContent;
import net.minecraft.item.ItemStack;
import mezz.jei.api.IGuiHelper;
import mezz.jei.api.gui.IDrawable;
import net.minecraft.util.ResourceLocation;
import blusunrize.immersiveengineering.api.crafting.CokeOvenRecipe;
import blusunrize.immersiveengineering.common.util.compat.jei.IERecipeCategory;

public class CokeOvenRecipeCategory extends IERecipeCategory<CokeOvenRecipe, CokeOvenRecipeWrapper>
{
    public static ResourceLocation background;
    private final IDrawable tankOverlay;
    
    public CokeOvenRecipeCategory(final IGuiHelper helper) {
        super("cokeoven", "tile.immersiveengineering.stone_device.coke_oven.name", (IDrawable)helper.createDrawable(CokeOvenRecipeCategory.background, 8, 13, 142, 60), CokeOvenRecipe.class, new ItemStack[] { new ItemStack((Block)IEContent.blockStoneDevice, 1, BlockTypes_StoneDevices.COKE_OVEN.getMeta()) });
        this.tankOverlay = (IDrawable)helper.createDrawable(CokeOvenRecipeCategory.background, 176, 31, 16, 47, -2, 2, -2, 2);
    }
    
    public void setRecipe(final IRecipeLayout recipeLayout, final CokeOvenRecipeWrapper recipeWrapper, final IIngredients ingredients) {
        final IGuiItemStackGroup guiItemStacks = recipeLayout.getItemStacks();
        guiItemStacks.init(0, true, 21, 21);
        guiItemStacks.init(1, false, 76, 21);
        guiItemStacks.set(0, (List)ingredients.getInputs(VanillaTypes.ITEM).get(0));
        if (ingredients.getOutputs(VanillaTypes.ITEM).size() > 0) {
            guiItemStacks.set(1, (List)ingredients.getOutputs(VanillaTypes.ITEM).get(0));
        }
        if (ingredients.getOutputs(VanillaTypes.FLUID).size() > 0) {
            final IGuiFluidStackGroup guiFluidStacks = recipeLayout.getFluidStacks();
            final List<FluidStack> lfs = ingredients.getOutputs(VanillaTypes.FLUID).get(0);
            final int capacity = (lfs.get(0).amount <= 1000) ? 4000 : 12000;
            guiFluidStacks.init(0, false, 121, 7, 16, 47, capacity, false, this.tankOverlay);
            guiFluidStacks.set(0, (List)lfs);
            guiFluidStacks.addTooltipCallback(JEIHelper.fluidTooltipCallback);
        }
    }
    
    public IRecipeWrapper getRecipeWrapper(final CokeOvenRecipe recipe) {
        return (IRecipeWrapper)new CokeOvenRecipeWrapper(recipe);
    }
    
    static {
        CokeOvenRecipeCategory.background = new ResourceLocation("immersiveengineering:textures/gui/coke_oven.png");
    }
}
