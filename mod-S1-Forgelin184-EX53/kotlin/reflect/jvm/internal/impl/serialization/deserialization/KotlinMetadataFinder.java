// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.serialization.deserialization;

import org.jetbrains.annotations.Nullable;
import java.io.InputStream;
import org.jetbrains.annotations.NotNull;
import kotlin.reflect.jvm.internal.impl.name.FqName;

public interface KotlinMetadataFinder
{
    @Nullable
    InputStream findBuiltInsData(@NotNull final FqName p0);
}
