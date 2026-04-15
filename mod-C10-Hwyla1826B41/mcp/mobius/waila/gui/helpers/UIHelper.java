// 
// Decompiled by Procyon v0.6.0
// 

package mcp.mobius.waila.gui.helpers;

import net.minecraft.client.gui.FontRenderer;
import net.minecraft.entity.Entity;
import net.minecraft.client.Minecraft;
import net.minecraft.util.math.Vec3d;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.renderer.Tessellator;

public class UIHelper
{
    public static void drawTexture(final int posX, final int posY, final int sizeX, final int sizeY) {
        drawTexture(posX, posY, sizeX, sizeY, 0, 0, 256, 256);
    }
    
    public static void drawTexture(final int posX, final int posY, final int sizeX, final int sizeY, final int texU, final int texV, final int texSizeU, final int texSizeV) {
        final float zLevel = 0.0f;
        final float f = 0.00390625f;
        final Tessellator tessellator = Tessellator.func_178181_a();
        final BufferBuilder buffer = tessellator.func_178180_c();
        buffer.func_181668_a(7, DefaultVertexFormats.field_181707_g);
        buffer.func_181662_b((double)(posX + 0), (double)(posY + sizeY), (double)zLevel).func_187315_a((double)(texU * f), (double)((texV + texSizeV) * f)).func_181675_d();
        buffer.func_181662_b((double)(posX + sizeX), (double)(posY + sizeY), (double)zLevel).func_187315_a((double)((texU + texSizeU) * f), (double)((texV + texSizeV) * f)).func_181675_d();
        buffer.func_181662_b((double)(posX + sizeX), (double)(posY + 0), (double)zLevel).func_187315_a((double)((texU + texSizeU) * f), (double)(texV * f)).func_181675_d();
        buffer.func_181662_b((double)(posX + 0), (double)(posY + 0), (double)zLevel).func_187315_a((double)(texU * f), (double)(texV * f)).func_181675_d();
        tessellator.func_78381_a();
    }
    
    public static void drawGradientRect(final int left, final int top, final int right, final int bottom, final int zLevel, final int startColor, final int endColor) {
        final float alpha1 = (startColor >> 24 & 0xFF) / 255.0f;
        final float red1 = (startColor >> 16 & 0xFF) / 255.0f;
        final float green1 = (startColor >> 8 & 0xFF) / 255.0f;
        final float blue1 = (startColor & 0xFF) / 255.0f;
        final float alpha2 = (endColor >> 24 & 0xFF) / 255.0f;
        final float red2 = (endColor >> 16 & 0xFF) / 255.0f;
        final float green2 = (endColor >> 8 & 0xFF) / 255.0f;
        final float blue2 = (endColor & 0xFF) / 255.0f;
        GlStateManager.func_179090_x();
        GlStateManager.func_179147_l();
        GlStateManager.func_179118_c();
        GlStateManager.func_179120_a(770, 771, 1, 0);
        GlStateManager.func_179103_j(7425);
        final Tessellator tessellator = Tessellator.func_178181_a();
        final BufferBuilder buffer = tessellator.func_178180_c();
        buffer.func_181668_a(7, DefaultVertexFormats.field_181706_f);
        buffer.func_181662_b((double)right, (double)top, (double)zLevel).func_181666_a(red1, green1, blue1, alpha1).func_181675_d();
        buffer.func_181662_b((double)left, (double)top, (double)zLevel).func_181666_a(red1, green1, blue1, alpha1).func_181675_d();
        buffer.func_181662_b((double)left, (double)bottom, (double)zLevel).func_181666_a(red2, green2, blue2, alpha2).func_181675_d();
        buffer.func_181662_b((double)right, (double)bottom, (double)zLevel).func_181666_a(red2, green2, blue2, alpha2).func_181675_d();
        tessellator.func_78381_a();
        GlStateManager.func_179103_j(7424);
        GlStateManager.func_179084_k();
        GlStateManager.func_179141_d();
        GlStateManager.func_179098_w();
    }
    
    public static void drawBillboard(final Vec3d pos, final float offX, final float offY, final float offZ, final double x1, final double y1, final double x2, final double y2, final int r, final int g, final int b, final int a, final double partialFrame) {
        drawBillboard((float)pos.field_72450_a, (float)pos.field_72448_b, (float)pos.field_72449_c, offX, offY, offZ, x1, y1, x2, y2, r, g, b, a, partialFrame);
    }
    
    public static void drawBillboard(final float posX, final float posY, final float posZ, final float offX, final float offY, final float offZ, final double x1, final double y1, final double x2, final double y2, final int r, final int g, final int b, final int a, final double partialFrame) {
        final Entity player = Minecraft.func_71410_x().func_175606_aa();
        final float playerViewY = player.field_70126_B + (player.field_70177_z - player.field_70126_B) * (float)partialFrame;
        final float playerViewX = player.field_70127_C + (player.field_70125_A - player.field_70127_C) * (float)partialFrame;
        drawBillboard(posX, posY, posZ, offX, offY, offZ, playerViewX, playerViewY * -1.0f, 0.0f, x1, y1, x2, y2, r, g, b, a);
    }
    
