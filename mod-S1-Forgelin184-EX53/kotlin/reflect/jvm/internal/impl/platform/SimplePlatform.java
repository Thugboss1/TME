// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.platform;

import org.jetbrains.annotations.NotNull;

public abstract class SimplePlatform
{
    @NotNull
    private final String platformName;
    
    @NotNull
    @Override
    public String toString() {
        return this.platformName;
    }
}
