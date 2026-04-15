// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.types;

import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import org.jetbrains.annotations.NotNull;

public final class SimpleTypeWithEnhancement extends DelegatingSimpleType implements TypeWithEnhancement
{
    @NotNull
    private final SimpleType delegate;
    @NotNull
    private final KotlinType enhancement;
    
    @NotNull
    @Override
    public UnwrappedType getOrigin() {
        return this.getDelegate();
    }
    
    @NotNull
    @Override
    public SimpleType replaceAnnotations(@NotNull final Annotations newAnnotations) {
        Intrinsics.checkParameterIsNotNull(newAnnotations, "newAnnotations");
        final UnwrappedType wrapEnhancement = TypeWithEnhancementKt.wrapEnhancement(this.getOrigin().replaceAnnotations(newAnnotations), this.getEnhancement());
        if (wrapEnhancement == null) {
            throw new TypeCastException("null cannot be cast to non-null type org.jetbrains.kotlin.types.SimpleType");
        }
        return (SimpleType)wrapEnhancement;
    }
    
    @NotNull
    @Override
    public SimpleType makeNullableAsSpecified(final boolean newNullability) {
        final UnwrappedType wrapEnhancement = TypeWithEnhancementKt.wrapEnhancement(this.getOrigin().makeNullableAsSpecified(newNullability), this.getEnhancement().unwrap().makeNullableAsSpecified(newNullability));
        if (wrapEnhancement == null) {
            throw new TypeCastException("null cannot be cast to non-null type org.jetbrains.kotlin.types.SimpleType");
        }
        return (SimpleType)wrapEnhancement;
    }
    
    @NotNull
    @Override
    protected SimpleType getDelegate() {
        return this.delegate;
    }
    
    @NotNull
    @Override
    public KotlinType getEnhancement() {
        return this.enhancement;
    }
    
    public SimpleTypeWithEnhancement(@NotNull final SimpleType delegate, @NotNull final KotlinType enhancement) {
        Intrinsics.checkParameterIsNotNull(delegate, "delegate");
        Intrinsics.checkParameterIsNotNull(enhancement, "enhancement");
        this.delegate = delegate;
        this.enhancement = enhancement;
    }
}
