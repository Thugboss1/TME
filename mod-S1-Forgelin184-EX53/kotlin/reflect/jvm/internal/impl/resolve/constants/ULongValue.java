// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.resolve.constants;

import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.types.ErrorUtils;
import kotlin.reflect.jvm.internal.impl.descriptors.FindClassInModuleKt;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import org.jetbrains.annotations.NotNull;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;

public final class ULongValue extends UnsignedValueConstant<Long>
{
    @NotNull
    @Override
    public KotlinType getType(@NotNull final ModuleDescriptor module) {
        Intrinsics.checkParameterIsNotNull(module, "module");
        final ClassId uLong = KotlinBuiltIns.FQ_NAMES.uLong;
        Intrinsics.checkExpressionValueIsNotNull(uLong, "KotlinBuiltIns.FQ_NAMES.uLong");
        final ClassDescriptor classAcrossModuleDependencies = FindClassInModuleKt.findClassAcrossModuleDependencies(module, uLong);
        if (classAcrossModuleDependencies != null) {
            final SimpleType defaultType = classAcrossModuleDependencies.getDefaultType();
            if (defaultType != null) {
                return defaultType;
            }
        }
        final SimpleType errorType = ErrorUtils.createErrorType("Unsigned type ULong not found");
        Intrinsics.checkExpressionValueIsNotNull(errorType, "ErrorUtils.createErrorTy\u2026ed type ULong not found\")");
        return errorType;
    }
    
    @NotNull
    @Override
    public String toString() {
        return ((ConstantValue<Number>)this).getValue().longValue() + ".toULong()";
    }
    
    public ULongValue(final long longValue) {
        super(longValue);
    }
}
