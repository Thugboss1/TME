// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.load.java;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

public final class Constant extends JavaDefaultValue
{
    @NotNull
    private final Object value;
    
    public Constant(@NotNull final Object value) {
        Intrinsics.checkParameterIsNotNull(value, "value");
        super(null);
        this.value = value;
    }
}
