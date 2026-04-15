// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.descriptors;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

public final class ModalityKt
{
    public static final boolean isFinalClass(@NotNull final ClassDescriptor $this$isFinalClass) {
        Intrinsics.checkParameterIsNotNull($this$isFinalClass, "$this$isFinalClass");
        return $this$isFinalClass.getModality() == Modality.FINAL && $this$isFinalClass.getKind() != ClassKind.ENUM_CLASS;
    }
}
