// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.load.java;

import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import kotlin.reflect.jvm.internal.impl.types.checker.TypeCheckingProcedure;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.load.java.descriptors.JavaClassDescriptor;
import kotlin.reflect.jvm.internal.impl.resolve.DescriptorUtils;
import kotlin.TypeCastException;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import org.jetbrains.annotations.Nullable;
import kotlin.jvm.functions.Function1;
import kotlin.reflect.jvm.internal.impl.descriptors.SimpleFunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyAccessorDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.load.kotlin.SignatureBuildingComponents;
import kotlin.reflect.jvm.internal.impl.name.FqNameUnsafe;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.name.Name;
import org.jetbrains.annotations.NotNull;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.jvm.JvmName;

@JvmName(name = "SpecialBuiltinMembers")
public final class SpecialBuiltinMembers
{
    private static final FqName child(@NotNull final FqName $this$child, final String name) {
        final FqName child = $this$child.child(Name.identifier(name));
        Intrinsics.checkExpressionValueIsNotNull(child, "child(Name.identifier(name))");
        return child;
    }
    
    private static final FqName childSafe(@NotNull final FqNameUnsafe $this$childSafe, final String name) {
        final FqName safe = $this$childSafe.child(Name.identifier(name)).toSafe();
        Intrinsics.checkExpressionValueIsNotNull(safe, "child(Name.identifier(name)).toSafe()");
        return safe;
    }
    
    private static final NameAndSignature method(@NotNull final String $this$method, final String name, final String parameters, final String returnType) {
        final Name identifier = Name.identifier(name);
        Intrinsics.checkExpressionValueIsNotNull(identifier, "Name.identifier(name)");
        return new NameAndSignature(identifier, SignatureBuildingComponents.INSTANCE.signature($this$method, name + '(' + parameters + ')' + returnType));
    }
    
    @Nullable
    public static final <T extends CallableMemberDescriptor> T getOverriddenBuiltinWithDifferentJvmName(@NotNull final T $this$getOverriddenBuiltinWithDifferentJvmName) {
        Intrinsics.checkParameterIsNotNull($this$getOverriddenBuiltinWithDifferentJvmName, "$this$getOverriddenBuiltinWithDifferentJvmName");
        if (!BuiltinMethodsWithDifferentJvmName.INSTANCE.getORIGINAL_SHORT_NAMES().contains($this$getOverriddenBuiltinWithDifferentJvmName.getName()) && !BuiltinSpecialProperties.INSTANCE.getSPECIAL_SHORT_NAMES$descriptors_jvm().contains(DescriptorUtilsKt.getPropertyIfAccessor($this$getOverriddenBuiltinWithDifferentJvmName).getName())) {
            return null;
        }
        if (!($this$getOverriddenBuiltinWithDifferentJvmName instanceof PropertyDescriptor)) {
            if (!($this$getOverriddenBuiltinWithDifferentJvmName instanceof PropertyAccessorDescriptor)) {
                final CallableMemberDescriptor firstOverridden$default = ($this$getOverriddenBuiltinWithDifferentJvmName instanceof SimpleFunctionDescriptor) ? DescriptorUtilsKt.firstOverridden$default($this$getOverriddenBuiltinWithDifferentJvmName, false, (Function1)SpecialBuiltinMembers$getOverriddenBuiltinWithDifferentJvmName.SpecialBuiltinMembers$getOverriddenBuiltinWithDifferentJvmName$2.INSTANCE, 1, null) : null;
                return (T)firstOverridden$default;
            }
        }
        final CallableMemberDescriptor firstOverridden$default = DescriptorUtilsKt.firstOverridden$default($this$getOverriddenBuiltinWithDifferentJvmName, false, (Function1)SpecialBuiltinMembers$getOverriddenBuiltinWithDifferentJvmName.SpecialBuiltinMembers$getOverriddenBuiltinWithDifferentJvmName$1.INSTANCE, 1, null);
        return (T)firstOverridden$default;
    }
    
    public static final boolean doesOverrideBuiltinWithDifferentJvmName(@NotNull final CallableMemberDescriptor $this$doesOverrideBuiltinWithDifferentJvmName) {
        Intrinsics.checkParameterIsNotNull($this$doesOverrideBuiltinWithDifferentJvmName, "$this$doesOverrideBuiltinWithDifferentJvmName");
        return getOverriddenBuiltinWithDifferentJvmName($this$doesOverrideBuiltinWithDifferentJvmName) != null;
    }
    
    @Nullable
    public static final <T extends CallableMemberDescriptor> T getOverriddenSpecialBuiltin(@NotNull final T $this$getOverriddenSpecialBuiltin) {
        Intrinsics.checkParameterIsNotNull($this$getOverriddenSpecialBuiltin, "$this$getOverriddenSpecialBuiltin");
        final CallableMemberDescriptor overriddenBuiltinWithDifferentJvmName = getOverriddenBuiltinWithDifferentJvmName((CallableMemberDescriptor)$this$getOverriddenSpecialBuiltin);
        if (overriddenBuiltinWithDifferentJvmName != null) {
            final CallableMemberDescriptor it = overriddenBuiltinWithDifferentJvmName;
            final int n = 0;
            return (T)it;
        }
        final BuiltinMethodsWithSpecialGenericSignature instance = BuiltinMethodsWithSpecialGenericSignature.INSTANCE;
        final Name name = $this$getOverriddenSpecialBuiltin.getName();
        Intrinsics.checkExpressionValueIsNotNull(name, "name");
        if (!instance.getSameAsBuiltinMethodWithErasedValueParameters(name)) {
            return null;
        }
        return (T)DescriptorUtilsKt.firstOverridden$default($this$getOverriddenSpecialBuiltin, false, (Function1)SpecialBuiltinMembers$getOverriddenSpecialBuiltin.SpecialBuiltinMembers$getOverriddenSpecialBuiltin$2.INSTANCE, 1, null);
    }
    
