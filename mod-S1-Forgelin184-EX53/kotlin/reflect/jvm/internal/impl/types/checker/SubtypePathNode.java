// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.types.checker;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.NotNull;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;

final class SubtypePathNode
{
    @NotNull
    private final KotlinType type;
    @Nullable
    private final SubtypePathNode previous;
    
    @NotNull
    public final KotlinType getType() {
        return this.type;
    }
    
    @Nullable
    public final SubtypePathNode getPrevious() {
        return this.previous;
    }
    
    public SubtypePathNode(@NotNull final KotlinType type, @Nullable final SubtypePathNode previous) {
        Intrinsics.checkParameterIsNotNull(type, "type");
        this.type = type;
        this.previous = previous;
    }
}
