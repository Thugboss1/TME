// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.load.java.descriptors;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;

public final class ValueParameterData
{
    @NotNull
    private final KotlinType type;
    private final boolean hasDefaultValue;
    
    @NotNull
    public final KotlinType getType() {
        return this.type;
    }
    
    public final boolean getHasDefaultValue() {
        return this.hasDefaultValue;
    }
    
    public ValueParameterData(@NotNull final KotlinType type, final boolean hasDefaultValue) {
        Intrinsics.checkParameterIsNotNull(type, "type");
        this.type = type;
        this.hasDefaultValue = hasDefaultValue;
    }
}
