// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.types;

import kotlin.reflect.jvm.internal.impl.types.checker.StrictEqualityTypeChecker;
import org.jetbrains.annotations.Nullable;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import kotlin.reflect.jvm.internal.impl.types.model.KotlinTypeMarker;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotated;

public abstract class KotlinType implements Annotated, KotlinTypeMarker
{
    @NotNull
    public abstract TypeConstructor getConstructor();
    
    @NotNull
    public abstract List<TypeProjection> getArguments();
    
    public abstract boolean isMarkedNullable();
    
    @NotNull
    public abstract MemberScope getMemberScope();
    
    @NotNull
    public abstract UnwrappedType unwrap();
    
    @Override
    public final int hashCode() {
        if (KotlinTypeKt.isError(this)) {
            return super.hashCode();
        }
        int result = this.getConstructor().hashCode();
        result = 31 * result + this.getArguments().hashCode();
        result = 31 * result + (this.isMarkedNullable() ? 1 : 0);
        return result;
    }
    
    @Override
    public final boolean equals(@Nullable final Object other) {
        return this == other || (other instanceof KotlinType && this.isMarkedNullable() == ((KotlinType)other).isMarkedNullable() && StrictEqualityTypeChecker.INSTANCE.strictEqualTypes(this.unwrap(), ((KotlinType)other).unwrap()));
    }
    
    private KotlinType() {
    }
}
