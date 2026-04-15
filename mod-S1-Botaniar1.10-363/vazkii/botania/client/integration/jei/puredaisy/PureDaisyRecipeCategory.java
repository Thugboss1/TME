// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.client.integration.jei.puredaisy;

import mezz.jei.api.recipe.IRecipeWrapper;
import vazkii.botania.common.item.block.ItemBlockSpecialFlower;
import java.util.List;
import mezz.jei.api.ingredients.VanillaTypes;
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

public class PureDaisyRecipeCategory implements IRecipeCategory<PureDaisyRecipeWrapper>
{
    public static final String UID = "botania.pureDaisy";
    private final IDrawable background;
    private final String localizedName;
    private final IDrawable overlay;
    
    public PureDaisyRecipeCategory(final IGuiHelper guiHelper) {
        this.background = (IDrawable)guiHelper.createBlankDrawable(168, 64);
        this.localizedName = I18n.func_135052_a("botania.nei.pureDaisy", new Object[0]);
        this.overlay = (IDrawable)guiHelper.createDrawable(new ResourceLocation("botania", "textures/gui/pureDaisyOverlay.png"), 0, 0, 64, 46);
    }
    
    @Nonnull
    public String getUid() {
        return "botania.pureDaisy";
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
        this.overlay.draw(minecraft, 48, 0);
        GlStateManager.func_179084_k();
        GlStateManager.func_179118_c();
    }
    
    public void setRecipe(@Nonnull final IRecipeLayout recipeLayout, @Nonnull final PureDaisyRecipeWrapper recipeWrapper, @Nonnull final IIngredients ingredients) {
        final boolean inputFluid = !ingredients.getInputs(VanillaTypes.FLUID).isEmpty();
        final boolean outputFluid = !ingredients.getOutputs(VanillaTypes.FLUID).isEmpty();
        if (inputFluid) {
            recipeLayout.getFluidStacks().init(0, true, 40, 12, 16, 16, 1000, false, (IDrawable)null);
            recipeLayout.getFluidStacks().set(0, (List)ingredients.getInputs(VanillaTypes.FLUID).get(0));
        }
        else {
            recipeLayout.getItemStacks().init(0, true, 40, 12);
            recipeLayout.getItemStacks().set(0, (List)ingredients.getInputs(VanillaTypes.ITEM).get(0));
        }
        recipeLayout.getItemStacks().init(1, true, 70, 12);
        recipeLayout.getItemStacks().set(1, ItemBlockSpecialFlower.ofType("puredaisy"));
        if (outputFluid) {
            recipeLayout.getFluidStacks().init(2, false, 99, 12, 16, 16, 1000, false, (IDrawable)null);
            recipeLayout.getFluidStacks().set(2, (List)ingredients.getOutputs(VanillaTypes.FLUID).get(0));
        }
        else {
            recipeLayout.getItemStacks().init(2, false, 99, 12);
            recipeLayout.getItemStacks().set(2, (List)ingredients.getOutputs(VanillaTypes.ITEM).get(0));
        }
    }
    
    @Nonnull
    public String getModName() {
        return "Botania";
    }
}
