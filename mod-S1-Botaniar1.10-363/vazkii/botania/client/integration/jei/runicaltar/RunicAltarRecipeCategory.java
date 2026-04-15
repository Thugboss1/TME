// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.client.integration.jei.runicaltar;

import mezz.jei.api.recipe.IRecipeWrapper;
import java.util.Iterator;
import java.util.List;
import java.awt.Point;
import mezz.jei.api.ingredients.VanillaTypes;
import net.minecraft.item.ItemStack;
import vazkii.botania.common.block.ModBlocks;
import mezz.jei.api.ingredients.IIngredients;
import mezz.jei.api.gui.IRecipeLayout;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.Minecraft;
import javax.annotation.Nonnull;
import net.minecraft.util.ResourceLocation;
import net.minecraft.client.resources.I18n;
import mezz.jei.api.IGuiHelper;
import mezz.jei.api.gui.IDrawable;
import mezz.jei.api.recipe.IRecipeCategory;

public class RunicAltarRecipeCategory implements IRecipeCategory<RunicAltarRecipeWrapper>
{
    public static final String UID = "botania.runicAltar";
    private final IDrawable background;
    private final String localizedName;
    private final IDrawable overlay;
    
    public RunicAltarRecipeCategory(final IGuiHelper guiHelper) {
        this.background = (IDrawable)guiHelper.createBlankDrawable(150, 110);
        this.localizedName = I18n.func_135052_a("botania.nei.runicAltar", new Object[0]);
        this.overlay = (IDrawable)guiHelper.createDrawable(new ResourceLocation("botania", "textures/gui/petalOverlay.png"), 0, 0, 150, 110);
    }
    
    @Nonnull
    public String getUid() {
        return "botania.runicAltar";
    }
    
    @Nonnull
    public String getTitle() {
        return this.localizedName;
    }
    
    @Nonnull
    public IDrawable getBackground() {
        return this.background;
    }
    
    public void drawExtras(@Nonnull final Minecraft minecraft) {
        GlStateManager.func_179141_d();
        GlStateManager.func_179147_l();
        this.overlay.draw(minecraft);
        GlStateManager.func_179084_k();
        GlStateManager.func_179118_c();
    }
    
    public void setRecipe(@Nonnull final IRecipeLayout recipeLayout, @Nonnull final RunicAltarRecipeWrapper recipeWrapper, @Nonnull final IIngredients ingredients) {
        recipeLayout.getItemStacks().init(0, true, 64, 52);
        recipeLayout.getItemStacks().set(0, new ItemStack(ModBlocks.runeAltar));
        int index = 1;
        final double angleBetweenEach = 360.0 / ingredients.getInputs(VanillaTypes.ITEM).size();
        Point point = new Point(64, 20);
        final Point center = new Point(64, 52);
        for (final List<ItemStack> o : ingredients.getInputs(VanillaTypes.ITEM)) {
            recipeLayout.getItemStacks().init(index, true, point.x, point.y);
            recipeLayout.getItemStacks().set(index, (List)o);
            ++index;
            point = this.rotatePointAbout(point, center, angleBetweenEach);
        }
        recipeLayout.getItemStacks().init(index, false, 103, 17);
        recipeLayout.getItemStacks().set(index, (List)ingredients.getOutputs(VanillaTypes.ITEM).get(0));
    }
    
    private Point rotatePointAbout(final Point in, final Point about, final double degrees) {
        final double rad = degrees * 3.141592653589793 / 180.0;
        final double newX = Math.cos(rad) * (in.x - about.x) - Math.sin(rad) * (in.y - about.y) + about.x;
        final double newY = Math.sin(rad) * (in.x - about.x) + Math.cos(rad) * (in.y - about.y) + about.y;
        return new Point((int)newX, (int)newY);
    }
    
    @Nonnull
    public String getModName() {
        return "Botania";
    }
}
