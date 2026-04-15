// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.resolve.calls.inference;

import org.jetbrains.annotations.NotNull;
import kotlin.reflect.jvm.internal.impl.types.TypeProjection;
import kotlin.reflect.jvm.internal.impl.types.TypeConstructor;

public interface CapturedTypeConstructor extends TypeConstructor
{
    @NotNull
    TypeProjection getProjection();
}
