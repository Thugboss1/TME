// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.fancymenu.menu.fancy.helper.ui.compat;

import org.apache.logging.log4j.LogManager;
import net.minecraft.util.text.Style;
import java.util.Iterator;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.client.gui.FontRenderer;
import org.apache.logging.log4j.Logger;
import net.minecraft.client.gui.Gui;

public class AbstractGui extends Gui
{
    private static final Logger LOGGER;
    
    public static void blit(final int x, final int y, final float u, final float v, final int width, final int height, final float textureWidth, final float textureHeight) {
        func_146110_a(x, y, u, v, width, height, textureWidth, textureHeight);
    }
    
    public static void fill(final int left, final int top, final int right, final int bottom, final int color) {
        func_73734_a(left, top, right, bottom, color);
    }
    
    public static int drawFormattedString(final FontRenderer font, final ITextComponent text, final int x, final int y, final int color, final boolean shadow) {
        int xText = x;
        for (final ITextComponent c : text) {
            int colorFinal = color;
            final Style style = c.func_150256_b();
            if (style instanceof TextStyle && ((TextStyle)style).getColorRGB() != -1) {
                colorFinal = ((TextStyle)style).getColorRGB();
            }
            String formatted = "";
            final String s = c.func_150261_e();
            if (!s.isEmpty()) {
                formatted += style.func_150218_j();
                formatted += s;
                formatted += TextFormatting.RESET;
            }
            xText = font.func_175065_a(formatted, (float)xText, (float)y, colorFinal, shadow);
        }
        return xText;
    }
    
    public static int drawFormattedString(final FontRenderer font, final ITextComponent text, final int x, final int y, final int color) {
        return drawFormattedString(font, text, x, y, color, false);
    }
    
    public static int drawFormattedStringWithShadow(final FontRenderer font, final ITextComponent text, final int x, final int y, final int color) {
        return drawFormattedString(font, text, x, y, color, true);
    }
    
    static {
        LOGGER = LogManager.getLogger();
    }
}
