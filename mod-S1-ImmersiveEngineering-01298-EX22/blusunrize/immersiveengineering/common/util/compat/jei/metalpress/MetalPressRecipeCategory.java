// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.util.compat.jei.metalpress;

import mezz.jei.api.recipe.IRecipeWrapper;
import mezz.jei.api.gui.IGuiItemStackGroup;
import mezz.jei.api.ingredients.VanillaTypes;
import blusunrize.immersiveengineering.common.util.compat.jei.JEIHelper;
import java.util.List;
import mezz.jei.api.ingredients.IIngredients;
import mezz.jei.api.gui.IRecipeLayout;
import net.minecraft.client.Minecraft;
import mezz.jei.api.gui.IDrawable;
import net.minecraft.block.Block;
import blusunrize.immersiveengineering.common.blocks.metal.BlockTypes_MetalMultiblock;
import blusunrize.immersiveengineering.common.IEContent;
import mezz.jei.api.IGuiHelper;
import net.minecraft.item.ItemStack;
import blusunrize.immersiveengineering.api.crafting.MetalPressRecipe;
import blusunrize.immersiveengineering.common.util.compat.jei.IERecipeCategory;

public class MetalPressRecipeCategory extends IERecipeCategory<MetalPressRecipe, MetalPressRecipeWrapper>
{
    static ItemStack metalPressStack;
    
    public MetalPressRecipeCategory(final IGuiHelper helper) {
        super("metalPress", "tile.immersiveengineering.metal_multiblock.metal_press.name", (IDrawable)helper.createBlankDrawable(140, 50), MetalPressRecipe.class, new ItemStack[] { new ItemStack((Block)IEContent.blockMetalMultiblock, 1, BlockTypes_MetalMultiblock.METAL_PRESS.getMeta()) });
        MetalPressRecipeCategory.metalPressStack = new ItemStack((Block)IEContent.blockMetalMultiblock, 1, BlockTypes_MetalMultiblock.METAL_PRESS.getMeta());
    }
    
    @Override
    public void drawExtras(final Minecraft minecraft) {
    }
    
    public void setRecipe(final IRecipeLayout recipeLayout, final MetalPressRecipeWrapper recipeWrapper, final IIngredients ingredients) {
        final IGuiItemStackGroup guiItemStacks = recipeLayout.getItemStacks();
        guiItemStacks.init(0, true, 20, 3);
        guiItemStacks.init(1, true, 71, 0);
        guiItemStacks.init(2, false, 102, 3);
        guiItemStacks.set(0, (List)recipeWrapper.recipeInputs[0]);
        guiItemStacks.setBackground(0, JEIHelper.slotDrawable);
        guiItemStacks.set(1, (List)recipeWrapper.recipeInputs[1]);
        guiItemStacks.set(2, (List)ingredients.getOutputs(VanillaTypes.ITEM).get(0));
        guiItemStacks.setBackground(2, JEIHelper.slotDrawable);
    }
    
    public IRecipeWrapper getRecipeWrapper(final MetalPressRecipe recipe) {
        return (IRecipeWrapper)new MetalPressRecipeWrapper(recipe);
    }
}
