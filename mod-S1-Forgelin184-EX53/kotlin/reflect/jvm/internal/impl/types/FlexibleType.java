// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.types;

import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.renderer.DescriptorRendererOptions;
import kotlin.reflect.jvm.internal.impl.renderer.DescriptorRenderer;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import kotlin.reflect.jvm.internal.impl.types.model.FlexibleTypeMarker;

public abstract class FlexibleType extends UnwrappedType implements SubtypingRepresentatives, FlexibleTypeMarker
{
    @NotNull
    private final SimpleType lowerBound;
    @NotNull
    private final SimpleType upperBound;
    
    @NotNull
    public abstract SimpleType getDelegate();
    
    @NotNull
    @Override
    public KotlinType getSubTypeRepresentative() {
        return this.lowerBound;
    }
    
    @NotNull
    @Override
    public KotlinType getSuperTypeRepresentative() {
        return this.upperBound;
    }
    
    @Override
    public boolean sameTypeConstructor(@NotNull final KotlinType type) {
        Intrinsics.checkParameterIsNotNull(type, "type");
        return false;
    }
    
    @NotNull
    public abstract String render(@NotNull final DescriptorRenderer p0, @NotNull final DescriptorRendererOptions p1);
    
    @NotNull
    @Override
    public Annotations getAnnotations() {
        return this.getDelegate().getAnnotations();
    }
    
    @NotNull
    @Override
    public TypeConstructor getConstructor() {
        return this.getDelegate().getConstructor();
    }
    
    @NotNull
    @Override
    public List<TypeProjection> getArguments() {
        return this.getDelegate().getArguments();
    }
    
    @Override
    public boolean isMarkedNullable() {
        return this.getDelegate().isMarkedNullable();
    }
    
    @NotNull
    @Override
    public MemberScope getMemberScope() {
        return this.getDelegate().getMemberScope();
    }
    
    @NotNull
    @Override
    public String toString() {
        return DescriptorRenderer.DEBUG_TEXT.renderType(this);
    }
    
    @NotNull
    public final SimpleType getLowerBound() {
        return this.lowerBound;
    }
    
    @NotNull
    public final SimpleType getUpperBound() {
        return this.upperBound;
    }
    
    public FlexibleType(@NotNull final SimpleType lowerBound, @NotNull final SimpleType upperBound) {
        Intrinsics.checkParameterIsNotNull(lowerBound, "lowerBound");
        Intrinsics.checkParameterIsNotNull(upperBound, "upperBound");
        super(null);
        this.lowerBound = lowerBound;
        this.upperBound = upperBound;
    }
}
