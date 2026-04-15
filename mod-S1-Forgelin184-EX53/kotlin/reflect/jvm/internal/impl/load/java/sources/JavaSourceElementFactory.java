// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.load.java.sources;

import org.jetbrains.annotations.NotNull;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaElement;

public interface JavaSourceElementFactory
{
    @NotNull
    JavaSourceElement source(@NotNull final JavaElement p0);
}
