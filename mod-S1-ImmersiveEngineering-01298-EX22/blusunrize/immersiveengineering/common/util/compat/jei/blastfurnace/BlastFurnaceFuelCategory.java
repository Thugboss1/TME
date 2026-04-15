// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.util.compat.jei.blastfurnace;

import blusunrize.immersiveengineering.common.util.compat.jei.JEIHelper;
import mezz.jei.api.recipe.IRecipeWrapper;
import mezz.jei.api.gui.IGuiItemStackGroup;
import java.util.List;
import mezz.jei.api.ingredients.IIngredients;
import mezz.jei.api.gui.IRecipeLayout;
import javax.annotation.Nullable;
import net.minecraft.block.Block;
import blusunrize.immersiveengineering.common.blocks.stone.BlockTypes_StoneDevices;
import blusunrize.immersiveengineering.common.IEContent;
import net.minecraft.item.ItemStack;
import mezz.jei.api.IGuiHelper;
import mezz.jei.api.gui.IDrawable;
import net.minecraft.util.ResourceLocation;
import blusunrize.immersiveengineering.api.crafting.BlastFurnaceRecipe;
import blusunrize.immersiveengineering.common.util.compat.jei.IERecipeCategory;

public class BlastFurnaceFuelCategory extends IERecipeCategory<BlastFurnaceRecipe.BlastFurnaceFuel, BlastFurnaceFuelWrapper>
{
    public static ResourceLocation background;
    IDrawable flame;
    
    public BlastFurnaceFuelCategory(final IGuiHelper helper) {
        super("blastfurnace.fuel", "gui.immersiveengineering.blastFurnace.fuel", (IDrawable)helper.createDrawable(BlastFurnaceFuelCategory.background, 55, 38, 18, 32, 0, 0, 0, 80), BlastFurnaceRecipe.BlastFurnaceFuel.class, new ItemStack[] { new ItemStack((Block)IEContent.blockStoneDevice, 1, BlockTypes_StoneDevices.BLAST_FURNACE.getMeta()), new ItemStack((Block)IEContent.blockStoneDevice, 1, BlockTypes_StoneDevices.BLAST_FURNACE_ADVANCED.getMeta()) });
        this.flame = (IDrawable)helper.createDrawable(BlastFurnaceRecipeCategory.background, 176, 0, 14, 14);
    }
    
    @Nullable
    @Override
    public IDrawable getIcon() {
        return this.flame;
    }
    
    public void setRecipe(final IRecipeLayout recipeLayout, final BlastFurnaceFuelWrapper recipeWrapper, final IIngredients ingredients) {
        final IGuiItemStackGroup guiItemStacks = recipeLayout.getItemStacks();
        guiItemStacks.init(0, true, 0, 14);
        guiItemStacks.set(0, (List)ingredients.getInputs((Class)ItemStack.class).get(0));
    }
    
    @Override
    public boolean isRecipeValid(final BlastFurnaceRecipe.BlastFurnaceFuel recipe) {
        return true;
    }
    
    public IRecipeWrapper getRecipeWrapper(final BlastFurnaceRecipe.BlastFurnaceFuel recipe) {
        if (recipe != null && recipe.input != null) {
            return (IRecipeWrapper)new BlastFurnaceFuelWrapper(JEIHelper.jeiHelpers.getGuiHelper(), recipe.input.getStackList(), recipe.burnTime);
        }
        return null;
    }
    
    static {
        BlastFurnaceFuelCategory.background = new ResourceLocation("minecraft:textures/gui/container/furnace.png");
    }
}
