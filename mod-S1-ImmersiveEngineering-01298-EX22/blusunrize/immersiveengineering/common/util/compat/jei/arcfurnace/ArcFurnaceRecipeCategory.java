// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.util.compat.jei.arcfurnace;

import mezz.jei.api.recipe.IRecipeWrapper;
import blusunrize.immersiveengineering.common.util.compat.jei.JEIHelper;
import net.minecraft.client.Minecraft;
import mezz.jei.api.gui.IGuiItemStackGroup;
import java.util.List;
import mezz.jei.api.ingredients.IIngredients;
import mezz.jei.api.gui.IRecipeLayout;
import net.minecraft.util.ResourceLocation;
import blusunrize.immersiveengineering.common.crafting.ArcRecyclingRecipe;
import net.minecraft.block.Block;
import blusunrize.immersiveengineering.common.blocks.metal.BlockTypes_MetalMultiblock;
import blusunrize.immersiveengineering.common.IEContent;
import net.minecraft.item.ItemStack;
import javax.annotation.Nullable;
import mezz.jei.api.IGuiHelper;
import mezz.jei.api.gui.IDrawable;
import blusunrize.immersiveengineering.api.crafting.ArcFurnaceRecipe;
import blusunrize.immersiveengineering.common.util.compat.jei.IERecipeCategory;

public class ArcFurnaceRecipeCategory extends IERecipeCategory<ArcFurnaceRecipe, ArcFurnaceRecipeWrapper>
{
    private final IDrawable icon;
    
    private ArcFurnaceRecipeCategory(final IGuiHelper helper, final Class recipeClass, @Nullable final String subtype, @Nullable final IDrawable icon) {
        super("arcFurnace" + ((subtype != null) ? ("." + subtype.toLowerCase()) : ""), "tile.immersiveengineering.metal_multiblock.arc_furnace.name", (IDrawable)helper.createBlankDrawable(140, 50), recipeClass, new ItemStack[] { new ItemStack((Block)IEContent.blockMetalMultiblock, 1, BlockTypes_MetalMultiblock.ARC_FURNACE.getMeta()) });
        this.icon = icon;
        if (subtype != null) {
            this.localizedName = this.localizedName + " - " + subtype;
        }
    }
    
    @Nullable
    @Override
    public IDrawable getIcon() {
        return this.icon;
    }
    
    public static ArcFurnaceRecipeCategory getDefault(final IGuiHelper helper) {
        return new ArcFurnaceRecipeCategory(helper, ArcFurnaceRecipe.class, null, null);
    }
    
    public static ArcFurnaceRecipeCategory getRecycling(final IGuiHelper helper) {
        return new ArcFurnaceRecipeCategory(helper, ArcRecyclingRecipe.class, "Recycling", (IDrawable)helper.createDrawable(new ResourceLocation("immersiveengineering:textures/gui/recycle.png"), 0, 0, 16, 16, 16, 16));
    }
    
    public void setRecipe(final IRecipeLayout recipeLayout, final ArcFurnaceRecipeWrapper recipeWrapper, final IIngredients ingredients) {
        final IGuiItemStackGroup guiItemStacks = recipeLayout.getItemStacks();
        int i = 0;
        guiItemStacks.init(i++, true, 20, -2);
        guiItemStacks.set(0, (List)recipeWrapper.recipeInputs[0]);
        for (int j = 0; j < recipeWrapper.recipeInputs.length - 1; ++j) {
            if (recipeWrapper.recipeInputs[i] != null) {
                guiItemStacks.init(i, true, 12 + j % 2 * 18, 16 + j / 2 * 18);
                guiItemStacks.set(i, (List)recipeWrapper.recipeInputs[i++]);
            }
        }
        final int outputSize = recipeWrapper.recipeOutputs.length;
        final boolean hasSlag = recipeWrapper.getItemOut().size() > outputSize;
        for (int k = 0; k < outputSize; ++k) {
            final int x = 122 - Math.min(outputSize - 1, 2) * 18 + k % 3 * 18;
            final int y = ((outputSize > 3) ? -2 : 16) + k / 3 * 18;
            guiItemStacks.init(i, false, x, y);
            guiItemStacks.set(i++, (List)recipeWrapper.recipeOutputs[k]);
        }
        if (hasSlag) {
            guiItemStacks.init(i, false, 122, 34);
            guiItemStacks.set(i++, (ItemStack)recipeWrapper.getItemOut().get(recipeWrapper.getItemOut().size() - 1));
        }
    }
    
    @Override
    public void drawExtras(final Minecraft minecraft) {
        JEIHelper.slotDrawable.draw(minecraft, 20, -2);
        for (int j = 0; j < 4; ++j) {
            JEIHelper.slotDrawable.draw(minecraft, 12 + j % 2 * 18, 16 + j / 2 * 18);
        }
        for (int j = 0; j < 6; ++j) {
            JEIHelper.slotDrawable.draw(minecraft, 86 + j % 3 * 18, -2 + j / 3 * 18);
        }
        JEIHelper.slotDrawable.draw(minecraft, 122, 34);
    }
    
    public IRecipeWrapper getRecipeWrapper(final ArcFurnaceRecipe recipe) {
        return (IRecipeWrapper)ArcFurnaceRecipeWrapper.getWrapper(recipe);
    }
}
