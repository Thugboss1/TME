// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.arl.util;

import net.minecraft.client.settings.KeyBinding;
import org.lwjgl.input.Keyboard;
import java.util.Random;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.Minecraft;
import org.lwjgl.opengl.GL11;
import java.util.List;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public final class RenderHelper
{
    public static void renderTooltip(final int x, final int y, final List<String> tooltipData) {
        final int color = 1347420415;
        final int color2 = -267386864;
        renderTooltip(x, y, tooltipData, color, color2);
    }
    
    public static void renderTooltipOrange(final int x, final int y, final List<String> tooltipData) {
        final int color = 1352689152;
        final int color2 = -266464768;
        renderTooltip(x, y, tooltipData, color, color2);
    }
    
    public static void renderTooltipGreen(final int x, final int y, final List<String> tooltipData) {
        final int color = 1342218240;
        final int color2 = -268427776;
        renderTooltip(x, y, tooltipData, color, color2);
    }
    
    public static void renderTooltip(final int x, final int y, final List<String> tooltipData, final int color, final int color2) {
        final boolean lighting = GL11.glGetBoolean(2896);
        if (lighting) {
            net.minecraft.client.renderer.RenderHelper.func_74518_a();
        }
        if (!tooltipData.isEmpty()) {
            int var5 = 0;
            final FontRenderer fontRenderer = Minecraft.func_71410_x().field_71466_p;
            for (int var6 = 0; var6 < tooltipData.size(); ++var6) {
                final int var7 = fontRenderer.func_78256_a((String)tooltipData.get(var6));
                if (var7 > var5) {
                    var5 = var7;
                }
            }
            int var6 = x + 12;
            int var7 = y - 12;
            int var8 = 8;
            if (tooltipData.size() > 1) {
                var8 += 2 + (tooltipData.size() - 1) * 10;
            }
            final ScaledResolution res = new ScaledResolution(Minecraft.func_71410_x());
            final int right = var6 + var5 + 5;
            final int swidth = res.func_78326_a();
            if (right > swidth) {
                final int diff = right - swidth;
                var6 -= diff;
            }
            final int bottom = var7 + var8 + 5;
            final int sheight = res.func_78328_b();
            if (bottom > sheight) {
                final int diff2 = bottom - sheight;
                var7 -= diff2;
            }
            final float z = 300.0f;
            drawGradientRect(var6 - 3, var7 - 4, z, var6 + var5 + 3, var7 - 3, color2, color2);
            drawGradientRect(var6 - 3, var7 + var8 + 3, z, var6 + var5 + 3, var7 + var8 + 4, color2, color2);
            drawGradientRect(var6 - 3, var7 - 3, z, var6 + var5 + 3, var7 + var8 + 3, color2, color2);
            drawGradientRect(var6 - 4, var7 - 3, z, var6 - 3, var7 + var8 + 3, color2, color2);
            drawGradientRect(var6 + var5 + 3, var7 - 3, z, var6 + var5 + 4, var7 + var8 + 3, color2, color2);
            final int var9 = (color & 0xFFFFFF) >> 1 | (color & 0xFF000000);
            drawGradientRect(var6 - 3, var7 - 3 + 1, z, var6 - 3 + 1, var7 + var8 + 3 - 1, color, var9);
            drawGradientRect(var6 + var5 + 2, var7 - 3 + 1, z, var6 + var5 + 3, var7 + var8 + 3 - 1, color, var9);
            drawGradientRect(var6 - 3, var7 - 3, z, var6 + var5 + 3, var7 - 3 + 1, color, color);
            drawGradientRect(var6 - 3, var7 + var8 + 2, z, var6 + var5 + 3, var7 + var8 + 3, var9, var9);
            GlStateManager.func_179097_i();
            for (int var10 = 0; var10 < tooltipData.size(); ++var10) {
                final String var11 = tooltipData.get(var10);
                fontRenderer.func_175063_a(var11, (float)var6, (float)var7, -1);
                if (var10 == 0) {
                    var7 += 2;
                }
                var7 += 10;
            }
            GlStateManager.func_179126_j();
        }
        if (!lighting) {
            net.minecraft.client.renderer.RenderHelper.func_74518_a();
        }
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
    }
    
    public static void drawGradientRect(final int par1, final int par2, final float z, final int par3, final int par4, final int par5, final int par6) {
        final float var7 = (par5 >> 24 & 0xFF) / 255.0f;
        final float var8 = (par5 >> 16 & 0xFF) / 255.0f;
        final float var9 = (par5 >> 8 & 0xFF) / 255.0f;
        final float var10 = (par5 & 0xFF) / 255.0f;
        final float var11 = (par6 >> 24 & 0xFF) / 255.0f;
        final float var12 = (par6 >> 16 & 0xFF) / 255.0f;
        final float var13 = (par6 >> 8 & 0xFF) / 255.0f;
        final float var14 = (par6 & 0xFF) / 255.0f;
        GlStateManager.func_179090_x();
        GlStateManager.func_179147_l();
        GlStateManager.func_179118_c();
        GlStateManager.func_179112_b(770, 771);
        GlStateManager.func_179103_j(7425);
        final Tessellator var15 = Tessellator.func_178181_a();
        final BufferBuilder buff = var15.func_178180_c();
        buff.func_181668_a(7, DefaultVertexFormats.field_181706_f);
        buff.func_181662_b((double)par3, (double)par2, (double)z).func_181666_a(var8, var9, var10, var7).func_181675_d();
        buff.func_181662_b((double)par1, (double)par2, (double)z).func_181666_a(var8, var9, var10, var7).func_181675_d();
        buff.func_181662_b((double)par1, (double)par4, (double)z).func_181666_a(var12, var13, var14, var11).func_181675_d();
        buff.func_181662_b((double)par3, (double)par4, (double)z).func_181666_a(var12, var13, var14, var11).func_181675_d();
        var15.func_78381_a();
        GlStateManager.func_179103_j(7424);
        GlStateManager.func_179084_k();
        GlStateManager.func_179141_d();
        GlStateManager.func_179098_w();
    }
    
    public static void drawTexturedModalRect(final int par1, final int par2, final float z, final int par3, final int par4, final int par5, final int par6) {
        drawTexturedModalRect(par1, par2, z, par3, par4, par5, par6, 0.00390625f, 0.00390625f);
    }
    
    public static void drawTexturedModalRect(final int par1, final int par2, final float z, final int par3, final int par4, final int par5, final int par6, final float f, final float f1) {
        final Tessellator tessellator = Tessellator.func_178181_a();
        final BufferBuilder buff = tessellator.func_178180_c();
        buff.func_181668_a(7, DefaultVertexFormats.field_181707_g);
        buff.func_181662_b((double)(par1 + 0), (double)(par2 + par6), (double)z).func_187315_a((double)((par3 + 0) * f), (double)((par4 + par6) * f1)).func_181675_d();
        buff.func_181662_b((double)(par1 + par5), (double)(par2 + par6), (double)z).func_187315_a((double)((par3 + par5) * f), (double)((par4 + par6) * f1)).func_181675_d();
        buff.func_181662_b((double)(par1 + par5), (double)(par2 + 0), (double)z).func_187315_a((double)((par3 + par5) * f), (double)((par4 + 0) * f1)).func_181675_d();
        buff.func_181662_b((double)(par1 + 0), (double)(par2 + 0), (double)z).func_187315_a((double)((par3 + 0) * f), (double)((par4 + 0) * f1)).func_181675_d();
        tessellator.func_78381_a();
    }
    
    public static void renderStar(final int color, final float scale, final long seed) {
        renderStar(color, scale, scale, scale, seed);
    }
    
    public static void renderStar(final int color, final float xScale, final float yScale, final float zScale, final long seed) {
        final Tessellator tessellator = Tessellator.func_178181_a();
        float ticks = ClientTicker.ticksInGame % 200 + ClientTicker.partialTicks;
        if (ticks >= 100.0f) {
            ticks = 200.0f - ticks - 1.0f;
        }
        final float f1 = ticks / 200.0f;
        float f2 = 0.0f;
        if (f1 > 0.7f) {
            f2 = (f1 - 0.7f) / 0.2f;
        }
        final Random random = new Random(seed);
        GlStateManager.func_179094_E();
        GlStateManager.func_179090_x();
        GlStateManager.func_179103_j(7425);
        GlStateManager.func_179147_l();
        GlStateManager.func_179112_b(770, 1);
        GlStateManager.func_179118_c();
        GlStateManager.func_179089_o();
        GlStateManager.func_179132_a(false);
        GlStateManager.func_179152_a(xScale, yScale, zScale);
        for (int i = 0; i < (f1 + f1 * f1) / 2.0f * 90.0f + 30.0f; ++i) {
            GlStateManager.func_179114_b(random.nextFloat() * 360.0f, 1.0f, 0.0f, 0.0f);
            GlStateManager.func_179114_b(random.nextFloat() * 360.0f, 0.0f, 1.0f, 0.0f);
            GlStateManager.func_179114_b(random.nextFloat() * 360.0f, 0.0f, 0.0f, 1.0f);
            GlStateManager.func_179114_b(random.nextFloat() * 360.0f, 1.0f, 0.0f, 0.0f);
            GlStateManager.func_179114_b(random.nextFloat() * 360.0f, 0.0f, 1.0f, 0.0f);
            GlStateManager.func_179114_b(random.nextFloat() * 360.0f + f1 * 90.0f, 0.0f, 0.0f, 1.0f);
            tessellator.func_178180_c().func_181668_a(6, DefaultVertexFormats.field_181706_f);
            final float f3 = random.nextFloat() * 20.0f + 5.0f + f2 * 10.0f;
            final float f4 = random.nextFloat() * 2.0f + 1.0f + f2 * 2.0f;
            final float r = ((color & 0xFF0000) >> 16) / 255.0f;
            final float g = ((color & 0xFF00) >> 8) / 255.0f;
            final float b = (color & 0xFF) / 255.0f;
            tessellator.func_178180_c().func_181662_b(0.0, 0.0, 0.0).func_181666_a(r, g, b, 1.0f - f2).func_181675_d();
            tessellator.func_178180_c().func_181662_b(-0.866 * f4, (double)f3, (double)(-0.5f * f4)).func_181669_b(0, 0, 0, 0).func_181675_d();
            tessellator.func_178180_c().func_181662_b(0.866 * f4, (double)f3, (double)(-0.5f * f4)).func_181669_b(0, 0, 0, 0).func_181675_d();
            tessellator.func_178180_c().func_181662_b(0.0, (double)f3, (double)(1.0f * f4)).func_181669_b(0, 0, 0, 0).func_181675_d();
            tessellator.func_178180_c().func_181662_b(-0.866 * f4, (double)f3, (double)(-0.5f * f4)).func_181669_b(0, 0, 0, 0).func_181675_d();
            tessellator.func_78381_a();
        }
        GlStateManager.func_179132_a(true);
        GlStateManager.func_179129_p();
        GlStateManager.func_179084_k();
        GlStateManager.func_179103_j(7424);
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        GlStateManager.func_179098_w();
        GlStateManager.func_179141_d();
        GlStateManager.func_179121_F();
    }
    
    public static String getKeyDisplayString(final String keyName) {
        String key = null;
        final KeyBinding[] field_74324_K;
        final KeyBinding[] keys = field_74324_K = Minecraft.func_71410_x().field_71474_y.field_74324_K;
        for (final KeyBinding otherKey : field_74324_K) {
            if (otherKey.func_151464_g().equals(keyName)) {
                key = Keyboard.getKeyName(otherKey.func_151463_i());
                break;
            }
        }
        return key;
    }
}
