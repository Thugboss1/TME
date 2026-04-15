// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.types;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import org.jetbrains.annotations.NotNull;

public final class AbbreviatedType extends DelegatingSimpleType
{
    @NotNull
    private final SimpleType delegate;
    @NotNull
    private final SimpleType abbreviation;
    
    @NotNull
    public final SimpleType getExpandedType() {
        return this.getDelegate();
    }
    
    @NotNull
    @Override
    public AbbreviatedType replaceAnnotations(@NotNull final Annotations newAnnotations) {
        Intrinsics.checkParameterIsNotNull(newAnnotations, "newAnnotations");
        return new AbbreviatedType(this.getDelegate().replaceAnnotations(newAnnotations), this.abbreviation);
    }
    
    @NotNull
    @Override
    public AbbreviatedType makeNullableAsSpecified(final boolean newNullability) {
        return new AbbreviatedType(this.getDelegate().makeNullableAsSpecified(newNullability), this.abbreviation.makeNullableAsSpecified(newNullability));
    }
    
    @NotNull
    @Override
    protected SimpleType getDelegate() {
        return this.delegate;
    }
    
    @NotNull
    public final SimpleType getAbbreviation() {
        return this.abbreviation;
    }
    
    public AbbreviatedType(@NotNull final SimpleType delegate, @NotNull final SimpleType abbreviation) {
        Intrinsics.checkParameterIsNotNull(delegate, "delegate");
        Intrinsics.checkParameterIsNotNull(abbreviation, "abbreviation");
        this.delegate = delegate;
        this.abbreviation = abbreviation;
    }
}
