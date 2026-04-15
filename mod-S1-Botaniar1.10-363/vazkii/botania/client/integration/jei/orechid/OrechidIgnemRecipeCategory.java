// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.client.integration.jei.orechid;

import mezz.jei.api.recipe.IRecipeWrapper;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.Minecraft;
import mezz.jei.api.gui.IGuiItemStackGroup;
import vazkii.botania.common.item.block.ItemBlockSpecialFlower;
import mezz.jei.api.ingredients.VanillaTypes;
import java.util.List;
import mezz.jei.api.ingredients.IIngredients;
import mezz.jei.api.gui.IRecipeLayout;
import mezz.jei.api.gui.IDrawable;
import javax.annotation.Nonnull;
import net.minecraft.util.ResourceLocation;
import net.minecraft.client.resources.I18n;
import mezz.jei.api.IGuiHelper;
import mezz.jei.api.gui.IDrawableStatic;
import mezz.jei.api.recipe.IRecipeCategory;

public class OrechidIgnemRecipeCategory implements IRecipeCategory<OrechidIgnemRecipeWrapper>
{
    public static final String UID = "botania.orechid_ignem";
    private final IDrawableStatic background;
    private final String localizedName;
    private final IDrawableStatic overlay;
    
    public OrechidIgnemRecipeCategory(final IGuiHelper guiHelper) {
        this.background = guiHelper.createBlankDrawable(168, 64);
        this.localizedName = I18n.func_135052_a("botania.nei.orechidIgnem", new Object[0]);
        this.overlay = guiHelper.createDrawable(new ResourceLocation("botania", "textures/gui/pureDaisyOverlay.png"), 0, 0, 64, 46);
    }
    
    @Nonnull
    public String getUid() {
        return "botania.orechid_ignem";
    }
    
    @Nonnull
    public String getTitle() {
        return this.localizedName;
    }
    
    @Nonnull
    public IDrawable getBackground() {
        return (IDrawable)this.background;
    }
    
    public void setRecipe(@Nonnull final IRecipeLayout recipeLayout, @Nonnull final OrechidIgnemRecipeWrapper recipeWrapper, @Nonnull final IIngredients ingredients) {
        final IGuiItemStackGroup itemStacks = recipeLayout.getItemStacks();
        itemStacks.init(0, true, 40, 12);
        itemStacks.set(0, (List)ingredients.getInputs(VanillaTypes.ITEM).get(0));
        itemStacks.init(1, true, 70, 12);
        itemStacks.set(1, ItemBlockSpecialFlower.ofType("orechidIgnem"));
        itemStacks.init(2, true, 99, 12);
        itemStacks.set(2, (List)ingredients.getOutputs(VanillaTypes.ITEM).get(0));
    }
    
    public void drawExtras(@Nonnull final Minecraft minecraft) {
        GlStateManager.func_179141_d();
        GlStateManager.func_179147_l();
        this.overlay.draw(minecraft, 48, 0);
        GlStateManager.func_179084_k();
        GlStateManager.func_179118_c();
    }
    
    @Nonnull
    public String getModName() {
        return "Botania";
    }
}
