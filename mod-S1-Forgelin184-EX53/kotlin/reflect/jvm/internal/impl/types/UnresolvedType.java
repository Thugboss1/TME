// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.types;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import java.util.List;
import org.jetbrains.annotations.NotNull;

public final class UnresolvedType extends ErrorType
{
    @NotNull
    private final String presentableName;
    
    @NotNull
    @Override
    public SimpleType makeNullableAsSpecified(final boolean newNullability) {
        return new UnresolvedType(this.presentableName, this.getConstructor(), this.getMemberScope(), this.getArguments(), newNullability);
    }
    
    @NotNull
    public final String getPresentableName() {
        return this.presentableName;
    }
    
    public UnresolvedType(@NotNull final String presentableName, @NotNull final TypeConstructor constructor, @NotNull final MemberScope memberScope, @NotNull final List<? extends TypeProjection> arguments, final boolean isMarkedNullable) {
        Intrinsics.checkParameterIsNotNull(presentableName, "presentableName");
        Intrinsics.checkParameterIsNotNull(constructor, "constructor");
        Intrinsics.checkParameterIsNotNull(memberScope, "memberScope");
        Intrinsics.checkParameterIsNotNull(arguments, "arguments");
        super(constructor, memberScope, arguments, isMarkedNullable);
        this.presentableName = presentableName;
    }
}
