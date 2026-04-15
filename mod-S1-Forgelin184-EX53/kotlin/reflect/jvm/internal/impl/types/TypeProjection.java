// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.types;

import org.jetbrains.annotations.NotNull;
import kotlin.reflect.jvm.internal.impl.types.model.TypeArgumentMarker;

public interface TypeProjection extends TypeArgumentMarker
{
    @NotNull
    Variance getProjectionKind();
    
    @NotNull
    KotlinType getType();
    
    boolean isStarProjection();
}
