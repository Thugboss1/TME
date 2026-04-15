// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.components;

import org.jetbrains.annotations.Nullable;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import kotlin.Metadata;

@Metadata(mv = { 1, 1, 15 }, bv = { 1, 0, 3 }, k = 2, d1 = { "\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u001a\u0018\u0010\u0000\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004¨\u0006\u0005" }, d2 = { "tryLoadClass", "Ljava/lang/Class;", "Ljava/lang/ClassLoader;", "fqName", "", "descriptors.runtime" })
public final class ReflectJavaClassFinderKt
{
    @Nullable
    public static final Class<?> tryLoadClass(@NotNull final ClassLoader $this$tryLoadClass, @NotNull final String fqName) {
        Intrinsics.checkParameterIsNotNull($this$tryLoadClass, "$this$tryLoadClass");
        Intrinsics.checkParameterIsNotNull(fqName, "fqName");
        Class<?> forName;
        try {
            forName = Class.forName(fqName, false, $this$tryLoadClass);
        }
        catch (final ClassNotFoundException e) {
            forName = null;
        }
        return forName;
    }
}
