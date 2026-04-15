// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.client.integration.jei.manapool;

import mezz.jei.api.recipe.IRecipeWrapper;
import java.util.ArrayList;
import mezz.jei.api.ingredients.VanillaTypes;
import java.util.List;
import mezz.jei.api.ingredients.IIngredients;
import mezz.jei.api.gui.IRecipeLayout;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.Minecraft;
import javax.annotation.Nullable;
import javax.annotation.Nonnull;
import vazkii.botania.common.core.helper.ItemNBTHelper;
import net.minecraft.util.ResourceLocation;
import net.minecraft.client.resources.I18n;
import vazkii.botania.common.block.ModBlocks;
import mezz.jei.api.IGuiHelper;
import net.minecraft.item.ItemStack;
import mezz.jei.api.gui.IDrawable;
import mezz.jei.api.recipe.IRecipeCategory;

public class ManaPoolRecipeCategory implements IRecipeCategory<ManaPoolRecipeWrapper>
{
    public static final String UID = "botania.manaPool";
    private final IDrawable background;
    private final String localizedName;
    private final IDrawable overlay;
    private final ItemStack renderStack;
    
    public ManaPoolRecipeCategory(final IGuiHelper guiHelper) {
        this.renderStack = new ItemStack(ModBlocks.pool);
        this.background = (IDrawable)guiHelper.createBlankDrawable(168, 64);
        this.localizedName = I18n.func_135052_a("botania.nei.manaPool", new Object[0]);
        this.overlay = (IDrawable)guiHelper.createDrawable(new ResourceLocation("botania", "textures/gui/pureDaisyOverlay.png"), 0, 0, 64, 46);
        ItemNBTHelper.setBoolean(this.renderStack, "RenderFull", true);
    }
    
    @Nonnull
    public String getUid() {
        return "botania.manaPool";
    }
    
    @Nonnull
    public String getTitle() {
        return this.localizedName;
    }
    
    @Nonnull
    public IDrawable getBackground() {
        return this.background;
    }
    
    @Nullable
    public IDrawable getIcon() {
        return null;
    }
    
    public void drawExtras(@Nonnull final Minecraft minecraft) {
        GlStateManager.func_179141_d();
        GlStateManager.func_179147_l();
        this.overlay.draw(minecraft, 48, 0);
        GlStateManager.func_179084_k();
        GlStateManager.func_179118_c();
    }
    
    public void setRecipe(@Nonnull final IRecipeLayout recipeLayout, @Nonnull final ManaPoolRecipeWrapper recipeWrapper, @Nonnull final IIngredients ingredients) {
        int index = 0;
        recipeLayout.getItemStacks().init(index, true, 40, 12);
        recipeLayout.getItemStacks().set(index, (List)ingredients.getInputs(VanillaTypes.ITEM).get(0));
        ++index;
        if (ingredients.getInputs(VanillaTypes.ITEM).size() > 1) {
            recipeLayout.getItemStacks().init(index, true, 20, 12);
            recipeLayout.getItemStacks().set(index, (List)ingredients.getInputs(VanillaTypes.ITEM).get(1));
            ++index;
        }
        recipeLayout.getItemStacks().init(index, true, 70, 12);
        recipeLayout.getItemStacks().set(index, this.renderStack);
        ++index;
        recipeLayout.getItemStacks().init(index, false, 99, 12);
        recipeLayout.getItemStacks().set(index, (List)ingredients.getOutputs(VanillaTypes.ITEM).get(0));
    }
    
    @Nonnull
    public List<String> getTooltipStrings(final int mouseX, final int mouseY) {
        return new ArrayList<String>();
    }
    
    @Nonnull
    public String getModName() {
        return "Botania";
    }
}
