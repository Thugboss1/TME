// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.util;

import stanhebben.zenscript.value.IntRange;
import java.util.Random;

public class IntegerRange
{
    private final int min;
    private final int max;
    private final Random rand;
    
    public IntegerRange(final int min, final int max) {
        this.min = Math.min(min, max);
        this.max = Math.max(min, max);
        this.rand = new Random(2906L);
    }
    
    public IntegerRange(final IntRange range) {
        this.min = Math.min(range.getFrom(), range.getTo());
        this.max = Math.max(range.getFrom(), range.getTo());
        this.rand = new Random(2906L);
    }
    
    public int getRandom() {
        return this.getRandom(this.rand);
    }
    
    public int getRandom(final Random rand) {
        return rand.nextInt(this.max - this.min + 1) + this.min;
    }
    
    public int getMin() {
        return this.min;
    }
    
    public int getMax() {
        return this.max;
    }
}
