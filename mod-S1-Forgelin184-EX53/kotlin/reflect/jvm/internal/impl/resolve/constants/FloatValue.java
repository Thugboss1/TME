// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.resolve.constants;

import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import org.jetbrains.annotations.NotNull;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;

public final class FloatValue extends ConstantValue<Float>
{
    @NotNull
    @Override
    public SimpleType getType(@NotNull final ModuleDescriptor module) {
        Intrinsics.checkParameterIsNotNull(module, "module");
        final SimpleType floatType = module.getBuiltIns().getFloatType();
        Intrinsics.checkExpressionValueIsNotNull(floatType, "module.builtIns.floatType");
        return floatType;
    }
    
    @NotNull
    @Override
    public String toString() {
        return ((ConstantValue<Number>)this).getValue().floatValue() + ".toFloat()";
    }
    
    public FloatValue(final float value) {
        super(value);
    }
}
