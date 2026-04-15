// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.util.compat.jei.mixer;

import blusunrize.immersiveengineering.api.crafting.MultiblockRecipe;
import mezz.jei.api.recipe.IRecipeWrapper;
import blusunrize.immersiveengineering.client.ClientUtils;
import net.minecraft.client.Minecraft;
import mezz.jei.api.gui.IGuiItemStackGroup;
import mezz.jei.api.gui.IGuiFluidStackGroup;
import blusunrize.immersiveengineering.common.util.compat.jei.JEIHelper;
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
import blusunrize.immersiveengineering.common.util.compat.jei.MultiblockRecipeWrapper;
import blusunrize.immersiveengineering.api.crafting.MixerRecipe;
import blusunrize.immersiveengineering.common.util.compat.jei.IERecipeCategory;

public class MixerRecipeCategory extends IERecipeCategory<MixerRecipe, MultiblockRecipeWrapper>
{
    public static ResourceLocation background;
    private final IDrawable tankTexture;
    private final IDrawable tankOverlay;
    private final IDrawable arrowDrawable;
    
    public MixerRecipeCategory(final IGuiHelper helper) {
        super("mixer", "tile.immersiveengineering.metal_multiblock.mixer.name", (IDrawable)helper.createBlankDrawable(155, 60), MixerRecipe.class, new ItemStack[] { new ItemStack((Block)IEContent.blockMetalMultiblock, 1, BlockTypes_MetalMultiblock.MIXER.getMeta()) });
        this.tankTexture = (IDrawable)helper.createDrawable(MixerRecipeCategory.background, 68, 8, 74, 60);
        this.tankOverlay = (IDrawable)helper.createDrawable(MixerRecipeCategory.background, 177, 31, 20, 51, -2, 2, -2, 2);
        this.arrowDrawable = (IDrawable)helper.createDrawable(MixerRecipeCategory.background, 178, 17, 18, 13);
    }
    
    public void setRecipe(final IRecipeLayout recipeLayout, final MultiblockRecipeWrapper recipeWrapper, final IIngredients ingredients) {
        final IGuiFluidStackGroup guiFluidStacks = recipeLayout.getFluidStacks();
        guiFluidStacks.init(0, true, 48, 3, 58, 47, 2000, false, (IDrawable)null);
        guiFluidStacks.set(0, (List)recipeWrapper.getFluidIn());
        guiFluidStacks.init(1, false, 138, 2, 16, 47, 2000, false, this.tankOverlay);
        guiFluidStacks.set(1, (List)ingredients.getOutputs(VanillaTypes.FLUID).get(0));
        guiFluidStacks.addTooltipCallback(JEIHelper.fluidTooltipCallback);
        final IGuiItemStackGroup guiItemStacks = recipeLayout.getItemStacks();
        for (int i = 0; i < recipeWrapper.recipeInputs.length; ++i) {
            final int x = 0 + i % 2 * 18;
            final int y = 0 + i / 2 * 18;
            guiItemStacks.init(i, true, x, y);
            guiItemStacks.set(i, (List)recipeWrapper.recipeInputs[i]);
            guiItemStacks.setBackground(i, JEIHelper.slotDrawable);
        }
    }
    
    @Override
    public void drawExtras(final Minecraft minecraft) {
        this.tankTexture.draw(minecraft, 40, 0);
        this.arrowDrawable.draw(minecraft, 117, 19);
        ClientUtils.drawSlot(138, 17, 16, 47);
    }
    
    public IRecipeWrapper getRecipeWrapper(final MixerRecipe recipe) {
        return (IRecipeWrapper)new MultiblockRecipeWrapper(recipe);
    }
    
    static {
        MixerRecipeCategory.background = new ResourceLocation("immersiveengineering:textures/gui/mixer.png");
    }
}
