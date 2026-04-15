// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.utils.datastructures;

public final class IntPair
{
    private static final int n = 16;
    private static IntPair[][] cache;
    public final int x;
    public final int y;
    
    private IntPair(final int x, final int y) {
        this.x = x;
        this.y = y;
    }
    
    public static IntPair of(final int a, final int b) {
        if (a <= 16 && b <= 16 && a >= 0 && b >= 0) {
            if (IntPair.cache[a][b] == null) {
                IntPair.cache[a][b] = new IntPair(a, b);
            }
            return IntPair.cache[a][b];
        }
        return new IntPair(a, b);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof IntPair)) {
            return false;
        }
        final IntPair intPair = (IntPair)o;
        return this.x == intPair.x && this.y == intPair.y;
    }
    
    @Override
    public int hashCode() {
        int result = this.x;
        result = 31 * result + this.y;
        return result;
    }
    
    static {
        IntPair.cache = new IntPair[17][17];
    }
}
