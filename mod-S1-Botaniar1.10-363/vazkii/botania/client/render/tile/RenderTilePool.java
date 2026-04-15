// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.client.render.tile;

import net.minecraft.tileentity.TileEntity;
import vazkii.botania.client.core.proxy.ClientProxy;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.block.Block;
import net.minecraft.client.renderer.block.model.IBakedModel;
import vazkii.botania.client.core.handler.MiscellaneousIcons;
import vazkii.botania.client.core.helper.ShaderHelper;
import vazkii.botania.api.mana.IPoolOverlayProvider;
import java.awt.Color;
import java.util.Random;
import vazkii.botania.client.core.handler.ClientTickHandler;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.client.Minecraft;
import net.minecraft.block.properties.IProperty;
import vazkii.botania.api.state.BotaniaStateProps;
import vazkii.botania.client.core.handler.MultiblockRenderHandler;
import net.minecraft.client.renderer.GlStateManager;
import vazkii.botania.common.block.ModBlocks;
import javax.annotation.Nonnull;
import vazkii.botania.api.state.enums.PoolVariant;
import vazkii.botania.common.block.tile.mana.TilePool;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;

public class RenderTilePool extends TileEntitySpecialRenderer<TilePool>
{
    public static PoolVariant forceVariant;
    public static int forceManaNumber;
    
