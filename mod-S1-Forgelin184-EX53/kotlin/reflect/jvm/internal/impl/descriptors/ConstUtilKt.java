// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.descriptors;

import kotlin.reflect.jvm.internal.impl.types.TypeUtils;
import kotlin.reflect.jvm.internal.impl.builtins.UnsignedTypes;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;

public final class ConstUtilKt
{
    public static final boolean canBeUsedForConstVal(@NotNull final KotlinType $this$canBeUsedForConstVal) {
        Intrinsics.checkParameterIsNotNull($this$canBeUsedForConstVal, "$this$canBeUsedForConstVal");
        return ((KotlinBuiltIns.isPrimitiveType($this$canBeUsedForConstVal) || UnsignedTypes.INSTANCE.isUnsignedType($this$canBeUsedForConstVal)) && !TypeUtils.isNullableType($this$canBeUsedForConstVal)) || KotlinBuiltIns.isString($this$canBeUsedForConstVal);
    }
}
