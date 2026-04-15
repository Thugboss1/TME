// 
// Decompiled by Procyon v0.6.0
// 

package io.github.phantamanta44.threng.util;

import net.minecraft.util.text.TextFormatting;
import net.minecraft.util.text.Style;

public class ThrEngTextStyles
{
    public static final Style SUCCESS;
    public static final Style FAILURE;
    
    static {
        SUCCESS = new Style().func_150238_a(TextFormatting.DARK_AQUA);
        FAILURE = new Style().func_150238_a(TextFormatting.RED);
    }
}
