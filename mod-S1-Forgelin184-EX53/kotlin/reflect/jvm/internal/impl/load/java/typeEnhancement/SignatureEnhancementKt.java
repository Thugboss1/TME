// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement;

import kotlin.jvm.internal.Intrinsics;
import java.util.Set;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class SignatureEnhancementKt
{
    @NotNull
    public static final JavaTypeQualifiers createJavaTypeQualifiers(@Nullable final NullabilityQualifier nullability, @Nullable final MutabilityQualifier mutability, final boolean forWarning, final boolean isAnyNonNullTypeParameter) {
        if (!isAnyNonNullTypeParameter || nullability != NullabilityQualifier.NOT_NULL) {
            return new JavaTypeQualifiers(nullability, mutability, false, forWarning);
        }
        return new JavaTypeQualifiers(nullability, mutability, true, forWarning);
    }
    
    @Nullable
    public static final <T> T select(@NotNull final Set<? extends T> $this$select, @NotNull final T low, @NotNull final T high, @Nullable final T own, final boolean isCovariant) {
        Intrinsics.checkParameterIsNotNull($this$select, "$this$select");
        Intrinsics.checkParameterIsNotNull(low, "low");
        Intrinsics.checkParameterIsNotNull(high, "high");
        if (isCovariant) {
            final Object supertypeQualifier = $this$select.contains(low) ? low : ($this$select.contains(high) ? high : null);
            Object o;
            if (Intrinsics.areEqual(supertypeQualifier, low) && Intrinsics.areEqual(own, high)) {
                o = null;
            }
            else if ((o = own) == null) {
                o = supertypeQualifier;
            }
            return (T)o;
        }
        Set<Object> set = null;
        Label_0127: {
            if (own != null) {
                final Object it = own;
                final int n = 0;
                if ((set = CollectionsKt___CollectionsKt.toSet((Iterable<?>)SetsKt___SetsKt.plus($this$select, own))) != null) {
                    break Label_0127;
                }
            }
            set = (Set<Object>)$this$select;
        }
        final Set effectiveSet = set;
        return CollectionsKt___CollectionsKt.singleOrNull((Iterable<? extends T>)effectiveSet);
    }
    
    @Nullable
    public static final NullabilityQualifier select(@NotNull final Set<? extends NullabilityQualifier> $this$select, @Nullable final NullabilityQualifier own, final boolean isCovariant) {
        Intrinsics.checkParameterIsNotNull($this$select, "$this$select");
        return (own == NullabilityQualifier.FORCE_FLEXIBILITY) ? NullabilityQualifier.FORCE_FLEXIBILITY : select($this$select, NullabilityQualifier.NOT_NULL, NullabilityQualifier.NULLABLE, own, isCovariant);
    }
}
