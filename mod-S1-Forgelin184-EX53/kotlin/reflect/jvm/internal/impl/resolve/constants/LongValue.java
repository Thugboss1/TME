// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.resolve.constants;

import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import org.jetbrains.annotations.NotNull;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;

public final class LongValue extends IntegerValueConstant<Long>
{
    @NotNull
    @Override
    public SimpleType getType(@NotNull final ModuleDescriptor module) {
        Intrinsics.checkParameterIsNotNull(module, "module");
        final SimpleType longType = module.getBuiltIns().getLongType();
        Intrinsics.checkExpressionValueIsNotNull(longType, "module.builtIns.longType");
        return longType;
    }
    
    @NotNull
    @Override
    public String toString() {
        return ((ConstantValue<Number>)this).getValue().longValue() + ".toLong()";
    }
    
    public LongValue(final long value) {
        super(value);
    }
}
