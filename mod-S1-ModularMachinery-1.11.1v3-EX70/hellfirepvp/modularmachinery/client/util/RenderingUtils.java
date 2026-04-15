// 
// Decompiled by Procyon v0.6.0
// 

package hellfirepvp.modularmachinery.client.util;

import org.lwjgl.opengl.GL11;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.renderer.texture.TextureMap;
import java.awt.Color;
import net.minecraft.client.renderer.RenderItem;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.item.ItemStack;
import net.minecraft.util.Tuple;
import net.minecraft.util.math.AxisAlignedBB;
import java.util.Iterator;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.entity.Entity;
import net.minecraft.client.renderer.tileentity.TileEntityRendererDispatcher;
import net.minecraft.block.Block;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.util.math.BlockPos;
import java.util.List;

public class RenderingUtils
{
    static void drawWhiteOutlineCubes(final List<BlockPos> positions, final float partialTicks) {
        GlStateManager.func_179147_l();
        GlStateManager.func_187428_a(GlStateManager.SourceFactor.SRC_ALPHA, GlStateManager.DestFactor.ONE_MINUS_SRC_ALPHA, GlStateManager.SourceFactor.ONE, GlStateManager.DestFactor.ZERO);
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 0.4f);
        GlStateManager.func_179090_x();
        GlStateManager.func_179142_g();
        GlStateManager.func_179129_p();
        Entity player = Minecraft.func_71410_x().func_175606_aa();
        if (player == null) {
            player = (Entity)Minecraft.func_71410_x().field_71439_g;
        }
        final Tessellator tes = Tessellator.func_178181_a();
        final BufferBuilder vb = tes.func_178180_c();
        vb.func_181668_a(7, DefaultVertexFormats.field_181705_e);
        final double dX = player.field_70142_S + (player.field_70165_t - player.field_70142_S) * partialTicks;
        final double dY = player.field_70137_T + (player.field_70163_u - player.field_70137_T) * partialTicks;
        final double dZ = player.field_70136_U + (player.field_70161_v - player.field_70136_U) * partialTicks;
        for (final BlockPos pos : positions) {
            final AxisAlignedBB box = Block.field_185505_j.func_186670_a(pos).func_186662_g(0.002).func_72317_d(-dX, -dY, -dZ);
            vb.func_181662_b(box.field_72340_a, box.field_72338_b, box.field_72339_c).func_181675_d();
            vb.func_181662_b(box.field_72336_d, box.field_72338_b, box.field_72339_c).func_181675_d();
            vb.func_181662_b(box.field_72336_d, box.field_72338_b, box.field_72334_f).func_181675_d();
            vb.func_181662_b(box.field_72340_a, box.field_72338_b, box.field_72334_f).func_181675_d();
            vb.func_181662_b(box.field_72340_a, box.field_72337_e, box.field_72334_f).func_181675_d();
            vb.func_181662_b(box.field_72336_d, box.field_72337_e, box.field_72334_f).func_181675_d();
            vb.func_181662_b(box.field_72336_d, box.field_72337_e, box.field_72339_c).func_181675_d();
            vb.func_181662_b(box.field_72340_a, box.field_72337_e, box.field_72339_c).func_181675_d();
            vb.func_181662_b(box.field_72336_d, box.field_72338_b, box.field_72339_c).func_181675_d();
            vb.func_181662_b(box.field_72336_d, box.field_72337_e, box.field_72339_c).func_181675_d();
            vb.func_181662_b(box.field_72336_d, box.field_72337_e, box.field_72334_f).func_181675_d();
            vb.func_181662_b(box.field_72336_d, box.field_72338_b, box.field_72334_f).func_181675_d();
            vb.func_181662_b(box.field_72340_a, box.field_72338_b, box.field_72334_f).func_181675_d();
            vb.func_181662_b(box.field_72340_a, box.field_72337_e, box.field_72334_f).func_181675_d();
            vb.func_181662_b(box.field_72340_a, box.field_72337_e, box.field_72339_c).func_181675_d();
            vb.func_181662_b(box.field_72340_a, box.field_72338_b, box.field_72339_c).func_181675_d();
            vb.func_181662_b(box.field_72340_a, box.field_72337_e, box.field_72339_c).func_181675_d();
            vb.func_181662_b(box.field_72336_d, box.field_72337_e, box.field_72339_c).func_181675_d();
            vb.func_181662_b(box.field_72336_d, box.field_72338_b, box.field_72339_c).func_181675_d();
            vb.func_181662_b(box.field_72340_a, box.field_72338_b, box.field_72339_c).func_181675_d();
            vb.func_181662_b(box.field_72340_a, box.field_72338_b, box.field_72334_f).func_181675_d();
            vb.func_181662_b(box.field_72336_d, box.field_72338_b, box.field_72334_f).func_181675_d();
            vb.func_181662_b(box.field_72336_d, box.field_72337_e, box.field_72334_f).func_181675_d();
            vb.func_181662_b(box.field_72340_a, box.field_72337_e, box.field_72334_f).func_181675_d();
        }
        vb.func_181674_a((float)TileEntityRendererDispatcher.field_147554_b, (float)TileEntityRendererDispatcher.field_147555_c, (float)TileEntityRendererDispatcher.field_147552_d);
        tes.func_78381_a();
        GlStateManager.func_179089_o();
        GlStateManager.func_179098_w();
        GlStateManager.func_179119_h();
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
    }
    
    public static void renderBlueStackTooltip(final int x, final int y, final List<Tuple<ItemStack, String>> tooltipData, final FontRenderer fr, final RenderItem ri) {
        renderStackTooltip(x, y, tooltipData, new Color(55), new Color(0), Color.WHITE, fr, ri);
    }
    
    public static void renderStackTooltip(int x, int y, final List<Tuple<ItemStack, String>> tooltipData, final Color color, final Color colorFade, final Color strColor, final FontRenderer fr, final RenderItem ri) {
        Minecraft.func_71410_x().field_71446_o.func_110577_a(TextureMap.field_110575_b);
        if (!tooltipData.isEmpty()) {
            int esWidth = 0;
            for (final Tuple<ItemStack, String> toolTip : tooltipData) {
                final int width = fr.func_78256_a((String)toolTip.func_76340_b()) + 17;
                if (width > esWidth) {
                    esWidth = width;
                }
            }
            final ScaledResolution sr = new ScaledResolution(Minecraft.func_71410_x());
            if (x + 15 + esWidth > sr.func_78326_a()) {
                x -= esWidth + 24;
            }
            int sumLineHeight = 8;
            int lastAdded = 0;
            if (tooltipData.size() > 1) {
                sumLineHeight += 2;
                for (final Tuple<ItemStack, String> tooltipEntry : tooltipData) {
                    final int height = ((ItemStack)tooltipEntry.func_76341_a()).func_190926_b() ? 10 : 17;
                    sumLineHeight += height;
                    lastAdded = height;
                }
                sumLineHeight -= lastAdded;
            }
            if (y + sumLineHeight > sr.func_78328_b()) {
                y = sr.func_78328_b() - sumLineHeight;
                y = Math.max(25, y);
            }
            final int pX = x + 12;
            int pY = y - 12;
            final float z = 300.0f;
            GlStateManager.func_179097_i();
            drawGradientRect(pX - 3, pY - 4, z, pX + esWidth + 3, pY - 3, color, colorFade);
            drawGradientRect(pX - 3, pY + sumLineHeight + 3, z, pX + esWidth + 3, pY + sumLineHeight + 4, color, colorFade);
            drawGradientRect(pX - 3, pY - 3, z, pX + esWidth + 3, pY + sumLineHeight + 3, color, colorFade);
            drawGradientRect(pX - 4, pY - 3, z, pX - 3, pY + sumLineHeight + 3, color, colorFade);
            drawGradientRect(pX + esWidth + 3, pY - 3, z, pX + esWidth + 4, pY + sumLineHeight + 3, color, colorFade);
            final int rgb = color.getRGB();
            final int col = (rgb & 0xFFFFFF) | (rgb & 0xFF000000);
            final Color colOp = new Color(col);
            drawGradientRect(pX - 3, pY - 3 + 1, z, pX - 3 + 1, pY + sumLineHeight + 3 - 1, color, colOp);
            drawGradientRect(pX + esWidth + 2, pY - 3 + 1, z, pX + esWidth + 3, pY + sumLineHeight + 3 - 1, color, colOp);
            drawGradientRect(pX - 3, pY - 3, z, pX + esWidth + 3, pY - 3 + 1, colOp, colOp);
            drawGradientRect(pX - 3, pY + sumLineHeight + 2, z, pX + esWidth + 3, pY + sumLineHeight + 3, color, color);
            for (final Tuple<ItemStack, String> stackDesc : tooltipData) {
                if (!((ItemStack)stackDesc.func_76341_a()).func_190926_b()) {
                    fr.func_78276_b((String)stackDesc.func_76340_b(), pX + 17, pY, strColor.getRGB());
                    GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
                    GlStateManager.func_179094_E();
                    RenderHelper.func_74520_c();
                    ri.func_180450_b((ItemStack)stackDesc.func_76341_a(), pX - 1, pY - 5);
                    GlStateManager.func_179121_F();
                    pY += 17;
                }
                else if (((String)stackDesc.func_76340_b()).isEmpty()) {
                    pY += 6;
                }
                else {
                    fr.func_78276_b((String)stackDesc.func_76340_b(), pX, pY, strColor.getRGB());
                    GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
                    pY += 10;
                }
                GlStateManager.func_179147_l();
                GlStateManager.func_187401_a(GlStateManager.SourceFactor.SRC_ALPHA, GlStateManager.DestFactor.ONE_MINUS_SRC_ALPHA);
            }
            GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
            GlStateManager.func_179126_j();
        }
        GlStateManager.func_179141_d();
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        Minecraft.func_71410_x().field_71446_o.func_110577_a(TextureMap.field_110575_b);
    }
    
    public static void renderBlueTooltip(final int x, final int y, final List<String> tooltipData, final FontRenderer fontRenderer) {
        renderTooltip(x, y, tooltipData, new Color(55), new Color(0), Color.WHITE, fontRenderer);
    }
    
    public static void renderTooltip(int x, int y, final List<String> tooltipData, final Color color, final Color colorFade, final Color strColor, final FontRenderer fontRenderer) {
        Minecraft.func_71410_x().field_71446_o.func_110577_a(TextureMap.field_110575_b);
        final boolean lighting = GL11.glGetBoolean(2896);
        if (lighting) {
            RenderHelper.func_74518_a();
        }
        if (!tooltipData.isEmpty()) {
            int esWidth = 0;
            for (final String toolTip : tooltipData) {
                final int width = fontRenderer.func_78256_a(toolTip);
                if (width > esWidth) {
                    esWidth = width;
                }
            }
            final ScaledResolution sr = new ScaledResolution(Minecraft.func_71410_x());
            if (x + 15 + esWidth > sr.func_78326_a()) {
                x -= esWidth + 24;
            }
            int sumLineHeight = 8;
            if (tooltipData.size() > 1) {
                sumLineHeight += 2 + (tooltipData.size() - 1) * 10;
            }
            if (y + sumLineHeight > sr.func_78328_b()) {
                y = sr.func_78328_b() - sumLineHeight;
                y = Math.max(25, y);
            }
            final int pX = x + 12;
            int pY = y - 12;
            final float z = 300.0f;
            drawGradientRect(pX - 3, pY - 4, z, pX + esWidth + 3, pY - 3, color, colorFade);
            drawGradientRect(pX - 3, pY + sumLineHeight + 3, z, pX + esWidth + 3, pY + sumLineHeight + 4, color, colorFade);
            drawGradientRect(pX - 3, pY - 3, z, pX + esWidth + 3, pY + sumLineHeight + 3, color, colorFade);
            drawGradientRect(pX - 4, pY - 3, z, pX - 3, pY + sumLineHeight + 3, color, colorFade);
            drawGradientRect(pX + esWidth + 3, pY - 3, z, pX + esWidth + 4, pY + sumLineHeight + 3, color, colorFade);
            final int rgb = color.getRGB();
            final int col = (rgb & 0xFFFFFF) | (rgb & 0xFF000000);
            final Color colOp = new Color(col);
            drawGradientRect(pX - 3, pY - 3 + 1, z, pX - 3 + 1, pY + sumLineHeight + 3 - 1, color, colOp);
            drawGradientRect(pX + esWidth + 2, pY - 3 + 1, z, pX + esWidth + 3, pY + sumLineHeight + 3 - 1, color, colOp);
            drawGradientRect(pX - 3, pY - 3, z, pX + esWidth + 3, pY - 3 + 1, colOp, colOp);
            drawGradientRect(pX - 3, pY + sumLineHeight + 2, z, pX + esWidth + 3, pY + sumLineHeight + 3, color, color);
            GlStateManager.func_179097_i();
            for (int i = 0; i < tooltipData.size(); ++i) {
                final String str = tooltipData.get(i);
                fontRenderer.func_78276_b(str, pX, pY, strColor.getRGB());
                if (i == 0) {
                    pY += 2;
                }
                pY += 10;
            }
            GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
            GlStateManager.func_179126_j();
        }
        if (lighting) {
            RenderHelper.func_74519_b();
        }
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        Minecraft.func_71410_x().field_71446_o.func_110577_a(TextureMap.field_110575_b);
    }
    
    public static void drawGradientRect(final int x, final int y, final float z, final int toX, final int toY, final Color color, final Color colorFade) {
        GlStateManager.func_179090_x();
        GlStateManager.func_179147_l();
        GlStateManager.func_179118_c();
        GlStateManager.func_187401_a(GlStateManager.SourceFactor.SRC_ALPHA, GlStateManager.DestFactor.ONE_MINUS_SRC_ALPHA);
        GlStateManager.func_179103_j(7425);
        final Tessellator tes = Tessellator.func_178181_a();
        final BufferBuilder vb = tes.func_178180_c();
        vb.func_181668_a(7, DefaultVertexFormats.field_181706_f);
        vb.func_181662_b((double)toX, (double)y, (double)z).func_181669_b(color.getRed(), color.getGreen(), color.getBlue(), color.getAlpha()).func_181675_d();
        vb.func_181662_b((double)x, (double)y, (double)z).func_181669_b(color.getRed(), color.getGreen(), color.getBlue(), color.getAlpha()).func_181675_d();
        vb.func_181662_b((double)x, (double)toY, (double)z).func_181669_b(colorFade.getRed(), colorFade.getGreen(), colorFade.getBlue(), colorFade.getAlpha()).func_181675_d();
        vb.func_181662_b((double)toX, (double)toY, (double)z).func_181669_b(colorFade.getRed(), colorFade.getGreen(), colorFade.getBlue(), colorFade.getAlpha()).func_181675_d();
        tes.func_78381_a();
        GlStateManager.func_179103_j(7424);
        GlStateManager.func_179084_k();
        GlStateManager.func_179141_d();
        GlStateManager.func_179098_w();
    }
}
