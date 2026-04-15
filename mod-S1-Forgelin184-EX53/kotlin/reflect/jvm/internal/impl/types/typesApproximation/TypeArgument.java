// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.types.typesApproximation;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeChecker;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import org.jetbrains.annotations.NotNull;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;

final class TypeArgument
{
    @NotNull
    private final TypeParameterDescriptor typeParameter;
    @NotNull
    private final KotlinType inProjection;
    @NotNull
    private final KotlinType outProjection;
    
    public final boolean isConsistent() {
        return KotlinTypeChecker.DEFAULT.isSubtypeOf(this.inProjection, this.outProjection);
    }
    
    @NotNull
    public final TypeParameterDescriptor getTypeParameter() {
        return this.typeParameter;
    }
    
    @NotNull
    public final KotlinType getInProjection() {
        return this.inProjection;
    }
    
    @NotNull
    public final KotlinType getOutProjection() {
        return this.outProjection;
    }
    
    public TypeArgument(@NotNull final TypeParameterDescriptor typeParameter, @NotNull final KotlinType inProjection, @NotNull final KotlinType outProjection) {
        Intrinsics.checkParameterIsNotNull(typeParameter, "typeParameter");
        Intrinsics.checkParameterIsNotNull(inProjection, "inProjection");
        Intrinsics.checkParameterIsNotNull(outProjection, "outProjection");
        this.typeParameter = typeParameter;
        this.inProjection = inProjection;
        this.outProjection = outProjection;
    }
}
