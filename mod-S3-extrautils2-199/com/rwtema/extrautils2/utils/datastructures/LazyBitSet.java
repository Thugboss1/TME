// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.utils.datastructures;

import java.util.function.Predicate;
import java.util.function.IntPredicate;

public class LazyBitSet
{
    final IntPredicate predicate;
    long calc;
    long result;
    
    public LazyBitSet(final IntPredicate predicate) {
        this.predicate = predicate;
    }
    
    public boolean get(final int bitIndex) {
        final long mask = 1L << bitIndex;
        if ((this.calc & mask) == 0x0L) {
            this.calc |= mask;
            if (this.predicate.test(bitIndex)) {
                this.result |= mask;
            }
            else {
                this.result &= ~mask;
            }
        }
        return (this.result & mask) != 0x0L;
    }
    
    public void invalidateAll() {
        this.calc = 0L;
    }
    
    public void invalide(final int bitIndex) {
        this.calc &= 1 << bitIndex;
    }
    
    public static class EnumBits<T extends Enum<T>> extends LazyBitSet
    {
        public EnumBits(final Class<T> clazz, final Predicate<T> predicate) {
            super(t -> predicate.test(((Enum[])clazz.getEnumConstants())[t]));
        }
        
        public boolean get(final T t) {
            return this.get(t.ordinal());
        }
    }
}
