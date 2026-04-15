// 
// Decompiled by Procyon v0.6.0
// 

package forestry.arboriculture.charcoal.jei;

import mezz.jei.api.recipe.IRecipeWrapper;
import mezz.jei.api.gui.IGuiItemStackGroup;
import mezz.jei.api.gui.ITooltipCallback;
import forestry.core.recipes.jei.ForestryTooltipCallback;
import net.minecraft.block.Block;
import net.minecraft.item.ItemStack;
import forestry.arboriculture.ModuleCharcoal;
import mezz.jei.api.ingredients.VanillaTypes;
import java.util.List;
import mezz.jei.api.ingredients.IIngredients;
import mezz.jei.api.gui.IRecipeLayout;
import net.minecraft.client.Minecraft;
import net.minecraft.util.ResourceLocation;
import mezz.jei.api.gui.IDrawable;
import mezz.jei.api.IGuiHelper;
import mezz.jei.api.gui.IDrawableAnimated;
import mezz.jei.api.gui.IDrawableStatic;
import forestry.core.recipes.jei.ForestryRecipeCategory;

public class CharcoalPileWallCategory extends ForestryRecipeCategory<CharcoalPileWallWrapper>
{
    private final IDrawableStatic slot;
    private final IDrawableStatic arrow;
    private final IDrawableAnimated arrowAnimated;
    private final IDrawableStatic flame;
    private final IDrawableAnimated flameAnimated;
    
    public CharcoalPileWallCategory(final IGuiHelper helper) {
        super((IDrawable)helper.createBlankDrawable(120, 38), "for.jei.charcoal.pile.name");
        final ResourceLocation resourceLocation = new ResourceLocation("forestry", "textures/gui/jei/recipes.png");
        this.arrow = helper.createDrawable(resourceLocation, 0, 14, 22, 16);
        final IDrawableStatic arrowAnimated = helper.createDrawable(resourceLocation, 22, 14, 22, 16);
        this.arrowAnimated = helper.createAnimatedDrawable(arrowAnimated, 160, IDrawableAnimated.StartDirection.LEFT, false);
        this.flame = helper.createDrawable(resourceLocation, 0, 0, 14, 14);
        final IDrawableStatic flameAnimated = helper.createDrawable(resourceLocation, 14, 0, 14, 14);
        this.flameAnimated = helper.createAnimatedDrawable(flameAnimated, 260, IDrawableAnimated.StartDirection.TOP, true);
        this.slot = helper.getSlotDrawable();
    }
    
    public String getUid() {
        return "forestry.charcoal.pile";
    }
    
    public void drawExtras(final Minecraft minecraft) {
        this.flame.draw(minecraft, 52, 0);
        this.flameAnimated.draw(minecraft, 52, 0);
        this.arrow.draw(minecraft, 50, 16);
        this.arrowAnimated.draw(minecraft, 50, 16);
        this.slot.draw(minecraft, 0, 16);
        this.slot.draw(minecraft, 20, 16);
        this.slot.draw(minecraft, 84, 16);
        this.slot.draw(minecraft, 104, 16);
    }
    
    public void setRecipe(final IRecipeLayout recipeLayout, final CharcoalPileWallWrapper recipeWrapper, final IIngredients ingredients) {
        final IGuiItemStackGroup itemStackGroup = recipeLayout.getItemStacks();
        itemStackGroup.init(0, true, 0, 16);
        itemStackGroup.init(1, true, 20, 16);
        itemStackGroup.init(2, false, 84, 16);
        itemStackGroup.init(3, false, 104, 16);
        itemStackGroup.set(0, (List)ingredients.getInputs(VanillaTypes.ITEM).get(0));
        itemStackGroup.set(1, new ItemStack((Block)ModuleCharcoal.getBlocks().woodPile));
        itemStackGroup.set(2, (List)ingredients.getOutputs(VanillaTypes.ITEM).get(0));
        itemStackGroup.set(3, (List)ingredients.getOutputs(VanillaTypes.ITEM).get(1));
        final ForestryTooltipCallback tooltip = new ForestryTooltipCallback();
        tooltip.addFortuneTooltip(2);
        tooltip.addFortuneTooltip(3);
        itemStackGroup.addTooltipCallback((ITooltipCallback)tooltip);
    }
}
