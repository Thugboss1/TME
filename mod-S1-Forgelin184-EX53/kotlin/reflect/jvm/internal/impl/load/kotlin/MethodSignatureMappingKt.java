// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.load.kotlin;

import kotlin.jvm.functions.Function3;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.FqNameUnsafe;
import kotlin.reflect.jvm.internal.impl.resolve.jvm.JvmClassName;
import kotlin.reflect.jvm.internal.impl.builtins.jvm.JavaToKotlinClassMap;
import org.jetbrains.annotations.Nullable;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.descriptors.SimpleFunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.resolve.DescriptorUtils;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.load.java.BuiltinMethodsWithSpecialGenericSignature;
import kotlin.reflect.jvm.internal.impl.resolve.jvm.JvmPrimitiveType;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.load.java.SpecialBuiltinMembers;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import java.util.Iterator;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ConstructorDescriptor;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;

public final class MethodSignatureMappingKt
{
    @NotNull
    public static final String computeJvmDescriptor(@NotNull final FunctionDescriptor $this$computeJvmDescriptor, final boolean withReturnType, final boolean withName) {
        Intrinsics.checkParameterIsNotNull($this$computeJvmDescriptor, "$this$computeJvmDescriptor");
        final StringBuilder $this$buildString;
        final StringBuilder sb = $this$buildString = new StringBuilder();
        final int n = 0;
        if (withName) {
            final StringBuilder sb2 = $this$buildString;
            String string;
            if ($this$computeJvmDescriptor instanceof ConstructorDescriptor) {
                string = "<init>";
            }
            else {
                Intrinsics.checkExpressionValueIsNotNull(string = $this$computeJvmDescriptor.getName().asString(), "name.asString()");
            }
            sb2.append(string);
        }
        $this$buildString.append("(");
        for (final ValueParameterDescriptor parameter : $this$computeJvmDescriptor.getValueParameters()) {
            final StringBuilder $this$appendErasedType = $this$buildString;
            final ValueParameterDescriptor value = parameter;
            Intrinsics.checkExpressionValueIsNotNull(value, "parameter");
            final KotlinType type = value.getType();
            Intrinsics.checkExpressionValueIsNotNull(type, "parameter.type");
            appendErasedType($this$appendErasedType, type);
        }
        $this$buildString.append(")");
        if (withReturnType) {
            if (TypeSignatureMappingKt.hasVoidReturnType($this$computeJvmDescriptor)) {
                $this$buildString.append("V");
            }
            else {
                final StringBuilder $this$appendErasedType2 = $this$buildString;
                final KotlinType returnType = $this$computeJvmDescriptor.getReturnType();
                if (returnType == null) {
                    Intrinsics.throwNpe();
                }
                Intrinsics.checkExpressionValueIsNotNull(returnType, "returnType!!");
                appendErasedType($this$appendErasedType2, returnType);
            }
        }
        final String string2 = sb.toString();
        Intrinsics.checkExpressionValueIsNotNull(string2, "StringBuilder().apply(builderAction).toString()");
        return string2;
    }
    
    public static /* synthetic */ String computeJvmDescriptor$default(final FunctionDescriptor $this$computeJvmDescriptor, boolean withReturnType, boolean withName, final int n, final Object o) {
        if ((n & 0x1) != 0x0) {
            withReturnType = true;
        }
        if ((n & 0x2) != 0x0) {
            withName = true;
        }
        return computeJvmDescriptor($this$computeJvmDescriptor, withReturnType, withName);
    }
    
    public static final boolean forceSingleValueParameterBoxing(@NotNull final CallableDescriptor f) {
        Intrinsics.checkParameterIsNotNull(f, "f");
        if (!(f instanceof FunctionDescriptor)) {
            return false;
        }
        if (f.getValueParameters().size() != 1 || SpecialBuiltinMembers.isFromJavaOrBuiltins((CallableMemberDescriptor)f) || (Intrinsics.areEqual(f.getName().asString(), "remove") ^ true)) {
            return false;
        }
        final FunctionDescriptor original = ((FunctionDescriptor)f).getOriginal();
        Intrinsics.checkExpressionValueIsNotNull(original, "f.original");
        final List<ValueParameterDescriptor> valueParameters = original.getValueParameters();
        Intrinsics.checkExpressionValueIsNotNull(valueParameters, "f.original.valueParameters");
        final Object single = CollectionsKt___CollectionsKt.single((List<?>)valueParameters);
        Intrinsics.checkExpressionValueIsNotNull(single, "f.original.valueParameters.single()");
        final KotlinType type = ((ValueParameterDescriptor)single).getType();
        Intrinsics.checkExpressionValueIsNotNull(type, "f.original.valueParameters.single().type");
        JvmType mapToJvmType;
        if (!((mapToJvmType = mapToJvmType(type)) instanceof JvmType.Primitive)) {
            mapToJvmType = null;
        }
        final JvmType.Primitive primitive = (JvmType.Primitive)mapToJvmType;
        if (((primitive != null) ? primitive.getJvmPrimitiveType() : null) != JvmPrimitiveType.INT) {
            return false;
        }
        final FunctionDescriptor overriddenBuiltinFunctionWithErasedValueParametersInJava = BuiltinMethodsWithSpecialGenericSignature.getOverriddenBuiltinFunctionWithErasedValueParametersInJava((FunctionDescriptor)f);
        if (overriddenBuiltinFunctionWithErasedValueParametersInJava != null) {
            final FunctionDescriptor overridden = overriddenBuiltinFunctionWithErasedValueParametersInJava;
            final FunctionDescriptor original2 = overridden.getOriginal();
            Intrinsics.checkExpressionValueIsNotNull(original2, "overridden.original");
            final List<ValueParameterDescriptor> valueParameters2 = original2.getValueParameters();
            Intrinsics.checkExpressionValueIsNotNull(valueParameters2, "overridden.original.valueParameters");
            final Object single2 = CollectionsKt___CollectionsKt.single((List<?>)valueParameters2);
            Intrinsics.checkExpressionValueIsNotNull(single2, "overridden.original.valueParameters.single()");
            final KotlinType type2 = ((ValueParameterDescriptor)single2).getType();
            Intrinsics.checkExpressionValueIsNotNull(type2, "overridden.original.valueParameters.single().type");
            final JvmType overriddenParameterType = mapToJvmType(type2);
            final DeclarationDescriptor containingDeclaration = overridden.getContainingDeclaration();
            Intrinsics.checkExpressionValueIsNotNull(containingDeclaration, "overridden.containingDeclaration");
            return Intrinsics.areEqual(DescriptorUtilsKt.getFqNameUnsafe(containingDeclaration), KotlinBuiltIns.FQ_NAMES.mutableCollection.toUnsafe()) && overriddenParameterType instanceof JvmType.Object && Intrinsics.areEqual(((JvmType.Object)overriddenParameterType).getInternalName(), "java/lang/Object");
        }
        return false;
    }
    