    public static void drawBillboard(final float posX, final float posY, final float posZ, final float offX, final float offY, final float offZ, final float rotX, final float rotY, final float rotZ, final double x1, final double y1, final double x2, final double y2, final int r, final int g, final int b, final int a) {
        final float f = 1.6f;
        final float f2 = 0.016666668f * f;
        GlStateManager.func_179094_E();
        GlStateManager.func_179109_b(posX + offX, posY + offY, posZ + offZ);
        GlStateManager.func_187432_a(0.0f, 1.0f, 0.0f);
        GlStateManager.func_179114_b(rotY, 0.0f, 1.0f, 0.0f);
        GlStateManager.func_179114_b(rotX, 1.0f, 0.0f, 0.0f);
        GlStateManager.func_179114_b(rotZ, 0.0f, 0.0f, 1.0f);
        GlStateManager.func_179140_f();
        GlStateManager.func_179132_a(false);
        GlStateManager.func_179097_i();
        GlStateManager.func_179147_l();
        GlStateManager.func_187401_a(GlStateManager.SourceFactor.SRC_ALPHA, GlStateManager.DestFactor.ONE_MINUS_SRC_ALPHA);
        drawRectangle(x1, y1, 0.0, x2, y2, 0.0, r, g, b, a);
        GlStateManager.func_179121_F();
    }
    
    public static void drawBillboardText(final String text, final Vec3d pos, final float offX, final float offY, final float offZ, final double partialFrame) {
        drawBillboardText(text, (float)pos.field_72450_a, (float)pos.field_72448_b, (float)pos.field_72449_c, offX, offY, offZ, partialFrame);
    }
    
    public static void drawBillboardText(final String text, final float posX, final float posY, final float posZ, final float offX, final float offY, final float offZ, final double partialFrame) {
        final Entity player = Minecraft.func_71410_x().func_175606_aa();
        final float playerViewY = player.field_70126_B + (player.field_70177_z - player.field_70126_B) * (float)partialFrame;
        final float playerViewX = player.field_70127_C + (player.field_70125_A - player.field_70127_C) * (float)partialFrame;
        drawFloatingText(text, posX, posY, posZ, offX, offY, offZ, playerViewX, playerViewY * -1.0f, 0.0f);
    }
    
    public static void drawFloatingText(final String text, final Vec3d pos, final float offX, final float offY, final float offZ, final float rotX, final float rotY, final float rotZ) {
        drawFloatingText(text, (float)pos.field_72450_a, (float)pos.field_72448_b, (float)pos.field_72449_c, offX, offY, offZ, rotX, rotY, rotZ);
    }
    
    public static void drawFloatingText(final String text, final float posX, final float posY, final float posZ, final float offX, final float offY, final float offZ, final float rotX, final float rotY, final float rotZ) {
        if (text.isEmpty()) {
            return;
        }
        final FontRenderer fontRendererObj = Minecraft.func_71410_x().field_71466_p;
        final float f = 1.6f;
        final float f2 = 0.016666668f * f;
        GlStateManager.func_179094_E();
        GlStateManager.func_179109_b(posX + offX, posY + offY, posZ + offZ);
        GlStateManager.func_187432_a(0.0f, 1.0f, 0.0f);
        GlStateManager.func_179114_b(rotY, 0.0f, 1.0f, 0.0f);
        GlStateManager.func_179114_b(rotX, 1.0f, 0.0f, 0.0f);
        GlStateManager.func_179114_b(rotZ, 0.0f, 0.0f, 1.0f);
        GlStateManager.func_179152_a(-f2, -f2, f2);
        GlStateManager.func_179140_f();
        GlStateManager.func_179132_a(false);
        GlStateManager.func_179097_i();
        GlStateManager.func_179147_l();
        GlStateManager.func_187401_a(GlStateManager.SourceFactor.SRC_ALPHA, GlStateManager.DestFactor.ONE_MINUS_SRC_ALPHA);
        final byte b0 = 0;
        GlStateManager.func_179090_x();
        final int j = fontRendererObj.func_78256_a(text) / 2;
        drawRectangle(-j - 1, 8 + b0, 0.0, j + 1, -1 + b0, 0.0, 0, 0, 0, 64);
        GlStateManager.func_179098_w();
        fontRendererObj.func_78276_b(text, -fontRendererObj.func_78256_a(text) / 2, (int)b0, 553648127);
        GlStateManager.func_179126_j();
        GlStateManager.func_179132_a(true);
        fontRendererObj.func_78276_b(text, -fontRendererObj.func_78256_a(text) / 2, (int)b0, -1);
        GlStateManager.func_179090_x();
        GlStateManager.func_179121_F();
    }
    
    public static void drawRectangle(final double x1, final double y1, final double z1, final double x2, final double y2, final double z2, final int r, final int g, final int b, final int a) {
        final Tessellator tessellator = Tessellator.func_178181_a();
        final BufferBuilder buffer = tessellator.func_178180_c();
        buffer.func_181668_a(7, DefaultVertexFormats.field_181706_f);
        buffer.func_181662_b(x1, y2, z1).func_181669_b(r, g, b, a).func_181675_d();
        buffer.func_181662_b(x1, y1, z2).func_181669_b(r, g, b, a).func_181675_d();
        buffer.func_181662_b(x2, y1, z2).func_181669_b(r, g, b, a).func_181675_d();
        buffer.func_181662_b(x2, y2, z1).func_181669_b(r, g, b, a).func_181675_d();
        tessellator.func_78381_a();
    }
    
    public static void drawRectangleEW(final double x1, final double y1, final double z1, final double x2, final double y2, final double z2, final int r, final int g, final int b, final int a) {
        final Tessellator tessellator = Tessellator.func_178181_a();
        final BufferBuilder buffer = tessellator.func_178180_c();
        buffer.func_181668_a(7, DefaultVertexFormats.field_181706_f);
        buffer.func_181662_b(x1, y1, z1).func_181669_b(r, g, b, a).func_181675_d();
        buffer.func_181662_b(x1, y1, z2).func_181669_b(r, g, b, a).func_181675_d();
        buffer.func_181662_b(x2, y2, z2).func_181669_b(r, g, b, a).func_181675_d();
        buffer.func_181662_b(x2, y2, z1).func_181669_b(r, g, b, a).func_181675_d();
        tessellator.func_78381_a();
    }
}
