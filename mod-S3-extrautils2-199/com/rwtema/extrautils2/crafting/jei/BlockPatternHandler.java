// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.crafting.jei;

import java.util.Collections;
import java.util.Iterator;
import com.rwtema.extrautils2.compatibility.CompatClientHelper;
import net.minecraftforge.client.ForgeHooksClient;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.renderer.texture.ITextureObject;
import net.minecraft.client.renderer.texture.TextureManager;
import net.minecraft.client.renderer.BlockRendererDispatcher;
import net.minecraft.util.BlockRenderLayer;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import com.rwtema.extrautils2.render.IVertexBuffer;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.renderer.texture.TextureMap;
import com.rwtema.extrautils2.utils.client.GLStateAttributes;
import net.minecraft.util.math.MathHelper;
import com.rwtema.extrautils2.utils.MCTimer;
import java.util.Collection;
import net.minecraft.util.math.BlockPos;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.item.ItemStack;
import mezz.jei.api.recipe.BlankRecipeWrapper;
import mezz.jei.api.ingredients.IIngredients;
import mezz.jei.api.recipe.IRecipeWrapper;
import mezz.jei.api.gui.IRecipeLayout;
import net.minecraft.client.Minecraft;
import javax.annotation.Nullable;
import com.rwtema.extrautils2.utils.Lang;
import javax.annotation.Nonnull;
import mezz.jei.api.gui.IDrawable;
import mezz.jei.api.recipe.BlankRecipeCategory;
import com.rwtema.extrautils2.structure.PatternRecipe;
import mezz.jei.api.recipe.IRecipeHandler;
import mezz.jei.api.recipe.IRecipeCategory;

public class BlockPatternHandler
{
    public static final String uid = "extrautils2.blockPatterns";
    public static IRecipeCategory category;
    public static IRecipeHandler<PatternRecipe> handler;
    
