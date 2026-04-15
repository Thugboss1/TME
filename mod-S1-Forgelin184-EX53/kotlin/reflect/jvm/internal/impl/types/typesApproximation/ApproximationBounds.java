// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.types.typesApproximation;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.NotNull;

public final class ApproximationBounds<T>
{
    private final T lower;
    private final T upper;
    
    public final T getLower() {
        return this.lower;
    }
    
    public final T getUpper() {
        return this.upper;
    }
    
    public ApproximationBounds(final T lower, final T upper) {
        this.lower = lower;
        this.upper = upper;
    }
    
    public final T component1() {
        return this.lower;
    }
    
    public final T component2() {
        return this.upper;
    }
    
    @NotNull
    @Override
    public String toString() {
        return "ApproximationBounds(lower=" + this.lower + ", upper=" + this.upper + ")";
    }
    
    @Override
    public int hashCode() {
        final T lower = this.lower;
        final int n = ((lower != null) ? lower.hashCode() : 0) * 31;
        final T upper = this.upper;
        return n + ((upper != null) ? upper.hashCode() : 0);
    }
    
    @Override
    public boolean equals(@Nullable final Object o) {
        if (this != o) {
            if (o instanceof ApproximationBounds) {
                final ApproximationBounds approximationBounds = (ApproximationBounds)o;
                if (Intrinsics.areEqual(this.lower, approximationBounds.lower) && Intrinsics.areEqual(this.upper, approximationBounds.upper)) {
                    return true;
                }
            }
            return false;
        }
        return true;
    }
}
