// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;

final class EnhancementResult<T>
{
    private final T result;
    @Nullable
    private final Annotations enhancementAnnotations;
    
    public EnhancementResult(final T result, @Nullable final Annotations enhancementAnnotations) {
        this.result = result;
        this.enhancementAnnotations = enhancementAnnotations;
    }
    
    public final T component1() {
        return this.result;
    }
    
    @Nullable
    public final Annotations component2() {
        return this.enhancementAnnotations;
    }
    
    @NotNull
    @Override
    public String toString() {
        return "EnhancementResult(result=" + this.result + ", enhancementAnnotations=" + this.enhancementAnnotations + ")";
    }
    
    @Override
    public int hashCode() {
        final T result = this.result;
        final int n = ((result != null) ? result.hashCode() : 0) * 31;
        final Annotations enhancementAnnotations = this.enhancementAnnotations;
        return n + ((enhancementAnnotations != null) ? enhancementAnnotations.hashCode() : 0);
    }
    
    @Override
    public boolean equals(@Nullable final Object o) {
        if (this != o) {
            if (o instanceof EnhancementResult) {
                final EnhancementResult enhancementResult = (EnhancementResult)o;
                if (Intrinsics.areEqual(this.result, enhancementResult.result) && Intrinsics.areEqual(this.enhancementAnnotations, enhancementResult.enhancementAnnotations)) {
                    return true;
                }
            }
            return false;
        }
        return true;
    }
}
