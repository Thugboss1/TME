// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.types.model;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

public interface TypeSystemOptimizationContext
{
    boolean identicalArguments(@NotNull final SimpleTypeMarker p0, @NotNull final SimpleTypeMarker p1);
    
    public static final class DefaultImpls
    {
        public static boolean identicalArguments(final TypeSystemOptimizationContext $this, @NotNull final SimpleTypeMarker a, @NotNull final SimpleTypeMarker b) {
            Intrinsics.checkParameterIsNotNull(a, "a");
            Intrinsics.checkParameterIsNotNull(b, "b");
            return false;
        }
    }
}
