// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.load.java;

import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.typeUtil.TypeUtilsKt;
import java.util.Iterator;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.descriptors.SimpleFunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.load.kotlin.JvmType;
import kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor;
import kotlin.Pair;
import kotlin._Assertions;
import kotlin.reflect.jvm.internal.impl.load.java.descriptors.JavaMethodDescriptor;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.load.kotlin.MethodSignatureMappingKt;
import kotlin.reflect.jvm.internal.impl.load.java.descriptors.JavaClassDescriptor;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import org.jetbrains.annotations.NotNull;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor;
import kotlin.reflect.jvm.internal.impl.resolve.ExternalOverridabilityCondition;

public final class JavaIncompatibilityRulesOverridabilityCondition implements ExternalOverridabilityCondition
{
    public static final Companion Companion;
    
    @NotNull
    @Override
    public Result isOverridable(@NotNull final CallableDescriptor superDescriptor, @NotNull final CallableDescriptor subDescriptor, @Nullable final ClassDescriptor subClassDescriptor) {
        Intrinsics.checkParameterIsNotNull(superDescriptor, "superDescriptor");
        Intrinsics.checkParameterIsNotNull(subDescriptor, "subDescriptor");
        if (this.isIncompatibleInAccordanceWithBuiltInOverridabilityRules(superDescriptor, subDescriptor, subClassDescriptor)) {
            return Result.INCOMPATIBLE;
        }
        if (JavaIncompatibilityRulesOverridabilityCondition.Companion.doesJavaOverrideHaveIncompatibleValueParameterKinds(superDescriptor, subDescriptor)) {
            return Result.INCOMPATIBLE;
        }
        return Result.UNKNOWN;
    }
    
    private final boolean isIncompatibleInAccordanceWithBuiltInOverridabilityRules(final CallableDescriptor superDescriptor, final CallableDescriptor subDescriptor, final ClassDescriptor subClassDescriptor) {
        if (!(superDescriptor instanceof CallableMemberDescriptor) || !(subDescriptor instanceof FunctionDescriptor) || KotlinBuiltIns.isBuiltIn(subDescriptor)) {
            return false;
        }
        final BuiltinMethodsWithSpecialGenericSignature instance = BuiltinMethodsWithSpecialGenericSignature.INSTANCE;
        final Name name = subDescriptor.getName();
        Intrinsics.checkExpressionValueIsNotNull(name, "subDescriptor.name");
        if (!instance.getSameAsBuiltinMethodWithErasedValueParameters(name)) {
            final BuiltinMethodsWithDifferentJvmName instance2 = BuiltinMethodsWithDifferentJvmName.INSTANCE;
            final Name name2 = subDescriptor.getName();
            Intrinsics.checkExpressionValueIsNotNull(name2, "subDescriptor.name");
            if (!instance2.getSameAsRenamedInJvmBuiltin(name2)) {
                return false;
            }
        }
        final CallableMemberDescriptor overriddenBuiltin = SpecialBuiltinMembers.getOverriddenSpecialBuiltin(superDescriptor);
        final boolean hiddenToOvercomeSignatureClash = ((FunctionDescriptor)subDescriptor).isHiddenToOvercomeSignatureClash();
        CallableDescriptor callableDescriptor = superDescriptor;
        if (!(superDescriptor instanceof FunctionDescriptor)) {
            callableDescriptor = null;
        }
        final FunctionDescriptor functionDescriptor = (FunctionDescriptor)callableDescriptor;
        boolean b = false;
        Label_0129: {
            if (functionDescriptor != null) {
                if (hiddenToOvercomeSignatureClash == functionDescriptor.isHiddenToOvercomeSignatureClash()) {
                    b = false;
                    break Label_0129;
                }
            }
            b = true;
        }
        final boolean isOneOfDescriptorsHidden = b;
        if (isOneOfDescriptorsHidden && (overriddenBuiltin == null || !((FunctionDescriptor)subDescriptor).isHiddenToOvercomeSignatureClash())) {
            return true;
        }
        if (!(subClassDescriptor instanceof JavaClassDescriptor) || ((FunctionDescriptor)subDescriptor).getInitialSignatureDescriptor() != null) {
            return false;
        }
        if (overriddenBuiltin == null || SpecialBuiltinMembers.hasRealKotlinSuperClassWithOverrideOf(subClassDescriptor, overriddenBuiltin)) {
            return false;
        }
        if (overriddenBuiltin instanceof FunctionDescriptor && superDescriptor instanceof FunctionDescriptor && BuiltinMethodsWithSpecialGenericSignature.getOverriddenBuiltinFunctionWithErasedValueParametersInJava((FunctionDescriptor)overriddenBuiltin) != null) {
            final String computeJvmDescriptor$default = MethodSignatureMappingKt.computeJvmDescriptor$default((FunctionDescriptor)subDescriptor, false, false, 2, null);
            final FunctionDescriptor original = ((FunctionDescriptor)superDescriptor).getOriginal();
            Intrinsics.checkExpressionValueIsNotNull(original, "superDescriptor.original");
            if (Intrinsics.areEqual(computeJvmDescriptor$default, MethodSignatureMappingKt.computeJvmDescriptor$default(original, false, false, 2, null))) {
                return false;
            }
        }
        return true;
    }
    
    @NotNull
    @Override
    public Contract getContract() {
        return Contract.CONFLICTS_ONLY;
    }
    
    static {
        Companion = new Companion(null);
    }
    
