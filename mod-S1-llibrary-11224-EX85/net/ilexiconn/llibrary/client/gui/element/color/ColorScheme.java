// 
// Decompiled by Procyon v0.6.0
// 

package net.ilexiconn.llibrary.client.gui.element.color;

import java.util.function.Supplier;

public class ColorScheme
{
    private Supplier<Integer> primaryColor;
    private Supplier<Integer> secondaryColor;
    
    private ColorScheme(final Supplier<Integer> primaryColor, final Supplier<Integer> secondaryColor) {
        this.primaryColor = primaryColor;
        this.secondaryColor = secondaryColor;
    }
    
    public static ColorScheme create(final Supplier<Integer> primaryColor, final Supplier<Integer> secondaryColor) {
        return new ColorScheme(primaryColor, secondaryColor);
    }
    
    public int getPrimaryColor() {
        return this.primaryColor.get();
    }
    
    public int getSecondaryColor() {
        return this.secondaryColor.get();
    }
}
