// 
// Decompiled by Procyon v0.6.0
// 

package com.creativemd.creativecore.common.utils.tooltip;

import java.util.Locale;
import com.creativemd.creativecore.common.utils.mc.ChatFormatting;
import com.creativemd.creativecore.common.utils.mc.ColorUtils;
import java.text.NumberFormat;

public class TooltipUtils
{
    private static NumberFormat format;
    
    public static String printRGB(final int color) {
        final int r = ColorUtils.getRed(color);
        final int g = ColorUtils.getGreen(color);
        final int b = ColorUtils.getBlue(color);
        final int a = ColorUtils.getAlpha(color);
        return "" + ChatFormatting.RED + r + " " + ChatFormatting.GREEN + g + " " + ChatFormatting.BLUE + b + ((a < 255) ? (" " + ChatFormatting.WHITE + a) : "");
    }
    
    public static String printNumber(final int value) {
        return TooltipUtils.format.format(value);
    }
    
    static {
        TooltipUtils.format = NumberFormat.getNumberInstance(Locale.US);
    }
}
