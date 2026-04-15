// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.load.java;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;

public final class EnumEntry extends JavaDefaultValue
{
    @NotNull
    private final ClassDescriptor descriptor;
    
    public EnumEntry(@NotNull final ClassDescriptor descriptor) {
        Intrinsics.checkParameterIsNotNull(descriptor, "descriptor");
        super(null);
        this.descriptor = descriptor;
    }
}
