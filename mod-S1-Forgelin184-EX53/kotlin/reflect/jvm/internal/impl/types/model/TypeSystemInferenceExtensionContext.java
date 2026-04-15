// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.types.model;

import java.util.List;
import org.jetbrains.annotations.Nullable;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

public interface TypeSystemInferenceExtensionContext extends TypeSystemCommonSuperTypesContext, TypeSystemContext
{
    public static final class DefaultImpls
    {
        @NotNull
        public static TypeConstructorMarker typeConstructor(final TypeSystemInferenceExtensionContext $this, @NotNull final KotlinTypeMarker $this$typeConstructor) {
            Intrinsics.checkParameterIsNotNull($this$typeConstructor, "$this$typeConstructor");
            return TypeSystemContext.DefaultImpls.typeConstructor($this, $this$typeConstructor);
        }
        
        @Nullable
        public static TypeArgumentMarker getArgumentOrNull(final TypeSystemInferenceExtensionContext $this, @NotNull final SimpleTypeMarker $this$getArgumentOrNull, final int index) {
            Intrinsics.checkParameterIsNotNull($this$getArgumentOrNull, "$this$getArgumentOrNull");
            return TypeSystemContext.DefaultImpls.getArgumentOrNull($this, $this$getArgumentOrNull, index);
        }
        
        @NotNull
        public static SimpleTypeMarker lowerBoundIfFlexible(final TypeSystemInferenceExtensionContext $this, @NotNull final KotlinTypeMarker $this$lowerBoundIfFlexible) {
            Intrinsics.checkParameterIsNotNull($this$lowerBoundIfFlexible, "$this$lowerBoundIfFlexible");
            return TypeSystemContext.DefaultImpls.lowerBoundIfFlexible($this, $this$lowerBoundIfFlexible);
        }
        
        @NotNull
        public static SimpleTypeMarker upperBoundIfFlexible(final TypeSystemInferenceExtensionContext $this, @NotNull final KotlinTypeMarker $this$upperBoundIfFlexible) {
            Intrinsics.checkParameterIsNotNull($this$upperBoundIfFlexible, "$this$upperBoundIfFlexible");
            return TypeSystemContext.DefaultImpls.upperBoundIfFlexible($this, $this$upperBoundIfFlexible);
        }
        
        public static boolean isDynamic(final TypeSystemInferenceExtensionContext $this, @NotNull final KotlinTypeMarker $this$isDynamic) {
            Intrinsics.checkParameterIsNotNull($this$isDynamic, "$this$isDynamic");
            return TypeSystemContext.DefaultImpls.isDynamic($this, $this$isDynamic);
        }
        
        public static boolean isDefinitelyNotNullType(final TypeSystemInferenceExtensionContext $this, @NotNull final KotlinTypeMarker $this$isDefinitelyNotNullType) {
            Intrinsics.checkParameterIsNotNull($this$isDefinitelyNotNullType, "$this$isDefinitelyNotNullType");
            return TypeSystemContext.DefaultImpls.isDefinitelyNotNullType($this, $this$isDefinitelyNotNullType);
        }
        
        public static boolean hasFlexibleNullability(final TypeSystemInferenceExtensionContext $this, @NotNull final KotlinTypeMarker $this$hasFlexibleNullability) {
            Intrinsics.checkParameterIsNotNull($this$hasFlexibleNullability, "$this$hasFlexibleNullability");
            return TypeSystemContext.DefaultImpls.hasFlexibleNullability($this, $this$hasFlexibleNullability);
        }
        
        public static boolean isNothing(final TypeSystemInferenceExtensionContext $this, @NotNull final KotlinTypeMarker $this$isNothing) {
            Intrinsics.checkParameterIsNotNull($this$isNothing, "$this$isNothing");
            return TypeSystemContext.DefaultImpls.isNothing($this, $this$isNothing);
        }
        
        public static boolean isClassType(final TypeSystemInferenceExtensionContext $this, @NotNull final SimpleTypeMarker $this$isClassType) {
            Intrinsics.checkParameterIsNotNull($this$isClassType, "$this$isClassType");
            return TypeSystemContext.DefaultImpls.isClassType($this, $this$isClassType);
        }
        
        @Nullable
        public static List<SimpleTypeMarker> fastCorrespondingSupertypes(final TypeSystemInferenceExtensionContext $this, @NotNull final SimpleTypeMarker $this$fastCorrespondingSupertypes, @NotNull final TypeConstructorMarker constructor) {
            Intrinsics.checkParameterIsNotNull($this$fastCorrespondingSupertypes, "$this$fastCorrespondingSupertypes");
            Intrinsics.checkParameterIsNotNull(constructor, "constructor");
            return TypeSystemContext.DefaultImpls.fastCorrespondingSupertypes($this, $this$fastCorrespondingSupertypes, constructor);
        }
        
        public static boolean isIntegerLiteralType(final TypeSystemInferenceExtensionContext $this, @NotNull final SimpleTypeMarker $this$isIntegerLiteralType) {
            Intrinsics.checkParameterIsNotNull($this$isIntegerLiteralType, "$this$isIntegerLiteralType");
            return TypeSystemContext.DefaultImpls.isIntegerLiteralType($this, $this$isIntegerLiteralType);
        }
        
        @NotNull
        public static TypeArgumentMarker get(final TypeSystemInferenceExtensionContext $this, @NotNull final TypeArgumentListMarker $this$get, final int index) {
            Intrinsics.checkParameterIsNotNull($this$get, "$this$get");
            return TypeSystemContext.DefaultImpls.get($this, $this$get, index);
        }
        
        public static int size(final TypeSystemInferenceExtensionContext $this, @NotNull final TypeArgumentListMarker $this$size) {
            Intrinsics.checkParameterIsNotNull($this$size, "$this$size");
            return TypeSystemContext.DefaultImpls.size($this, $this$size);
        }
    }
}
