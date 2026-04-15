// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.types.checker;

import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.typeUtil.TypeUtilsKt;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import org.jetbrains.annotations.Nullable;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import java.util.Collection;
import kotlin._Assertions;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.types.UnwrappedType;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import kotlin.reflect.jvm.internal.impl.types.TypeProjection;
import kotlin.reflect.jvm.internal.impl.resolve.calls.inference.CapturedTypeConstructor;

public final class NewCapturedTypeConstructor implements CapturedTypeConstructor
{
    @NotNull
    private final TypeProjection projection;
    private List<? extends UnwrappedType> supertypes;
    
    public final void initializeSupertypes(@NotNull final List<? extends UnwrappedType> supertypes) {
        Intrinsics.checkParameterIsNotNull(supertypes, "supertypes");
        final boolean b = this.supertypes == null;
        if (_Assertions.ENABLED && !b) {
            final int n = 0;
            throw new AssertionError((Object)("Already initialized! oldValue = " + this.supertypes + ", newValue = " + supertypes));
        }
        this.supertypes = supertypes;
    }
    
    @NotNull
    @Override
    public List<UnwrappedType> getSupertypes() {
        Object o;
        if ((o = this.supertypes) == null) {
            o = CollectionsKt__CollectionsKt.emptyList();
        }
        return (List<UnwrappedType>)o;
    }
    
    @NotNull
    @Override
    public List<TypeParameterDescriptor> getParameters() {
        return CollectionsKt__CollectionsKt.emptyList();
    }
    
    @Override
    public boolean isDenotable() {
        return false;
    }
    
    @Nullable
    @Override
    public ClassifierDescriptor getDeclarationDescriptor() {
        return null;
    }
    
    @NotNull
    @Override
    public KotlinBuiltIns getBuiltIns() {
        final KotlinType type = this.getProjection().getType();
        Intrinsics.checkExpressionValueIsNotNull(type, "projection.type");
        return TypeUtilsKt.getBuiltIns(type);
    }
    
    @NotNull
    @Override
    public String toString() {
        return "CapturedType(" + this.getProjection() + ')';
    }
    
    @NotNull
    @Override
    public TypeProjection getProjection() {
        return this.projection;
    }
    
    public NewCapturedTypeConstructor(@NotNull final TypeProjection projection, @Nullable final List<? extends UnwrappedType> supertypes) {
        Intrinsics.checkParameterIsNotNull(projection, "projection");
        this.projection = projection;
        this.supertypes = supertypes;
    }
}
