// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.types;

import kotlin.reflect.jvm.internal.impl.types.checker.NullabilityChecker;
import kotlin.reflect.jvm.internal.impl.types.typeUtil.TypeUtilsKt;
import org.jetbrains.annotations.Nullable;
import kotlin._Assertions;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.types.checker.NewTypeVariableConstructor;
import org.jetbrains.annotations.NotNull;
import kotlin.reflect.jvm.internal.impl.types.model.DefinitelyNotNullTypeMarker;

public final class DefinitelyNotNullType extends DelegatingSimpleType implements CustomTypeVariable, DefinitelyNotNullTypeMarker
{
    @NotNull
    private final SimpleType original;
    public static final Companion Companion;
    
    @NotNull
    @Override
    protected SimpleType getDelegate() {
        return this.original;
    }
    
    @Override
    public boolean isMarkedNullable() {
        return false;
    }
    
    @Override
    public boolean isTypeVariable() {
        return this.getDelegate().getConstructor() instanceof NewTypeVariableConstructor || this.getDelegate().getConstructor().getDeclarationDescriptor() instanceof TypeParameterDescriptor;
    }
    
    @NotNull
    @Override
    public KotlinType substitutionResult(@NotNull final KotlinType replacement) {
        Intrinsics.checkParameterIsNotNull(replacement, "replacement");
        return SpecialTypesKt.makeDefinitelyNotNullOrNotNull(replacement.unwrap());
    }
    
    @NotNull
    @Override
    public DefinitelyNotNullType replaceAnnotations(@NotNull final Annotations newAnnotations) {
        Intrinsics.checkParameterIsNotNull(newAnnotations, "newAnnotations");
        return new DefinitelyNotNullType(this.getDelegate().replaceAnnotations(newAnnotations));
    }
    
    @NotNull
    @Override
    public SimpleType makeNullableAsSpecified(final boolean newNullability) {
        return newNullability ? this.getDelegate().makeNullableAsSpecified(newNullability) : this;
    }
    
    @NotNull
    @Override
    public String toString() {
        return this.getDelegate() + "!!";
    }
    
    @NotNull
    public final SimpleType getOriginal() {
        return this.original;
    }
    
    private DefinitelyNotNullType(final SimpleType original) {
        this.original = original;
    }
    
    static {
        Companion = new Companion(null);
    }
    
    public static final class Companion
    {
        @Nullable
        public final DefinitelyNotNullType makeDefinitelyNotNull$descriptors(@NotNull final UnwrappedType type) {
            Intrinsics.checkParameterIsNotNull(type, "type");
            DefinitelyNotNullType definitelyNotNullType;
            if (type instanceof DefinitelyNotNullType) {
                definitelyNotNullType = (DefinitelyNotNullType)type;
            }
            else if (this.makesSenseToBeDefinitelyNotNull(type)) {
                if (type instanceof FlexibleType) {
                    final boolean equal = Intrinsics.areEqual(((FlexibleType)type).getLowerBound().getConstructor(), ((FlexibleType)type).getUpperBound().getConstructor());
                    if (_Assertions.ENABLED && !equal) {
                        final int n = 0;
                        throw new AssertionError((Object)("DefinitelyNotNullType for flexible type (" + type + ") can be created only from type variable with the same constructor for bounds"));
                    }
                }
                definitelyNotNullType = new DefinitelyNotNullType(FlexibleTypesKt.lowerIfFlexible(type), null);
            }
            else {
                definitelyNotNullType = null;
            }
            return definitelyNotNullType;
        }
        
        private final boolean makesSenseToBeDefinitelyNotNull(final UnwrappedType type) {
            return TypeUtilsKt.canHaveUndefinedNullability(type) && !NullabilityChecker.INSTANCE.isSubtypeOfAny(type);
        }
        
        private Companion() {
        }
    }
}