    static {
        BlockPatternHandler.category = (IRecipeCategory)new BlankRecipeCategory() {
            public static final int recipeWidth = 160;
            public static final int recipeHeight = 160;
            IDrawable background = XUJEIPlugin.jeiHelpers.getGuiHelper().createBlankDrawable(160, 160);
            
            @Nonnull
            public String getUid() {
                return "extrautils2.blockPatterns";
            }
            
            @Nonnull
            public String getTitle() {
                return Lang.translate("Blocks");
            }
            
            @Nonnull
            public String getModName() {
                return "extrautils2";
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
            }
            
            public void setRecipe(@Nonnull final IRecipeLayout recipeLayout, @Nonnull final IRecipeWrapper recipeWrapper, @Nonnull final IIngredients ingredients) {
            }
        };
        BlockPatternHandler.handler = (IRecipeHandler<PatternRecipe>)new IRecipeHandler<PatternRecipe>() {
            @Nonnull
            public Class<PatternRecipe> getRecipeClass() {
                return PatternRecipe.class;
            }
            
            @Nonnull
            public String getRecipeCategoryUid() {
                return "extrautils2.blockPatterns";
            }
            
            @Nonnull
            public String getRecipeCategoryUid(@Nonnull final PatternRecipe recipe) {
                return "extrautils2.blockPatterns";
            }
            
            @Nonnull
            public IRecipeWrapper getRecipeWrapper(@Nonnull final PatternRecipe recipe) {
                return (IRecipeWrapper)new BlankRecipeWrapper() {
                    public void getIngredients(@Nonnull final IIngredients ingredients) {
                        ingredients.setInputs((Class)ItemStack.class, (List)recipe.stacks);
                        ingredients.setOutputs((Class)ItemStack.class, (List)recipe.stacks);
                    }
                    
                    public void drawInfo(@Nonnull final Minecraft minecraft, final int recipeWidth, final int recipeHeight, final int mouseX, final int mouseY) {
                        final List<BlockPos> toRender = new ArrayList<BlockPos>(recipe.toRender);
                        if (toRender.isEmpty()) {
                            return;
                        }
                        final float angle = MCTimer.renderTimer * 45.0f / 12.0f;
                        final double c = MathHelper.func_76134_b((float)(3.141592653589793 * angle / 180.0));
                        final double s = MathHelper.func_76126_a((float)(3.141592653589793 * angle / 180.0));
                        toRender.sort((o1, o2) -> -Double.compare(o1.func_177952_p() * c - o1.func_177958_n() * s, o2.func_177958_n() * c - o2.func_177958_n() * s));
                        final BlockRendererDispatcher blockrendererdispatcher = Minecraft.func_71410_x().func_175602_ab();
                        final GLStateAttributes states = GLStateAttributes.loadStates();
                        final TextureManager textureManager = Minecraft.func_71410_x().func_110434_K();
                        textureManager.func_110577_a(TextureMap.field_110575_b);
                        final ITextureObject texture = textureManager.func_110581_b(TextureMap.field_110575_b);
                        texture.func_174936_b(false, false);
                        GlStateManager.func_179138_g(OpenGlHelper.field_77476_b);
                        GlStateManager.func_179138_g(OpenGlHelper.field_77478_a);
                        GlStateManager.func_179141_d();
                        GlStateManager.func_179092_a(516, 0.1f);
                        GlStateManager.func_179147_l();
                        GlStateManager.func_187401_a(GlStateManager.SourceFactor.SRC_ALPHA, GlStateManager.DestFactor.ONE_MINUS_SRC_ALPHA);
                        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
                        GlStateManager.func_179106_n();
                        GlStateManager.func_179140_f();
                        RenderHelper.func_74518_a();
                        GlStateManager.func_179147_l();
                        GlStateManager.func_179089_o();
                        GlStateManager.func_179141_d();
                        if (Minecraft.func_71379_u()) {
                            GlStateManager.func_179103_j(7425);
                        }
                        else {
                            GlStateManager.func_179103_j(7424);
                        }
                        GlStateManager.func_179094_E();
                        GlStateManager.func_179109_b((float)(recipeWidth / 2), (float)(recipeHeight / 2), 100.0f);
                        GlStateManager.func_179114_b(-20.0f, 1.0f, 0.0f, 0.0f);
                        GlStateManager.func_179114_b(angle, 0.0f, 1.0f, 0.0f);
                        GlStateManager.func_179152_a(16.0f, -16.0f, 16.0f);
                        final Tessellator tessellator = Tessellator.func_178181_a();
                        final IVertexBuffer buffer = IVertexBuffer.getVertexBuffer(tessellator);
                        final BlockPos mn = recipe.min;
                        final BlockPos mx = recipe.max;
                        GlStateManager.func_179089_o();
                        GlStateManager.func_179137_b(-(mn.func_177958_n() + mx.func_177958_n() + 1) / 2.0, -(mn.func_177956_o() + mx.func_177956_o() + 1) / 2.0, -(mn.func_177952_p() + mx.func_177952_p() + 1) / 2.0);
                        buffer.begin(7, DefaultVertexFormats.field_176600_a);
                        GlStateManager.func_179118_c();
                        this.renderLayer(blockrendererdispatcher, buffer, BlockRenderLayer.SOLID, toRender);
                        GlStateManager.func_179141_d();
                        this.renderLayer(blockrendererdispatcher, buffer, BlockRenderLayer.CUTOUT_MIPPED, toRender);
                        this.renderLayer(blockrendererdispatcher, buffer, BlockRenderLayer.CUTOUT, toRender);
                        GlStateManager.func_179103_j(7425);
                        this.renderLayer(blockrendererdispatcher, buffer, BlockRenderLayer.TRANSLUCENT, toRender);
                        tessellator.func_78381_a();
                        GlStateManager.func_179121_F();
                        states.restore();
                        texture.func_174935_a();
                    }
                    
                    public void renderLayer(final BlockRendererDispatcher blockrendererdispatcher, final IVertexBuffer buffer, final BlockRenderLayer renderLayer, final List<BlockPos> toRender) {
                        for (final BlockPos pos : toRender) {
                            final IBlockState state = recipe.posMap.get(pos);
                            if (!state.func_177230_c().canRenderInLayer(state, renderLayer)) {
                                continue;
                            }
                            ForgeHooksClient.setRenderLayer(renderLayer);
                            try {
                                blockrendererdispatcher.func_175018_a(state, pos, recipe.blockAccess, CompatClientHelper.unwrap(buffer));
                            }
                            catch (final Exception err) {
                                err.printStackTrace();
                            }
                            ForgeHooksClient.setRenderLayer((BlockRenderLayer)null);
                        }
                    }
                    
                    @Nullable
                    public List<String> getTooltipStrings(final int mouseX, final int mouseY) {
                        return Collections.emptyList();
                    }
                    
                    public boolean handleClick(@Nonnull final Minecraft minecraft, final int mouseX, final int mouseY, final int mouseButton) {
                        return false;
                    }
                };
            }
            
            public boolean isRecipeValid(@Nonnull final PatternRecipe recipe) {
                return true;
            }
        };
    }
}
