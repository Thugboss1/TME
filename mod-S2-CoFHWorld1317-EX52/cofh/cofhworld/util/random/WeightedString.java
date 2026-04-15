// 
// Decompiled by Procyon v0.6.0
// 

package cofh.cofhworld.util.random;

import net.minecraft.util.WeightedRandom;

public class WeightedString extends WeightedRandom.Item
{
    public final String value;
    
    public WeightedString(final String s) {
        this(s, 100);
    }
    
    public WeightedString(final String s, final int weight) {
        super(weight);
        this.value = s;
    }
}
