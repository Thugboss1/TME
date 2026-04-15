// 
// Decompiled by Procyon v0.6.0
// 

package com.zuxelus.energycontrol.api;

import java.text.DecimalFormatSymbols;
import net.minecraft.util.text.translation.I18n;
import java.text.DecimalFormat;

public class PanelString
{
    private static DecimalFormat formatter;
    public String textLeft;
    public String textCenter;
    public String textRight;
    public int colorLeft;
    public int colorCenter;
    public int colorRight;
    
    public PanelString() {
    }
    
    public PanelString(final String text) {
        this.textLeft = text;
    }
    
    public PanelString(final String resourceName, final double value, final boolean showLabels) {
        this(resourceName, getFormatter().format(value), showLabels);
    }
    
    public PanelString(final String resourceName, final String value, final boolean showLabels) {
        this.textLeft = getFormatted(resourceName, value, showLabels);
    }
    
    public PanelString(final String resourceName, final double value, final String eu, final boolean showLabels) {
        this(resourceName, String.format("%s %s", getFormatter().format(value), eu), showLabels);
    }
    
    public static PanelString create(final String resourceName, final int value, final String name) {
        return new PanelString(I18n.func_74837_a(resourceName, new Object[] { value, name }));
    }
    
    public static DecimalFormat getFormatter() {
        if (PanelString.formatter == null) {
            final DecimalFormat lFormatter = new DecimalFormat("#,###.###");
            final DecimalFormatSymbols smb = new DecimalFormatSymbols();
            smb.setGroupingSeparator(' ');
            lFormatter.setDecimalFormatSymbols(smb);
            PanelString.formatter = lFormatter;
        }
        return PanelString.formatter;
    }
    
    private static String getFormatted(final String resourceName, final String value, final boolean showLabels) {
        if (showLabels) {
            return I18n.func_74837_a(resourceName, new Object[] { value });
        }
        return value;
    }
}
