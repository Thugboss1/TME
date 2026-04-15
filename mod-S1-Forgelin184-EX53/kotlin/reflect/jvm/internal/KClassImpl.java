// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal;

import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import kotlin.jvm.internal.PropertyReference1;
import kotlin.reflect.KDeclarationContainer;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlin.jvm.functions.Function0;
import kotlin.reflect.jvm.internal.impl.load.kotlin.header.KotlinClassHeader;
import kotlin.NoWhenBranchMatchedException;
import kotlin.reflect.jvm.internal.components.ReflectKotlinClass;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.descriptors.Visibility;
import kotlin.reflect.KVisibility;
import kotlin.reflect.KType;
import kotlin.reflect.KTypeParameter;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.reflect.jvm.internal.structure.ReflectClassUtilKt;
import kotlin.reflect.KFunction;
import org.jetbrains.annotations.Nullable;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.MemberDeserializer;
import kotlin.jvm.functions.Function2;
import kotlin.reflect.jvm.internal.impl.protobuf.MessageLite;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.ProtoBufUtilKt;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import kotlin.reflect.jvm.internal.impl.metadata.jvm.JvmProtoBuf;
import kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedClassDescriptor;
import kotlin.TypeCastException;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.incremental.components.NoLookupLocation;
import kotlin.reflect.jvm.internal.impl.incremental.components.LookupLocation;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassConstructorDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassKind;
import kotlin.reflect.jvm.internal.impl.descriptors.ConstructorDescriptor;
import kotlin.reflect.KCallable;
import java.util.Collection;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import java.lang.annotation.Annotation;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import org.jetbrains.annotations.NotNull;
import kotlin.Metadata;
import kotlin.reflect.KClass;

