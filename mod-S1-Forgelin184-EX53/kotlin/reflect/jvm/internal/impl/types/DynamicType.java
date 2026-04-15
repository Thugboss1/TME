// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.types;

import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import kotlin.reflect.jvm.internal.impl.renderer.DescriptorRendererOptions;
import kotlin.reflect.jvm.internal.impl.renderer.DescriptorRenderer;
import kotlin.reflect.jvm.internal.impl.types.typeUtil.TypeUtilsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.types.model.DynamicTypeMarker;

public final class DynamicType extends FlexibleType implements DynamicTypeMarker
{
    @NotNull
    private final Annotations annotations;
    
    @NotNull
    @Override
    public SimpleType getDelegate() {
        return this.getUpperBound();
    }
    
    @NotNull
    @Override
    public DynamicType makeNullableAsSpecified(final boolean newNullability) {
        return this;
    }
    
    @Override
    public boolean isMarkedNullable() {
        return false;
    }
    
    @NotNull
    @Override
    public DynamicType replaceAnnotations(@NotNull final Annotations newAnnotations) {
        Intrinsics.checkParameterIsNotNull(newAnnotations, "newAnnotations");
        return new DynamicType(TypeUtilsKt.getBuiltIns(this.getDelegate()), newAnnotations);
    }
    
    @NotNull
    @Override
    public String render(@NotNull final DescriptorRenderer renderer, @NotNull final DescriptorRendererOptions options) {
        Intrinsics.checkParameterIsNotNull(renderer, "renderer");
        Intrinsics.checkParameterIsNotNull(options, "options");
        return "dynamic";
    }
    
    @NotNull
    @Override
    public Annotations getAnnotations() {
        return this.annotations;
    }
    
    public DynamicType(@NotNull final KotlinBuiltIns builtIns, @NotNull final Annotations annotations) {
        Intrinsics.checkParameterIsNotNull(builtIns, "builtIns");
        Intrinsics.checkParameterIsNotNull(annotations, "annotations");
        final SimpleType nothingType = builtIns.getNothingType();
        Intrinsics.checkExpressionValueIsNotNull(nothingType, "builtIns.nothingType");
        final SimpleType nullableAnyType = builtIns.getNullableAnyType();
        Intrinsics.checkExpressionValueIsNotNull(nullableAnyType, "builtIns.nullableAnyType");
        super(nothingType, nullableAnyType);
        this.annotations = annotations;
    }
}
