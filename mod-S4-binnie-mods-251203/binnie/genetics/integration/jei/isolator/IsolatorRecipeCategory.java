// 
// Decompiled by Procyon v0.6.0
// 

package binnie.genetics.integration.jei.isolator;

import mezz.jei.api.recipe.IRecipeWrapper;
import mezz.jei.api.gui.IGuiItemStackGroup;
import mezz.jei.api.gui.IGuiFluidStackGroup;
import mezz.jei.api.ingredients.IIngredients;
import mezz.jei.api.gui.IRecipeLayout;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import java.awt.Color;
import net.minecraft.client.Minecraft;
import mezz.jei.api.gui.IDrawable;
import binnie.genetics.Genetics;
import binnie.genetics.integration.jei.GeneticsJeiPlugin;
import mezz.jei.api.gui.IDrawableAnimated;
import mezz.jei.api.recipe.IRecipeCategory;

public class IsolatorRecipeCategory implements IRecipeCategory<IsolatorRecipeWrapper>
{
    private final IDrawableAnimated arrowAnimated;
    
    public IsolatorRecipeCategory() {
        this.arrowAnimated = GeneticsJeiPlugin.drawables.createArrowAnimated(56);
    }
    
    public String getUid() {
        return "binnie.genetics.isolator";
    }
    
    public String getTitle() {
        return "Gene Isolation";
    }
    
    public String getModName() {
        return Genetics.instance.getModId();
    }
    
    public IDrawable getBackground() {
        return (IDrawable)GeneticsJeiPlugin.guiHelper.createBlankDrawable(130, 60);
    }
    
    @SideOnly(Side.CLIENT)
    public void drawExtras(final Minecraft minecraft) {
        final IDrawable arrow = GeneticsJeiPlugin.drawables.getArrow();
        arrow.draw(minecraft, 69, 25);
        this.arrowAnimated.draw(minecraft, 69, 25);
        final String randomText = "(Random)";
        final int textWidth = minecraft.field_71466_p.func_78256_a(randomText);
        minecraft.field_71466_p.func_78276_b(randomText, 102 - textWidth / 2, 45, Color.gray.getRGB());
    }
    
    public void setRecipe(final IRecipeLayout recipeLayout, final IsolatorRecipeWrapper recipeWrapper, final IIngredients ingredients) {
        final IDrawable tank = GeneticsJeiPlugin.drawables.getTank();
        final IDrawable tankOverlay = GeneticsJeiPlugin.drawables.getTankOverlay();
        final IGuiFluidStackGroup fluidStacks = recipeLayout.getFluidStacks();
        fluidStacks.init(0, true, 1, 1, 16, 58, 100, false, tankOverlay);
        fluidStacks.setBackground(0, tank);
        fluidStacks.set(ingredients);
        final IGuiItemStackGroup itemStacks = recipeLayout.getItemStacks();
        itemStacks.init(0, true, 22, 0);
        itemStacks.init(1, true, 42, 21);
        itemStacks.init(2, true, 22, 42);
        itemStacks.init(3, false, 92, 21);
        itemStacks.set(ingredients);
        final IDrawable slot = (IDrawable)GeneticsJeiPlugin.guiHelper.getSlotDrawable();
        for (int i = 0; i <= 3; ++i) {
            itemStacks.setBackground(i, slot);
        }
    }
}
