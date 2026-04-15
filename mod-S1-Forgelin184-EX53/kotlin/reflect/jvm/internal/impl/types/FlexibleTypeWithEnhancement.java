// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.types;

import kotlin.reflect.jvm.internal.impl.renderer.DescriptorRendererOptions;
import kotlin.reflect.jvm.internal.impl.renderer.DescriptorRenderer;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import org.jetbrains.annotations.NotNull;

public final class FlexibleTypeWithEnhancement extends FlexibleType implements TypeWithEnhancement
{
    @NotNull
    private final FlexibleType origin;
    @NotNull
    private final KotlinType enhancement;
    
    @NotNull
    @Override
    public UnwrappedType replaceAnnotations(@NotNull final Annotations newAnnotations) {
        Intrinsics.checkParameterIsNotNull(newAnnotations, "newAnnotations");
        return TypeWithEnhancementKt.wrapEnhancement(this.getOrigin().replaceAnnotations(newAnnotations), this.getEnhancement());
    }
    
    @NotNull
    @Override
    public UnwrappedType makeNullableAsSpecified(final boolean newNullability) {
        return TypeWithEnhancementKt.wrapEnhancement(this.getOrigin().makeNullableAsSpecified(newNullability), this.getEnhancement().unwrap().makeNullableAsSpecified(newNullability));
    }
    
    @NotNull
    @Override
    public String render(@NotNull final DescriptorRenderer renderer, @NotNull final DescriptorRendererOptions options) {
        Intrinsics.checkParameterIsNotNull(renderer, "renderer");
        Intrinsics.checkParameterIsNotNull(options, "options");
        if (options.getEnhancedTypes()) {
            return renderer.renderType(this.getEnhancement());
        }
        return this.getOrigin().render(renderer, options);
    }
    
    @NotNull
    @Override
    public SimpleType getDelegate() {
        return this.getOrigin().getDelegate();
    }
    
    @NotNull
    @Override
    public FlexibleType getOrigin() {
        return this.origin;
    }
    
    @NotNull
    @Override
    public KotlinType getEnhancement() {
        return this.enhancement;
    }
    
    public FlexibleTypeWithEnhancement(@NotNull final FlexibleType origin, @NotNull final KotlinType enhancement) {
        Intrinsics.checkParameterIsNotNull(origin, "origin");
        Intrinsics.checkParameterIsNotNull(enhancement, "enhancement");
        super(origin.getLowerBound(), origin.getUpperBound());
        this.origin = origin;
        this.enhancement = enhancement;
    }
}
