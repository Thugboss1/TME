// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.utils;

import org.jetbrains.annotations.Nullable;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

public final class NumberWithRadix
{
    @NotNull
    private final String number;
    private final int radix;
    
    public NumberWithRadix(@NotNull final String number, final int radix) {
        Intrinsics.checkParameterIsNotNull(number, "number");
        this.number = number;
        this.radix = radix;
    }
    
    @NotNull
    public final String component1() {
        return this.number;
    }
    
    public final int component2() {
        return this.radix;
    }
    
    @NotNull
    @Override
    public String toString() {
        return "NumberWithRadix(number=" + this.number + ", radix=" + this.radix + ")";
    }
    
    @Override
    public int hashCode() {
        final String number = this.number;
        return ((number != null) ? number.hashCode() : 0) * 31 + this.radix;
    }
    
    @Override
    public boolean equals(@Nullable final Object o) {
        if (this != o) {
            if (o instanceof NumberWithRadix) {
                final NumberWithRadix numberWithRadix = (NumberWithRadix)o;
                if (Intrinsics.areEqual(this.number, numberWithRadix.number) && this.radix == numberWithRadix.radix) {
                    return true;
                }
            }
            return false;
        }
        return true;
    }
}
