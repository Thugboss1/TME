// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.util;

import org.jetbrains.annotations.Nullable;
import java.util.Iterator;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor;
import java.util.Collection;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;
import org.jetbrains.annotations.NotNull;

final class NoDefaultAndVarargsCheck implements Check
{
    @NotNull
    private static final String description = "should not have varargs or parameters with default values";
    public static final NoDefaultAndVarargsCheck INSTANCE;
    
    @NotNull
    @Override
    public String getDescription() {
        return NoDefaultAndVarargsCheck.description;
    }
    
    @Override
    public boolean check(@NotNull final FunctionDescriptor functionDescriptor) {
        Intrinsics.checkParameterIsNotNull(functionDescriptor, "functionDescriptor");
        final List<ValueParameterDescriptor> valueParameters = functionDescriptor.getValueParameters();
        Intrinsics.checkExpressionValueIsNotNull(valueParameters, "functionDescriptor.valueParameters");
        final Iterable $this$all$iv = valueParameters;
        final int $i$f$all = 0;
        boolean b;
        if ($this$all$iv instanceof Collection && ((Collection)$this$all$iv).isEmpty()) {
            b = true;
        }
        else {
            for (final Object element$iv : $this$all$iv) {
                final ValueParameterDescriptor it = (ValueParameterDescriptor)element$iv;
                final int n = 0;
                final ValueParameterDescriptor valueParameterDescriptor = it;
                Intrinsics.checkExpressionValueIsNotNull(valueParameterDescriptor, "it");
                if (DescriptorUtilsKt.declaresOrInheritsDefaultValue(valueParameterDescriptor) || it.getVarargElementType() != null) {
                    b = false;
                    return b;
                }
            }
            b = true;
        }
        return b;
    }
    
    private NoDefaultAndVarargsCheck() {
    }
    
    static {
        INSTANCE = new NoDefaultAndVarargsCheck();
    }
    
    @Nullable
    @Override
    public String invoke(@NotNull final FunctionDescriptor functionDescriptor) {
        Intrinsics.checkParameterIsNotNull(functionDescriptor, "functionDescriptor");
        return DefaultImpls.invoke(this, functionDescriptor);
    }
}
