// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal;

import kotlin.reflect.jvm.internal.impl.resolve.jvm.JvmPrimitiveType;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.builtins.PrimitiveType;
import kotlin.reflect.jvm.internal.impl.builtins.jvm.JavaToKotlinClassMap;
import kotlin.reflect.jvm.internal.structure.ReflectClassUtilKt;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import kotlin.reflect.jvm.internal.impl.load.java.JvmAbi;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.load.java.SpecialBuiltinMembers;
import kotlin.reflect.jvm.internal.impl.load.kotlin.MethodSignatureMappingKt;
import kotlin.reflect.jvm.internal.impl.builtins.jvm.CloneableClassScope;
import kotlin.reflect.jvm.internal.impl.resolve.DescriptorFactory;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyGetterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertySetterDescriptor;
import kotlin.reflect.jvm.internal.structure.ReflectJavaField;
import kotlin.reflect.jvm.internal.impl.load.java.descriptors.JavaPropertyDescriptor;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.ProtoBufUtilKt;
import kotlin.reflect.jvm.internal.impl.metadata.jvm.JvmProtoBuf;
import kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedPropertyDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor;
import java.lang.reflect.Method;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaElement;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization.JvmMemberSignature;
import kotlin.reflect.jvm.internal.impl.protobuf.MessageLite;
import kotlin.reflect.jvm.internal.structure.ReflectJavaClass;
import kotlin.reflect.jvm.internal.structure.ReflectJavaConstructor;
import kotlin.reflect.jvm.internal.impl.load.java.descriptors.JavaClassConstructorDescriptor;
import kotlin.reflect.jvm.internal.structure.ReflectJavaMethod;
import kotlin.reflect.jvm.internal.impl.load.java.sources.JavaSourceElement;
import kotlin.reflect.jvm.internal.impl.load.java.descriptors.JavaMethodDescriptor;
import kotlin.reflect.jvm.internal.impl.resolve.InlineClassesUtilsKt;
import kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization.JvmProtoBufUtil;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedCallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.resolve.DescriptorUtils;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.Metadata;

