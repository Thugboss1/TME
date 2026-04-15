// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.util.compat.jei.workbench;

import mezz.jei.api.recipe.IRecipeWrapper;
import net.minecraft.client.Minecraft;
import mezz.jei.api.gui.IGuiItemStackGroup;
import blusunrize.immersiveengineering.common.util.compat.jei.JEIHelper;
import java.util.List;
import com.google.common.collect.Lists;
import mezz.jei.api.ingredients.IIngredients;
import mezz.jei.api.gui.IRecipeLayout;
import mezz.jei.api.gui.IDrawable;
import blusunrize.immersiveengineering.common.blocks.metal.BlockTypes_MetalMultiblock;
import net.minecraft.block.Block;
import blusunrize.immersiveengineering.common.blocks.wooden.BlockTypes_WoodenDevice0;
import blusunrize.immersiveengineering.common.IEContent;
import net.minecraft.item.ItemStack;
import mezz.jei.api.IGuiHelper;
import net.minecraft.util.ResourceLocation;
import blusunrize.immersiveengineering.api.crafting.BlueprintCraftingRecipe;
import blusunrize.immersiveengineering.common.util.compat.jei.IERecipeCategory;

public class WorkbenchRecipeCategory extends IERecipeCategory<BlueprintCraftingRecipe, WorkbenchRecipeWrapper>
{
    public static ResourceLocation background;
    
    public WorkbenchRecipeCategory(final IGuiHelper helper) {
        super("workbench", "tile.immersiveengineering.wooden_device0.workbench.name", (IDrawable)helper.createDrawable(WorkbenchRecipeCategory.background, 0, 0, 176, 74), BlueprintCraftingRecipe.class, new ItemStack[] { new ItemStack((Block)IEContent.blockWoodenDevice0, 1, BlockTypes_WoodenDevice0.WORKBENCH.getMeta()), new ItemStack((Block)IEContent.blockMetalMultiblock, 1, BlockTypes_MetalMultiblock.AUTO_WORKBENCH.getMeta()) });
    }
    
    public void setRecipe(final IRecipeLayout recipeLayout, final WorkbenchRecipeWrapper recipeWrapper, final IIngredients ingredients) {
        final IGuiItemStackGroup guiItemStacks = recipeLayout.getItemStacks();
        guiItemStacks.init(0, true, 24, 16);
        guiItemStacks.set(0, (List)Lists.newArrayList((Object[])new ItemStack[] { BlueprintCraftingRecipe.getTypedBlueprint(recipeWrapper.blueprintCategory) }));
        guiItemStacks.setBackground(0, JEIHelper.slotDrawable);
        for (int i = 0; i < recipeWrapper.recipeInputs.length; ++i) {
            guiItemStacks.init(1 + i, true, 80 + i % 2 * 18, 20 + i / 2 * 18);
            guiItemStacks.set(1 + i, (List)recipeWrapper.recipeInputs[i]);
            guiItemStacks.setBackground(1 + i, JEIHelper.slotDrawable);
        }
        guiItemStacks.init(1 + recipeWrapper.recipeInputs.length, false, 140, 24);
        guiItemStacks.set(1 + recipeWrapper.recipeInputs.length, (List)recipeWrapper.recipeOutputs[0]);
        guiItemStacks.setBackground(1 + recipeWrapper.recipeInputs.length, JEIHelper.slotDrawable);
    }
    
    @Override
    public void drawExtras(final Minecraft minecraft) {
    }
    
    public IRecipeWrapper getRecipeWrapper(final BlueprintCraftingRecipe recipe) {
        return (IRecipeWrapper)new WorkbenchRecipeWrapper(recipe);
    }
    
    static {
        WorkbenchRecipeCategory.background = new ResourceLocation("immersiveengineering:textures/gui/workbench.png");
    }
}
