// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.load.java.lazy.types;

import kotlin._Assertions;
import kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeChecker;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import java.util.Collection;
import kotlin.jvm.functions.Function1;
import kotlin.reflect.jvm.internal.impl.types.typeUtil.TypeUtilsKt;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.renderer.DescriptorRendererOptions;
import kotlin.reflect.jvm.internal.impl.renderer.DescriptorRenderer;
import kotlin.reflect.jvm.internal.impl.types.UnwrappedType;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.types.TypeSubstitution;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import org.jetbrains.annotations.NotNull;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import kotlin.reflect.jvm.internal.impl.types.RawType;
import kotlin.reflect.jvm.internal.impl.types.FlexibleType;

public final class RawTypeImpl extends FlexibleType implements RawType
{
    @NotNull
    @Override
    public SimpleType getDelegate() {
        return this.getLowerBound();
    }
    
    @NotNull
    @Override
    public MemberScope getMemberScope() {
        ClassifierDescriptor declarationDescriptor;
        if (!((declarationDescriptor = this.getConstructor().getDeclarationDescriptor()) instanceof ClassDescriptor)) {
            declarationDescriptor = null;
        }
        final ClassDescriptor classDescriptor2 = (ClassDescriptor)declarationDescriptor;
        if (classDescriptor2 != null) {
            final ClassDescriptor classDescriptor = classDescriptor2;
            final MemberScope memberScope = classDescriptor.getMemberScope(RawSubstitution.INSTANCE);
            Intrinsics.checkExpressionValueIsNotNull(memberScope, "classDescriptor.getMemberScope(RawSubstitution)");
            return memberScope;
        }
        throw new IllegalStateException(("Incorrect classifier: " + this.getConstructor().getDeclarationDescriptor()).toString());
    }
    
    @NotNull
    @Override
    public RawTypeImpl replaceAnnotations(@NotNull final Annotations newAnnotations) {
        Intrinsics.checkParameterIsNotNull(newAnnotations, "newAnnotations");
        return new RawTypeImpl(this.getLowerBound().replaceAnnotations(newAnnotations), this.getUpperBound().replaceAnnotations(newAnnotations));
    }
    
    @NotNull
    @Override
    public RawTypeImpl makeNullableAsSpecified(final boolean newNullability) {
        return new RawTypeImpl(this.getLowerBound().makeNullableAsSpecified(newNullability), this.getUpperBound().makeNullableAsSpecified(newNullability));
    }
    
    @NotNull
    @Override
    public String render(@NotNull final DescriptorRenderer renderer, @NotNull final DescriptorRendererOptions options) {
        Intrinsics.checkParameterIsNotNull(renderer, "renderer");
        Intrinsics.checkParameterIsNotNull(options, "options");
        final RawTypeImpl$render.RawTypeImpl$render$1 $fun$onlyOutDiffers$1 = RawTypeImpl$render.RawTypeImpl$render$1.INSTANCE;
        final RawTypeImpl$render.RawTypeImpl$render$2 $fun$renderArguments$2 = new RawTypeImpl$render.RawTypeImpl$render$2(renderer);
        final RawTypeImpl$render.RawTypeImpl$render$3 $fun$replaceArgs$3 = RawTypeImpl$render.RawTypeImpl$render$3.INSTANCE;
        final String lowerRendered = renderer.renderType(this.getLowerBound());
        final String upperRendered = renderer.renderType(this.getUpperBound());
        if (options.getDebugMode()) {
            return "raw (" + lowerRendered + ".." + upperRendered + ')';
        }
        if (this.getUpperBound().getArguments().isEmpty()) {
            return renderer.renderFlexibleType(lowerRendered, upperRendered, TypeUtilsKt.getBuiltIns(this));
        }
        final List lowerArgs = $fun$renderArguments$2.invoke((KotlinType)this.getLowerBound());
        final List upperArgs = $fun$renderArguments$2.invoke((KotlinType)this.getUpperBound());
        final String newArgs = CollectionsKt___CollectionsKt.joinToString$default(lowerArgs, ", ", null, null, 0, null, (Function1)RawTypeImpl$render$newArgs.RawTypeImpl$render$newArgs$1.INSTANCE, 30, null);
        final Iterable $this$all$iv = CollectionsKt___CollectionsKt.zip((Iterable<?>)lowerArgs, (Iterable<?>)upperArgs);
        final int $i$f$all = 0;
        boolean b = false;
        Label_0300: {
            if ($this$all$iv instanceof Collection && ((Collection)$this$all$iv).isEmpty()) {
                b = true;
            }
            else {
                for (final Object element$iv : $this$all$iv) {
                    final Pair it = (Pair)element$iv;
                    final int n = 0;
                    if (!RawTypeImpl$render.RawTypeImpl$render$1.INSTANCE.invoke((String)it.getFirst(), (String)it.getSecond())) {
                        b = false;
                        break Label_0300;
                    }
                }
                b = true;
            }
        }
        final String newUpper = b ? $fun$replaceArgs$3.invoke(upperRendered, newArgs) : upperRendered;
        final String newLower = $fun$replaceArgs$3.invoke(lowerRendered, newArgs);
        if (Intrinsics.areEqual(newLower, newUpper)) {
            return newLower;
        }
        return renderer.renderFlexibleType(newLower, newUpper, TypeUtilsKt.getBuiltIns(this));
    }
    
    public RawTypeImpl(@NotNull final SimpleType lowerBound, @NotNull final SimpleType upperBound) {
        Intrinsics.checkParameterIsNotNull(lowerBound, "lowerBound");
        Intrinsics.checkParameterIsNotNull(upperBound, "upperBound");
        super(lowerBound, upperBound);
        final boolean subtype = KotlinTypeChecker.DEFAULT.isSubtypeOf(lowerBound, upperBound);
        if (_Assertions.ENABLED && !subtype) {
            final int n = 0;
            throw new AssertionError((Object)("Lower bound " + lowerBound + " of a flexible type must be a subtype of the upper bound " + upperBound));
        }
    }
}
