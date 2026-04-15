// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal;

import kotlin.jvm.functions.Function0;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotated;
import java.lang.annotation.Annotation;
import kotlin.reflect.KTypeProjection;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.NotImplementedError;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeAliasDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.types.TypeUtils;
import kotlin.reflect.jvm.internal.structure.ReflectClassUtilKt;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.reflect.jvm.KTypesJvm;
import kotlin.jvm.internal.Intrinsics;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.types.TypeProjection;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.KClassifier;
import java.lang.reflect.Type;
import kotlin.jvm.internal.PropertyReference0;
import kotlin.jvm.internal.PropertyReference0Impl;
import kotlin.jvm.internal.PropertyReference1;
import kotlin.reflect.KDeclarationContainer;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.NotNull;
import kotlin.reflect.KProperty;
import kotlin.Metadata;
import kotlin.reflect.KType;

@Metadata(mv = { 1, 1, 15 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u001b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0002\u0010\u0007J\u0012\u0010 \u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0002\u001a\u00020\u0003H\u0002J\u0013\u0010!\u001a\u00020\u00182\b\u0010\"\u001a\u0004\u0018\u00010#H\u0096\u0002J\b\u0010$\u001a\u00020%H\u0016J\b\u0010&\u001a\u00020'H\u0016R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\fR!\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\t8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u000f\u0010\fR\u001d\u0010\u0012\u001a\u0004\u0018\u00010\u00138VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\u0016\u0010\u0011\u001a\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0017\u001a\u00020\u00188VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0019R\u001b\u0010\u001a\u001a\u00020\u00068@X\u0080\u0084\u0002¢\u0006\f\n\u0004\b\u001d\u0010\u0011\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001f¨\u0006(²\u0006\u0010\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00060\tX\u008a\u0084\u0002" }, d2 = { "Lkotlin/reflect/jvm/internal/KTypeImpl;", "Lkotlin/reflect/KType;", "type", "Lkotlin/reflect/jvm/internal/impl/types/KotlinType;", "computeJavaType", "Lkotlin/Function0;", "Ljava/lang/reflect/Type;", "(Lorg/jetbrains/kotlin/types/KotlinType;Lkotlin/jvm/functions/Function0;)V", "annotations", "", "", "getAnnotations", "()Ljava/util/List;", "arguments", "Lkotlin/reflect/KTypeProjection;", "getArguments", "arguments$delegate", "Lkotlin/reflect/jvm/internal/ReflectProperties$LazySoftVal;", "classifier", "Lkotlin/reflect/KClassifier;", "getClassifier", "()Lkotlin/reflect/KClassifier;", "classifier$delegate", "isMarkedNullable", "", "()Z", "javaType", "getJavaType$kotlin_reflection", "()Ljava/lang/reflect/Type;", "javaType$delegate", "getType", "()Lorg/jetbrains/kotlin/types/KotlinType;", "convert", "equals", "other", "", "hashCode", "", "toString", "", "kotlin-reflection", "parameterizedTypeArguments" })
public final class KTypeImpl implements KType
{
    static final /* synthetic */ KProperty[] $$delegatedProperties;
    @NotNull
    private final ReflectProperties.LazySoftVal javaType$delegate;
    @Nullable
    private final ReflectProperties.LazySoftVal classifier$delegate;
    @NotNull
    private final ReflectProperties.LazySoftVal arguments$delegate;
    @NotNull
    private final KotlinType type;
    
