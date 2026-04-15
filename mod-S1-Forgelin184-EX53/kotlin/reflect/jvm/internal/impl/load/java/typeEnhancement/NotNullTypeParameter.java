// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement;

import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.types.UnwrappedType;
import kotlin.reflect.jvm.internal.impl.types.TypeWithEnhancementKt;
import kotlin.reflect.jvm.internal.impl.types.KotlinTypeFactory;
import kotlin.reflect.jvm.internal.impl.types.FlexibleType;
import kotlin.reflect.jvm.internal.impl.types.typeUtil.TypeUtilsKt;
import kotlin.reflect.jvm.internal.impl.types.TypeUtils;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import org.jetbrains.annotations.NotNull;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import kotlin.reflect.jvm.internal.impl.types.NotNullTypeVariable;
import kotlin.reflect.jvm.internal.impl.types.DelegatingSimpleType;

public final class NotNullTypeParameter extends DelegatingSimpleType implements NotNullTypeVariable
{
    @NotNull
    private final SimpleType delegate;
    
    @Override
    public boolean isTypeVariable() {
        return true;
    }
    
    @NotNull
    @Override
    public KotlinType substitutionResult(@NotNull final KotlinType replacement) {
        Intrinsics.checkParameterIsNotNull(replacement, "replacement");
        final UnwrappedType unwrappedType = replacement.unwrap();
        if (!TypeUtils.isNullableType(unwrappedType) && !TypeUtilsKt.isTypeParameter(unwrappedType)) {
            return unwrappedType;
        }
        final UnwrappedType unwrappedType2 = unwrappedType;
        KotlinType kotlinType;
        if (unwrappedType2 instanceof SimpleType) {
            kotlinType = this.prepareReplacement((SimpleType)unwrappedType);
        }
        else {
            if (!(unwrappedType2 instanceof FlexibleType)) {
                throw new IllegalStateException(("Incorrect type: " + unwrappedType).toString());
            }
            kotlinType = TypeWithEnhancementKt.wrapEnhancement(KotlinTypeFactory.flexibleType(this.prepareReplacement(((FlexibleType)unwrappedType).getLowerBound()), this.prepareReplacement(((FlexibleType)unwrappedType).getUpperBound())), TypeWithEnhancementKt.getEnhancement(unwrappedType));
        }
        return kotlinType;
    }
    
    @Override
    public boolean isMarkedNullable() {
        return false;
    }
    
    private final SimpleType prepareReplacement(@NotNull final SimpleType $this$prepareReplacement) {
        final SimpleType result = $this$prepareReplacement.makeNullableAsSpecified(false);
        if (!TypeUtilsKt.isTypeParameter($this$prepareReplacement)) {
            return result;
        }
        return new NotNullTypeParameter(result);
    }
    
    @NotNull
    @Override
    public NotNullTypeParameter replaceAnnotations(@NotNull final Annotations newAnnotations) {
        Intrinsics.checkParameterIsNotNull(newAnnotations, "newAnnotations");
        return new NotNullTypeParameter(this.getDelegate().replaceAnnotations(newAnnotations));
    }
    
    @NotNull
    @Override
    public SimpleType makeNullableAsSpecified(final boolean newNullability) {
        return newNullability ? this.getDelegate().makeNullableAsSpecified(true) : this;
    }
    
    @NotNull
    @Override
    protected SimpleType getDelegate() {
        return this.delegate;
    }
    
    public NotNullTypeParameter(@NotNull final SimpleType delegate) {
        Intrinsics.checkParameterIsNotNull(delegate, "delegate");
        this.delegate = delegate;
    }
}