    public static final class Companion
    {
        public final boolean doesJavaOverrideHaveIncompatibleValueParameterKinds(@NotNull final CallableDescriptor superDescriptor, @NotNull final CallableDescriptor subDescriptor) {
            Intrinsics.checkParameterIsNotNull(superDescriptor, "superDescriptor");
            Intrinsics.checkParameterIsNotNull(subDescriptor, "subDescriptor");
            if (!(subDescriptor instanceof JavaMethodDescriptor) || !(superDescriptor instanceof FunctionDescriptor)) {
                return false;
            }
            final boolean b = ((JavaMethodDescriptor)subDescriptor).getValueParameters().size() == superDescriptor.getValueParameters().size();
            if (_Assertions.ENABLED && !b) {
                final int n = 0;
                throw new AssertionError((Object)"External overridability condition with CONFLICTS_ONLY should not be run with different value parameters size");
            }
            final SimpleFunctionDescriptor original = ((JavaMethodDescriptor)subDescriptor).getOriginal();
            Intrinsics.checkExpressionValueIsNotNull(original, "subDescriptor.original");
            final List<ValueParameterDescriptor> valueParameters = original.getValueParameters();
            Intrinsics.checkExpressionValueIsNotNull(valueParameters, "subDescriptor.original.valueParameters");
            final Iterable<? extends T> $this$zip = (Iterable<? extends T>)valueParameters;
            final FunctionDescriptor original2 = ((FunctionDescriptor)superDescriptor).getOriginal();
            Intrinsics.checkExpressionValueIsNotNull(original2, "superDescriptor.original");
            final List<ValueParameterDescriptor> valueParameters2 = original2.getValueParameters();
            Intrinsics.checkExpressionValueIsNotNull(valueParameters2, "superDescriptor.original.valueParameters");
            for (final Pair pair : CollectionsKt___CollectionsKt.zip((Iterable<?>)$this$zip, (Iterable<?>)valueParameters2)) {
                final ValueParameterDescriptor subParameter = (ValueParameterDescriptor)pair.component1();
                final ValueParameterDescriptor superParameter = (ValueParameterDescriptor)pair.component2();
                final Companion companion = this;
                final FunctionDescriptor f = (FunctionDescriptor)subDescriptor;
                final ValueParameterDescriptor valueParameterDescriptor = subParameter;
                Intrinsics.checkExpressionValueIsNotNull(valueParameterDescriptor, "subParameter");
                final boolean isSubPrimitive = companion.mapValueParameterType(f, valueParameterDescriptor) instanceof JvmType.Primitive;
                final Companion companion2 = this;
                final FunctionDescriptor f2 = (FunctionDescriptor)superDescriptor;
                final ValueParameterDescriptor valueParameterDescriptor2 = superParameter;
                Intrinsics.checkExpressionValueIsNotNull(valueParameterDescriptor2, "superParameter");
                final boolean isSuperPrimitive = companion2.mapValueParameterType(f2, valueParameterDescriptor2) instanceof JvmType.Primitive;
                if (isSubPrimitive != isSuperPrimitive) {
                    return true;
                }
            }
            return false;
        }
        
        private final JvmType mapValueParameterType(final FunctionDescriptor f, final ValueParameterDescriptor valueParameterDescriptor) {
            JvmType jvmType;
            if (MethodSignatureMappingKt.forceSingleValueParameterBoxing(f) || this.isPrimitiveCompareTo(f)) {
                final KotlinType type = valueParameterDescriptor.getType();
                Intrinsics.checkExpressionValueIsNotNull(type, "valueParameterDescriptor.type");
                jvmType = MethodSignatureMappingKt.mapToJvmType(TypeUtilsKt.makeNullable(type));
            }
            else {
                final KotlinType type2 = valueParameterDescriptor.getType();
                Intrinsics.checkExpressionValueIsNotNull(type2, "valueParameterDescriptor.type");
                jvmType = MethodSignatureMappingKt.mapToJvmType(type2);
            }
            return jvmType;
        }
        
        private final boolean isPrimitiveCompareTo(final FunctionDescriptor f) {
            if (f.getValueParameters().size() != 1) {
                return false;
            }
            DeclarationDescriptor containingDeclaration;
            if (!((containingDeclaration = f.getContainingDeclaration()) instanceof ClassDescriptor)) {
                containingDeclaration = null;
            }
            final ClassDescriptor classDescriptor2 = (ClassDescriptor)containingDeclaration;
            if (classDescriptor2 == null) {
                return false;
            }
            final ClassDescriptor classDescriptor = classDescriptor2;
            final List<ValueParameterDescriptor> valueParameters = f.getValueParameters();
            Intrinsics.checkExpressionValueIsNotNull(valueParameters, "f.valueParameters");
            final Object single = CollectionsKt___CollectionsKt.single((List<?>)valueParameters);
            Intrinsics.checkExpressionValueIsNotNull(single, "f.valueParameters.single()");
            ClassifierDescriptor declarationDescriptor;
            if (!((declarationDescriptor = ((ValueParameterDescriptor)single).getType().getConstructor().getDeclarationDescriptor()) instanceof ClassDescriptor)) {
                declarationDescriptor = null;
            }
            final ClassDescriptor classDescriptor3 = (ClassDescriptor)declarationDescriptor;
            if (classDescriptor3 != null) {
                final ClassDescriptor parameterClass = classDescriptor3;
                return KotlinBuiltIns.isPrimitiveClass(classDescriptor) && Intrinsics.areEqual(DescriptorUtilsKt.getFqNameSafe(classDescriptor), DescriptorUtilsKt.getFqNameSafe(parameterClass));
            }
            return false;
        }
        
        private Companion() {
        }
    }
}
