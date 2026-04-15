// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.utils;

import java.util.Collections;
import java.util.Set;
import javax.annotation.Nullable;
import java.util.Map;
import java.util.Random;
import com.google.common.base.Preconditions;
import java.util.TreeMap;
import java.util.NavigableMap;

public class WeightedCollection<T>
{
    private final NavigableMap<Double, T> map;
    private double total;
    
    public WeightedCollection() {
        this.map = new TreeMap<Double, T>();
        this.total = 0.0;
    }
    
    public void put(final double weight, final T value) {
        Preconditions.checkArgument(weight > 0.0);
        this.total += weight;
        this.map.put(this.total, value);
    }
    
    @Nullable
    public T getRandom(final Random random) {
        final double value = random.nextDouble() * this.total;
        final Map.Entry<Double, T> higherEntry = this.map.higherEntry(value);
        if (higherEntry == null) {
            return null;
        }
        return higherEntry.getValue();
    }
    
    public Set<Map.Entry<Double, T>> entrySet() {
        return Collections.unmodifiableSet((Set<? extends Map.Entry<Double, T>>)this.map.entrySet());
    }
}
