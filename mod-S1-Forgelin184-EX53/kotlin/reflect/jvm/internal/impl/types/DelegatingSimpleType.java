// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.types;

import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import org.jetbrains.annotations.NotNull;

public abstract class DelegatingSimpleType extends SimpleType
{
    @NotNull
    protected abstract SimpleType getDelegate();
    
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
}
