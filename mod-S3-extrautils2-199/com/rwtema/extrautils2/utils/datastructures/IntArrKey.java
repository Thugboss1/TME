// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.utils.datastructures;

import java.util.Arrays;
import javax.annotation.Nonnull;

public class IntArrKey
{
    public final int[] val;
    private final int hash;
    
    public IntArrKey(@Nonnull final int... val) {
        this.val = val;
        this.hash = Arrays.hashCode(val);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final IntArrKey intArrKey = (IntArrKey)o;
        return Arrays.equals(this.val, intArrKey.val);
    }
    
    @Override
    public int hashCode() {
        return this.hash;
    }
}
