// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.client.integration.jei.elventrade;

import mezz.jei.api.recipe.IRecipeWrapper;
import java.util.Iterator;
import net.minecraft.item.ItemStack;
import java.util.List;
import mezz.jei.api.ingredients.VanillaTypes;
import mezz.jei.api.ingredients.IIngredients;
import mezz.jei.api.gui.IRecipeLayout;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.renderer.Tessellator;
import vazkii.botania.client.core.handler.MiscellaneousIcons;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.Minecraft;
import javax.annotation.Nonnull;
import net.minecraft.util.ResourceLocation;
import net.minecraft.client.resources.I18n;
import mezz.jei.api.IGuiHelper;
import mezz.jei.api.gui.IDrawable;
import mezz.jei.api.recipe.IRecipeCategory;

public class ElvenTradeRecipeCategory implements IRecipeCategory<ElvenTradeRecipeWrapper>
{
    public static final String UID = "botania.elvenTrade";
    private final String localizedName;
    private final IDrawable background;
    private final IDrawable overlay;
    
    public ElvenTradeRecipeCategory(final IGuiHelper guiHelper) {
        this.localizedName = I18n.func_135052_a("botania.nei.elvenTrade", new Object[0]);
        this.background = (IDrawable)guiHelper.createBlankDrawable(145, 95);
        this.overlay = (IDrawable)guiHelper.createDrawable(new ResourceLocation("botania", "textures/gui/elvenTradeOverlay.png"), 0, 15, 140, 90);
    }
    
    @Nonnull
    public String getUid() {
        return "botania.elvenTrade";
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
        this.overlay.draw(minecraft, 0, 4);
        GlStateManager.func_179084_k();
        GlStateManager.func_179118_c();
        minecraft.field_71446_o.func_110577_a(TextureMap.field_110575_b);
        final TextureAtlasSprite sprite = MiscellaneousIcons.INSTANCE.alfPortalTex;
        final Tessellator tess = Tessellator.func_178181_a();
        final BufferBuilder wr = tess.func_178180_c();
        wr.func_181668_a(7, DefaultVertexFormats.field_181707_g);
        final int startX = 22;
        final int startY = 25;
        final int stopX = 70;
        final int stopY = 73;
        wr.func_181662_b((double)startX, (double)startY, 0.0).func_187315_a((double)sprite.func_94209_e(), (double)sprite.func_94206_g()).func_181675_d();
        wr.func_181662_b((double)startX, (double)stopY, 0.0).func_187315_a((double)sprite.func_94209_e(), (double)sprite.func_94210_h()).func_181675_d();
        wr.func_181662_b((double)stopX, (double)stopY, 0.0).func_187315_a((double)sprite.func_94212_f(), (double)sprite.func_94210_h()).func_181675_d();
        wr.func_181662_b((double)stopX, (double)startY, 0.0).func_187315_a((double)sprite.func_94212_f(), (double)sprite.func_94206_g()).func_181675_d();
        tess.func_78381_a();
    }
    
    public void setRecipe(@Nonnull final IRecipeLayout recipeLayout, @Nonnull final ElvenTradeRecipeWrapper recipeWrapper, @Nonnull final IIngredients ingredients) {
        int index = 0;
        int posX = 42;
        for (final List<ItemStack> o : ingredients.getInputs(VanillaTypes.ITEM)) {
            recipeLayout.getItemStacks().init(index, true, posX, 0);
            recipeLayout.getItemStacks().set(index, (List)o);
            ++index;
            posX += 18;
        }
        for (int i = 0; i < ingredients.getOutputs(VanillaTypes.ITEM).size(); ++i) {
            final List<ItemStack> stacks = ingredients.getOutputs(VanillaTypes.ITEM).get(i);
            recipeLayout.getItemStacks().init(index + i, false, 93 + i % 2 * 20, 41 + i / 2 * 20);
            recipeLayout.getItemStacks().set(index + i, (List)stacks);
        }
    }
    
    @Nonnull
    public String getModName() {
        return "Botania";
    }
}
