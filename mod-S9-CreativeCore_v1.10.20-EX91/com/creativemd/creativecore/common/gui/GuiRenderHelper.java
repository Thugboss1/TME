// 
// Decompiled by Procyon v0.6.0
// 

package com.creativemd.creativecore.common.gui;

import net.minecraftforge.client.ForgeHooksClient;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import java.lang.reflect.InvocationTargetException;
import net.minecraft.client.renderer.block.model.IBakedModel;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.world.World;
import net.minecraftforge.fml.relauncher.ReflectionHelper;
import net.minecraft.client.renderer.block.model.ModelManager;
import java.lang.reflect.Method;
import net.minecraft.client.renderer.RenderItem;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.item.ItemStack;
import net.minecraftforge.client.model.pipeline.LightUtil;
import com.creativemd.creativecore.common.utils.mc.ColorUtils;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.client.renderer.block.model.BakedQuad;
import java.util.List;
import org.lwjgl.util.Color;
import net.minecraft.util.ResourceLocation;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.FontRenderer;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public class GuiRenderHelper
{
    public static GuiRenderHelper instance;
    public FontRenderer font;
    public ExtendedRenderItem itemRenderer;
    public static Minecraft mc;
    
    public GuiRenderHelper(final Minecraft mc) {
        this(mc.field_71466_p, new ExtendedRenderItem(mc));
    }
    
    public GuiRenderHelper(final FontRenderer font, final ExtendedRenderItem itemRenderer) {
        this.font = font;
        this.itemRenderer = itemRenderer;
    }
    
    public void drawGrayBackgroundRect(final int x, final int y, final int width, final int height) {
        final int alpha = 180;
        final int widthThird = width / 3;
        final int heightThird = height / 3;
        GlStateManager.func_179090_x();
        GlStateManager.func_179147_l();
        GlStateManager.func_179118_c();
        GlStateManager.func_187428_a(GlStateManager.SourceFactor.SRC_ALPHA, GlStateManager.DestFactor.ONE_MINUS_SRC_ALPHA, GlStateManager.SourceFactor.ONE, GlStateManager.DestFactor.ZERO);
        GlStateManager.func_179103_j(7425);
        final Tessellator tessellator = Tessellator.func_178181_a();
        final BufferBuilder vertexbuffer = tessellator.func_178180_c();
        vertexbuffer.func_181668_a(7, DefaultVertexFormats.field_181706_f);
        vertexbuffer.func_181662_b(x + (double)widthThird, (double)y, 0.0).func_181669_b(0, 0, 0, 0).func_181675_d();
        vertexbuffer.func_181662_b((double)x, (double)y, 0.0).func_181669_b(0, 0, 0, 0).func_181675_d();
        vertexbuffer.func_181662_b((double)x, y + (double)heightThird, 0.0).func_181669_b(0, 0, 0, 0).func_181675_d();
        vertexbuffer.func_181662_b(x + (double)widthThird, y + (double)heightThird, 0.0).func_181669_b(0, 0, 0, alpha).func_181675_d();
        vertexbuffer.func_181662_b(x + (double)widthThird, y + (double)heightThird, 0.0).func_181669_b(0, 0, 0, alpha).func_181675_d();
        vertexbuffer.func_181662_b((double)x, y + (double)heightThird, 0.0).func_181669_b(0, 0, 0, 0).func_181675_d();
        vertexbuffer.func_181662_b((double)x, y + (double)(heightThird * 2), 0.0).func_181669_b(0, 0, 0, 0).func_181675_d();
        vertexbuffer.func_181662_b(x + (double)widthThird, y + (double)(heightThird * 2), 0.0).func_181669_b(0, 0, 0, alpha).func_181675_d();
        vertexbuffer.func_181662_b(x + (double)widthThird, y + (double)(heightThird * 3), 0.0).func_181669_b(0, 0, 0, 0).func_181675_d();
        vertexbuffer.func_181662_b(x + (double)widthThird, y + (double)(heightThird * 2), 0.0).func_181669_b(0, 0, 0, alpha).func_181675_d();
        vertexbuffer.func_181662_b((double)x, y + (double)(heightThird * 2), 0.0).func_181669_b(0, 0, 0, 0).func_181675_d();
        vertexbuffer.func_181662_b((double)x, y + (double)(heightThird * 3), 0.0).func_181669_b(0, 0, 0, 0).func_181675_d();
        vertexbuffer.func_181662_b(x + (double)(widthThird * 2), (double)y, 0.0).func_181669_b(0, 0, 0, 0).func_181675_d();
        vertexbuffer.func_181662_b(x + (double)widthThird, (double)y, 0.0).func_181669_b(0, 0, 0, 0).func_181675_d();
        vertexbuffer.func_181662_b(x + (double)widthThird, y + (double)heightThird, 0.0).func_181669_b(0, 0, 0, alpha).func_181675_d();
        vertexbuffer.func_181662_b(x + (double)(widthThird * 2), y + (double)heightThird, 0.0).func_181669_b(0, 0, 0, alpha).func_181675_d();
        vertexbuffer.func_181662_b(x + (double)(widthThird * 2), y + (double)heightThird, 0.0).func_181669_b(0, 0, 0, alpha).func_181675_d();
        vertexbuffer.func_181662_b(x + (double)widthThird, y + (double)heightThird, 0.0).func_181669_b(0, 0, 0, alpha).func_181675_d();
        vertexbuffer.func_181662_b(x + (double)widthThird, y + (double)(heightThird * 2), 0.0).func_181669_b(0, 0, 0, alpha).func_181675_d();
        vertexbuffer.func_181662_b(x + (double)(widthThird * 2), y + (double)(heightThird * 2), 0.0).func_181669_b(0, 0, 0, alpha).func_181675_d();
        vertexbuffer.func_181662_b(x + (double)(widthThird * 2), y + (double)(heightThird * 2), 0.0).func_181669_b(0, 0, 0, alpha).func_181675_d();
        vertexbuffer.func_181662_b(x + (double)widthThird, y + (double)(heightThird * 2), 0.0).func_181669_b(0, 0, 0, alpha).func_181675_d();
        vertexbuffer.func_181662_b(x + (double)widthThird, y + (double)(heightThird * 3), 0.0).func_181669_b(0, 0, 0, 0).func_181675_d();
        vertexbuffer.func_181662_b(x + (double)(widthThird * 2), y + (double)(heightThird * 3), 0.0).func_181669_b(0, 0, 0, 0).func_181675_d();
        vertexbuffer.func_181662_b(x + (double)(widthThird * 2), (double)y, 0.0).func_181669_b(0, 0, 0, 0).func_181675_d();
        vertexbuffer.func_181662_b(x + (double)(widthThird * 2), y + (double)heightThird, 0.0).func_181669_b(0, 0, 0, alpha).func_181675_d();
        vertexbuffer.func_181662_b(x + (double)(widthThird * 3), y + (double)heightThird, 0.0).func_181669_b(0, 0, 0, 0).func_181675_d();
        vertexbuffer.func_181662_b(x + (double)(widthThird * 3), (double)y, 0.0).func_181669_b(0, 0, 0, 0).func_181675_d();
        vertexbuffer.func_181662_b(x + (double)(widthThird * 3), y + (double)heightThird, 0.0).func_181669_b(0, 0, 0, 0).func_181675_d();
        vertexbuffer.func_181662_b(x + (double)(widthThird * 2), y + (double)heightThird, 0.0).func_181669_b(0, 0, 0, alpha).func_181675_d();
        vertexbuffer.func_181662_b(x + (double)(widthThird * 2), y + (double)(heightThird * 2), 0.0).func_181669_b(0, 0, 0, alpha).func_181675_d();
        vertexbuffer.func_181662_b(x + (double)(widthThird * 3), y + (double)(heightThird * 2), 0.0).func_181669_b(0, 0, 0, 0).func_181675_d();
        vertexbuffer.func_181662_b(x + (double)(widthThird * 3), y + (double)(heightThird * 2), 0.0).func_181669_b(0, 0, 0, 0).func_181675_d();
        vertexbuffer.func_181662_b(x + (double)(widthThird * 2), y + (double)(heightThird * 2), 0.0).func_181669_b(0, 0, 0, alpha).func_181675_d();
        vertexbuffer.func_181662_b(x + (double)(widthThird * 2), y + (double)(heightThird * 3), 0.0).func_181669_b(0, 0, 0, 0).func_181675_d();
        vertexbuffer.func_181662_b(x + (double)(widthThird * 3), y + (double)(heightThird * 3), 0.0).func_181669_b(0, 0, 0, 0).func_181675_d();
        tessellator.func_78381_a();
        GlStateManager.func_179103_j(7424);
        GlStateManager.func_179084_k();
        GlStateManager.func_179141_d();
        GlStateManager.func_179098_w();
    }
    
    public void drawHorizontalChannelMaskGradientRect(final int left, final int top, final int right, final int bottom, final int colour, final int mask) {
        this.drawHorizontalGradientRect(left, top, right, bottom, (colour & ~mask) | 0xFF000000, colour | 0xFF000000 | mask);
    }
    
    public void drawRect(final double left, final double top, final double right, final double bottom, final int startColor) {
        final float f = (startColor >> 24 & 0xFF) / 255.0f;
        final float f2 = (startColor >> 16 & 0xFF) / 255.0f;
        final float f3 = (startColor >> 8 & 0xFF) / 255.0f;
        final float f4 = (startColor & 0xFF) / 255.0f;
        GlStateManager.func_179090_x();
        GlStateManager.func_179147_l();
        GlStateManager.func_179118_c();
        GlStateManager.func_187428_a(GlStateManager.SourceFactor.SRC_ALPHA, GlStateManager.DestFactor.ONE_MINUS_SRC_ALPHA, GlStateManager.SourceFactor.ONE, GlStateManager.DestFactor.ZERO);
        GlStateManager.func_179103_j(7425);
        final Tessellator tessellator = Tessellator.func_178181_a();
        final BufferBuilder vertexbuffer = tessellator.func_178180_c();
        vertexbuffer.func_181668_a(7, DefaultVertexFormats.field_181706_f);
        vertexbuffer.func_181662_b(right, top, 0.0).func_181666_a(f2, f3, f4, f).func_181675_d();
        vertexbuffer.func_181662_b(left, top, 0.0).func_181666_a(f2, f3, f4, f).func_181675_d();
        vertexbuffer.func_181662_b(left, bottom, 0.0).func_181666_a(f2, f3, f4, f).func_181675_d();
        vertexbuffer.func_181662_b(right, bottom, 0.0).func_181666_a(f2, f3, f4, f).func_181675_d();
        tessellator.func_78381_a();
        GlStateManager.func_179103_j(7424);
        GlStateManager.func_179084_k();
        GlStateManager.func_179141_d();
        GlStateManager.func_179098_w();
    }
    
    public void drawHorizontalGradientRect(final int left, final int top, final int right, final int bottom, final int startColor, final int endColor) {
        final float f = (startColor >> 24 & 0xFF) / 255.0f;
        final float f2 = (startColor >> 16 & 0xFF) / 255.0f;
        final float f3 = (startColor >> 8 & 0xFF) / 255.0f;
        final float f4 = (startColor & 0xFF) / 255.0f;
        final float f5 = (endColor >> 24 & 0xFF) / 255.0f;
        final float f6 = (endColor >> 16 & 0xFF) / 255.0f;
        final float f7 = (endColor >> 8 & 0xFF) / 255.0f;
        final float f8 = (endColor & 0xFF) / 255.0f;
        GlStateManager.func_179090_x();
        GlStateManager.func_179147_l();
        GlStateManager.func_179118_c();
        GlStateManager.func_187428_a(GlStateManager.SourceFactor.SRC_ALPHA, GlStateManager.DestFactor.ONE_MINUS_SRC_ALPHA, GlStateManager.SourceFactor.ONE, GlStateManager.DestFactor.ZERO);
        GlStateManager.func_179103_j(7425);
        final Tessellator tessellator = Tessellator.func_178181_a();
        final BufferBuilder vertexbuffer = tessellator.func_178180_c();
        vertexbuffer.func_181668_a(7, DefaultVertexFormats.field_181706_f);
        vertexbuffer.func_181662_b((double)right, (double)top, 0.0).func_181666_a(f6, f7, f8, f5).func_181675_d();
        vertexbuffer.func_181662_b((double)left, (double)top, 0.0).func_181666_a(f2, f3, f4, f).func_181675_d();
        vertexbuffer.func_181662_b((double)left, (double)bottom, 0.0).func_181666_a(f2, f3, f4, f).func_181675_d();
        vertexbuffer.func_181662_b((double)right, (double)bottom, 0.0).func_181666_a(f6, f7, f8, f5).func_181675_d();
        tessellator.func_78381_a();
        GlStateManager.func_179103_j(7424);
        GlStateManager.func_179084_k();
        GlStateManager.func_179141_d();
        GlStateManager.func_179098_w();
    }
    
    public void drawTexturedModalRect(final ResourceLocation location, final int x, final int y, final int textureX, final int textureY, final int width, final int height) {
        GuiRenderHelper.mc.func_110434_K().func_110577_a(location);
        this.drawTexturedModalRect(x, y, textureX, textureY, width, height);
    }
    
    public void drawTexturedModalRect(final ResourceLocation location, final int x, final int y, final int textureX, final int textureY, final int width, final int height, final int textureW, final int textureH) {
        GuiRenderHelper.mc.func_110434_K().func_110577_a(location);
        this.drawTexturedModalRect(x, y, textureX, textureY, width, height, textureW, textureH);
    }
    
    public void drawTexturedModalRect(final int x, final int y, final int textureX, final int textureY, final int width, final int height) {
        final float f = 0.00390625f;
        final float f2 = 0.00390625f;
        final Tessellator tessellator = Tessellator.func_178181_a();
        final BufferBuilder bufferbuilder = tessellator.func_178180_c();
        bufferbuilder.func_181668_a(7, DefaultVertexFormats.field_181707_g);
        bufferbuilder.func_181662_b((double)(x + 0), (double)(y + height), 0.0).func_187315_a((double)((textureX + 0) * 0.00390625f), (double)((textureY + height) * 0.00390625f)).func_181675_d();
        bufferbuilder.func_181662_b((double)(x + width), (double)(y + height), 0.0).func_187315_a((double)((textureX + width) * 0.00390625f), (double)((textureY + height) * 0.00390625f)).func_181675_d();
        bufferbuilder.func_181662_b((double)(x + width), (double)(y + 0), 0.0).func_187315_a((double)((textureX + width) * 0.00390625f), (double)((textureY + 0) * 0.00390625f)).func_181675_d();
        bufferbuilder.func_181662_b((double)(x + 0), (double)(y + 0), 0.0).func_187315_a((double)((textureX + 0) * 0.00390625f), (double)((textureY + 0) * 0.00390625f)).func_181675_d();
        tessellator.func_78381_a();
    }
    
    public void drawTexturedModalRect(final int x, final int y, final int textureX, final int textureY, final int width, final int height, final int textureW, final int textureH) {
        final float f = 0.00390625f;
        final float f2 = 0.00390625f;
        final Tessellator tessellator = Tessellator.func_178181_a();
        final BufferBuilder bufferbuilder = tessellator.func_178180_c();
        bufferbuilder.func_181668_a(7, DefaultVertexFormats.field_181707_g);
        bufferbuilder.func_181662_b((double)(x + 0), (double)(y + height), 0.0).func_187315_a((double)((textureX + 0) * 0.00390625f), (double)((textureY + textureH) * 0.00390625f)).func_181675_d();
        bufferbuilder.func_181662_b((double)(x + width), (double)(y + height), 0.0).func_187315_a((double)((textureX + textureW) * 0.00390625f), (double)((textureY + textureH) * 0.00390625f)).func_181675_d();
        bufferbuilder.func_181662_b((double)(x + width), (double)(y + 0), 0.0).func_187315_a((double)((textureX + textureW) * 0.00390625f), (double)((textureY + 0) * 0.00390625f)).func_181675_d();
        bufferbuilder.func_181662_b((double)(x + 0), (double)(y + 0), 0.0).func_187315_a((double)((textureX + 0) * 0.00390625f), (double)((textureY + 0) * 0.00390625f)).func_181675_d();
        tessellator.func_78381_a();
    }
    
    public void renderColorPlate(final Color color, final int width, final int height) {
        this.renderColorPlate(0, 0, color, width, height);
    }
    
    public void renderColorPlate(final int x, final int y, final Color color, final int width, final int height) {
        final Tessellator tessellator = Tessellator.func_178181_a();
        final BufferBuilder bufferbuilder = tessellator.func_178180_c();
        GlStateManager.func_179147_l();
        GlStateManager.func_179090_x();
        GlStateManager.func_187428_a(GlStateManager.SourceFactor.SRC_ALPHA, GlStateManager.DestFactor.ONE_MINUS_SRC_ALPHA, GlStateManager.SourceFactor.ONE, GlStateManager.DestFactor.ZERO);
        GlStateManager.func_179131_c(color.getRed() / 255.0f, color.getGreen() / 255.0f, color.getBlue() / 255.0f, color.getAlpha() / 255.0f);
        bufferbuilder.func_181668_a(7, DefaultVertexFormats.field_181705_e);
        bufferbuilder.func_181662_b((double)x, (double)height, 0.0).func_181675_d();
        bufferbuilder.func_181662_b((double)width, (double)height, 0.0).func_181675_d();
        bufferbuilder.func_181662_b((double)width, (double)y, 0.0).func_181675_d();
        bufferbuilder.func_181662_b((double)x, (double)y, 0.0).func_181675_d();
        tessellator.func_78381_a();
        GlStateManager.func_179098_w();
        GlStateManager.func_179084_k();
    }
    
    public static void renderColorTriangle(final int x1, final int y1, final int x2, final int y2, final int x3, final int y3, final Color color) {
        final Tessellator tessellator = Tessellator.func_178181_a();
        final BufferBuilder vertexbuffer = tessellator.func_178180_c();
        GlStateManager.func_179147_l();
        GlStateManager.func_179090_x();
        GlStateManager.func_187428_a(GlStateManager.SourceFactor.SRC_ALPHA, GlStateManager.DestFactor.ONE_MINUS_SRC_ALPHA, GlStateManager.SourceFactor.ONE, GlStateManager.DestFactor.ZERO);
        GlStateManager.func_179131_c(color.getRed() / 255.0f, color.getGreen() / 255.0f, color.getBlue() / 255.0f, color.getAlpha() / 255.0f);
        vertexbuffer.func_181668_a(4, DefaultVertexFormats.field_181705_e);
        vertexbuffer.func_181662_b((double)x1, (double)y1, 0.0).func_181675_d();
        vertexbuffer.func_181662_b((double)y3, (double)y3, 0.0).func_181675_d();
        vertexbuffer.func_181662_b((double)x2, (double)y2, 0.0).func_181675_d();
        tessellator.func_78381_a();
        GlStateManager.func_179098_w();
        GlStateManager.func_179084_k();
    }
    
    public static void renderBakedQuads(final List<BakedQuad> baked) {
        GuiRenderHelper.mc.func_110434_K().func_110577_a(TextureMap.field_110575_b);
        GuiRenderHelper.mc.func_110434_K().func_110581_b(TextureMap.field_110575_b).func_174936_b(false, false);
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        GlStateManager.func_179091_B();
        GlStateManager.func_179092_a(516, 0.1f);
        GlStateManager.func_179147_l();
        GlStateManager.func_187428_a(GlStateManager.SourceFactor.SRC_ALPHA, GlStateManager.DestFactor.ONE_MINUS_SRC_ALPHA, GlStateManager.SourceFactor.ONE, GlStateManager.DestFactor.ZERO);
        GlStateManager.func_179094_E();
        GlStateManager.func_179094_E();
        GlStateManager.func_179109_b(-0.5f, -0.5f, -0.5f);
        final Tessellator tessellator = Tessellator.func_178181_a();
        final BufferBuilder vertexbuffer = tessellator.func_178180_c();
        vertexbuffer.func_181668_a(7, DefaultVertexFormats.field_176599_b);
        for (int i = 0; i < baked.size(); ++i) {
            int tint = baked.get(i).func_178211_c();
            if (tint == 0) {
                tint = -1;
            }
            else {
                final Color color = ColorUtils.IntToRGBA(tint);
                color.setAlpha(255);
                tint = ColorUtils.RGBAToInt(color);
            }
            LightUtil.renderQuadColor(vertexbuffer, (BakedQuad)baked.get(i), tint);
        }
        tessellator.func_78381_a();
        GlStateManager.func_179121_F();
        GlStateManager.func_187407_a(GlStateManager.CullFace.BACK);
        GlStateManager.func_179121_F();
        GlStateManager.func_179101_C();
        GlStateManager.func_179084_k();
        GuiRenderHelper.mc.func_110434_K().func_110577_a(TextureMap.field_110575_b);
        GuiRenderHelper.mc.func_110434_K().func_110581_b(TextureMap.field_110575_b).func_174935_a();
    }
    
    public int getFontHeight() {
        return this.font.field_78288_b;
    }
    
    public int getStringWidth(final String text) {
        return this.font.func_78256_a(text);
    }
    
    public int getStringWidth(final String[] lines) {
        int width = 0;
        for (int i = 0; i < lines.length; ++i) {
            width = Math.max(width, this.font.func_78256_a(lines[i]));
        }
        return width;
    }
    
    public int drawStringWithShadow(final String text, final int width, final int height, final int color) {
        return this.drawStringWithShadow(text, 0, 0, width, height, color);
    }
    
    public int drawStringWithShadow(final String text, final int x, final int y, final int width, final int height, final int color) {
        return this.drawStringWithShadow(text, x, y, width, height, color, 0);
    }
    
    public int drawStringWithShadow(final String text, final int x, final int y, final int width, final int height, final int color, final int additionalWidth) {
        final int completeWidth = this.font.func_78256_a(text) + additionalWidth;
        this.font.func_175063_a(text, (float)(width / 2 - completeWidth / 2 + additionalWidth), (float)(height / 2 - this.getFontHeight() / 2), color);
        return completeWidth;
    }
    
    public void drawItemStackAndOverlay(final ItemStack stack, final int x, final int y, final int width, final int height) {
        this.drawItemStack(stack, x, y, width, height);
        GlStateManager.func_179094_E();
        if (String.valueOf(stack.func_190916_E()).length() > 3) {
            final String s = String.valueOf(stack.func_190916_E());
            GlStateManager.func_179140_f();
            GlStateManager.func_179097_i();
            GlStateManager.func_179084_k();
            int fontWidth = this.font.func_78256_a(s);
            GlStateManager.func_179109_b((float)(this.font.field_78288_b / 2), (float)(fontWidth / 2), 0.0f);
            GlStateManager.func_179139_a(0.5, 0.5, 0.5);
            GlStateManager.func_179109_b((float)(-this.font.field_78288_b / 2), (float)(-fontWidth / 2), 0.0f);
            fontWidth /= 2;
            this.font.func_175063_a(s, (float)(x + 19 - 2 - fontWidth), (float)(y + 6 + 5), 16777215);
            GlStateManager.func_179145_e();
            GlStateManager.func_179126_j();
            GlStateManager.func_179147_l();
            this.itemRenderer.func_180453_a(this.font, stack, x, y, "");
        }
        else {
            this.itemRenderer.func_175030_a(this.font, stack, x, y);
        }
        GlStateManager.func_179140_f();
        GlStateManager.func_179121_F();
    }
    
    public void drawItemStack(final ItemStack stack, final int x, final int y, final int width, final int height, final int rotation, final int color) {
        this.itemRenderer.color = color;
        this.drawItemStack(stack, x, y, width, height, rotation);
        this.itemRenderer.color = -1;
    }
    
    public void drawItemStack(final ItemStack stack, final int x, final int y, final int width, final int height) {
        this.drawItemStack(stack, x, y, width, height, 0);
    }
    
    public void drawItemStack(final ItemStack stack, final int x, final int y, final int width, final int height, final int rotation) {
        if (stack.func_190926_b()) {
            return;
        }
        GlStateManager.func_179094_E();
        RenderHelper.func_74520_c();
        GlStateManager.func_179109_b((float)(x + 8), (float)(y + 8), 0.0f);
        GlStateManager.func_179114_b((float)rotation, 0.0f, 0.0f, 1.0f);
        GlStateManager.func_179139_a(width / 16.0, height / 16.0, 1.0);
        GlStateManager.func_179109_b(-8.0f, -8.0f, -this.itemRenderer.field_77023_b - 50.0f);
        GlStateManager.func_179126_j();
        this.itemRenderer.func_180450_b(stack, 0, 0);
        GlStateManager.func_179097_i();
        GlStateManager.func_179121_F();
    }
    
    static {
        GuiRenderHelper.instance = new GuiRenderHelper(Minecraft.func_71410_x());
        GuiRenderHelper.mc = Minecraft.func_71410_x();
    }
    
    public static class ExtendedRenderItem extends RenderItem
    {
        public RenderItem parent;
        private static final Method renderModel;
        private static final Method renderEffect;
        private static final Method renderItemModelIntoGUI;
        public int color;
        
        public ExtendedRenderItem(final Minecraft mc) {
            super(mc.field_71446_o, (ModelManager)ReflectionHelper.getPrivateValue((Class)Minecraft.class, (Object)mc, new String[] { "modelManager", "field_175617_aL" }), mc.getItemColors());
            this.color = -1;
            this.parent = mc.func_175599_af();
        }
        
        public IBakedModel func_184393_a(final ItemStack stack, final World worldIn, final EntityLivingBase entitylivingbaseIn) {
            return this.parent.func_184393_a(stack, worldIn, entitylivingbaseIn);
        }
        
        protected void func_191962_a(final ItemStack stack, final int x, final int y, IBakedModel bakedmodel) {
            if (this.color == -1) {
                try {
                    ExtendedRenderItem.renderItemModelIntoGUI.invoke(this.parent, stack, x, y, bakedmodel);
                }
                catch (final IllegalAccessException | IllegalArgumentException | InvocationTargetException e) {
                    e.printStackTrace();
                }
                return;
            }
            GlStateManager.func_179094_E();
            GuiRenderHelper.mc.field_71446_o.func_110577_a(TextureMap.field_110575_b);
            GuiRenderHelper.mc.field_71446_o.func_110581_b(TextureMap.field_110575_b).func_174936_b(false, false);
            GlStateManager.func_179091_B();
            GlStateManager.func_179141_d();
            GlStateManager.func_179092_a(516, 0.1f);
            this.setupGuiTransform2(x, y, bakedmodel.func_177556_c());
            bakedmodel = ForgeHooksClient.handleCameraTransforms(bakedmodel, ItemCameraTransforms.TransformType.GUI, false);
            if (!stack.func_190926_b()) {
                GlStateManager.func_179094_E();
                GlStateManager.func_179109_b(-0.5f, -0.5f, -0.5f);
                if (bakedmodel.func_188618_c()) {
                    GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
                    GlStateManager.func_179091_B();
                    stack.func_77973_b().getTileEntityItemStackRenderer().func_179022_a(stack);
                }
                else {
                    try {
                        ExtendedRenderItem.renderModel.invoke(this.parent, bakedmodel, this.color, stack);
                    }
                    catch (final IllegalAccessException | IllegalArgumentException | InvocationTargetException e) {
                        e.printStackTrace();
                    }
                    if (stack.func_77962_s()) {
                        try {
                            ExtendedRenderItem.renderEffect.invoke(this.parent, bakedmodel);
                        }
                        catch (final IllegalAccessException | IllegalArgumentException | InvocationTargetException e) {
                            e.printStackTrace();
                        }
                    }
                }
                GlStateManager.func_179121_F();
            }
            GlStateManager.func_179118_c();
            GlStateManager.func_179101_C();
            GlStateManager.func_179140_f();
            GlStateManager.func_179121_F();
            GuiRenderHelper.mc.field_71446_o.func_110577_a(TextureMap.field_110575_b);
            GuiRenderHelper.mc.field_71446_o.func_110581_b(TextureMap.field_110575_b).func_174935_a();
        }
        
        private void setupGuiTransform2(final int xPosition, final int yPosition, final boolean isGui3d) {
            GlStateManager.func_179109_b((float)xPosition, (float)yPosition, 100.0f + this.field_77023_b);
            GlStateManager.func_179109_b(8.0f, 8.0f, 0.0f);
            GlStateManager.func_179152_a(1.0f, -1.0f, 1.0f);
            GlStateManager.func_179152_a(16.0f, 16.0f, 16.0f);
            if (isGui3d) {
                GlStateManager.func_179145_e();
            }
            else {
                GlStateManager.func_179140_f();
            }
        }
        
        static {
            renderModel = ReflectionHelper.findMethod((Class)RenderItem.class, "renderModel", "func_191967_a", new Class[] { IBakedModel.class, Integer.TYPE, ItemStack.class });
            renderEffect = ReflectionHelper.findMethod((Class)RenderItem.class, "renderEffect", "func_191966_a", new Class[] { IBakedModel.class });
            renderItemModelIntoGUI = ReflectionHelper.findMethod((Class)RenderItem.class, "renderItemModelIntoGUI", "func_191962_a", new Class[] { ItemStack.class, Integer.TYPE, Integer.TYPE, IBakedModel.class });
        }
    }
}