    @Nullable
    public static final String getJvmMethodNameIfSpecial(@NotNull final CallableMemberDescriptor callableMemberDescriptor) {
        Intrinsics.checkParameterIsNotNull(callableMemberDescriptor, "callableMemberDescriptor");
        final CallableMemberDescriptor overriddenBuiltinThatAffectsJvmName = getOverriddenBuiltinThatAffectsJvmName(callableMemberDescriptor);
        if (overriddenBuiltinThatAffectsJvmName != null) {
            final CallableMemberDescriptor propertyIfAccessor = DescriptorUtilsKt.getPropertyIfAccessor(overriddenBuiltinThatAffectsJvmName);
            if (propertyIfAccessor != null) {
                final CallableMemberDescriptor callableMemberDescriptor2;
                final CallableMemberDescriptor overriddenBuiltin = callableMemberDescriptor2 = propertyIfAccessor;
                String builtinSpecialPropertyGetterName;
                if (callableMemberDescriptor2 instanceof PropertyDescriptor) {
                    builtinSpecialPropertyGetterName = BuiltinSpecialProperties.INSTANCE.getBuiltinSpecialPropertyGetterName(overriddenBuiltin);
                }
                else if (callableMemberDescriptor2 instanceof SimpleFunctionDescriptor) {
                    final Name jvmName = BuiltinMethodsWithDifferentJvmName.INSTANCE.getJvmName((SimpleFunctionDescriptor)overriddenBuiltin);
                    builtinSpecialPropertyGetterName = ((jvmName != null) ? jvmName.asString() : null);
                }
                else {
                    builtinSpecialPropertyGetterName = null;
                }
                return builtinSpecialPropertyGetterName;
            }
        }
        return null;
    }
    
    private static final CallableMemberDescriptor getOverriddenBuiltinThatAffectsJvmName(final CallableMemberDescriptor callableMemberDescriptor) {
        return KotlinBuiltIns.isBuiltIn(callableMemberDescriptor) ? getOverriddenBuiltinWithDifferentJvmName(callableMemberDescriptor) : null;
    }
    
    public static final boolean hasRealKotlinSuperClassWithOverrideOf(@NotNull final ClassDescriptor $this$hasRealKotlinSuperClassWithOverrideOf, @NotNull final CallableDescriptor specialCallableDescriptor) {
        Intrinsics.checkParameterIsNotNull($this$hasRealKotlinSuperClassWithOverrideOf, "$this$hasRealKotlinSuperClassWithOverrideOf");
        Intrinsics.checkParameterIsNotNull(specialCallableDescriptor, "specialCallableDescriptor");
        final DeclarationDescriptor containingDeclaration = specialCallableDescriptor.getContainingDeclaration();
        if (containingDeclaration == null) {
            throw new TypeCastException("null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
        }
        final SimpleType defaultType = ((ClassDescriptor)containingDeclaration).getDefaultType();
        Intrinsics.checkExpressionValueIsNotNull(defaultType, "(specialCallableDescript\u2026ssDescriptor).defaultType");
        final SimpleType builtinContainerDefaultType = defaultType;
        for (ClassDescriptor superClassDescriptor = DescriptorUtils.getSuperClassDescriptor($this$hasRealKotlinSuperClassWithOverrideOf); superClassDescriptor != null; superClassDescriptor = DescriptorUtils.getSuperClassDescriptor(superClassDescriptor)) {
            if (!(superClassDescriptor instanceof JavaClassDescriptor)) {
                final boolean doesOverrideBuiltinDeclaration = TypeCheckingProcedure.findCorrespondingSupertype(superClassDescriptor.getDefaultType(), builtinContainerDefaultType) != null;
                if (doesOverrideBuiltinDeclaration) {
                    return !KotlinBuiltIns.isBuiltIn(superClassDescriptor);
                }
            }
        }
        return false;
    }
    
    public static final boolean isFromJava(@NotNull final CallableMemberDescriptor $this$isFromJava) {
        Intrinsics.checkParameterIsNotNull($this$isFromJava, "$this$isFromJava");
        final CallableMemberDescriptor descriptor = DescriptorUtilsKt.getPropertyIfAccessor($this$isFromJava);
        return descriptor.getContainingDeclaration() instanceof JavaClassDescriptor;
    }
    
    public static final boolean isFromJavaOrBuiltins(@NotNull final CallableMemberDescriptor $this$isFromJavaOrBuiltins) {
        Intrinsics.checkParameterIsNotNull($this$isFromJavaOrBuiltins, "$this$isFromJavaOrBuiltins");
        return isFromJava($this$isFromJavaOrBuiltins) || KotlinBuiltIns.isBuiltIn($this$isFromJavaOrBuiltins);
    }
}
