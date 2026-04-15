// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.types;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

final class NullableSimpleType extends DelegatingSimpleTypeImpl
{
    @Override
    public boolean isMarkedNullable() {
        return true;
    }
    
    public NullableSimpleType(@NotNull final SimpleType delegate) {
        Intrinsics.checkParameterIsNotNull(delegate, "delegate");
        super(delegate);
    }
}
