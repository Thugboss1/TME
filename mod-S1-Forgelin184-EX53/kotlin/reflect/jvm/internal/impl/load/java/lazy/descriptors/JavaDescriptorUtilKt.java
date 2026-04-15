// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor;

public final class JavaDescriptorUtilKt
{
    public static final boolean isJavaField(@NotNull final PropertyDescriptor $this$isJavaField) {
        Intrinsics.checkParameterIsNotNull($this$isJavaField, "$this$isJavaField");
        return $this$isJavaField.getGetter() == null;
    }
}
