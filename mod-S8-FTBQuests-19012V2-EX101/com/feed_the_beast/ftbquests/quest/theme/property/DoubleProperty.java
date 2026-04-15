// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftbquests.quest.theme.property;

import net.minecraft.util.math.MathHelper;

public class DoubleProperty extends ThemeProperty<Double>
{
    public final double min;
    public final double max;
    
    public DoubleProperty(final String n, final double mn, final double mx) {
        super(n);
        this.min = mn;
        this.max = mx;
    }
    
    public DoubleProperty(final String n) {
        this(n, 0.0, 1.0);
    }
    
    @Override
    public Double parse(final String string) {
        try {
            final double i = Double.parseDouble(string);
            return MathHelper.func_151237_a(i, this.min, this.max);
        }
        catch (final Exception ex) {
            return null;
        }
    }
}
