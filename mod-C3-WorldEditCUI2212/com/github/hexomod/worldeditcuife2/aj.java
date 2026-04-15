// 
// Decompiled by Procyon v0.6.0
// 

package com.github.hexomod.worldeditcuife2;

import java.util.Iterator;
import java.util.List;
import net.minecraft.client.gui.FontRenderer;

public class aj
{
    public static int a(final FontRenderer font, final List<String> strings) {
        int max = 0;
        for (final String s : strings) {
            final int width = font.func_78256_a(s);
            if (width > max) {
                max = width;
            }
        }
        return max;
    }
    
    public static String a(final FontRenderer font, final String string, final int maxWidth) {
        final int stringWidth = font.func_78256_a(string);
        final int ellipsisWidth = font.func_78256_a("...");
        if (stringWidth > maxWidth && stringWidth > ellipsisWidth) {
            return font.func_78269_a(string, maxWidth - ellipsisWidth).trim() + "...";
        }
        return string;
    }
    
    private aj() {
    }
}
