// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.load.kotlin;

import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentDescriptor;
import kotlin.reflect.jvm.internal.impl.name.SpecialNames;
import kotlin.reflect.jvm.internal.impl.resolve.InlineClassesUtilsKt;
import kotlin.reflect.jvm.internal.impl.types.KotlinTypeKt;
import java.util.HashSet;
import java.util.Iterator;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.builtins.PrimitiveType;
import kotlin.reflect.jvm.internal.impl.resolve.jvm.JvmClassName;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.builtins.jvm.JavaToKotlinClassMap;
import kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.TypeEnhancementKt;
import kotlin.reflect.jvm.internal.impl.resolve.jvm.JvmPrimitiveType;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyGetterDescriptor;
import kotlin.reflect.jvm.internal.impl.types.TypeUtils;
import kotlin.reflect.jvm.internal.impl.descriptors.ConstructorDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.types.TypeConstructor;
import kotlin.reflect.jvm.internal.impl.utils.FunctionsKt;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassKind;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import kotlin.reflect.jvm.internal.impl.types.TypeProjection;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.TypeCastException;
import kotlin.reflect.jvm.internal.impl.types.ErrorUtils;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.types.typeUtil.TypeUtilsKt;
import java.util.Collection;
import kotlin.reflect.jvm.internal.impl.types.IntersectionTypeConstructor;
import kotlin.reflect.jvm.internal.impl.builtins.SuspendFunctionTypesKt;
import kotlin.reflect.jvm.internal.impl.builtins.FunctionTypesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import org.jetbrains.annotations.Nullable;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import org.jetbrains.annotations.NotNull;

public final class TypeSignatureMappingKt
{
    private static final <T> T boxTypeIfNeeded(@NotNull final JvmTypeFactory<T> $this$boxTypeIfNeeded, final T possiblyPrimitiveType, final boolean needBoxedType) {
        return needBoxedType ? $this$boxTypeIfNeeded.boxType(possiblyPrimitiveType) : possiblyPrimitiveType;
    }
    
