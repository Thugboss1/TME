// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.types;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import java.util.List;
import org.jetbrains.annotations.NotNull;

final class SimpleTypeImpl extends SimpleType
{
    @NotNull
    private final TypeConstructor constructor;
    @NotNull
    private final List<TypeProjection> arguments;
    private final boolean isMarkedNullable;
    @NotNull
    private final MemberScope memberScope;
    
    @NotNull
    @Override
    public Annotations getAnnotations() {
        return Annotations.Companion.getEMPTY();
    }
    
    @NotNull
    @Override
    public SimpleType replaceAnnotations(@NotNull final Annotations newAnnotations) {
        Intrinsics.checkParameterIsNotNull(newAnnotations, "newAnnotations");
        return newAnnotations.isEmpty() ? this : ((SimpleType)new AnnotatedSimpleType(this, newAnnotations));
    }
    
    @NotNull
    @Override
    public SimpleType makeNullableAsSpecified(final boolean newNullability) {
        return (newNullability == this.isMarkedNullable()) ? this : (newNullability ? new NullableSimpleType(this) : ((SimpleType)new NotNullSimpleType(this)));
    }
    
    @NotNull
    @Override
    public TypeConstructor getConstructor() {
        return this.constructor;
    }
    
    @NotNull
    @Override
    public List<TypeProjection> getArguments() {
        return this.arguments;
    }
    
    @Override
    public boolean isMarkedNullable() {
        return this.isMarkedNullable;
    }
    
    @NotNull
    @Override
    public MemberScope getMemberScope() {
        return this.memberScope;
    }
    
    public SimpleTypeImpl(@NotNull final TypeConstructor constructor, @NotNull final List<? extends TypeProjection> arguments, final boolean isMarkedNullable, @NotNull final MemberScope memberScope) {
        Intrinsics.checkParameterIsNotNull(constructor, "constructor");
        Intrinsics.checkParameterIsNotNull(arguments, "arguments");
        Intrinsics.checkParameterIsNotNull(memberScope, "memberScope");
        this.constructor = constructor;
        this.arguments = (List<TypeProjection>)arguments;
        this.isMarkedNullable = isMarkedNullable;
        this.memberScope = memberScope;
        if (this.getMemberScope() instanceof ErrorUtils.ErrorScope) {
            throw new IllegalStateException("SimpleTypeImpl should not be created for error type: " + this.getMemberScope() + '\n' + this.getConstructor());
        }
    }
}
