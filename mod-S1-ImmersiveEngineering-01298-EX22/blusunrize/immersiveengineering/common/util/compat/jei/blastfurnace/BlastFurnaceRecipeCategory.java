// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.util.compat.jei.blastfurnace;

import mezz.jei.api.recipe.IRecipeWrapper;
import mezz.jei.api.gui.IGuiItemStackGroup;
import mezz.jei.api.ingredients.VanillaTypes;
import java.util.List;
import mezz.jei.api.ingredients.IIngredients;
import mezz.jei.api.gui.IRecipeLayout;
import mezz.jei.api.gui.IDrawable;
import net.minecraft.block.Block;
import blusunrize.immersiveengineering.common.blocks.stone.BlockTypes_StoneDevices;
import blusunrize.immersiveengineering.common.IEContent;
import net.minecraft.item.ItemStack;
import mezz.jei.api.IGuiHelper;
import net.minecraft.util.ResourceLocation;
import blusunrize.immersiveengineering.api.crafting.BlastFurnaceRecipe;
import blusunrize.immersiveengineering.common.util.compat.jei.IERecipeCategory;

public class BlastFurnaceRecipeCategory extends IERecipeCategory<BlastFurnaceRecipe, BlastFurnaceRecipeWrapper>
{
    public static ResourceLocation background;
    
    public BlastFurnaceRecipeCategory(final IGuiHelper helper) {
        super("blastfurnace", "gui.immersiveengineering.blastFurnace", (IDrawable)helper.createDrawable(BlastFurnaceRecipeCategory.background, 8, 8, 142, 65), BlastFurnaceRecipe.class, new ItemStack[] { new ItemStack((Block)IEContent.blockStoneDevice, 1, BlockTypes_StoneDevices.BLAST_FURNACE.getMeta()), new ItemStack((Block)IEContent.blockStoneDevice, 1, BlockTypes_StoneDevices.BLAST_FURNACE_ADVANCED.getMeta()) });
    }
    
    public void setRecipe(final IRecipeLayout recipeLayout, final BlastFurnaceRecipeWrapper recipeWrapper, final IIngredients ingredients) {
        final IGuiItemStackGroup guiItemStacks = recipeLayout.getItemStacks();
        guiItemStacks.init(0, true, 43, 8);
        guiItemStacks.init(1, false, 103, 8);
        guiItemStacks.init(2, false, 103, 44);
        guiItemStacks.set(0, (List)ingredients.getInputs(VanillaTypes.ITEM).get(0));
        guiItemStacks.set(1, recipeWrapper.getSmeltingOutput());
        guiItemStacks.set(2, recipeWrapper.getSlagOutput());
    }
    
    public IRecipeWrapper getRecipeWrapper(final BlastFurnaceRecipe recipe) {
        return (IRecipeWrapper)new BlastFurnaceRecipeWrapper(recipe);
    }
    
    static {
        BlastFurnaceRecipeCategory.background = new ResourceLocation("immersiveengineering:textures/gui/blast_furnace.png");
    }
}