    @Nullable
    public static final String computeJvmSignature(@NotNull final CallableDescriptor $this$computeJvmSignature) {
        Intrinsics.checkParameterIsNotNull($this$computeJvmSignature, "$this$computeJvmSignature");
        final int $i$f$signatures = 0;
        final SignatureBuildingComponents $this$signatures = SignatureBuildingComponents.INSTANCE;
        final int n = 0;
        if (DescriptorUtils.isLocal($this$computeJvmSignature)) {
            return null;
        }
        DeclarationDescriptor containingDeclaration;
        if (!((containingDeclaration = $this$computeJvmSignature.getContainingDeclaration()) instanceof ClassDescriptor)) {
            containingDeclaration = null;
        }
        final ClassDescriptor classDescriptor2 = (ClassDescriptor)containingDeclaration;
        if (classDescriptor2 == null) {
            return null;
        }
        final ClassDescriptor classDescriptor = classDescriptor2;
        final Name name = classDescriptor.getName();
        Intrinsics.checkExpressionValueIsNotNull(name, "classDescriptor.name");
        if (name.isSpecial()) {
            return null;
        }
        final SignatureBuildingComponents signatureBuildingComponents = $this$signatures;
        final ClassDescriptor classDescriptor3 = classDescriptor;
        CallableDescriptor original;
        if (!((original = $this$computeJvmSignature.getOriginal()) instanceof SimpleFunctionDescriptor)) {
            original = null;
        }
        final SimpleFunctionDescriptor simpleFunctionDescriptor = (SimpleFunctionDescriptor)original;
        if (simpleFunctionDescriptor != null) {
            return signatureBuildingComponents.signature(classDescriptor3, computeJvmDescriptor$default(simpleFunctionDescriptor, false, false, 3, null));
        }
        return null;
    }
    
    @NotNull
    public static final String getInternalName(@NotNull final ClassDescriptor $this$internalName) {
        Intrinsics.checkParameterIsNotNull($this$internalName, "$this$internalName");
        final JavaToKotlinClassMap instance = JavaToKotlinClassMap.INSTANCE;
        final FqNameUnsafe unsafe = DescriptorUtilsKt.getFqNameSafe($this$internalName).toUnsafe();
        Intrinsics.checkExpressionValueIsNotNull(unsafe, "fqNameSafe.toUnsafe()");
        final ClassId mapKotlinToJava = instance.mapKotlinToJava(unsafe);
        if (mapKotlinToJava != null) {
            final ClassId it = mapKotlinToJava;
            final int n = 0;
            final JvmClassName byClassId = JvmClassName.byClassId(it);
            Intrinsics.checkExpressionValueIsNotNull(byClassId, "JvmClassName.byClassId(it)");
            final String internalName = byClassId.getInternalName();
            Intrinsics.checkExpressionValueIsNotNull(internalName, "JvmClassName.byClassId(it).internalName");
            return internalName;
        }
        return TypeSignatureMappingKt.computeInternalName$default($this$internalName, null, false, 2, null);
    }
    
    private static final void appendErasedType(@NotNull final StringBuilder $this$appendErasedType, final KotlinType type) {
        $this$appendErasedType.append(mapToJvmType(type));
    }
    
    @NotNull
    public static final JvmType mapToJvmType(@NotNull final KotlinType $this$mapToJvmType) {
        Intrinsics.checkParameterIsNotNull($this$mapToJvmType, "$this$mapToJvmType");
        return (JvmType)TypeSignatureMappingKt.mapType$default($this$mapToJvmType, JvmTypeFactoryImpl.INSTANCE, TypeMappingMode.DEFAULT, TypeMappingConfigurationImpl.INSTANCE, null, null, false, 32, null);
    }
}
