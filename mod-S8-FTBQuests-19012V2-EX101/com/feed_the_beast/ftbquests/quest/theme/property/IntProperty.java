// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftbquests.quest.theme.property;

import net.minecraft.util.math.MathHelper;

public class IntProperty extends ThemeProperty<Integer>
{
    public final int min;
    public final int max;
    
    public IntProperty(final String n, final int mn, final int mx) {
        super(n);
        this.min = mn;
        this.max = mx;
    }
    
    public IntProperty(final String n) {
        this(n, 0, Integer.MAX_VALUE);
    }
    
    @Override
    public Integer parse(final String string) {
        try {
            final int i = Integer.parseInt(string);
            return MathHelper.func_76125_a(i, this.min, this.max);
        }
        catch (final Exception ex) {
            return null;
        }
    }
}
