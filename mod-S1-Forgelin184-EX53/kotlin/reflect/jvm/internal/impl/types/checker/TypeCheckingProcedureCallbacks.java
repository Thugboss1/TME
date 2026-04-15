// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.types.checker;

import kotlin.reflect.jvm.internal.impl.types.TypeProjection;
import kotlin.reflect.jvm.internal.impl.types.TypeConstructor;
import org.jetbrains.annotations.NotNull;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;

public interface TypeCheckingProcedureCallbacks
{
    boolean assertEqualTypes(@NotNull final KotlinType p0, @NotNull final KotlinType p1, @NotNull final TypeCheckingProcedure p2);
    
    boolean assertEqualTypeConstructors(@NotNull final TypeConstructor p0, @NotNull final TypeConstructor p1);
    
    boolean assertSubtype(@NotNull final KotlinType p0, @NotNull final KotlinType p1, @NotNull final TypeCheckingProcedure p2);
    
    boolean capture(@NotNull final KotlinType p0, @NotNull final TypeProjection p1);
    
    boolean noCorrespondingSupertype(@NotNull final KotlinType p0, @NotNull final KotlinType p1);
}
