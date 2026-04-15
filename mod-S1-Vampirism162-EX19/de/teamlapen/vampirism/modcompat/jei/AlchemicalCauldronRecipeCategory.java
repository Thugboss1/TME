// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.modcompat.jei;

import mezz.jei.api.recipe.IRecipeWrapper;
import mezz.jei.api.gui.IGuiItemStackGroup;
import mezz.jei.api.ingredients.IIngredients;
import mezz.jei.api.gui.IRecipeLayout;
import net.minecraft.client.Minecraft;
import mezz.jei.api.gui.IDrawableStatic;
import de.teamlapen.vampirism.core.ModBlocks;
import mezz.jei.api.IGuiHelper;
import mezz.jei.api.gui.IDrawableAnimated;
import net.minecraft.util.ResourceLocation;
import mezz.jei.api.gui.IDrawable;
import mezz.jei.api.recipe.BlankRecipeCategory;

public class AlchemicalCauldronRecipeCategory extends BlankRecipeCategory<AlchemicalCauldronRecipeWrapper>
{
    private final String localizedName;
    private final IDrawable background;
    private final ResourceLocation location;
    private final IDrawableAnimated flame;
    private final IDrawableAnimated arrow;
    private final IDrawableAnimated bubbles;
    
    public AlchemicalCauldronRecipeCategory(final IGuiHelper guiHelper) {
        this.location = new ResourceLocation("vampirism", "textures/gui/alchemical_cauldron.png");
        this.localizedName = ModBlocks.alchemical_cauldron.func_149732_F();
        this.background = (IDrawable)guiHelper.createDrawable(this.location, 38, 10, 120, 70, 0, 30, 10, 0);
        final IDrawableStatic flameDrawable = guiHelper.createDrawable(this.location, 176, 0, 14, 14);
        this.flame = guiHelper.createAnimatedDrawable(flameDrawable, 300, IDrawableAnimated.StartDirection.TOP, true);
        final IDrawableStatic arrowDrawable = guiHelper.createDrawable(this.location, 176, 14, 24, 17);
        this.arrow = guiHelper.createAnimatedDrawable(arrowDrawable, 200, IDrawableAnimated.StartDirection.LEFT, false);
        final IDrawableStatic bubblesDrawable = guiHelper.createDrawable(this.location, 176, 31, 12, 29);
        this.bubbles = guiHelper.createAnimatedDrawable(bubblesDrawable, 200, IDrawableAnimated.StartDirection.BOTTOM, false);
    }
    
    public void drawExtras(final Minecraft minecraft) {
        this.flame.draw(minecraft, 29, 27);
        this.arrow.draw(minecraft, 51, 25);
        this.bubbles.draw(minecraft, 114, 19);
    }
    
    public IDrawable getBackground() {
        return this.background;
    }
    
    public String getModName() {
        return "Vampirism";
    }
    
    public String getTitle() {
        return this.localizedName;
    }
    
    public String getUid() {
        return "vampirism.alchemical_cauldron";
    }
    
    public void setRecipe(final IRecipeLayout recipeLayout, final AlchemicalCauldronRecipeWrapper recipeWrapper, final IIngredients ingredients) {
        final IGuiItemStackGroup guiItemStackGroup = recipeLayout.getItemStacks();
        guiItemStackGroup.init(0, false, 87, 23);
        guiItemStackGroup.init(1, true, 15, 6);
        guiItemStackGroup.init(2, true, 39, 6);
        guiItemStackGroup.set(ingredients);
    }
}
