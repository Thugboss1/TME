// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.serialization.deserialization.builtins;

import org.jetbrains.annotations.Nullable;
import kotlin.jvm.internal.Intrinsics;
import java.io.InputStream;
import org.jetbrains.annotations.NotNull;

public final class BuiltInsResourceLoader
{
    @Nullable
    public final InputStream loadResource(@NotNull final String path) {
        Intrinsics.checkParameterIsNotNull(path, "path");
        final ClassLoader classLoader = this.getClass().getClassLoader();
        InputStream inputStream;
        if (classLoader == null || (inputStream = classLoader.getResourceAsStream(path)) == null) {
            inputStream = ClassLoader.getSystemResourceAsStream(path);
        }
        return inputStream;
    }
}
