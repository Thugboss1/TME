// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.resolve.jvm;

import kotlin.reflect.jvm.internal.impl.types.typeUtil.TypeUtilsKt;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.resolve.InlineClassesUtilsKt;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import java.util.Iterator;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor;
import java.util.Collection;
import kotlin.reflect.jvm.internal.impl.resolve.DescriptorUtils;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.Visibilities;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassConstructorDescriptor;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;

public final class InlineClassManglingRulesKt
{
    public static final boolean shouldHideConstructorDueToInlineClassTypeValueParameters(@NotNull final CallableMemberDescriptor descriptor) {
        Intrinsics.checkParameterIsNotNull(descriptor, "descriptor");
        CallableMemberDescriptor callableMemberDescriptor = descriptor;
        if (!(descriptor instanceof ClassConstructorDescriptor)) {
            callableMemberDescriptor = null;
        }
        final ClassConstructorDescriptor classConstructorDescriptor = (ClassConstructorDescriptor)callableMemberDescriptor;
        if (classConstructorDescriptor == null) {
            return false;
        }
        final ClassConstructorDescriptor constructorDescriptor = classConstructorDescriptor;
        if (Visibilities.isPrivate(constructorDescriptor.getVisibility())) {
            return false;
        }
        final ClassDescriptor constructedClass = constructorDescriptor.getConstructedClass();
        Intrinsics.checkExpressionValueIsNotNull(constructedClass, "constructorDescriptor.constructedClass");
        if (constructedClass.isInline()) {
            return false;
        }
        if (DescriptorUtils.isSealedClass(constructorDescriptor.getConstructedClass())) {
            return false;
        }
        final List<ValueParameterDescriptor> valueParameters = constructorDescriptor.getValueParameters();
        Intrinsics.checkExpressionValueIsNotNull(valueParameters, "constructorDescriptor.valueParameters");
        final Iterable $this$any$iv = valueParameters;
        final int $i$f$any = 0;
        boolean b;
        if ($this$any$iv instanceof Collection && ((Collection)$this$any$iv).isEmpty()) {
            b = false;
        }
        else {
            for (final Object element$iv : $this$any$iv) {
                final ValueParameterDescriptor it = (ValueParameterDescriptor)element$iv;
                final int n = 0;
                final ValueParameterDescriptor value = it;
                Intrinsics.checkExpressionValueIsNotNull(value, "it");
                final KotlinType type = value.getType();
                Intrinsics.checkExpressionValueIsNotNull(type, "it.type");
                if (requiresFunctionNameMangling(type)) {
                    b = true;
                    return b;
                }
            }
            b = false;
        }
        return b;
    }
    
    public static final boolean isInlineClassThatRequiresMangling(@NotNull final DeclarationDescriptor $this$isInlineClassThatRequiresMangling) {
        Intrinsics.checkParameterIsNotNull($this$isInlineClassThatRequiresMangling, "$this$isInlineClassThatRequiresMangling");
        return InlineClassesUtilsKt.isInlineClass($this$isInlineClassThatRequiresMangling) && !isDontMangleClass((ClassDescriptor)$this$isInlineClassThatRequiresMangling);
    }
    
    public static final boolean isInlineClassThatRequiresMangling(@NotNull final KotlinType $this$isInlineClassThatRequiresMangling) {
        Intrinsics.checkParameterIsNotNull($this$isInlineClassThatRequiresMangling, "$this$isInlineClassThatRequiresMangling");
        final ClassifierDescriptor declarationDescriptor = $this$isInlineClassThatRequiresMangling.getConstructor().getDeclarationDescriptor();
        if (declarationDescriptor != null) {
            if (isInlineClassThatRequiresMangling(declarationDescriptor)) {
                return true;
            }
        }
        return false;
    }
    
    private static final boolean requiresFunctionNameMangling(@NotNull final KotlinType $this$requiresFunctionNameMangling) {
        return isInlineClassThatRequiresMangling($this$requiresFunctionNameMangling) || isTypeParameterWithUpperBoundThatRequiresMangling($this$requiresFunctionNameMangling);
    }
    
    private static final boolean isDontMangleClass(final ClassDescriptor classDescriptor) {
        return Intrinsics.areEqual(DescriptorUtilsKt.getFqNameSafe(classDescriptor), DescriptorUtils.RESULT_FQ_NAME);
    }
    
    private static final boolean isTypeParameterWithUpperBoundThatRequiresMangling(@NotNull final KotlinType $this$isTypeParameterWithUpperBoundThatRequiresMangling) {
        ClassifierDescriptor declarationDescriptor;
        if (!((declarationDescriptor = $this$isTypeParameterWithUpperBoundThatRequiresMangling.getConstructor().getDeclarationDescriptor()) instanceof TypeParameterDescriptor)) {
            declarationDescriptor = null;
        }
        final TypeParameterDescriptor typeParameterDescriptor = (TypeParameterDescriptor)declarationDescriptor;
        if (typeParameterDescriptor != null) {
            final TypeParameterDescriptor descriptor = typeParameterDescriptor;
            return requiresFunctionNameMangling(TypeUtilsKt.getRepresentativeUpperBound(descriptor));
        }
        return false;
    }
}
