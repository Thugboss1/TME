// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import org.jetbrains.annotations.NotNull;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;

final class SimpleResult extends Result
{
    @NotNull
    private final SimpleType type;
    
    @NotNull
    @Override
    public SimpleType getType() {
        return this.type;
    }
    
    public SimpleResult(@NotNull final SimpleType type, final int subtreeSize, final boolean wereChanges) {
        Intrinsics.checkParameterIsNotNull(type, "type");
        super(type, subtreeSize, wereChanges);
        this.type = type;
    }
}
