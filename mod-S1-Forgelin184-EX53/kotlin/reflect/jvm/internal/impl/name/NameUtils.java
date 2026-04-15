// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.name;

import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import kotlin.text.Regex;

public final class NameUtils
{
    private static final Regex SANITIZE_AS_JAVA_INVALID_CHARACTERS;
    public static final NameUtils INSTANCE;
    
    @JvmStatic
    @NotNull
    public static final String sanitizeAsJavaIdentifier(@NotNull final String name) {
        Intrinsics.checkParameterIsNotNull(name, "name");
        return NameUtils.SANITIZE_AS_JAVA_INVALID_CHARACTERS.replace(name, "_");
    }
    
    private NameUtils() {
    }
    
    static {
        INSTANCE = new NameUtils();
        SANITIZE_AS_JAVA_INVALID_CHARACTERS = new Regex("[^\\p{L}\\p{Digit}]");
    }
}
