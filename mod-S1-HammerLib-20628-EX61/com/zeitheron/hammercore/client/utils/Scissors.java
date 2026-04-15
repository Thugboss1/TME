// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.client.utils;

import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.Minecraft;
import org.lwjgl.opengl.GL11;

public class Scissors
{
    public static void begin() {
        GL11.glEnable(3089);
    }
    
    public static void scissor(int x, int y, int width, int height) {
        final int sw = Minecraft.func_71410_x().field_71443_c;
        final int sh = Minecraft.func_71410_x().field_71440_d;
        final ScaledResolution sr = new ScaledResolution(Minecraft.func_71410_x());
        final float dw = (float)sr.func_78326_a();
        final float dh = (float)sr.func_78328_b();
        x = Math.round(sw * (x / dw));
        y = Math.round(sh * (y / dh));
        width = Math.round(sw * (width / dw));
        height = Math.round(sh * (height / dh));
        GL11.glScissor(x, sh - height - y, width, height);
    }
    
    public static void end() {
        GL11.glDisable(3089);
    }
}
