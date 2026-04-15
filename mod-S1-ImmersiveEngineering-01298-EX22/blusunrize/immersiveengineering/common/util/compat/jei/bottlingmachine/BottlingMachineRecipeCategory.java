// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.util.compat.jei.bottlingmachine;

import mezz.jei.api.recipe.IRecipeWrapper;
import mezz.jei.api.gui.IGuiFluidStackGroup;
import mezz.jei.api.gui.IGuiItemStackGroup;
import net.minecraftforge.fluids.FluidStack;
import blusunrize.immersiveengineering.common.util.compat.jei.JEIHelper;
import mezz.jei.api.ingredients.VanillaTypes;
import java.util.List;
import mezz.jei.api.ingredients.IIngredients;
import mezz.jei.api.gui.IRecipeLayout;
import net.minecraft.block.Block;
import blusunrize.immersiveengineering.common.blocks.metal.BlockTypes_MetalMultiblock;
import blusunrize.immersiveengineering.common.IEContent;
import mezz.jei.api.IGuiHelper;
import net.minecraft.item.ItemStack;
import mezz.jei.api.gui.IDrawable;
import net.minecraft.util.ResourceLocation;
import blusunrize.immersiveengineering.api.crafting.BottlingMachineRecipe;
import blusunrize.immersiveengineering.common.util.compat.jei.IERecipeCategory;

public class BottlingMachineRecipeCategory extends IERecipeCategory<BottlingMachineRecipe, BottlingMachineRecipeWrapper>
{
    public static ResourceLocation background;
    private final IDrawable tankOverlay;
    static ItemStack bottlignMachineStack;
    
    public BottlingMachineRecipeCategory(final IGuiHelper helper) {
        super("bottlingMachine", "tile.immersiveengineering.metal_multiblock.bottling_machine.name", (IDrawable)helper.createBlankDrawable(140, 50), BottlingMachineRecipe.class, new ItemStack[] { new ItemStack((Block)IEContent.blockMetalMultiblock, 1, BlockTypes_MetalMultiblock.BOTTLING_MACHINE.getMeta()) });
        this.tankOverlay = (IDrawable)helper.createDrawable(BottlingMachineRecipeCategory.background, 177, 31, 20, 51, -2, 2, -2, 2);
        BottlingMachineRecipeCategory.bottlignMachineStack = new ItemStack((Block)IEContent.blockMetalMultiblock, 1, BlockTypes_MetalMultiblock.BOTTLING_MACHINE.getMeta());
    }
    
    public void setRecipe(final IRecipeLayout recipeLayout, final BottlingMachineRecipeWrapper recipeWrapper, final IIngredients ingredients) {
        final IGuiItemStackGroup guiItemStacks = recipeLayout.getItemStacks();
        guiItemStacks.init(0, true, 0, 12);
        guiItemStacks.init(1, false, 100, 12);
        guiItemStacks.set(0, (List)ingredients.getInputs(VanillaTypes.ITEM).get(0));
        guiItemStacks.set(1, (List)ingredients.getOutputs(VanillaTypes.ITEM).get(0));
        guiItemStacks.setBackground(0, JEIHelper.slotDrawable);
        guiItemStacks.setBackground(1, JEIHelper.slotDrawable);
        final IGuiFluidStackGroup guiFluidStacks = recipeLayout.getFluidStacks();
        final List<FluidStack> lfs = ingredients.getInputs(VanillaTypes.FLUID).get(0);
        guiFluidStacks.init(0, true, 75, 0, 16, 47, lfs.get(0).amount * 4, false, this.tankOverlay);
        guiFluidStacks.set(0, (List)lfs);
        guiFluidStacks.addTooltipCallback(JEIHelper.fluidTooltipCallback);
    }
    
    public IRecipeWrapper getRecipeWrapper(final BottlingMachineRecipe recipe) {
        return (IRecipeWrapper)new BottlingMachineRecipeWrapper(recipe);
    }
    
    static {
        BottlingMachineRecipeCategory.background = new ResourceLocation("immersiveengineering:textures/gui/fermenter.png");
    }
}
