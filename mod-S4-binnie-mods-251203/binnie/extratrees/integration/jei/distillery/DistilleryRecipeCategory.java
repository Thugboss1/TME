// 
// Decompiled by Procyon v0.6.0
// 

package binnie.extratrees.integration.jei.distillery;

import binnie.core.resource.IBinnieTexture;
import binnie.core.gui.resource.textures.StandardTexture;
import binnie.extratrees.core.ExtraTreeTexture;
import mezz.jei.api.recipe.IRecipeWrapper;
import mezz.jei.api.gui.IGuiFluidStackGroup;
import mezz.jei.api.ingredients.IIngredients;
import mezz.jei.api.gui.IRecipeLayout;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import binnie.core.api.gui.IArea;
import binnie.core.api.gui.Alignment;
import binnie.core.gui.geometry.Area;
import binnie.core.api.gui.IPoint;
import binnie.core.api.gui.ITexture;
import binnie.core.gui.geometry.Point;
import binnie.core.gui.CraftGUI;
import net.minecraft.client.Minecraft;
import mezz.jei.api.gui.IDrawable;
import binnie.extratrees.ExtraTrees;
import binnie.extratrees.integration.jei.ExtraTreesJeiPlugin;
import mezz.jei.api.gui.ITickTimer;
import binnie.core.gui.resource.textures.Texture;
import mezz.jei.api.recipe.IRecipeCategory;

public class DistilleryRecipeCategory implements IRecipeCategory<DistilleryRecipeWrapper>
{
    private static final Texture DISTILLERY_BASE;
    private static final Texture LIQUID_FLOW;
    private final ITickTimer progress;
    
    public DistilleryRecipeCategory() {
        this.progress = ExtraTreesJeiPlugin.guiHelper.createTickTimer(200, 100, false);
    }
    
    public String getUid() {
        return "binnie.extratrees.distilling";
    }
    
    public String getTitle() {
        return "Distilling";
    }
    
    public String getModName() {
        return ExtraTrees.instance.getModId();
    }
    
    public IDrawable getBackground() {
        return (IDrawable)ExtraTreesJeiPlugin.guiHelper.createBlankDrawable(84, 60);
    }
    
    @SideOnly(Side.CLIENT)
    public void drawExtras(final Minecraft minecraft) {
        CraftGUI.RENDER.texture(DistilleryRecipeCategory.DISTILLERY_BASE, Point.ZERO);
        CraftGUI.RENDER.texturePercentage(DistilleryRecipeCategory.LIQUID_FLOW, new Area(18, 0, 38, 60), Alignment.LEFT, this.progress.getValue() / 100.0f);
    }
    
    public void setRecipe(final IRecipeLayout recipeLayout, final DistilleryRecipeWrapper recipeWrapper, final IIngredients ingredients) {
        final IDrawable tank = ExtraTreesJeiPlugin.drawables.getTank();
        final IDrawable tankOverlay = ExtraTreesJeiPlugin.drawables.getTankOverlay();
        final IGuiFluidStackGroup fluidStacks = recipeLayout.getFluidStacks();
        fluidStacks.init(0, true, 1, 1, 16, 58, 1000, false, tankOverlay);
        fluidStacks.setBackground(0, tank);
        fluidStacks.init(1, false, 65, 1, 16, 58, 1000, false, tankOverlay);
        fluidStacks.setBackground(1, tank);
        fluidStacks.set(ingredients);
    }
    
    static {
        DISTILLERY_BASE = new StandardTexture(43, 0, 58, 60, ExtraTreeTexture.GUI);
        LIQUID_FLOW = new StandardTexture(101, 0, 38, 60, ExtraTreeTexture.GUI);
    }
}
