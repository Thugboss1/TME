// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.resolve.constants;

import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import org.jetbrains.annotations.NotNull;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;

public final class NullValue extends ConstantValue<Void>
{
    @NotNull
    @Override
    public SimpleType getType(@NotNull final ModuleDescriptor module) {
        Intrinsics.checkParameterIsNotNull(module, "module");
        final SimpleType nullableNothingType = module.getBuiltIns().getNullableNothingType();
        Intrinsics.checkExpressionValueIsNotNull(nullableNothingType, "module.builtIns.nullableNothingType");
        return nullableNothingType;
    }
    
    public NullValue() {
        super(null);
    }
}
