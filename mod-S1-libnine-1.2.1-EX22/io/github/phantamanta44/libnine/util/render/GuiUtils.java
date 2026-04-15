// 
// Decompiled by Procyon v0.6.0
// 

package io.github.phantamanta44.libnine.util.render;

import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.Minecraft;
import io.github.phantamanta44.libnine.util.math.Vec2i;
import net.minecraft.util.ResourceLocation;

public class GuiUtils
{
    public static final ResourceLocation BUTTON_SOUND;
    
    public static boolean isMouseOver(final int x, final int y, final int width, final int height, final int mX, final int mY) {
        return mX >= x && mX < x + width && mY >= y && mY < y + height;
    }
    
    public static boolean isMouseWithin(final int x, final int y, final Vec2i... convexVertices) {
        boolean xgt = false;
        boolean xlt = false;
        boolean ygt = false;
        boolean ylt = false;
        for (final Vec2i vertex : convexVertices) {
            if (vertex.getX() <= x) {
                xlt = true;
            }
            else if (vertex.getX() >= x) {
                xgt = true;
            }
            if (vertex.getY() <= y) {
                ylt = true;
            }
            else if (vertex.getY() >= y) {
                ygt = true;
            }
            if (xlt && xgt && ylt && ygt) {
                return true;
            }
        }
        return false;
    }
    
    public static int getFontHeight() {
        return Minecraft.func_71410_x().field_71466_p.field_78288_b;
    }
    
    public static int getStringWidth(final String string) {
        return Minecraft.func_71410_x().field_71466_p.func_78256_a(string);
    }
    
    public static void drawRect(final int x, final int y, final int width, final int height, final int colour) {
        Gui.func_73734_a(x, y, x + width, y + height, colour);
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
    }
    
    static {
        BUTTON_SOUND = new ResourceLocation("gui.button.press");
    }
}
