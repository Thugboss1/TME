// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.types;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

public final class TypeBasedStarProjectionImpl extends TypeProjectionBase
{
    private final KotlinType _type;
    
    @Override
    public boolean isStarProjection() {
        return true;
    }
    
    @NotNull
    @Override
    public Variance getProjectionKind() {
        return Variance.OUT_VARIANCE;
    }
    
    @NotNull
    @Override
    public KotlinType getType() {
        return this._type;
    }
    
    public TypeBasedStarProjectionImpl(@NotNull final KotlinType _type) {
        Intrinsics.checkParameterIsNotNull(_type, "_type");
        this._type = _type;
    }
}
