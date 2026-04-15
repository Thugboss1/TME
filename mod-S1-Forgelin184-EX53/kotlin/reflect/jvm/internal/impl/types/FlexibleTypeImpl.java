// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.types;

import kotlin.reflect.jvm.internal.impl.types.typeUtil.TypeUtilsKt;
import kotlin.reflect.jvm.internal.impl.renderer.DescriptorRendererOptions;
import kotlin.reflect.jvm.internal.impl.renderer.DescriptorRenderer;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.NoWhenBranchMatchedException;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import org.jetbrains.annotations.NotNull;
import kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeChecker;
import kotlin.jvm.internal.Intrinsics;
import kotlin._Assertions;
import kotlin.jvm.JvmField;

public final class FlexibleTypeImpl extends FlexibleType implements CustomTypeVariable
{
    private boolean assertionsDone;
    @JvmField
    public static boolean RUN_SLOW_ASSERTIONS;
    public static final Companion Companion;
    
    private final void runAssertions() {
        if (!FlexibleTypeImpl.RUN_SLOW_ASSERTIONS || this.assertionsDone) {
            return;
        }
        this.assertionsDone = true;
        final boolean b = !FlexibleTypesKt.isFlexible(this.getLowerBound());
        if (_Assertions.ENABLED && !b) {
            final int n = 0;
            throw new AssertionError((Object)("Lower bound of a flexible type can not be flexible: " + this.getLowerBound()));
        }
        final boolean b2 = !FlexibleTypesKt.isFlexible(this.getUpperBound());
        if (_Assertions.ENABLED && !b2) {
            final int n2 = 0;
            throw new AssertionError((Object)("Upper bound of a flexible type can not be flexible: " + this.getUpperBound()));
        }
        final boolean b3 = Intrinsics.areEqual(this.getLowerBound(), this.getUpperBound()) ^ true;
        if (_Assertions.ENABLED && !b3) {
            final int n3 = 0;
            throw new AssertionError((Object)("Lower and upper bounds are equal: " + this.getLowerBound() + " == " + this.getUpperBound()));
        }
        final boolean subtype = KotlinTypeChecker.DEFAULT.isSubtypeOf(this.getLowerBound(), this.getUpperBound());
        if (_Assertions.ENABLED && !subtype) {
            final int n4 = 0;
            throw new AssertionError((Object)("Lower bound " + this.getLowerBound() + " of a flexible type must be a subtype of the upper bound " + this.getUpperBound()));
        }
    }
    
    @NotNull
    @Override
    public SimpleType getDelegate() {
        this.runAssertions();
        return this.getLowerBound();
    }
    
    @Override
    public boolean isTypeVariable() {
        return this.getLowerBound().getConstructor().getDeclarationDescriptor() instanceof TypeParameterDescriptor && Intrinsics.areEqual(this.getLowerBound().getConstructor(), this.getUpperBound().getConstructor());
    }
    
    @NotNull
    @Override
    public KotlinType substitutionResult(@NotNull final KotlinType replacement) {
        Intrinsics.checkParameterIsNotNull(replacement, "replacement");
        final UnwrappedType unwrap;
        final UnwrappedType unwrapped = unwrap = replacement.unwrap();
        UnwrappedType flexibleType;
        if (unwrap instanceof FlexibleType) {
            flexibleType = unwrapped;
        }
        else {
            if (!(unwrap instanceof SimpleType)) {
                throw new NoWhenBranchMatchedException();
            }
            flexibleType = KotlinTypeFactory.flexibleType((SimpleType)unwrapped, ((SimpleType)unwrapped).makeNullableAsSpecified(true));
        }
        return TypeWithEnhancementKt.inheritEnhancement(flexibleType, unwrapped);
    }
    
    @NotNull
    @Override
    public UnwrappedType replaceAnnotations(@NotNull final Annotations newAnnotations) {
        Intrinsics.checkParameterIsNotNull(newAnnotations, "newAnnotations");
        return KotlinTypeFactory.flexibleType(this.getLowerBound().replaceAnnotations(newAnnotations), this.getUpperBound().replaceAnnotations(newAnnotations));
    }
    
    @NotNull
    @Override
    public String render(@NotNull final DescriptorRenderer renderer, @NotNull final DescriptorRendererOptions options) {
        Intrinsics.checkParameterIsNotNull(renderer, "renderer");
        Intrinsics.checkParameterIsNotNull(options, "options");
        if (options.getDebugMode()) {
            return '(' + renderer.renderType(this.getLowerBound()) + ".." + renderer.renderType(this.getUpperBound()) + ')';
        }
        return renderer.renderFlexibleType(renderer.renderType(this.getLowerBound()), renderer.renderType(this.getUpperBound()), TypeUtilsKt.getBuiltIns(this));
    }
    
    @NotNull
    @Override
    public UnwrappedType makeNullableAsSpecified(final boolean newNullability) {
        return KotlinTypeFactory.flexibleType(this.getLowerBound().makeNullableAsSpecified(newNullability), this.getUpperBound().makeNullableAsSpecified(newNullability));
    }
    
    public FlexibleTypeImpl(@NotNull final SimpleType lowerBound, @NotNull final SimpleType upperBound) {
        Intrinsics.checkParameterIsNotNull(lowerBound, "lowerBound");
        Intrinsics.checkParameterIsNotNull(upperBound, "upperBound");
        super(lowerBound, upperBound);
    }
    
    static {
        Companion = new Companion(null);
    }
    
    public static final class Companion
    {
        private Companion() {
        }
    }
}
