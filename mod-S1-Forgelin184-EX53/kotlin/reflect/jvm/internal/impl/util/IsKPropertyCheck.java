// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.util;

import org.jetbrains.annotations.Nullable;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.typeUtil.TypeUtilsKt;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.builtins.ReflectionTypes;
import kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;
import org.jetbrains.annotations.NotNull;

final class IsKPropertyCheck implements Check
{
    @NotNull
    private static final String description = "second parameter must be of type KProperty<*> or its supertype";
    public static final IsKPropertyCheck INSTANCE;
    
    @NotNull
    @Override
    public String getDescription() {
        return IsKPropertyCheck.description;
    }
    
    @Override
    public boolean check(@NotNull final FunctionDescriptor functionDescriptor) {
        Intrinsics.checkParameterIsNotNull(functionDescriptor, "functionDescriptor");
        final ValueParameterDescriptor secondParameter = functionDescriptor.getValueParameters().get(1);
        final ReflectionTypes.Companion companion = ReflectionTypes.Companion;
        final ValueParameterDescriptor value = secondParameter;
        Intrinsics.checkExpressionValueIsNotNull(value, "secondParameter");
        final KotlinType kPropertyStarType = companion.createKPropertyStarType(DescriptorUtilsKt.getModule(value));
        boolean subtype;
        if (kPropertyStarType != null) {
            final KotlinType type = secondParameter.getType();
            Intrinsics.checkExpressionValueIsNotNull(type, "secondParameter.type");
            subtype = TypeUtilsKt.isSubtypeOf(kPropertyStarType, TypeUtilsKt.makeNotNullable(type));
        }
        else {
            subtype = false;
        }
        return subtype;
    }
    
    private IsKPropertyCheck() {
    }
    
    static {
        INSTANCE = new IsKPropertyCheck();
    }
    
    @Nullable
    @Override
    public String invoke(@NotNull final FunctionDescriptor functionDescriptor) {
        Intrinsics.checkParameterIsNotNull(functionDescriptor, "functionDescriptor");
        return DefaultImpls.invoke(this, functionDescriptor);
    }
}
