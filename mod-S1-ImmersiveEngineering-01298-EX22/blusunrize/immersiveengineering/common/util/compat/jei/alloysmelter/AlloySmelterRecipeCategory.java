// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.util.compat.jei.alloysmelter;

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
import blusunrize.immersiveengineering.api.crafting.AlloyRecipe;
import blusunrize.immersiveengineering.common.util.compat.jei.IERecipeCategory;

public class AlloySmelterRecipeCategory extends IERecipeCategory<AlloyRecipe, AlloySmelterRecipeWrapper>
{
    public static ResourceLocation background;
    
    public AlloySmelterRecipeCategory(final IGuiHelper helper) {
        super("alloysmelter", "tile.immersiveengineering.stone_device.alloy_smelter.name", (IDrawable)helper.createDrawable(AlloySmelterRecipeCategory.background, 8, 13, 142, 60), AlloyRecipe.class, new ItemStack[] { new ItemStack((Block)IEContent.blockStoneDevice, 1, BlockTypes_StoneDevices.ALLOY_SMELTER.getMeta()) });
    }
    
    public void setRecipe(final IRecipeLayout recipeLayout, final AlloySmelterRecipeWrapper recipeWrapper, final IIngredients ingredients) {
        final IGuiItemStackGroup guiItemStacks = recipeLayout.getItemStacks();
        guiItemStacks.init(0, true, 29, 3);
        guiItemStacks.init(1, false, 57, 3);
        guiItemStacks.init(2, false, 111, 21);
        guiItemStacks.set(0, (List)ingredients.getInputs(VanillaTypes.ITEM).get(0));
        guiItemStacks.set(1, (List)ingredients.getInputs(VanillaTypes.ITEM).get(1));
        if (ingredients.getOutputs(VanillaTypes.ITEM).size() > 0) {
            guiItemStacks.set(2, (List)ingredients.getOutputs(VanillaTypes.ITEM).get(0));
        }
    }
    
    public IRecipeWrapper getRecipeWrapper(final AlloyRecipe recipe) {
        return (IRecipeWrapper)new AlloySmelterRecipeWrapper(recipe);
    }
    
    static {
        AlloySmelterRecipeCategory.background = new ResourceLocation("immersiveengineering:textures/gui/alloy_smelter.png");
    }
}