    @NotNull
    public static final <T> T mapType(@NotNull final KotlinType kotlinType, @NotNull final JvmTypeFactory<T> factory, @NotNull final TypeMappingMode mode, @NotNull final TypeMappingConfiguration<? extends T> typeMappingConfiguration, @Nullable final JvmDescriptorTypeWriter<T> descriptorTypeWriter, @NotNull final Function3<? super KotlinType, ? super T, ? super TypeMappingMode, Unit> writeGenericType, final boolean isIrBackend) {
        Intrinsics.checkParameterIsNotNull(kotlinType, "kotlinType");
        Intrinsics.checkParameterIsNotNull(factory, "factory");
        Intrinsics.checkParameterIsNotNull(mode, "mode");
        Intrinsics.checkParameterIsNotNull(typeMappingConfiguration, "typeMappingConfiguration");
        Intrinsics.checkParameterIsNotNull(writeGenericType, "writeGenericType");
        final KotlinType preprocessType = typeMappingConfiguration.preprocessType(kotlinType);
        if (preprocessType != null) {
            final KotlinType newType = preprocessType;
            final int n = 0;
            return (T)mapType(newType, (JvmTypeFactory<Object>)factory, mode, typeMappingConfiguration, descriptorTypeWriter, (Function3<? super KotlinType, ? super Object, ? super TypeMappingMode, Unit>)writeGenericType, isIrBackend);
        }
        if (FunctionTypesKt.isSuspendFunctionType(kotlinType)) {
            return (T)mapType(SuspendFunctionTypesKt.transformSuspendFunctionToRuntimeFunctionType(kotlinType, typeMappingConfiguration.releaseCoroutines()), (JvmTypeFactory<Object>)factory, mode, typeMappingConfiguration, descriptorTypeWriter, (Function3<? super KotlinType, ? super Object, ? super TypeMappingMode, Unit>)writeGenericType, isIrBackend);
        }
        final T mapBuiltInType = mapBuiltInType(kotlinType, factory, mode);
        if (mapBuiltInType != null) {
            final Object builtInType = mapBuiltInType;
            final int n2 = 0;
            final Object jvmType = boxTypeIfNeeded((JvmTypeFactory<Object>)factory, builtInType, mode.getNeedPrimitiveBoxing());
            writeGenericType.invoke(kotlinType, jvmType, mode);
            return (T)jvmType;
        }
        final TypeConstructor constructor = kotlinType.getConstructor();
        if (constructor instanceof IntersectionTypeConstructor) {
            final KotlinType commonSupertype = typeMappingConfiguration.commonSupertype(((IntersectionTypeConstructor)constructor).getSupertypes());
            return (T)mapType(TypeUtilsKt.replaceArgumentsWithStarProjections(commonSupertype), (JvmTypeFactory<Object>)factory, mode, typeMappingConfiguration, descriptorTypeWriter, (Function3<? super KotlinType, ? super Object, ? super TypeMappingMode, Unit>)writeGenericType, isIrBackend);
        }
        final ClassifierDescriptor declarationDescriptor = constructor.getDeclarationDescriptor();
        if (declarationDescriptor == null) {
            throw new UnsupportedOperationException("no descriptor for type constructor of " + kotlinType);
        }
        Intrinsics.checkExpressionValueIsNotNull(declarationDescriptor, "constructor.declarationD\u2026structor of $kotlinType\")");
        final ClassifierDescriptor descriptor = declarationDescriptor;
        if (ErrorUtils.isError(descriptor)) {
            final Object jvmType2 = factory.createObjectType("error/NonExistentClass");
            final ClassifierDescriptor classifierDescriptor = descriptor;
            if (classifierDescriptor == null) {
                throw new TypeCastException("null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
            }
            typeMappingConfiguration.processErrorType(kotlinType, (ClassDescriptor)classifierDescriptor);
            if (descriptorTypeWriter != null) {
                descriptorTypeWriter.writeClass(jvmType2);
            }
            return (T)jvmType2;
        }
        else if (descriptor instanceof ClassDescriptor && KotlinBuiltIns.isArray(kotlinType)) {
            if (kotlinType.getArguments().size() != 1) {
                throw new UnsupportedOperationException("arrays must have one type argument");
            }
            final TypeProjection memberProjection = kotlinType.getArguments().get(0);
            final KotlinType type2 = memberProjection.getType();
            Intrinsics.checkExpressionValueIsNotNull(type2, "memberProjection.type");
            final KotlinType memberType = type2;
            Object arrayElementType = null;
            if (memberProjection.getProjectionKind() == Variance.IN_VARIANCE) {
                arrayElementType = factory.createObjectType("java/lang/Object");
                if (descriptorTypeWriter != null) {
                    final JvmDescriptorTypeWriter $this$apply = descriptorTypeWriter;
                    final int n3 = 0;
                    $this$apply.writeArrayType();
                    $this$apply.writeClass(arrayElementType);
                    $this$apply.writeArrayEnd();
                }
            }
            else {
                if (descriptorTypeWriter != null) {
                    descriptorTypeWriter.writeArrayType();
                }
                final KotlinType kotlinType2 = memberType;
                final Variance projectionKind = memberProjection.getProjectionKind();
                Intrinsics.checkExpressionValueIsNotNull(projectionKind, "memberProjection.projectionKind");
                arrayElementType = mapType(kotlinType2, (JvmTypeFactory<Object>)factory, mode.toGenericArgumentMode(projectionKind), typeMappingConfiguration, descriptorTypeWriter, (Function3<? super KotlinType, ? super Object, ? super TypeMappingMode, Unit>)writeGenericType, isIrBackend);
                if (descriptorTypeWriter != null) {
                    descriptorTypeWriter.writeArrayEnd();
                }
            }
            return factory.createFromString("[" + factory.toString(arrayElementType));
        }
        else {
            if (descriptor instanceof ClassDescriptor) {
                if (((ClassDescriptor)descriptor).isInline() && !mode.getNeedInlineClassWrapping()) {
                    final KotlinType expandedType = computeExpandedTypeForInlineClass(kotlinType);
                    if (expandedType != null) {
                        return (T)mapType(expandedType, (JvmTypeFactory<Object>)factory, mode.wrapInlineClassesMode(), typeMappingConfiguration, descriptorTypeWriter, (Function3<? super KotlinType, ? super Object, ? super TypeMappingMode, Unit>)writeGenericType, isIrBackend);
                    }
                }
                Object o;
                if (mode.isForAnnotationParameter() && KotlinBuiltIns.isKClass((ClassDescriptor)descriptor)) {
                    o = factory.getJavaLangClassType();
                }
                else {
                    final ClassDescriptor original = ((ClassDescriptor)descriptor).getOriginal();
                    Intrinsics.checkExpressionValueIsNotNull(original, "descriptor.original");
                    if ((o = typeMappingConfiguration.getPredefinedTypeForClass(original)) == null) {
                        final int n4 = 0;
                        ClassDescriptor classDescriptor;
                        if (((ClassDescriptor)descriptor).getKind() == ClassKind.ENUM_ENTRY) {
                            final DeclarationDescriptor containingDeclaration = ((ClassDescriptor)descriptor).getContainingDeclaration();
                            if (containingDeclaration == null) {
                                throw new TypeCastException("null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
                            }
                            classDescriptor = (ClassDescriptor)containingDeclaration;
                        }
                        else {
                            classDescriptor = (ClassDescriptor)descriptor;
                        }
                        final ClassDescriptor enumClassIfEnumEntry = classDescriptor;
                        final ClassDescriptor original2 = enumClassIfEnumEntry.getOriginal();
                        Intrinsics.checkExpressionValueIsNotNull(original2, "enumClassIfEnumEntry.original");
                        o = factory.createObjectType(computeInternalName(original2, typeMappingConfiguration, isIrBackend));
                    }
                }
                final Object jvmType2 = o;
                writeGenericType.invoke(kotlinType, jvmType2, mode);
                return (T)jvmType2;
            }
            if (descriptor instanceof TypeParameterDescriptor) {
                final Object type = mapType(TypeUtilsKt.getRepresentativeUpperBound((TypeParameterDescriptor)descriptor), (JvmTypeFactory<Object>)factory, mode, typeMappingConfiguration, null, FunctionsKt.getDO_NOTHING_3(), isIrBackend);
                if (descriptorTypeWriter != null) {
                    final Name name = descriptor.getName();
                    Intrinsics.checkExpressionValueIsNotNull(name, "descriptor.getName()");
                    descriptorTypeWriter.writeTypeVariable(name, type);
                }
                return (T)type;
            }
            throw new UnsupportedOperationException("Unknown type " + kotlinType);
        }
    }
    
    public static final boolean hasVoidReturnType(@NotNull final CallableDescriptor descriptor) {
        Intrinsics.checkParameterIsNotNull(descriptor, "descriptor");
        if (descriptor instanceof ConstructorDescriptor) {
            return true;
        }
        final KotlinType returnType = descriptor.getReturnType();
        if (returnType == null) {
            Intrinsics.throwNpe();
        }
        if (KotlinBuiltIns.isUnit(returnType)) {
            final KotlinType returnType2 = descriptor.getReturnType();
            if (returnType2 == null) {
                Intrinsics.throwNpe();
            }
            if (!TypeUtils.isNullableType(returnType2) && !(descriptor instanceof PropertyGetterDescriptor)) {
                return true;
            }
        }
        return false;
    }
    
    private static final <T> T mapBuiltInType(final KotlinType type, final JvmTypeFactory<T> typeFactory, final TypeMappingMode mode) {
        ClassifierDescriptor declarationDescriptor;
        if (!((declarationDescriptor = type.getConstructor().getDeclarationDescriptor()) instanceof ClassDescriptor)) {
            declarationDescriptor = null;
        }
        final ClassDescriptor classDescriptor = (ClassDescriptor)declarationDescriptor;
        if (classDescriptor == null) {
            return null;
        }
        final ClassDescriptor descriptor = classDescriptor;
        final PrimitiveType primitiveType = KotlinBuiltIns.getPrimitiveType(descriptor);
        if (primitiveType != null) {
            final JvmPrimitiveType value = JvmPrimitiveType.get(primitiveType);
            Intrinsics.checkExpressionValueIsNotNull(value, "JvmPrimitiveType.get(primitiveType)");
            final String desc = value.getDesc();
            Intrinsics.checkExpressionValueIsNotNull(desc, "JvmPrimitiveType.get(primitiveType).desc");
            final Object jvmType = typeFactory.createFromString(desc);
            final boolean isNullableInJava = TypeUtils.isNullableType(type) || TypeEnhancementKt.hasEnhancedNullability(type);
            return boxTypeIfNeeded(typeFactory, (T)jvmType, isNullableInJava);
        }
        final PrimitiveType arrayElementType = KotlinBuiltIns.getPrimitiveArrayType(descriptor);
        if (arrayElementType != null) {
            final StringBuilder append = new StringBuilder().append("[");
            final JvmPrimitiveType value2 = JvmPrimitiveType.get(arrayElementType);
            Intrinsics.checkExpressionValueIsNotNull(value2, "JvmPrimitiveType.get(arrayElementType)");
            return typeFactory.createFromString(append.append(value2.getDesc()).toString());
        }
        if (KotlinBuiltIns.isUnderKotlinPackage(descriptor)) {
            final ClassId classId = JavaToKotlinClassMap.INSTANCE.mapKotlinToJava(DescriptorUtilsKt.getFqNameUnsafe(descriptor));
            if (classId != null) {
                if (!mode.getKotlinCollectionsToJavaCollections()) {
                    final Iterable $this$any$iv = JavaToKotlinClassMap.INSTANCE.getMutabilityMappings();
                    final int $i$f$any = 0;
                    boolean b = false;
                    Label_0292: {
                        if ($this$any$iv instanceof Collection && ((Collection)$this$any$iv).isEmpty()) {
                            b = false;
                        }
                        else {
                            for (final Object element$iv : $this$any$iv) {
                                final JavaToKotlinClassMap.PlatformMutabilityMapping it = (JavaToKotlinClassMap.PlatformMutabilityMapping)element$iv;
                                final int n = 0;
                                if (Intrinsics.areEqual(it.getJavaClass(), classId)) {
                                    b = true;
                                    break Label_0292;
                                }
                            }
                            b = false;
                        }
                    }
                    if (b) {
                        return null;
                    }
                }
                final JvmClassName byClassId = JvmClassName.byClassId(classId);
                Intrinsics.checkExpressionValueIsNotNull(byClassId, "JvmClassName.byClassId(classId)");
                final String internalName = byClassId.getInternalName();
                Intrinsics.checkExpressionValueIsNotNull(internalName, "JvmClassName.byClassId(classId).internalName");
                return typeFactory.createObjectType(internalName);
            }
        }
        return null;
    }
    
    @Nullable
    public static final KotlinType computeExpandedTypeForInlineClass(@NotNull final KotlinType inlineClassType) {
        Intrinsics.checkParameterIsNotNull(inlineClassType, "inlineClassType");
        return computeExpandedTypeInner(inlineClassType, new HashSet<ClassifierDescriptor>());
    }
    
    @Nullable
    public static final KotlinType computeExpandedTypeInner(@NotNull final KotlinType kotlinType, @NotNull final HashSet<ClassifierDescriptor> visitedClassifiers) {
        Intrinsics.checkParameterIsNotNull(kotlinType, "kotlinType");
        Intrinsics.checkParameterIsNotNull(visitedClassifiers, "visitedClassifiers");
        final ClassifierDescriptor declarationDescriptor = kotlinType.getConstructor().getDeclarationDescriptor();
        if (declarationDescriptor == null) {
            throw new AssertionError((Object)("Type with a declaration expected: " + kotlinType));
        }
        Intrinsics.checkExpressionValueIsNotNull(declarationDescriptor, "kotlinType.constructor.d\u2026n expected: $kotlinType\")");
        final ClassifierDescriptor classifier = declarationDescriptor;
        if (!visitedClassifiers.add(classifier)) {
            return null;
        }
        KotlinType kotlinType2;
        if (classifier instanceof TypeParameterDescriptor) {
            final KotlinType computeExpandedTypeInner = computeExpandedTypeInner(TypeUtilsKt.getRepresentativeUpperBound((TypeParameterDescriptor)classifier), visitedClassifiers);
            if (computeExpandedTypeInner != null) {
                final KotlinType expandedUpperBound = computeExpandedTypeInner;
                final int n = 0;
                kotlinType2 = ((KotlinTypeKt.isNullable(expandedUpperBound) || !kotlinType.isMarkedNullable()) ? expandedUpperBound : TypeUtilsKt.makeNullable(expandedUpperBound));
            }
            else {
                kotlinType2 = null;
            }
        }
        else if (classifier instanceof ClassDescriptor && ((ClassDescriptor)classifier).isInline()) {
            final KotlinType substitutedUnderlyingType = InlineClassesUtilsKt.substitutedUnderlyingType(kotlinType);
            if (substitutedUnderlyingType == null) {
                return null;
            }
            final KotlinType underlyingType = substitutedUnderlyingType;
            final KotlinType computeExpandedTypeInner2 = computeExpandedTypeInner(underlyingType, visitedClassifiers);
            if (computeExpandedTypeInner2 == null) {
                return null;
            }
            final KotlinType expandedUnderlyingType = computeExpandedTypeInner2;
            kotlinType2 = (KotlinTypeKt.isNullable(kotlinType) ? (KotlinTypeKt.isNullable(expandedUnderlyingType) ? kotlinType : (KotlinBuiltIns.isPrimitiveType(expandedUnderlyingType) ? kotlinType : TypeUtilsKt.makeNullable(expandedUnderlyingType))) : expandedUnderlyingType);
        }
        else {
            kotlinType2 = kotlinType;
        }
        return kotlinType2;
    }
    
    @NotNull
    public static final String computeInternalName(@NotNull final ClassDescriptor klass, @NotNull final TypeMappingConfiguration<?> typeMappingConfiguration, final boolean isIrBackend) {
        Intrinsics.checkParameterIsNotNull(klass, "klass");
        Intrinsics.checkParameterIsNotNull(typeMappingConfiguration, "typeMappingConfiguration");
        final DeclarationDescriptor container = isIrBackend ? getContainer(klass.getContainingDeclaration()) : klass.getContainingDeclaration();
        final Name safeIdentifier = SpecialNames.safeIdentifier(klass.getName());
        Intrinsics.checkExpressionValueIsNotNull(safeIdentifier, "SpecialNames.safeIdentifier(klass.name)");
        final String identifier = safeIdentifier.getIdentifier();
        Intrinsics.checkExpressionValueIsNotNull(identifier, "SpecialNames.safeIdentifier(klass.name).identifier");
        final String name = identifier;
        if (container instanceof PackageFragmentDescriptor) {
            final FqName fqName = ((PackageFragmentDescriptor)container).getFqName();
            String string;
            if (fqName.isRoot()) {
                string = name;
            }
            else {
                final StringBuilder sb = new StringBuilder();
                final String string2 = fqName.asString();
                Intrinsics.checkExpressionValueIsNotNull(string2, "fqName.asString()");
                string = sb.append(StringsKt__StringsJVMKt.replace$default(string2, '.', '/', false, 4, null)).append('/').append(name).toString();
            }
            return string;
        }
        DeclarationDescriptor declarationDescriptor;
        if (!((declarationDescriptor = container) instanceof ClassDescriptor)) {
            declarationDescriptor = null;
        }
        final ClassDescriptor classDescriptor = (ClassDescriptor)declarationDescriptor;
        if (classDescriptor != null) {
            final ClassDescriptor containerClass = classDescriptor;
            String s;
            if ((s = typeMappingConfiguration.getPredefinedInternalNameForClass(containerClass)) == null) {
                s = computeInternalName(containerClass, typeMappingConfiguration, isIrBackend);
            }
            final String containerInternalName = s;
            return containerInternalName + '$' + name;
        }
        throw new IllegalArgumentException("Unexpected container: " + container + " for " + klass);
    }
    
    private static final DeclarationDescriptor getContainer(final DeclarationDescriptor container) {
        DeclarationDescriptor declarationDescriptor = container;
        if (!(container instanceof ClassDescriptor)) {
            declarationDescriptor = null;
        }
        final ClassDescriptor classDescriptor = (ClassDescriptor)declarationDescriptor;
        DeclarationDescriptor declarationDescriptor2;
        DeclarationDescriptor container2;
        if (classDescriptor != null) {
            container2 = (declarationDescriptor2 = classDescriptor);
        }
        else {
            DeclarationDescriptor declarationDescriptor3 = container;
            if (!(container instanceof PackageFragmentDescriptor)) {
                declarationDescriptor3 = null;
            }
            container2 = (declarationDescriptor2 = declarationDescriptor3);
        }
        if (declarationDescriptor2 == null) {
            if (container != null) {
                final DeclarationDescriptor it = container;
                final int n = 0;
                container2 = getContainer(it.getContainingDeclaration());
            }
            else {
                container2 = null;
            }
        }
        return container2;
    }
}
