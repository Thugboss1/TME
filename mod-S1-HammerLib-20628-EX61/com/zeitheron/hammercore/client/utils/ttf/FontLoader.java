// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.client.utils.ttf;

import net.minecraft.client.Minecraft;
import net.minecraft.util.ResourceLocation;
import java.awt.Font;

public class FontLoader
{
    public static TrueTypeFont loadSystemFont(final String name, final float defSize, final boolean antialias) {
        return loadSystemFont(name, defSize, antialias, 0);
    }
    
    public static TrueTypeFont loadSystemFont(final String name, final float defSize, final boolean antialias, final int type) {
        TrueTypeFont out = null;
        try {
            Font font = new Font(name, type, (int)defSize);
            font = font.deriveFont(defSize);
            out = new TrueTypeFont(font, antialias);
        }
        catch (final Exception e) {
            e.printStackTrace();
        }
        return out;
    }
    
    public static TrueTypeFont createFont(final ResourceLocation res, final float defSize, final boolean antialias) {
        return createFont(res, defSize, antialias, 0);
    }
    
    public static TrueTypeFont createFont(final ResourceLocation res, final float defSize, final boolean antialias, final int type) {
        TrueTypeFont out = null;
        try {
            Font font = Font.createFont(type, Minecraft.func_71410_x().func_110442_L().func_110536_a(res).func_110527_b());
            font = font.deriveFont(defSize);
            out = new TrueTypeFont(font, antialias);
        }
        catch (final Exception e) {
            e.printStackTrace();
        }
        return out;
    }
}
