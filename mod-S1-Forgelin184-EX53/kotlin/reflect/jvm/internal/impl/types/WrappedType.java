// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.types;

import kotlin.TypeCastException;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import org.jetbrains.annotations.NotNull;

public abstract class WrappedType extends KotlinType
{
    public boolean isComputed() {
        return true;
    }
    
    @NotNull
    protected abstract KotlinType getDelegate();
    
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
    public final UnwrappedType unwrap() {
        KotlinType result;
        for (result = this.getDelegate(); result instanceof WrappedType; result = ((WrappedType)result).getDelegate()) {}
        final KotlinType kotlinType = result;
        if (kotlinType == null) {
            throw new TypeCastException("null cannot be cast to non-null type org.jetbrains.kotlin.types.UnwrappedType");
        }
        return (UnwrappedType)kotlinType;
    }
    
    @NotNull
    @Override
    public String toString() {
        return this.isComputed() ? this.getDelegate().toString() : "<Not computed yet>";
    }
    
    public WrappedType() {
        super(null);
    }
}
