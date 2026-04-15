// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.types.checker;

import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.types.model.TypeVariance;
import org.jetbrains.annotations.NotNull;
import kotlin.reflect.jvm.internal.impl.types.Variance;

public final class ClassicTypeSystemContextKt
{
    @NotNull
    public static final TypeVariance convertVariance(@NotNull final Variance $this$convertVariance) {
        Intrinsics.checkParameterIsNotNull($this$convertVariance, "$this$convertVariance");
        return switch (ClassicTypeSystemContextKt$WhenMappings.$EnumSwitchMapping$0[$this$convertVariance.ordinal()]) {
            case 1 -> TypeVariance.INV;
            case 2 -> TypeVariance.IN;
            case 3 -> TypeVariance.OUT;
            default -> throw new NoWhenBranchMatchedException();
        };
    }
}