    static {
        $$delegatedProperties = new KProperty[] { Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(KTypeImpl.class), "javaType", "getJavaType$kotlin_reflection()Ljava/lang/reflect/Type;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(KTypeImpl.class), "classifier", "getClassifier()Lkotlin/reflect/KClassifier;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(KTypeImpl.class), "arguments", "getArguments()Ljava/util/List;")), Reflection.property0(new PropertyReference0Impl(Reflection.getOrCreateKotlinClass(KTypeImpl.class), "parameterizedTypeArguments", "<v#0>")) };
    }
    
    @NotNull
    public final Type getJavaType$kotlin_reflection() {
        return (Type)this.javaType$delegate.getValue(this, KTypeImpl.$$delegatedProperties[0]);
    }
    
    @Nullable
    @Override
    public KClassifier getClassifier() {
        return (KClassifier)this.classifier$delegate.getValue(this, KTypeImpl.$$delegatedProperties[1]);
    }
    
    private final KClassifier convert(final KotlinType type) {
        final ClassifierDescriptor declarationDescriptor;
        final ClassifierDescriptor descriptor = declarationDescriptor = type.getConstructor().getDeclarationDescriptor();
        if (declarationDescriptor instanceof ClassDescriptor) {
            final Class<?> javaClass = UtilKt.toJavaClass((ClassDescriptor)descriptor);
            if (javaClass == null) {
                return null;
            }
            final Class jClass = javaClass;
            if (jClass.isArray()) {
                final TypeProjection typeProjection = CollectionsKt___CollectionsKt.singleOrNull((List<? extends TypeProjection>)type.getArguments());
                if (typeProjection != null) {
                    final KotlinType type2 = typeProjection.getType();
                    if (type2 != null) {
                        Intrinsics.checkExpressionValueIsNotNull(type2, "type.arguments.singleOrN\u2026return KClassImpl(jClass)");
                        final KotlinType argument = type2;
                        final KClassifier convert = this.convert(argument);
                        if (convert != null) {
                            final KClassifier elementClassifier = convert;
                            return new KClassImpl<Object>(ReflectClassUtilKt.createArrayType(JvmClassMappingKt.getJavaClass(KTypesJvm.getJvmErasure(elementClassifier))));
                        }
                        throw new KotlinReflectionInternalError("Cannot determine classifier for array element type: " + this);
                    }
                }
                return new KClassImpl<Object>(jClass);
            }
            if (!TypeUtils.isNullableType(type)) {
                Class<?> primitiveByWrapper;
                if ((primitiveByWrapper = ReflectClassUtilKt.getPrimitiveByWrapper(jClass)) == null) {
                    primitiveByWrapper = jClass;
                }
                return new KClassImpl<Object>((Class<Object>)primitiveByWrapper);
            }
            return new KClassImpl<Object>(jClass);
        }
        else {
            if (declarationDescriptor instanceof TypeParameterDescriptor) {
                return new KTypeParameterImpl((TypeParameterDescriptor)descriptor);
            }
            if (declarationDescriptor instanceof TypeAliasDescriptor) {
                throw new NotImplementedError("An operation is not implemented: " + "Type alias classifiers are not yet supported");
            }
            return null;
        }
    }
    
    @NotNull
    @Override
    public List<KTypeProjection> getArguments() {
        return (List)this.arguments$delegate.getValue(this, KTypeImpl.$$delegatedProperties[2]);
    }
    
    @Override
    public boolean isMarkedNullable() {
        return this.type.isMarkedNullable();
    }
    
    @NotNull
    @Override
    public List<Annotation> getAnnotations() {
        return UtilKt.computeAnnotations(this.type);
    }
    
    @Override
    public boolean equals(@Nullable final Object other) {
        return other instanceof KTypeImpl && Intrinsics.areEqual(this.type, ((KTypeImpl)other).type);
    }
    
    @Override
    public int hashCode() {
        return this.type.hashCode();
    }
    
    @NotNull
    @Override
    public String toString() {
        return ReflectionObjectRenderer.INSTANCE.renderType(this.type);
    }
    
    @NotNull
    public final KotlinType getType() {
        return this.type;
    }
    
    public KTypeImpl(@NotNull final KotlinType type, @NotNull final Function0<? extends Type> computeJavaType) {
        Intrinsics.checkParameterIsNotNull(type, "type");
        Intrinsics.checkParameterIsNotNull(computeJavaType, "computeJavaType");
        this.type = type;
        this.javaType$delegate = (ReflectProperties.LazySoftVal)ReflectProperties.lazySoft((Function0<Object>)computeJavaType);
        this.classifier$delegate = (ReflectProperties.LazySoftVal)ReflectProperties.lazySoft((Function0<Object>)new KTypeImpl$classifier.KTypeImpl$classifier$2(this));
        this.arguments$delegate = (ReflectProperties.LazySoftVal)ReflectProperties.lazySoft((Function0<Object>)new KTypeImpl$arguments.KTypeImpl$arguments$2(this));
    }
}
