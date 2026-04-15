// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.types;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import org.jetbrains.annotations.NotNull;

public abstract class DelegatingSimpleTypeImpl extends DelegatingSimpleType
{
    @NotNull
    private final SimpleType delegate;
    
    @NotNull
    @Override
    public DelegatingSimpleTypeImpl replaceAnnotations(@NotNull final Annotations newAnnotations) {
        Intrinsics.checkParameterIsNotNull(newAnnotations, "newAnnotations");
        return (newAnnotations != this.getAnnotations()) ? new AnnotatedSimpleType(this, newAnnotations) : this;
    }
    
    @NotNull
    @Override
    public SimpleType makeNullableAsSpecified(final boolean newNullability) {
        if (newNullability == this.isMarkedNullable()) {
            return this;
        }
        return this.getDelegate().makeNullableAsSpecified(newNullability).replaceAnnotations(this.getAnnotations());
    }
    
    @NotNull
    @Override
    protected SimpleType getDelegate() {
        return this.delegate;
    }
    
    public DelegatingSimpleTypeImpl(@NotNull final SimpleType delegate) {
        Intrinsics.checkParameterIsNotNull(delegate, "delegate");
        this.delegate = delegate;
    }
}
