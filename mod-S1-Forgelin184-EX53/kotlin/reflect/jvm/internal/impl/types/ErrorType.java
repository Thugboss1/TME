// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.types;

import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.functions.Function1;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import org.jetbrains.annotations.NotNull;

public class ErrorType extends SimpleType
{
    @NotNull
    private final TypeConstructor constructor;
    @NotNull
    private final MemberScope memberScope;
    @NotNull
    private final List<TypeProjection> arguments;
    private final boolean isMarkedNullable;
    
    @NotNull
    @Override
    public Annotations getAnnotations() {
        return Annotations.Companion.getEMPTY();
    }
    
    @NotNull
    @Override
    public String toString() {
        return this.getConstructor().toString() + (this.getArguments().isEmpty() ? "" : CollectionsKt___CollectionsKt.joinToString((Iterable<?>)this.getArguments(), (CharSequence)", ", (CharSequence)"<", (CharSequence)">", -1, (CharSequence)"...", (Function1<? super Object, ? extends CharSequence>)null));
    }
    
    @NotNull
    @Override
    public SimpleType replaceAnnotations(@NotNull final Annotations newAnnotations) {
        Intrinsics.checkParameterIsNotNull(newAnnotations, "newAnnotations");
        return this;
    }
    
    @NotNull
    @Override
    public SimpleType makeNullableAsSpecified(final boolean newNullability) {
        return new ErrorType(this.getConstructor(), this.getMemberScope(), this.getArguments(), newNullability);
    }
    
    @NotNull
    @Override
    public TypeConstructor getConstructor() {
        return this.constructor;
    }
    
    @NotNull
    @Override
    public MemberScope getMemberScope() {
        return this.memberScope;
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
    
    @JvmOverloads
    public ErrorType(@NotNull final TypeConstructor constructor, @NotNull final MemberScope memberScope, @NotNull final List<? extends TypeProjection> arguments, final boolean isMarkedNullable) {
        Intrinsics.checkParameterIsNotNull(constructor, "constructor");
        Intrinsics.checkParameterIsNotNull(memberScope, "memberScope");
        Intrinsics.checkParameterIsNotNull(arguments, "arguments");
        this.constructor = constructor;
        this.memberScope = memberScope;
        this.arguments = (List<TypeProjection>)arguments;
        this.isMarkedNullable = isMarkedNullable;
    }
    
    @JvmOverloads
    public ErrorType(@NotNull final TypeConstructor constructor, @NotNull final MemberScope memberScope) {
        this(constructor, memberScope, null, false, 12, null);
    }
}
