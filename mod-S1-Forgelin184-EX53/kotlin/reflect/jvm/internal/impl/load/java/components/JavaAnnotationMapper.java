// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.load.java.components;

import kotlin.TuplesKt;
import kotlin.Pair;
import java.lang.annotation.Documented;
import java.lang.annotation.Retention;
import java.lang.annotation.Target;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaAnnotationOwner;
import org.jetbrains.annotations.Nullable;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaAnnotationDescriptor;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotationDescriptor;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.LazyJavaResolverContext;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaAnnotation;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.name.FqName;

public final class JavaAnnotationMapper
{
    private static final FqName JAVA_TARGET_FQ_NAME;
    private static final FqName JAVA_RETENTION_FQ_NAME;
    private static final FqName JAVA_DEPRECATED_FQ_NAME;
    private static final FqName JAVA_DOCUMENTED_FQ_NAME;
    private static final FqName JAVA_REPEATABLE_FQ_NAME;
    @NotNull
    private static final Name DEPRECATED_ANNOTATION_MESSAGE;
    @NotNull
    private static final Name TARGET_ANNOTATION_ALLOWED_TARGETS;
    @NotNull
    private static final Name RETENTION_ANNOTATION_VALUE;
    private static final Map<FqName, FqName> kotlinToJavaNameMap;
    @NotNull
    private static final Map<FqName, FqName> javaToKotlinNameMap;
    public static final JavaAnnotationMapper INSTANCE;
    
    @NotNull
    public final Name getDEPRECATED_ANNOTATION_MESSAGE$descriptors_jvm() {
        return JavaAnnotationMapper.DEPRECATED_ANNOTATION_MESSAGE;
    }
    
    @NotNull
    public final Name getTARGET_ANNOTATION_ALLOWED_TARGETS$descriptors_jvm() {
        return JavaAnnotationMapper.TARGET_ANNOTATION_ALLOWED_TARGETS;
    }
    
    @NotNull
    public final Name getRETENTION_ANNOTATION_VALUE$descriptors_jvm() {
        return JavaAnnotationMapper.RETENTION_ANNOTATION_VALUE;
    }
    
    @Nullable
    public final AnnotationDescriptor mapOrResolveJavaAnnotation(@NotNull final JavaAnnotation annotation, @NotNull final LazyJavaResolverContext c) {
        Intrinsics.checkParameterIsNotNull(annotation, "annotation");
        Intrinsics.checkParameterIsNotNull(c, "c");
        final ClassId classId = annotation.getClassId();
        AnnotationDescriptor annotationDescriptor;
        if (Intrinsics.areEqual(classId, ClassId.topLevel(JavaAnnotationMapper.JAVA_TARGET_FQ_NAME))) {
            annotationDescriptor = new JavaTargetAnnotationDescriptor(annotation, c);
        }
        else if (Intrinsics.areEqual(classId, ClassId.topLevel(JavaAnnotationMapper.JAVA_RETENTION_FQ_NAME))) {
            annotationDescriptor = new JavaRetentionAnnotationDescriptor(annotation, c);
        }
        else if (Intrinsics.areEqual(classId, ClassId.topLevel(JavaAnnotationMapper.JAVA_REPEATABLE_FQ_NAME))) {
            final FqName repeatable = KotlinBuiltIns.FQ_NAMES.repeatable;
            Intrinsics.checkExpressionValueIsNotNull(repeatable, "KotlinBuiltIns.FQ_NAMES.repeatable");
            annotationDescriptor = new JavaAnnotationDescriptor(c, annotation, repeatable);
        }
        else if (Intrinsics.areEqual(classId, ClassId.topLevel(JavaAnnotationMapper.JAVA_DOCUMENTED_FQ_NAME))) {
            final FqName mustBeDocumented = KotlinBuiltIns.FQ_NAMES.mustBeDocumented;
            Intrinsics.checkExpressionValueIsNotNull(mustBeDocumented, "KotlinBuiltIns.FQ_NAMES.mustBeDocumented");
            annotationDescriptor = new JavaAnnotationDescriptor(c, annotation, mustBeDocumented);
        }
        else {
            annotationDescriptor = (Intrinsics.areEqual(classId, ClassId.topLevel(JavaAnnotationMapper.JAVA_DEPRECATED_FQ_NAME)) ? null : ((AnnotationDescriptor)new LazyJavaAnnotationDescriptor(c, annotation)));
        }
        return annotationDescriptor;
    }
    
