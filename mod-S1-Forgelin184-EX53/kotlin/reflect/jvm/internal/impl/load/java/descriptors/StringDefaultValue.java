// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.load.java.descriptors;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

public final class StringDefaultValue extends AnnotationDefaultValue
{
    @NotNull
    private final String value;
    
    @NotNull
    public final String getValue() {
        return this.value;
    }
    
    public StringDefaultValue(@NotNull final String value) {
        Intrinsics.checkParameterIsNotNull(value, "value");
        super(null);
        this.value = value;
    }
}