@Metadata(mv = { 1, 1, 15 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c0\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0002J\u0012\u0010\u000e\u001a\u00020\u00042\n\u0010\u000f\u001a\u0006\u0012\u0002\b\u00030\u0007J\u0010\u0010\u0010\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\rH\u0002J\u0010\u0010\u0012\u001a\u00020\u00132\u0006\u0010\f\u001a\u00020\u0014H\u0002J\u000e\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0018J\u000e\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\rR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\u0005\u001a\u0004\u0018\u00010\u0006*\u0006\u0012\u0002\b\u00030\u00078BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\t¨\u0006\u001c" }, d2 = { "Lkotlin/reflect/jvm/internal/RuntimeTypeMapper;", "", "()V", "JAVA_LANG_VOID", "Lkotlin/reflect/jvm/internal/impl/name/ClassId;", "primitiveType", "Lkotlin/reflect/jvm/internal/impl/builtins/PrimitiveType;", "Ljava/lang/Class;", "getPrimitiveType", "(Ljava/lang/Class;)Lorg/jetbrains/kotlin/builtins/PrimitiveType;", "isKnownBuiltInFunction", "", "descriptor", "Lkotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor;", "mapJvmClassToKotlinClassId", "klass", "mapJvmFunctionSignature", "Lkotlin/reflect/jvm/internal/JvmFunctionSignature$KotlinFunction;", "mapName", "", "Lkotlin/reflect/jvm/internal/impl/descriptors/CallableMemberDescriptor;", "mapPropertySignature", "Lkotlin/reflect/jvm/internal/JvmPropertySignature;", "possiblyOverriddenProperty", "Lkotlin/reflect/jvm/internal/impl/descriptors/PropertyDescriptor;", "mapSignature", "Lkotlin/reflect/jvm/internal/JvmFunctionSignature;", "possiblySubstitutedFunction", "kotlin-reflection" })
public final class RuntimeTypeMapper
{
    private static final ClassId JAVA_LANG_VOID;
    public static final RuntimeTypeMapper INSTANCE;
    
    @NotNull
    public final JvmFunctionSignature mapSignature(@NotNull final FunctionDescriptor possiblySubstitutedFunction) {
        Intrinsics.checkParameterIsNotNull(possiblySubstitutedFunction, "possiblySubstitutedFunction");
        final FunctionDescriptor unwrapFakeOverride = DescriptorUtils.unwrapFakeOverride(possiblySubstitutedFunction);
        Intrinsics.checkExpressionValueIsNotNull(unwrapFakeOverride, "DescriptorUtils.unwrapFa\u2026siblySubstitutedFunction)");
        final FunctionDescriptor original = unwrapFakeOverride.getOriginal();
        Intrinsics.checkExpressionValueIsNotNull(original, "DescriptorUtils.unwrapFa\u2026titutedFunction).original");
        final FunctionDescriptor functionDescriptor;
        final FunctionDescriptor function = functionDescriptor = original;
        if (functionDescriptor instanceof DeserializedCallableMemberDescriptor) {
            final MessageLite proto = ((DeserializedCallableMemberDescriptor)function).getProto();
            if (proto instanceof ProtoBuf.Function) {
                final JvmMemberSignature.Method jvmMethodSignature = JvmProtoBufUtil.INSTANCE.getJvmMethodSignature((ProtoBuf.Function)proto, ((DeserializedCallableMemberDescriptor)function).getNameResolver(), ((DeserializedCallableMemberDescriptor)function).getTypeTable());
                if (jvmMethodSignature != null) {
                    final JvmMemberSignature.Method signature = jvmMethodSignature;
                    final int n = 0;
                    return new JvmFunctionSignature.KotlinFunction(signature);
                }
            }
            if (proto instanceof ProtoBuf.Constructor) {
                final JvmMemberSignature.Method jvmConstructorSignature = JvmProtoBufUtil.INSTANCE.getJvmConstructorSignature((ProtoBuf.Constructor)proto, ((DeserializedCallableMemberDescriptor)function).getNameResolver(), ((DeserializedCallableMemberDescriptor)function).getTypeTable());
                if (jvmConstructorSignature != null) {
                    final JvmMemberSignature.Method signature = jvmConstructorSignature;
                    final int n2 = 0;
                    final DeclarationDescriptor containingDeclaration = possiblySubstitutedFunction.getContainingDeclaration();
                    Intrinsics.checkExpressionValueIsNotNull(containingDeclaration, "possiblySubstitutedFunction.containingDeclaration");
                    return InlineClassesUtilsKt.isInlineClass(containingDeclaration) ? new JvmFunctionSignature.KotlinFunction(signature) : ((JvmFunctionSignature)new JvmFunctionSignature.KotlinConstructor(signature));
                }
            }
            return this.mapJvmFunctionSignature(function);
        }
        if (functionDescriptor instanceof JavaMethodDescriptor) {
            SourceElement source;
            if (!((source = ((JavaMethodDescriptor)function).getSource()) instanceof JavaSourceElement)) {
                source = null;
            }
            final JavaSourceElement javaSourceElement = (JavaSourceElement)source;
            JavaElement javaElement = (javaSourceElement != null) ? javaSourceElement.getJavaElement() : null;
            if (!(javaElement instanceof ReflectJavaMethod)) {
                javaElement = null;
            }
            final ReflectJavaMethod reflectJavaMethod = (ReflectJavaMethod)javaElement;
            if (reflectJavaMethod != null) {
                final Method member = reflectJavaMethod.getMember();
                if (member != null) {
                    final Method method = member;
                    return new JvmFunctionSignature.JavaMethod(method);
                }
            }
            throw new KotlinReflectionInternalError("Incorrect resolution sequence for Java method " + function);
        }
        if (functionDescriptor instanceof JavaClassConstructorDescriptor) {
            SourceElement source2;
            if (!((source2 = ((JavaClassConstructorDescriptor)function).getSource()) instanceof JavaSourceElement)) {
                source2 = null;
            }
            final JavaSourceElement javaSourceElement2 = (JavaSourceElement)source2;
            final JavaElement element = (javaSourceElement2 != null) ? javaSourceElement2.getJavaElement() : null;
            JvmFunctionSignature jvmFunctionSignature;
            if (element instanceof ReflectJavaConstructor) {
                jvmFunctionSignature = new JvmFunctionSignature.JavaConstructor(((ReflectJavaConstructor)element).getMember());
            }
            else {
                if (!(element instanceof ReflectJavaClass) || !((ReflectJavaClass)element).isAnnotationType()) {
                    throw new KotlinReflectionInternalError("Incorrect resolution sequence for Java constructor " + function + " (" + element + ')');
                }
                jvmFunctionSignature = new JvmFunctionSignature.FakeJavaAnnotationConstructor(((ReflectJavaClass)element).getElement());
            }
            return jvmFunctionSignature;
        }
        if (this.isKnownBuiltInFunction(function)) {
            return this.mapJvmFunctionSignature(function);
        }
        throw new KotlinReflectionInternalError("Unknown origin of " + function + " (" + function.getClass() + ')');
    }
    
    @NotNull
    public final JvmPropertySignature mapPropertySignature(@NotNull final PropertyDescriptor possiblyOverriddenProperty) {
        Intrinsics.checkParameterIsNotNull(possiblyOverriddenProperty, "possiblyOverriddenProperty");
        final PropertyDescriptor unwrapFakeOverride = DescriptorUtils.unwrapFakeOverride(possiblyOverriddenProperty);
        Intrinsics.checkExpressionValueIsNotNull(unwrapFakeOverride, "DescriptorUtils.unwrapFa\u2026ssiblyOverriddenProperty)");
        final PropertyDescriptor original = unwrapFakeOverride.getOriginal();
        Intrinsics.checkExpressionValueIsNotNull(original, "DescriptorUtils.unwrapFa\u2026rriddenProperty).original");
        final PropertyDescriptor propertyDescriptor;
        final PropertyDescriptor property = propertyDescriptor = original;
        if (propertyDescriptor instanceof DeserializedPropertyDescriptor) {
            final ProtoBuf.Property proto = ((DeserializedPropertyDescriptor)property).getProto();
            final GeneratedMessageLite.ExtendableMessage $this$getExtensionOrNull = (GeneratedMessageLite.ExtendableMessage)proto;
            final GeneratedMessageLite.GeneratedExtension<ProtoBuf.Property, JvmProtoBuf.JvmPropertySignature> propertySignature = JvmProtoBuf.propertySignature;
            Intrinsics.checkExpressionValueIsNotNull(propertySignature, "JvmProtoBuf.propertySignature");
            final JvmProtoBuf.JvmPropertySignature signature = ProtoBufUtilKt.getExtensionOrNull($this$getExtensionOrNull, (GeneratedMessageLite.GeneratedExtension<GeneratedMessageLite.ExtendableMessage, JvmProtoBuf.JvmPropertySignature>)propertySignature);
            if (signature != null) {
                return new JvmPropertySignature.KotlinProperty(property, proto, signature, ((DeserializedPropertyDescriptor)property).getNameResolver(), ((DeserializedPropertyDescriptor)property).getTypeTable());
            }
        }
        else if (propertyDescriptor instanceof JavaPropertyDescriptor) {
            SourceElement source;
            if (!((source = ((JavaPropertyDescriptor)property).getSource()) instanceof JavaSourceElement)) {
                source = null;
            }
            final JavaSourceElement javaSourceElement = (JavaSourceElement)source;
            final JavaElement javaElement;
            final JavaElement element = javaElement = ((javaSourceElement != null) ? javaSourceElement.getJavaElement() : null);
            JvmPropertySignature jvmPropertySignature;
            if (javaElement instanceof ReflectJavaField) {
                jvmPropertySignature = new JvmPropertySignature.JavaField(((ReflectJavaField)element).getMember());
            }
            else {
                if (!(javaElement instanceof ReflectJavaMethod)) {
                    throw new KotlinReflectionInternalError("Incorrect resolution sequence for Java field " + property + " (source = " + element + ')');
                }
                final Method member = ((ReflectJavaMethod)element).getMember();
                final PropertySetterDescriptor setter = property.getSetter();
                SourceElement sourceElement = (setter != null) ? setter.getSource() : null;
                if (!(sourceElement instanceof JavaSourceElement)) {
                    sourceElement = null;
                }
                final JavaSourceElement javaSourceElement2 = (JavaSourceElement)sourceElement;
                JavaElement javaElement2 = (javaSourceElement2 != null) ? javaSourceElement2.getJavaElement() : null;
                if (!(javaElement2 instanceof ReflectJavaMethod)) {
                    javaElement2 = null;
                }
                final ReflectJavaMethod reflectJavaMethod = (ReflectJavaMethod)javaElement2;
                jvmPropertySignature = new JvmPropertySignature.JavaMethodProperty(member, (reflectJavaMethod != null) ? reflectJavaMethod.getMember() : null);
            }
            return jvmPropertySignature;
        }
        final PropertyGetterDescriptor getter = property.getGetter();
        if (getter == null) {
            Intrinsics.throwNpe();
        }
        FunctionDescriptor p1 = getter;
        final int n = 0;
        final JvmFunctionSignature.KotlinFunction mapJvmFunctionSignature = this.mapJvmFunctionSignature(p1);
        final PropertySetterDescriptor setter2 = property.getSetter();
        JvmFunctionSignature.KotlinFunction mapJvmFunctionSignature2;
        if (setter2 != null) {
            p1 = setter2;
            final int n2 = 0;
            mapJvmFunctionSignature2 = this.mapJvmFunctionSignature(p1);
        }
        else {
            mapJvmFunctionSignature2 = null;
        }
        return new JvmPropertySignature.MappedKotlinProperty(mapJvmFunctionSignature, mapJvmFunctionSignature2);
    }
    
    private final boolean isKnownBuiltInFunction(final FunctionDescriptor descriptor) {
        return DescriptorFactory.isEnumValueOfMethod(descriptor) || DescriptorFactory.isEnumValuesMethod(descriptor) || (Intrinsics.areEqual(descriptor.getName(), CloneableClassScope.Companion.getCLONE_NAME()) && descriptor.getValueParameters().isEmpty());
    }
    
    private final JvmFunctionSignature.KotlinFunction mapJvmFunctionSignature(final FunctionDescriptor descriptor) {
        return new JvmFunctionSignature.KotlinFunction(new JvmMemberSignature.Method(this.mapName(descriptor), MethodSignatureMappingKt.computeJvmDescriptor$default(descriptor, false, false, 1, null)));
    }
    
    private final String mapName(final CallableMemberDescriptor descriptor) {
        String jvmMethodNameIfSpecial;
        if ((jvmMethodNameIfSpecial = SpecialBuiltinMembers.getJvmMethodNameIfSpecial(descriptor)) == null) {
            String value;
            jvmMethodNameIfSpecial = ((descriptor instanceof PropertyGetterDescriptor) ? (value = JvmAbi.getterName(DescriptorUtilsKt.getPropertyIfAccessor(descriptor).getName().asString())) : ((descriptor instanceof PropertySetterDescriptor) ? (value = JvmAbi.setterName(DescriptorUtilsKt.getPropertyIfAccessor(descriptor).getName().asString())) : (value = descriptor.getName().asString())));
            Intrinsics.checkExpressionValueIsNotNull(value, "when (descriptor) {\n    \u2026name.asString()\n        }");
        }
        return jvmMethodNameIfSpecial;
    }
    
    @NotNull
    public final ClassId mapJvmClassToKotlinClassId(@NotNull final Class<?> klass) {
        Intrinsics.checkParameterIsNotNull(klass, "klass");
        if (klass.isArray()) {
            final Class componentType = klass.getComponentType();
            Intrinsics.checkExpressionValueIsNotNull(componentType, "klass.componentType");
            final PrimitiveType primitiveType = this.getPrimitiveType(componentType);
            if (primitiveType != null) {
                final PrimitiveType it = primitiveType;
                final int n = 0;
                return new ClassId(KotlinBuiltIns.BUILT_INS_PACKAGE_FQ_NAME, it.getArrayTypeName());
            }
            final ClassId topLevel = ClassId.topLevel(KotlinBuiltIns.FQ_NAMES.array.toSafe());
            Intrinsics.checkExpressionValueIsNotNull(topLevel, "ClassId.topLevel(KotlinB\u2026.FQ_NAMES.array.toSafe())");
            return topLevel;
        }
        else {
            if (Intrinsics.areEqual(klass, Void.TYPE)) {
                return RuntimeTypeMapper.JAVA_LANG_VOID;
            }
            final PrimitiveType primitiveType2 = this.getPrimitiveType(klass);
            if (primitiveType2 != null) {
                final PrimitiveType it = primitiveType2;
                final int n2 = 0;
                return new ClassId(KotlinBuiltIns.BUILT_INS_PACKAGE_FQ_NAME, it.getTypeName());
            }
            final ClassId classId = ReflectClassUtilKt.getClassId(klass);
            if (!classId.isLocal()) {
                final JavaToKotlinClassMap instance = JavaToKotlinClassMap.INSTANCE;
                final FqName singleFqName = classId.asSingleFqName();
                Intrinsics.checkExpressionValueIsNotNull(singleFqName, "classId.asSingleFqName()");
                final ClassId mapJavaToKotlin = instance.mapJavaToKotlin(singleFqName);
                if (mapJavaToKotlin != null) {
                    final ClassId it2 = mapJavaToKotlin;
                    final int n3 = 0;
                    return it2;
                }
            }
            return classId;
        }
    }
    
    private final PrimitiveType getPrimitiveType(@NotNull final Class<?> $this$primitiveType) {
        PrimitiveType primitiveType;
        if ($this$primitiveType.isPrimitive()) {
            final JvmPrimitiveType value = JvmPrimitiveType.get($this$primitiveType.getSimpleName());
            Intrinsics.checkExpressionValueIsNotNull(value, "JvmPrimitiveType.get(simpleName)");
            primitiveType = value.getPrimitiveType();
        }
        else {
            primitiveType = null;
        }
        return primitiveType;
    }
    
    private RuntimeTypeMapper() {
    }
    
    static {
        INSTANCE = new RuntimeTypeMapper();
        final ClassId topLevel = ClassId.topLevel(new FqName("java.lang.Void"));
        Intrinsics.checkExpressionValueIsNotNull(topLevel, "ClassId.topLevel(FqName(\"java.lang.Void\"))");
        JAVA_LANG_VOID = topLevel;
    }
}
