// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.NotNull;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;

class Result
{
    @NotNull
    private final KotlinType type;
    private final int subtreeSize;
    private final boolean wereChanges;
    
    @Nullable
    public final KotlinType getTypeIfChanged() {
        final KotlinType it = this.getType();
        final int n = 0;
        return this.wereChanges ? it : null;
    }
    
    @NotNull
    public KotlinType getType() {
        return this.type;
    }
    
    public final int getSubtreeSize() {
        return this.subtreeSize;
    }
    
    public final boolean getWereChanges() {
        return this.wereChanges;
    }
    
    public Result(@NotNull final KotlinType type, final int subtreeSize, final boolean wereChanges) {
        Intrinsics.checkParameterIsNotNull(type, "type");
        this.type = type;
        this.subtreeSize = subtreeSize;
        this.wereChanges = wereChanges;
    }
}