    @Nullable
    public final AnnotationDescriptor findMappedJavaAnnotation(@NotNull final FqName kotlinName, @NotNull final JavaAnnotationOwner annotationOwner, @NotNull final LazyJavaResolverContext c) {
        Intrinsics.checkParameterIsNotNull(kotlinName, "kotlinName");
        Intrinsics.checkParameterIsNotNull(annotationOwner, "annotationOwner");
        Intrinsics.checkParameterIsNotNull(c, "c");
        if (Intrinsics.areEqual(kotlinName, KotlinBuiltIns.FQ_NAMES.deprecated)) {
            final JavaAnnotation javaAnnotation = annotationOwner.findAnnotation(JavaAnnotationMapper.JAVA_DEPRECATED_FQ_NAME);
            if (javaAnnotation != null || annotationOwner.isDeprecatedInJavaDoc()) {
                return new JavaDeprecatedAnnotationDescriptor(javaAnnotation, c);
            }
        }
        final FqName fqName = JavaAnnotationMapper.kotlinToJavaNameMap.get(kotlinName);
        AnnotationDescriptor mapOrResolveJavaAnnotation;
        if (fqName != null) {
            final FqName javaName = fqName;
            final int n = 0;
            final JavaAnnotation annotation2 = annotationOwner.findAnnotation(javaName);
            if (annotation2 != null) {
                final JavaAnnotation annotation = annotation2;
                final int n2 = 0;
                mapOrResolveJavaAnnotation = JavaAnnotationMapper.INSTANCE.mapOrResolveJavaAnnotation(annotation, c);
            }
            else {
                mapOrResolveJavaAnnotation = null;
            }
        }
        else {
            mapOrResolveJavaAnnotation = null;
        }
        return mapOrResolveJavaAnnotation;
    }
    
    private JavaAnnotationMapper() {
    }
    
    static {
        INSTANCE = new JavaAnnotationMapper();
        JAVA_TARGET_FQ_NAME = new FqName(Target.class.getCanonicalName());
        JAVA_RETENTION_FQ_NAME = new FqName(Retention.class.getCanonicalName());
        JAVA_DEPRECATED_FQ_NAME = new FqName(Deprecated.class.getCanonicalName());
        JAVA_DOCUMENTED_FQ_NAME = new FqName(Documented.class.getCanonicalName());
        JAVA_REPEATABLE_FQ_NAME = new FqName("java.lang.annotation.Repeatable");
        final Name identifier = Name.identifier("message");
        Intrinsics.checkExpressionValueIsNotNull(identifier, "Name.identifier(\"message\")");
        DEPRECATED_ANNOTATION_MESSAGE = identifier;
        final Name identifier2 = Name.identifier("allowedTargets");
        Intrinsics.checkExpressionValueIsNotNull(identifier2, "Name.identifier(\"allowedTargets\")");
        TARGET_ANNOTATION_ALLOWED_TARGETS = identifier2;
        final Name identifier3 = Name.identifier("value");
        Intrinsics.checkExpressionValueIsNotNull(identifier3, "Name.identifier(\"value\")");
        RETENTION_ANNOTATION_VALUE = identifier3;
        kotlinToJavaNameMap = MapsKt__MapsKt.mapOf(TuplesKt.to(KotlinBuiltIns.FQ_NAMES.target, JavaAnnotationMapper.JAVA_TARGET_FQ_NAME), TuplesKt.to(KotlinBuiltIns.FQ_NAMES.retention, JavaAnnotationMapper.JAVA_RETENTION_FQ_NAME), TuplesKt.to(KotlinBuiltIns.FQ_NAMES.repeatable, JavaAnnotationMapper.JAVA_REPEATABLE_FQ_NAME), TuplesKt.to(KotlinBuiltIns.FQ_NAMES.mustBeDocumented, JavaAnnotationMapper.JAVA_DOCUMENTED_FQ_NAME));
        javaToKotlinNameMap = MapsKt__MapsKt.mapOf(TuplesKt.to(JavaAnnotationMapper.JAVA_TARGET_FQ_NAME, KotlinBuiltIns.FQ_NAMES.target), TuplesKt.to(JavaAnnotationMapper.JAVA_RETENTION_FQ_NAME, KotlinBuiltIns.FQ_NAMES.retention), TuplesKt.to(JavaAnnotationMapper.JAVA_DEPRECATED_FQ_NAME, KotlinBuiltIns.FQ_NAMES.deprecated), TuplesKt.to(JavaAnnotationMapper.JAVA_REPEATABLE_FQ_NAME, KotlinBuiltIns.FQ_NAMES.repeatable), TuplesKt.to(JavaAnnotationMapper.JAVA_DOCUMENTED_FQ_NAME, KotlinBuiltIns.FQ_NAMES.mustBeDocumented));
    }
}
