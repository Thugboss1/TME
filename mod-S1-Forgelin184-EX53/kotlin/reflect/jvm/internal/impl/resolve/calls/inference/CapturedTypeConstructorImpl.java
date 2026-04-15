// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.resolve.calls.inference;

import kotlin._Assertions;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import java.util.Collection;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import kotlin.reflect.jvm.internal.impl.types.TypeProjection;
import org.jetbrains.annotations.Nullable;
import kotlin.reflect.jvm.internal.impl.types.checker.NewCapturedTypeConstructor;

public final class CapturedTypeConstructorImpl implements CapturedTypeConstructor
{
    @Nullable
    private NewCapturedTypeConstructor newTypeConstructor;
    @NotNull
    private final TypeProjection projection;
    
    @Nullable
    public final NewCapturedTypeConstructor getNewTypeConstructor() {
        return this.newTypeConstructor;
    }
    
    public final void setNewTypeConstructor(@Nullable final NewCapturedTypeConstructor <set-?>) {
        this.newTypeConstructor = <set-?>;
    }
    
    @NotNull
    @Override
    public List<TypeParameterDescriptor> getParameters() {
        return CollectionsKt__CollectionsKt.emptyList();
    }
    
    @NotNull
    @Override
    public Collection<KotlinType> getSupertypes() {
        final KotlinType value = (this.getProjection().getProjectionKind() == Variance.OUT_VARIANCE) ? this.getProjection().getType() : this.getBuiltIns().getNullableAnyType();
        Intrinsics.checkExpressionValueIsNotNull(value, "if (projection.projectio\u2026 builtIns.nullableAnyType");
        final KotlinType superType = value;
        return CollectionsKt__CollectionsJVMKt.listOf(superType);
    }
    
    @Override
    public boolean isDenotable() {
        return false;
    }
    
    @Nullable
    public Void getDeclarationDescriptor() {
        return null;
    }
    
    @NotNull
    @Override
    public String toString() {
        return "CapturedTypeConstructor(" + this.getProjection() + ')';
    }
    
    @NotNull
    @Override
    public KotlinBuiltIns getBuiltIns() {
        final KotlinBuiltIns builtIns = this.getProjection().getType().getConstructor().getBuiltIns();
        Intrinsics.checkExpressionValueIsNotNull(builtIns, "projection.type.constructor.builtIns");
        return builtIns;
    }
    
    @NotNull
    @Override
    public TypeProjection getProjection() {
        return this.projection;
    }
    
    public CapturedTypeConstructorImpl(@NotNull final TypeProjection projection) {
        Intrinsics.checkParameterIsNotNull(projection, "projection");
        this.projection = projection;
        final boolean b = this.getProjection().getProjectionKind() != Variance.INVARIANT;
        if (_Assertions.ENABLED && !b) {
            final int n = 0;
            throw new AssertionError((Object)("Only nontrivial projections can be captured, not: " + this.getProjection()));
        }
    }
}
