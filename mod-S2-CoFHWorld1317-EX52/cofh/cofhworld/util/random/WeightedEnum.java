// 
// Decompiled by Procyon v0.6.0
// 

package cofh.cofhworld.util.random;

import net.minecraft.util.WeightedRandom;

public class WeightedEnum<T extends Enum<T>> extends WeightedRandom.Item
{
    public final T value;
    
    public WeightedEnum(final T v) {
        this(v, 100);
    }
    
    public WeightedEnum(final T v, final int weight) {
        super(weight);
        this.value = v;
    }
}
