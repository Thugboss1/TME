// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.load.java.lazy.types;

import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.TypeCastException;
import kotlin.reflect.jvm.internal.impl.types.typeUtil.TypeUtilsKt;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.Nullable;
import kotlin.reflect.jvm.internal.impl.types.StarProjectionImpl;
import kotlin.reflect.jvm.internal.impl.types.TypeProjectionImpl;
import kotlin.reflect.jvm.internal.impl.types.StarProjectionImplKt;
import kotlin.reflect.jvm.internal.impl.load.java.components.TypeUsage;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.types.TypeProjection;
import org.jetbrains.annotations.NotNull;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.name.FqName;

public final class JavaTypeResolverKt
{
    private static final FqName JAVA_LANG_CLASS_FQ_NAME;
    
    @NotNull
    public static final TypeProjection makeStarProjection(@NotNull final TypeParameterDescriptor typeParameter, @NotNull final JavaTypeAttributes attr) {
        Intrinsics.checkParameterIsNotNull(typeParameter, "typeParameter");
        Intrinsics.checkParameterIsNotNull(attr, "attr");
        return (attr.getHowThisTypeIsUsed() == TypeUsage.SUPERTYPE) ? new TypeProjectionImpl(StarProjectionImplKt.starProjectionType(typeParameter)) : ((TypeProjection)new StarProjectionImpl(typeParameter));
    }
    
    @NotNull
    public static final JavaTypeAttributes toAttributes(@NotNull final TypeUsage $this$toAttributes, final boolean isForAnnotationParameter, @Nullable final TypeParameterDescriptor upperBoundForTypeParameter) {
        Intrinsics.checkParameterIsNotNull($this$toAttributes, "$this$toAttributes");
        return new JavaTypeAttributes($this$toAttributes, null, isForAnnotationParameter, upperBoundForTypeParameter, 2, null);
    }
    
    @NotNull
    public static final KotlinType getErasedUpperBound(@NotNull final TypeParameterDescriptor $this$getErasedUpperBound, @Nullable final TypeParameterDescriptor potentiallyRecursiveTypeParameter, @NotNull final Function0<? extends KotlinType> defaultValue) {
        Intrinsics.checkParameterIsNotNull($this$getErasedUpperBound, "$this$getErasedUpperBound");
        Intrinsics.checkParameterIsNotNull(defaultValue, "defaultValue");
        if ($this$getErasedUpperBound == potentiallyRecursiveTypeParameter) {
            return (KotlinType)defaultValue.invoke();
        }
        final List<KotlinType> upperBounds = $this$getErasedUpperBound.getUpperBounds();
        Intrinsics.checkExpressionValueIsNotNull(upperBounds, "upperBounds");
        final KotlinType firstUpperBound = (KotlinType)CollectionsKt___CollectionsKt.first((List<?>)upperBounds);
        if (firstUpperBound.getConstructor().getDeclarationDescriptor() instanceof ClassDescriptor) {
            final KotlinType kotlinType = firstUpperBound;
            Intrinsics.checkExpressionValueIsNotNull(kotlinType, "firstUpperBound");
            return TypeUtilsKt.replaceArgumentsWithStarProjections(kotlinType);
        }
        TypeParameterDescriptor typeParameterDescriptor;
        if ((typeParameterDescriptor = potentiallyRecursiveTypeParameter) == null) {
            typeParameterDescriptor = $this$getErasedUpperBound;
        }
        final TypeParameterDescriptor stopAt = typeParameterDescriptor;
        final ClassifierDescriptor declarationDescriptor = firstUpperBound.getConstructor().getDeclarationDescriptor();
        if (declarationDescriptor == null) {
            throw new TypeCastException("null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.TypeParameterDescriptor");
        }
        ClassifierDescriptor declarationDescriptor2;
        for (TypeParameterDescriptor current = (TypeParameterDescriptor)declarationDescriptor; Intrinsics.areEqual(current, stopAt) ^ true; current = (TypeParameterDescriptor)declarationDescriptor2) {
            final List<KotlinType> upperBounds2 = current.getUpperBounds();
            Intrinsics.checkExpressionValueIsNotNull(upperBounds2, "current.upperBounds");
            final KotlinType nextUpperBound = (KotlinType)CollectionsKt___CollectionsKt.first((List<?>)upperBounds2);
            if (nextUpperBound.getConstructor().getDeclarationDescriptor() instanceof ClassDescriptor) {
                final KotlinType kotlinType2 = nextUpperBound;
                Intrinsics.checkExpressionValueIsNotNull(kotlinType2, "nextUpperBound");
                return TypeUtilsKt.replaceArgumentsWithStarProjections(kotlinType2);
            }
            declarationDescriptor2 = nextUpperBound.getConstructor().getDeclarationDescriptor();
            if (declarationDescriptor2 == null) {
                throw new TypeCastException("null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.TypeParameterDescriptor");
            }
        }
        return (KotlinType)defaultValue.invoke();
    }
    
    static {
        JAVA_LANG_CLASS_FQ_NAME = new FqName("java.lang.Class");
    }
}
