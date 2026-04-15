// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.util.compat.jei.crusher;

import mezz.jei.api.recipe.IRecipeWrapper;
import net.minecraft.client.Minecraft;
import mezz.jei.api.gui.IGuiItemStackGroup;
import blusunrize.immersiveengineering.common.util.compat.jei.JEIHelper;
import java.util.List;
import mezz.jei.api.ingredients.IIngredients;
import mezz.jei.api.gui.IRecipeLayout;
import mezz.jei.api.gui.IDrawable;
import net.minecraft.block.Block;
import blusunrize.immersiveengineering.common.blocks.metal.BlockTypes_MetalMultiblock;
import blusunrize.immersiveengineering.common.IEContent;
import mezz.jei.api.IGuiHelper;
import net.minecraft.item.ItemStack;
import blusunrize.immersiveengineering.api.crafting.CrusherRecipe;
import blusunrize.immersiveengineering.common.util.compat.jei.IERecipeCategory;

public class CrusherRecipeCategory extends IERecipeCategory<CrusherRecipe, CrusherRecipeWrapper>
{
    static ItemStack crusherStack;
    int[][] outputSlots;
    
    public CrusherRecipeCategory(final IGuiHelper helper) {
        super("crusher", "tile.immersiveengineering.metal_multiblock.crusher.name", (IDrawable)helper.createBlankDrawable(140, 50), CrusherRecipe.class, new ItemStack[] { new ItemStack((Block)IEContent.blockMetalMultiblock, 1, BlockTypes_MetalMultiblock.CRUSHER.getMeta()) });
        CrusherRecipeCategory.crusherStack = new ItemStack((Block)IEContent.blockMetalMultiblock, 1, BlockTypes_MetalMultiblock.CRUSHER.getMeta());
    }
    
    public void setRecipe(final IRecipeLayout recipeLayout, final CrusherRecipeWrapper recipeWrapper, final IIngredients ingredients) {
        final IGuiItemStackGroup guiItemStacks = recipeLayout.getItemStacks();
        guiItemStacks.init(0, true, 0, 3);
        guiItemStacks.init(1, false, 82, 3);
        this.outputSlots = new int[recipeWrapper.recipeOutputs.length][];
        guiItemStacks.set(0, (List)recipeWrapper.getItemIn());
        guiItemStacks.setBackground(0, JEIHelper.slotDrawable);
        guiItemStacks.set(1, (List)recipeWrapper.recipeOutputs[0]);
        guiItemStacks.setBackground(1, JEIHelper.slotDrawable);
        this.outputSlots[0] = new int[] { 82, 3 };
        for (int i = 1; i < recipeWrapper.recipeOutputs.length; ++i) {
            this.outputSlots[i] = new int[] { 82 + (i - 1) % 2 * 44, 21 + (i - 1) / 2 * 18 };
            guiItemStacks.init(i + 1, false, this.outputSlots[i][0], this.outputSlots[i][1]);
            guiItemStacks.set(i + 1, (List)recipeWrapper.recipeOutputs[i]);
            guiItemStacks.setBackground(i + 1, JEIHelper.slotDrawable);
        }
    }
    
    @Override
    public void drawExtras(final Minecraft minecraft) {
    }
    
    public IRecipeWrapper getRecipeWrapper(final CrusherRecipe recipe) {
        return (IRecipeWrapper)new CrusherRecipeWrapper(recipe);
    }
}