@Metadata(mv = { 1, 1, 15 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000¶\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u001b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0001\n\u0002\b\u0003\b\u0000\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u00020\u00032\b\u0012\u0004\u0012\u0002H\u00010\u00042\u00020\u0005:\u0001`B\u0013\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007¢\u0006\u0002\u0010\bJ\u0013\u0010O\u001a\u00020%2\b\u0010P\u001a\u0004\u0018\u00010\u0002H\u0096\u0002J\u0016\u0010Q\u001a\b\u0012\u0004\u0012\u00020R0\u00132\u0006\u0010S\u001a\u00020TH\u0016J\u0012\u0010U\u001a\u0004\u0018\u00010V2\u0006\u0010W\u001a\u00020XH\u0016J\u0016\u0010Y\u001a\b\u0012\u0004\u0012\u00020V0\u00132\u0006\u0010S\u001a\u00020TH\u0016J\b\u0010Z\u001a\u00020XH\u0016J\u0012\u0010[\u001a\u00020%2\b\u0010\\\u001a\u0004\u0018\u00010\u0002H\u0016J\b\u0010]\u001a\u00020^H\u0002J\b\u0010_\u001a\u00020<H\u0016R\u001a\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u00020\u000f8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00140\u00138VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016R \u0010\u0017\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00180\u00138VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u0016R3\u0010\u001a\u001a$\u0012 \u0012\u001e \u001d*\u000e\u0018\u00010\u001cR\b\u0012\u0004\u0012\u00028\u00000\u00000\u001cR\b\u0012\u0004\u0012\u00028\u00000\u00000\u001b¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0014\u0010 \u001a\u00020!8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\"\u0010#R\u0014\u0010$\u001a\u00020%8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b$\u0010&R\u0014\u0010'\u001a\u00020%8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b'\u0010&R\u0014\u0010(\u001a\u00020%8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b(\u0010&R\u0014\u0010)\u001a\u00020%8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b)\u0010&R\u0014\u0010*\u001a\u00020%8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b*\u0010&R\u0014\u0010+\u001a\u00020%8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b+\u0010&R\u0014\u0010,\u001a\u00020%8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b,\u0010&R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b-\u0010.R\u0014\u0010/\u001a\u0002008@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b1\u00102R\u001e\u00103\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u0003040\u00138VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b5\u0010\u0016R\u001e\u00106\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\u00138VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b7\u0010\u0016R\u0016\u00108\u001a\u0004\u0018\u00018\u00008VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b9\u0010:R\u0016\u0010;\u001a\u0004\u0018\u00010<8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b=\u0010>R\"\u0010?\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u00040\n8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b@\u0010\rR\u0016\u0010A\u001a\u0004\u0018\u00010<8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bB\u0010>R\u0014\u0010C\u001a\u0002008@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bD\u00102R\u001a\u0010E\u001a\b\u0012\u0004\u0012\u00020F0\n8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bG\u0010\rR\u001a\u0010H\u001a\b\u0012\u0004\u0012\u00020I0\n8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bJ\u0010\rR\u0016\u0010K\u001a\u0004\u0018\u00010L8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bM\u0010N¨\u0006a" }, d2 = { "Lkotlin/reflect/jvm/internal/KClassImpl;", "T", "", "Lkotlin/reflect/jvm/internal/KDeclarationContainerImpl;", "Lkotlin/reflect/KClass;", "Lkotlin/reflect/jvm/internal/KClassifierImpl;", "jClass", "Ljava/lang/Class;", "(Ljava/lang/Class;)V", "annotations", "", "", "getAnnotations", "()Ljava/util/List;", "classId", "Lkotlin/reflect/jvm/internal/impl/name/ClassId;", "getClassId", "()Lorg/jetbrains/kotlin/name/ClassId;", "constructorDescriptors", "", "Lkotlin/reflect/jvm/internal/impl/descriptors/ConstructorDescriptor;", "getConstructorDescriptors", "()Ljava/util/Collection;", "constructors", "Lkotlin/reflect/KFunction;", "getConstructors", "data", "Lkotlin/reflect/jvm/internal/ReflectProperties$LazyVal;", "Lkotlin/reflect/jvm/internal/KClassImpl$Data;", "kotlin.jvm.PlatformType", "getData", "()Lkotlin/reflect/jvm/internal/ReflectProperties$LazyVal;", "descriptor", "Lkotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;", "getDescriptor", "()Lorg/jetbrains/kotlin/descriptors/ClassDescriptor;", "isAbstract", "", "()Z", "isCompanion", "isData", "isFinal", "isInner", "isOpen", "isSealed", "getJClass", "()Ljava/lang/Class;", "memberScope", "Lkotlin/reflect/jvm/internal/impl/resolve/scopes/MemberScope;", "getMemberScope$kotlin_reflection", "()Lorg/jetbrains/kotlin/resolve/scopes/MemberScope;", "members", "Lkotlin/reflect/KCallable;", "getMembers", "nestedClasses", "getNestedClasses", "objectInstance", "getObjectInstance", "()Ljava/lang/Object;", "qualifiedName", "", "getQualifiedName", "()Ljava/lang/String;", "sealedSubclasses", "getSealedSubclasses", "simpleName", "getSimpleName", "staticScope", "getStaticScope$kotlin_reflection", "supertypes", "Lkotlin/reflect/KType;", "getSupertypes", "typeParameters", "Lkotlin/reflect/KTypeParameter;", "getTypeParameters", "visibility", "Lkotlin/reflect/KVisibility;", "getVisibility", "()Lkotlin/reflect/KVisibility;", "equals", "other", "getFunctions", "Lkotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor;", "name", "Lkotlin/reflect/jvm/internal/impl/name/Name;", "getLocalProperty", "Lkotlin/reflect/jvm/internal/impl/descriptors/PropertyDescriptor;", "index", "", "getProperties", "hashCode", "isInstance", "value", "reportUnresolvedClass", "", "toString", "Data", "kotlin-reflection" })
public final class KClassImpl<T> extends KDeclarationContainerImpl implements KClass<T>, KClassifierImpl
{
    @NotNull
    private final ReflectProperties.LazyVal<Data> data;
    @NotNull
    private final Class<T> jClass;
    
    @NotNull
    public final ReflectProperties.LazyVal<Data> getData() {
        return this.data;
    }
    
    @NotNull
    @Override
    public ClassDescriptor getDescriptor() {
        return this.data.invoke().getDescriptor();
    }
    
    @NotNull
    @Override
    public List<Annotation> getAnnotations() {
        return this.data.invoke().getAnnotations();
    }
    
    private final ClassId getClassId() {
        return RuntimeTypeMapper.INSTANCE.mapJvmClassToKotlinClassId(this.getJClass());
    }
    
    @NotNull
    public final MemberScope getMemberScope$kotlin_reflection() {
        return this.getDescriptor().getDefaultType().getMemberScope();
    }
    
    @NotNull
    public final MemberScope getStaticScope$kotlin_reflection() {
        final MemberScope staticScope = this.getDescriptor().getStaticScope();
        Intrinsics.checkExpressionValueIsNotNull(staticScope, "descriptor.staticScope");
        return staticScope;
    }
    
    @NotNull
    @Override
    public Collection<KCallable<?>> getMembers() {
        return (Collection<KCallable<?>>)this.data.invoke().getAllMembers();
    }
    
    @NotNull
    @Override
    public Collection<ConstructorDescriptor> getConstructorDescriptors() {
        final ClassDescriptor descriptor = this.getDescriptor();
        if (descriptor.getKind() == ClassKind.INTERFACE || descriptor.getKind() == ClassKind.OBJECT) {
            return (Collection)CollectionsKt__CollectionsKt.emptyList();
        }
        final Collection<ClassConstructorDescriptor> constructors = descriptor.getConstructors();
        Intrinsics.checkExpressionValueIsNotNull(constructors, "descriptor.constructors");
        return (Collection<ConstructorDescriptor>)constructors;
    }
    
    @NotNull
    @Override
    public Collection<PropertyDescriptor> getProperties(@NotNull final Name name) {
        Intrinsics.checkParameterIsNotNull(name, "name");
        return (Collection)CollectionsKt___CollectionsKt.plus((Collection<?>)this.getMemberScope$kotlin_reflection().getContributedVariables(name, NoLookupLocation.FROM_REFLECTION), (Iterable<?>)this.getStaticScope$kotlin_reflection().getContributedVariables(name, NoLookupLocation.FROM_REFLECTION));
    }
    
    @NotNull
    @Override
    public Collection<FunctionDescriptor> getFunctions(@NotNull final Name name) {
        Intrinsics.checkParameterIsNotNull(name, "name");
        return (Collection)CollectionsKt___CollectionsKt.plus((Collection<?>)this.getMemberScope$kotlin_reflection().getContributedFunctions(name, NoLookupLocation.FROM_REFLECTION), (Iterable<?>)this.getStaticScope$kotlin_reflection().getContributedFunctions(name, NoLookupLocation.FROM_REFLECTION));
    }
    
    @Nullable
    @Override
    public PropertyDescriptor getLocalProperty(final int index) {
        if (Intrinsics.areEqual(this.getJClass().getSimpleName(), "DefaultImpls")) {
            final Class<?> declaringClass = this.getJClass().getDeclaringClass();
            if (declaringClass != null) {
                final Class interfaceClass = declaringClass;
                final int n = 0;
                if (interfaceClass.isInterface()) {
                    final KClass<Object> kotlinClass = JvmClassMappingKt.getKotlinClass((Class<Object>)interfaceClass);
                    if (kotlinClass == null) {
                        throw new TypeCastException("null cannot be cast to non-null type kotlin.reflect.jvm.internal.KClassImpl<*>");
                    }
                    return ((KClassImpl)kotlinClass).getLocalProperty(index);
                }
            }
        }
        ClassDescriptor descriptor2;
        if (!((descriptor2 = this.getDescriptor()) instanceof DeserializedClassDescriptor)) {
            descriptor2 = null;
        }
        final DeserializedClassDescriptor deserializedClassDescriptor = (DeserializedClassDescriptor)descriptor2;
        PropertyDescriptor propertyDescriptor;
        if (deserializedClassDescriptor != null) {
            final DeserializedClassDescriptor descriptor = deserializedClassDescriptor;
            final int n2 = 0;
            final GeneratedMessageLite.ExtendableMessage $this$getExtensionOrNull = (GeneratedMessageLite.ExtendableMessage)descriptor.getClassProto();
            final GeneratedMessageLite.GeneratedExtension<ProtoBuf.Class, List<ProtoBuf.Property>> classLocalVariable = JvmProtoBuf.classLocalVariable;
            Intrinsics.checkExpressionValueIsNotNull(classLocalVariable, "JvmProtoBuf.classLocalVariable");
            final ProtoBuf.Property property = ProtoBufUtilKt.getExtensionOrNull($this$getExtensionOrNull, (GeneratedMessageLite.GeneratedExtension<GeneratedMessageLite.ExtendableMessage, List<ProtoBuf.Property>>)classLocalVariable, index);
            if (property != null) {
                final ProtoBuf.Property proto = property;
                final int n3 = 0;
                propertyDescriptor = UtilKt.deserializeToDescriptor(this.getJClass(), (MessageLite)proto, descriptor.getC().getNameResolver(), descriptor.getC().getTypeTable(), descriptor.getMetadataVersion(), (Function2<? super MemberDeserializer, ? super MessageLite, ? extends PropertyDescriptor>)KClassImpl$getLocalProperty$2$1.KClassImpl$getLocalProperty$2$1$1.INSTANCE);
            }
            else {
                propertyDescriptor = null;
            }
        }
        else {
            propertyDescriptor = null;
        }
        return propertyDescriptor;
    }
    
    @Nullable
    @Override
    public String getSimpleName() {
        return this.data.invoke().getSimpleName();
    }
    
    @Nullable
    @Override
    public String getQualifiedName() {
        return this.data.invoke().getQualifiedName();
    }
    
    @NotNull
    @Override
    public Collection<KFunction<T>> getConstructors() {
        return this.data.invoke().getConstructors();
    }
    
    @NotNull
    @Override
    public Collection<KClass<?>> getNestedClasses() {
        return this.data.invoke().getNestedClasses();
    }
    
    @Nullable
    @Override
    public T getObjectInstance() {
        return this.data.invoke().getObjectInstance();
    }
    
    @Override
    public boolean isInstance(@Nullable final Object value) {
        final Integer functionClassArity = ReflectClassUtilKt.getFunctionClassArity(this.getJClass());
        if (functionClassArity != null) {
            final int arity = functionClassArity.intValue();
            final int n = 0;
            return TypeIntrinsics.isFunctionOfArity(value, arity);
        }
        Class<?> clazz;
        if ((clazz = ReflectClassUtilKt.getWrapperByPrimitive(this.getJClass())) == null) {
            clazz = this.getJClass();
        }
        return clazz.isInstance(value);
    }
    
    @NotNull
    @Override
    public List<KTypeParameter> getTypeParameters() {
        return this.data.invoke().getTypeParameters();
    }
    
    @NotNull
    @Override
    public List<KType> getSupertypes() {
        return this.data.invoke().getSupertypes();
    }
    
    @NotNull
    @Override
    public List<KClass<? extends T>> getSealedSubclasses() {
        return this.data.invoke().getSealedSubclasses();
    }
    
    @Nullable
    @Override
    public KVisibility getVisibility() {
        final Visibility visibility = this.getDescriptor().getVisibility();
        Intrinsics.checkExpressionValueIsNotNull(visibility, "descriptor.visibility");
        return UtilKt.toKVisibility(visibility);
    }
    
    @Override
    public boolean isFinal() {
        return this.getDescriptor().getModality() == Modality.FINAL;
    }
    
    @Override
    public boolean isOpen() {
        return this.getDescriptor().getModality() == Modality.OPEN;
    }
    
    @Override
    public boolean isAbstract() {
        return this.getDescriptor().getModality() == Modality.ABSTRACT;
    }
    
    @Override
    public boolean isSealed() {
        return this.getDescriptor().getModality() == Modality.SEALED;
    }
    
    @Override
    public boolean isData() {
        return this.getDescriptor().isData();
    }
    
    @Override
    public boolean isInner() {
        return this.getDescriptor().isInner();
    }
    
    @Override
    public boolean isCompanion() {
        return this.getDescriptor().isCompanionObject();
    }
    
    @Override
    public boolean equals(@Nullable final Object other) {
        return other instanceof KClassImpl && Intrinsics.areEqual(JvmClassMappingKt.getJavaObjectType((KClass<Object>)this), JvmClassMappingKt.getJavaObjectType((KClass<Object>)other));
    }
    
    @Override
    public int hashCode() {
        return JvmClassMappingKt.getJavaObjectType((KClass<Object>)this).hashCode();
    }
    
    @NotNull
    @Override
    public String toString() {
        final StringBuilder append = new StringBuilder().append("class ");
        final ClassId classId2 = this.getClassId();
        final StringBuilder sb = append;
        final ClassId classId = classId2;
        final int n = 0;
        final FqName packageFqName2 = classId.getPackageFqName();
        Intrinsics.checkExpressionValueIsNotNull(packageFqName2, "classId.packageFqName");
        final FqName packageFqName = packageFqName2;
        final String packagePrefix = packageFqName.isRoot() ? "" : (packageFqName.asString() + ".");
        final String string = classId.getRelativeClassName().asString();
        Intrinsics.checkExpressionValueIsNotNull(string, "classId.relativeClassName.asString()");
        final String classSuffix = StringsKt__StringsJVMKt.replace$default(string, '.', '$', false, 4, null);
        return sb.append(packagePrefix + classSuffix).toString();
    }
    
    private final Void reportUnresolvedClass() {
        final ReflectKotlinClass create = ReflectKotlinClass.Factory.create(this.getJClass());
        KotlinClassHeader.Kind kind2 = null;
        Label_0029: {
            if (create != null) {
                final KotlinClassHeader classHeader = create.getClassHeader();
                if (classHeader != null) {
                    kind2 = classHeader.getKind();
                    break Label_0029;
                }
            }
            kind2 = null;
        }
        final KotlinClassHeader.Kind kind3;
        final KotlinClassHeader.Kind kind = kind3 = kind2;
        if (kind3 != null) {
            switch (KClassImpl$WhenMappings.$EnumSwitchMapping$0[kind3.ordinal()]) {
                case 1:
                case 2:
                case 3: {
                    throw new UnsupportedOperationException("Packages and file facades are not yet supported in Kotlin reflection. " + "Meanwhile please use Java reflection to inspect this class: " + this.getJClass());
                }
                case 4: {
                    throw new UnsupportedOperationException("This class is an internal synthetic class generated by the Kotlin compiler, such as an anonymous class for a lambda, a SAM wrapper, a callable reference, etc. It's not a Kotlin class or interface, so the reflection " + "library has no idea what declarations does it have. Please use Java reflection to inspect this class: " + this.getJClass());
                }
                case 5: {
                    throw new KotlinReflectionInternalError("Unknown class: " + this.getJClass() + " (kind = " + kind + ')');
                }
                case 6: {
                    break;
                }
                default: {
                    throw new NoWhenBranchMatchedException();
                }
            }
        }
        throw new KotlinReflectionInternalError("Unresolved class: " + this.getJClass());
    }
    
    @NotNull
    @Override
    public Class<T> getJClass() {
        return this.jClass;
    }
    
    public KClassImpl(@NotNull final Class<T> jClass) {
        Intrinsics.checkParameterIsNotNull(jClass, "jClass");
        this.jClass = jClass;
        final ReflectProperties.LazyVal<Data> lazy = ReflectProperties.lazy((Function0<Data>)new KClassImpl$data.KClassImpl$data$1(this));
        Intrinsics.checkExpressionValueIsNotNull(lazy, "ReflectProperties.lazy { Data() }");
        this.data = lazy;
    }
    
    @Metadata(mv = { 1, 1, 15 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010 \n\u0002\u0010\u001b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b\u0086\u0004\u0018\u00002\u00060\u0001R\u00020\u0002B\u0005¢\u0006\u0002\u0010\u0003J\u0014\u0010N\u001a\u00020<2\n\u0010O\u001a\u0006\u0012\u0002\b\u00030PH\u0002R%\u0010\u0004\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00060\u00058FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u0007\u0010\bR%\u0010\u000b\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00060\u00058FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\r\u0010\n\u001a\u0004\b\f\u0010\bR%\u0010\u000e\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00060\u00058FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0010\u0010\n\u001a\u0004\b\u000f\u0010\bR!\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00130\u00128FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0016\u0010\n\u001a\u0004\b\u0014\u0010\u0015R-\u0010\u0017\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00180\u00058FX\u0086\u0084\u0002¢\u0006\u0012\n\u0004\b\u001c\u0010\n\u0012\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\bR%\u0010\u001d\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00060\u00058FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u001f\u0010\n\u001a\u0004\b\u001e\u0010\bR%\u0010 \u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00060\u00058FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\"\u0010\n\u001a\u0004\b!\u0010\bR%\u0010#\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00060\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b%\u0010\n\u001a\u0004\b$\u0010\bR\u001b\u0010&\u001a\u00020'8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b*\u0010\n\u001a\u0004\b(\u0010)R%\u0010+\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00060\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b-\u0010\n\u001a\u0004\b,\u0010\bR%\u0010.\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00060\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b0\u0010\n\u001a\u0004\b/\u0010\bR%\u00101\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u0003020\u00058FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b4\u0010\n\u001a\u0004\b3\u0010\bR#\u00105\u001a\u0004\u0018\u00018\u00008FX\u0086\u0084\u0002¢\u0006\u0012\n\u0004\b9\u0010:\u0012\u0004\b6\u0010\u001a\u001a\u0004\b7\u00108R\u001d\u0010;\u001a\u0004\u0018\u00010<8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b?\u0010\n\u001a\u0004\b=\u0010>R)\u0010@\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00028\u0000020\u00128FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bB\u0010\n\u001a\u0004\bA\u0010\u0015R\u001d\u0010C\u001a\u0004\u0018\u00010<8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bE\u0010\n\u001a\u0004\bD\u0010>R!\u0010F\u001a\b\u0012\u0004\u0012\u00020G0\u00128FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bI\u0010\n\u001a\u0004\bH\u0010\u0015R!\u0010J\u001a\b\u0012\u0004\u0012\u00020K0\u00128FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bM\u0010\n\u001a\u0004\bL\u0010\u0015¨\u0006Q" }, d2 = { "Lkotlin/reflect/jvm/internal/KClassImpl$Data;", "Lkotlin/reflect/jvm/internal/KDeclarationContainerImpl$Data;", "Lkotlin/reflect/jvm/internal/KDeclarationContainerImpl;", "(Lkotlin/reflect/jvm/internal/KClassImpl;)V", "allMembers", "", "Lkotlin/reflect/jvm/internal/KCallableImpl;", "getAllMembers", "()Ljava/util/Collection;", "allMembers$delegate", "Lkotlin/reflect/jvm/internal/ReflectProperties$LazySoftVal;", "allNonStaticMembers", "getAllNonStaticMembers", "allNonStaticMembers$delegate", "allStaticMembers", "getAllStaticMembers", "allStaticMembers$delegate", "annotations", "", "", "getAnnotations", "()Ljava/util/List;", "annotations$delegate", "constructors", "Lkotlin/reflect/KFunction;", "constructors$annotations", "()V", "getConstructors", "constructors$delegate", "declaredMembers", "getDeclaredMembers", "declaredMembers$delegate", "declaredNonStaticMembers", "getDeclaredNonStaticMembers", "declaredNonStaticMembers$delegate", "declaredStaticMembers", "getDeclaredStaticMembers", "declaredStaticMembers$delegate", "descriptor", "Lkotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;", "getDescriptor", "()Lorg/jetbrains/kotlin/descriptors/ClassDescriptor;", "descriptor$delegate", "inheritedNonStaticMembers", "getInheritedNonStaticMembers", "inheritedNonStaticMembers$delegate", "inheritedStaticMembers", "getInheritedStaticMembers", "inheritedStaticMembers$delegate", "nestedClasses", "Lkotlin/reflect/KClass;", "getNestedClasses", "nestedClasses$delegate", "objectInstance", "objectInstance$annotations", "getObjectInstance", "()Ljava/lang/Object;", "objectInstance$delegate", "Lkotlin/reflect/jvm/internal/ReflectProperties$LazyVal;", "qualifiedName", "", "getQualifiedName", "()Ljava/lang/String;", "qualifiedName$delegate", "sealedSubclasses", "getSealedSubclasses", "sealedSubclasses$delegate", "simpleName", "getSimpleName", "simpleName$delegate", "supertypes", "Lkotlin/reflect/KType;", "getSupertypes", "supertypes$delegate", "typeParameters", "Lkotlin/reflect/KTypeParameter;", "getTypeParameters", "typeParameters$delegate", "calculateLocalClassName", "jClass", "Ljava/lang/Class;", "kotlin-reflection" })
    public final class Data extends KDeclarationContainerImpl.Data
    {
        static final /* synthetic */ KProperty[] $$delegatedProperties;
        @NotNull
        private final ReflectProperties.LazySoftVal descriptor$delegate;
        @NotNull
        private final ReflectProperties.LazySoftVal annotations$delegate;
        @Nullable
        private final ReflectProperties.LazySoftVal simpleName$delegate;
        @Nullable
        private final ReflectProperties.LazySoftVal qualifiedName$delegate;
        @NotNull
        private final ReflectProperties.LazySoftVal constructors$delegate;
        @NotNull
        private final ReflectProperties.LazySoftVal nestedClasses$delegate;
        @Nullable
        private final ReflectProperties.LazyVal objectInstance$delegate;
        @NotNull
        private final ReflectProperties.LazySoftVal typeParameters$delegate;
        @NotNull
        private final ReflectProperties.LazySoftVal supertypes$delegate;
        @NotNull
        private final ReflectProperties.LazySoftVal sealedSubclasses$delegate;
        @NotNull
        private final ReflectProperties.LazySoftVal declaredNonStaticMembers$delegate;
        private final ReflectProperties.LazySoftVal declaredStaticMembers$delegate;
        private final ReflectProperties.LazySoftVal inheritedNonStaticMembers$delegate;
        private final ReflectProperties.LazySoftVal inheritedStaticMembers$delegate;
        @NotNull
        private final ReflectProperties.LazySoftVal allNonStaticMembers$delegate;
        @NotNull
        private final ReflectProperties.LazySoftVal allStaticMembers$delegate;
        @NotNull
        private final ReflectProperties.LazySoftVal declaredMembers$delegate;
        @NotNull
        private final ReflectProperties.LazySoftVal allMembers$delegate;
        
        static {
            $$delegatedProperties = new KProperty[] { Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(Data.class), "descriptor", "getDescriptor()Lorg/jetbrains/kotlin/descriptors/ClassDescriptor;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(Data.class), "annotations", "getAnnotations()Ljava/util/List;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(Data.class), "simpleName", "getSimpleName()Ljava/lang/String;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(Data.class), "qualifiedName", "getQualifiedName()Ljava/lang/String;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(Data.class), "constructors", "getConstructors()Ljava/util/Collection;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(Data.class), "nestedClasses", "getNestedClasses()Ljava/util/Collection;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(Data.class), "objectInstance", "getObjectInstance()Ljava/lang/Object;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(Data.class), "typeParameters", "getTypeParameters()Ljava/util/List;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(Data.class), "supertypes", "getSupertypes()Ljava/util/List;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(Data.class), "sealedSubclasses", "getSealedSubclasses()Ljava/util/List;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(Data.class), "declaredNonStaticMembers", "getDeclaredNonStaticMembers()Ljava/util/Collection;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(Data.class), "declaredStaticMembers", "getDeclaredStaticMembers()Ljava/util/Collection;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(Data.class), "inheritedNonStaticMembers", "getInheritedNonStaticMembers()Ljava/util/Collection;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(Data.class), "inheritedStaticMembers", "getInheritedStaticMembers()Ljava/util/Collection;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(Data.class), "allNonStaticMembers", "getAllNonStaticMembers()Ljava/util/Collection;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(Data.class), "allStaticMembers", "getAllStaticMembers()Ljava/util/Collection;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(Data.class), "declaredMembers", "getDeclaredMembers()Ljava/util/Collection;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(Data.class), "allMembers", "getAllMembers()Ljava/util/Collection;")) };
        }
        
        @NotNull
        public final ClassDescriptor getDescriptor() {
            return (ClassDescriptor)this.descriptor$delegate.getValue(this, Data.$$delegatedProperties[0]);
        }
        
        @NotNull
        public final List<Annotation> getAnnotations() {
            return (List)this.annotations$delegate.getValue(this, Data.$$delegatedProperties[1]);
        }
        
        @Nullable
        public final String getSimpleName() {
            return (String)this.simpleName$delegate.getValue(this, Data.$$delegatedProperties[2]);
        }
        
        @Nullable
        public final String getQualifiedName() {
            return (String)this.qualifiedName$delegate.getValue(this, Data.$$delegatedProperties[3]);
        }
        
        private final String calculateLocalClassName(final Class<?> jClass) {
            final String name = jClass.getSimpleName();
            final Method enclosingMethod = jClass.getEnclosingMethod();
            if (enclosingMethod != null) {
                final Method method = enclosingMethod;
                final int n = 0;
                final String value = name;
                Intrinsics.checkExpressionValueIsNotNull(value, "name");
                return StringsKt__StringsKt.substringAfter$default(value, method.getName() + "$", null, 2, null);
            }
            final Constructor enclosingConstructor = jClass.getEnclosingConstructor();
            if (enclosingConstructor != null) {
                final Constructor constructor = enclosingConstructor;
                final int n2 = 0;
                final String value2 = name;
                Intrinsics.checkExpressionValueIsNotNull(value2, "name");
                return StringsKt__StringsKt.substringAfter$default(value2, constructor.getName() + "$", null, 2, null);
            }
            final String value3 = name;
            Intrinsics.checkExpressionValueIsNotNull(value3, "name");
            return StringsKt__StringsKt.substringAfter$default(value3, '$', null, 2, null);
        }
        
        @NotNull
        public final Collection<KFunction<T>> getConstructors() {
            return (Collection)this.constructors$delegate.getValue(this, Data.$$delegatedProperties[4]);
        }
        
        @NotNull
        public final Collection<KClass<?>> getNestedClasses() {
            return (Collection)this.nestedClasses$delegate.getValue(this, Data.$$delegatedProperties[5]);
        }
        
        @Nullable
        public final T getObjectInstance() {
            return (T)this.objectInstance$delegate.getValue(this, Data.$$delegatedProperties[6]);
        }
        
        @NotNull
        public final List<KTypeParameter> getTypeParameters() {
            return (List)this.typeParameters$delegate.getValue(this, Data.$$delegatedProperties[7]);
        }
        
        @NotNull
        public final List<KType> getSupertypes() {
            return (List)this.supertypes$delegate.getValue(this, Data.$$delegatedProperties[8]);
        }
        
        @NotNull
        public final List<KClass<? extends T>> getSealedSubclasses() {
            return (List)this.sealedSubclasses$delegate.getValue(this, Data.$$delegatedProperties[9]);
        }
        
        @NotNull
        public final Collection<KCallableImpl<?>> getDeclaredNonStaticMembers() {
            return (Collection)this.declaredNonStaticMembers$delegate.getValue(this, Data.$$delegatedProperties[10]);
        }
        
        private final Collection<KCallableImpl<?>> getDeclaredStaticMembers() {
            return (Collection)this.declaredStaticMembers$delegate.getValue(this, Data.$$delegatedProperties[11]);
        }
        
        private final Collection<KCallableImpl<?>> getInheritedNonStaticMembers() {
            return (Collection)this.inheritedNonStaticMembers$delegate.getValue(this, Data.$$delegatedProperties[12]);
        }
        
        private final Collection<KCallableImpl<?>> getInheritedStaticMembers() {
            return (Collection)this.inheritedStaticMembers$delegate.getValue(this, Data.$$delegatedProperties[13]);
        }
        
        @NotNull
        public final Collection<KCallableImpl<?>> getAllNonStaticMembers() {
            return (Collection)this.allNonStaticMembers$delegate.getValue(this, Data.$$delegatedProperties[14]);
        }
        
        @NotNull
        public final Collection<KCallableImpl<?>> getAllStaticMembers() {
            return (Collection)this.allStaticMembers$delegate.getValue(this, Data.$$delegatedProperties[15]);
        }
        
        @NotNull
        public final Collection<KCallableImpl<?>> getDeclaredMembers() {
            return (Collection)this.declaredMembers$delegate.getValue(this, Data.$$delegatedProperties[16]);
        }
        
        @NotNull
        public final Collection<KCallableImpl<?>> getAllMembers() {
            return (Collection)this.allMembers$delegate.getValue(this, Data.$$delegatedProperties[17]);
        }
        
        public Data() {
            this.descriptor$delegate = (ReflectProperties.LazySoftVal)ReflectProperties.lazySoft((Function0<Object>)new KClassImpl$Data$descriptor.KClassImpl$Data$descriptor$2(this));
            this.annotations$delegate = (ReflectProperties.LazySoftVal)ReflectProperties.lazySoft((Function0<Object>)new KClassImpl$Data$annotations.KClassImpl$Data$annotations$2(this));
            this.simpleName$delegate = (ReflectProperties.LazySoftVal)ReflectProperties.lazySoft((Function0<Object>)new KClassImpl$Data$simpleName.KClassImpl$Data$simpleName$2(this));
            this.qualifiedName$delegate = (ReflectProperties.LazySoftVal)ReflectProperties.lazySoft((Function0<Object>)new KClassImpl$Data$qualifiedName.KClassImpl$Data$qualifiedName$2(this));
            this.constructors$delegate = (ReflectProperties.LazySoftVal)ReflectProperties.lazySoft((Function0<Object>)new KClassImpl$Data$constructors.KClassImpl$Data$constructors$2(this));
            this.nestedClasses$delegate = (ReflectProperties.LazySoftVal)ReflectProperties.lazySoft((Function0<Object>)new KClassImpl$Data$nestedClasses.KClassImpl$Data$nestedClasses$2(this));
            this.objectInstance$delegate = (ReflectProperties.LazyVal)ReflectProperties.lazy((Function0<Object>)new KClassImpl$Data$objectInstance.KClassImpl$Data$objectInstance$2(this));
            this.typeParameters$delegate = (ReflectProperties.LazySoftVal)ReflectProperties.lazySoft((Function0<Object>)new KClassImpl$Data$typeParameters.KClassImpl$Data$typeParameters$2(this));
            this.supertypes$delegate = (ReflectProperties.LazySoftVal)ReflectProperties.lazySoft((Function0<Object>)new KClassImpl$Data$supertypes.KClassImpl$Data$supertypes$2(this));
            this.sealedSubclasses$delegate = (ReflectProperties.LazySoftVal)ReflectProperties.lazySoft((Function0<Object>)new KClassImpl$Data$sealedSubclasses.KClassImpl$Data$sealedSubclasses$2(this));
            this.declaredNonStaticMembers$delegate = (ReflectProperties.LazySoftVal)ReflectProperties.lazySoft((Function0<Object>)new KClassImpl$Data$declaredNonStaticMembers.KClassImpl$Data$declaredNonStaticMembers$2(this));
            this.declaredStaticMembers$delegate = (ReflectProperties.LazySoftVal)ReflectProperties.lazySoft((Function0<Object>)new KClassImpl$Data$declaredStaticMembers.KClassImpl$Data$declaredStaticMembers$2(this));
            this.inheritedNonStaticMembers$delegate = (ReflectProperties.LazySoftVal)ReflectProperties.lazySoft((Function0<Object>)new KClassImpl$Data$inheritedNonStaticMembers.KClassImpl$Data$inheritedNonStaticMembers$2(this));
            this.inheritedStaticMembers$delegate = (ReflectProperties.LazySoftVal)ReflectProperties.lazySoft((Function0<Object>)new KClassImpl$Data$inheritedStaticMembers.KClassImpl$Data$inheritedStaticMembers$2(this));
            this.allNonStaticMembers$delegate = (ReflectProperties.LazySoftVal)ReflectProperties.lazySoft((Function0<Object>)new KClassImpl$Data$allNonStaticMembers.KClassImpl$Data$allNonStaticMembers$2(this));
            this.allStaticMembers$delegate = (ReflectProperties.LazySoftVal)ReflectProperties.lazySoft((Function0<Object>)new KClassImpl$Data$allStaticMembers.KClassImpl$Data$allStaticMembers$2(this));
            this.declaredMembers$delegate = (ReflectProperties.LazySoftVal)ReflectProperties.lazySoft((Function0<Object>)new KClassImpl$Data$declaredMembers.KClassImpl$Data$declaredMembers$2(this));
            this.allMembers$delegate = (ReflectProperties.LazySoftVal)ReflectProperties.lazySoft((Function0<Object>)new KClassImpl$Data$allMembers.KClassImpl$Data$allMembers$2(this));
        }
    }
}