    public void render(@Nonnull final TilePool pool, final double d0, final double d1, final double d2, final float f, final int digProgress, final float unused) {
        if (pool != null && (!pool.func_145831_w().func_175668_a(pool.func_174877_v(), false) || pool.func_145831_w().func_180495_p(pool.func_174877_v()).func_177230_c() != ModBlocks.pool)) {
            return;
        }
        GlStateManager.func_179094_E();
        GlStateManager.func_179147_l();
        GlStateManager.func_179112_b(770, 771);
        GlStateManager.func_179091_B();
        final float a = MultiblockRenderHandler.rendering ? 0.6f : 1.0f;
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, a);
        if (pool == null) {
            GlStateManager.func_179109_b(0.0f, 0.0f, -1.0f);
        }
        else {
            GlStateManager.func_179137_b(d0, d1, d2);
        }
        final boolean fab = (pool == null) ? (RenderTilePool.forceVariant == PoolVariant.FABULOUS) : (pool.func_145831_w().func_180495_p(pool.func_174877_v()).func_177229_b((IProperty)BotaniaStateProps.POOL_VARIANT) == PoolVariant.FABULOUS);
        Minecraft.func_71410_x().field_71446_o.func_110577_a(TextureMap.field_110575_b);
        int color = 16777215;
        if (fab) {
            float time = ClientTickHandler.ticksInGame + ClientTickHandler.partialTicks;
            if (pool != null) {
                time += new Random(pool.func_174877_v().func_177958_n() ^ pool.func_174877_v().func_177956_o() ^ pool.func_174877_v().func_177952_p()).nextInt(100000);
            }
            color = Color.HSBtoRGB(time * 0.005f, 0.6f, 1.0f);
        }
        if (fab || RenderTilePool.forceManaNumber > -1) {
            final int red = (color & 0xFF0000) >> 16;
            final int green = (color & 0xFF00) >> 8;
            final int blue = color & 0xFF;
            final IBakedModel model = Minecraft.func_71410_x().func_175602_ab().func_175023_a().func_178125_b((pool == null) ? ModBlocks.pool.func_176223_P().func_177226_a((IProperty)BotaniaStateProps.POOL_VARIANT, (Comparable)RenderTilePool.forceVariant) : pool.func_145831_w().func_180495_p(pool.func_174877_v()));
            Minecraft.func_71410_x().func_175602_ab().func_175019_b().func_178262_a(model, 1.0f, red / 255.0f, green / 255.0f, blue / 255.0f);
        }
        GlStateManager.func_179109_b(0.5f, 1.5f, 0.5f);
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, a);
        GlStateManager.func_179091_B();
        final int mana = (pool == null) ? RenderTilePool.forceManaNumber : pool.getCurrentMana();
        int cap = (pool == null) ? -1 : pool.manaCap;
        if (cap == -1) {
            cap = 1000000;
        }
        final float waterLevel = mana / (float)cap * 0.4f;
        float s = 0.0625f;
        final float v = 0.125f;
        final float w = -v * 3.5f;
        if (pool != null) {
            final Block below = pool.func_145831_w().func_180495_p(pool.func_174877_v().func_177977_b()).func_177230_c();
            if (below instanceof IPoolOverlayProvider) {
                final TextureAtlasSprite overlay = ((IPoolOverlayProvider)below).getIcon(pool.func_145831_w(), pool.func_174877_v());
                if (overlay != null) {
                    GlStateManager.func_179094_E();
                    GlStateManager.func_179147_l();
                    GlStateManager.func_179112_b(770, 771);
                    GlStateManager.func_179118_c();
                    GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, a * (float)((Math.sin((ClientTickHandler.ticksInGame + f) / 20.0) + 1.0) * 0.3 + 0.2));
                    GlStateManager.func_179109_b(-0.5f, -1.4300001f, -0.5f);
                    GlStateManager.func_179114_b(90.0f, 1.0f, 0.0f, 0.0f);
                    GlStateManager.func_179152_a(s, s, s);
                    this.renderIcon(0, 0, overlay, 16, 16, 240);
                    GlStateManager.func_179141_d();
                    GlStateManager.func_179084_k();
                    GlStateManager.func_179121_F();
                }
            }
        }
        if (waterLevel > 0.0f) {
            s = 0.0546875f;
            GlStateManager.func_179094_E();
            GlStateManager.func_179147_l();
            GlStateManager.func_179112_b(770, 771);
            GlStateManager.func_179118_c();
            GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, a);
            GlStateManager.func_179109_b(w, -1.0f - (0.43f - waterLevel), w);
            GlStateManager.func_179114_b(90.0f, 1.0f, 0.0f, 0.0f);
            GlStateManager.func_179152_a(s, s, s);
            ShaderHelper.useShader(ShaderHelper.manaPool);
            this.renderIcon(0, 0, MiscellaneousIcons.INSTANCE.manaWater, 16, 16, 240);
            ShaderHelper.releaseShader();
            GlStateManager.func_179141_d();
            GlStateManager.func_179084_k();
            GlStateManager.func_179121_F();
        }
        GlStateManager.func_179121_F();
        RenderTilePool.forceVariant = PoolVariant.DEFAULT;
        RenderTilePool.forceManaNumber = -1;
    }
    
    public void renderIcon(final int par1, final int par2, final TextureAtlasSprite par3Icon, final int par4, final int par5, final int brightness) {
        final Tessellator tessellator = Tessellator.func_178181_a();
        tessellator.func_178180_c().func_181668_a(7, ClientProxy.POSITION_TEX_LMAP);
        tessellator.func_178180_c().func_181662_b((double)(par1 + 0), (double)(par2 + par5), 0.0).func_187315_a((double)par3Icon.func_94209_e(), (double)par3Icon.func_94210_h()).func_187314_a(brightness, brightness).func_181675_d();
        tessellator.func_178180_c().func_181662_b((double)(par1 + par4), (double)(par2 + par5), 0.0).func_187315_a((double)par3Icon.func_94212_f(), (double)par3Icon.func_94210_h()).func_187314_a(brightness, brightness).func_181675_d();
        tessellator.func_178180_c().func_181662_b((double)(par1 + par4), (double)(par2 + 0), 0.0).func_187315_a((double)par3Icon.func_94212_f(), (double)par3Icon.func_94206_g()).func_187314_a(brightness, brightness).func_181675_d();
        tessellator.func_178180_c().func_181662_b((double)(par1 + 0), (double)(par2 + 0), 0.0).func_187315_a((double)par3Icon.func_94209_e(), (double)par3Icon.func_94206_g()).func_187314_a(brightness, brightness).func_181675_d();
        tessellator.func_78381_a();
    }
    
    static {
        RenderTilePool.forceVariant = PoolVariant.DEFAULT;
        RenderTilePool.forceManaNumber = -1;
    }
}
