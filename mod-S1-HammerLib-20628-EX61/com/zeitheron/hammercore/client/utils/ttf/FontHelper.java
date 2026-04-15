// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.client.utils.ttf;

import java.nio.FloatBuffer;
import org.lwjgl.util.vector.Matrix4f;
import org.lwjgl.opengl.GL11;
import org.lwjgl.BufferUtils;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.Minecraft;

public class FontHelper
{
    private static String formatEscape;
    
    public static void drawString(final String s, final float x, float y, final TrueTypeFont font, final float scaleX, final float scaleY, final int format, final float... rgba) {
        final Minecraft mc = Minecraft.func_71410_x();
        final ScaledResolution sr = new ScaledResolution(mc);
        int amt = 1;
        if (sr.func_78325_e() == 1) {
            amt = 2;
        }
        final FloatBuffer matrixData = BufferUtils.createFloatBuffer(16);
        GL11.glGetFloat(2982, matrixData);
        final Matrix4f matrix = new Matrix4f();
        matrix.load(matrixData);
        set2DMode();
        y = mc.field_71440_d - y * sr.func_78325_e() - font.getLineHeight() / amt;
        GL11.glEnable(3042);
        if (s.contains(FontHelper.formatEscape)) {
            final String[] pars = s.split(FontHelper.formatEscape);
            float totalOffset = 0.0f;
            for (int i = 0; i < pars.length; ++i) {
                String par = pars[i];
                float[] c = rgba;
                if (i > 0) {
                    c = Formatter.getFormatted(par.charAt(0));
                    par = par.substring(1, par.length());
                }
                font.drawString(x * sr.func_78325_e() + totalOffset, y - matrix.m31 * sr.func_78325_e(), par, scaleX / amt, scaleY / amt, format, c);
                totalOffset += font.getWidth(par);
            }
        }
        else {
            font.drawString(x * sr.func_78325_e(), y - matrix.m31 * sr.func_78325_e(), s, scaleX / amt, scaleY / amt, format, rgba);
        }
        GL11.glDisable(3042);
        set3DMode();
    }
    
    private static void set2DMode() {
        final Minecraft mc = Minecraft.func_71410_x();
        GL11.glMatrixMode(5889);
        GL11.glPushMatrix();
        GL11.glLoadIdentity();
        GL11.glOrtho(0.0, (double)mc.field_71443_c, 0.0, (double)mc.field_71440_d, -1.0, 1.0);
        GL11.glMatrixMode(5888);
        GL11.glPushMatrix();
        GL11.glLoadIdentity();
    }
    
    private static void set3DMode() {
        GL11.glMatrixMode(5889);
        GL11.glPopMatrix();
        GL11.glMatrixMode(5888);
        GL11.glPopMatrix();
    }
    
    static {
        FontHelper.formatEscape = "§";
    }
}
