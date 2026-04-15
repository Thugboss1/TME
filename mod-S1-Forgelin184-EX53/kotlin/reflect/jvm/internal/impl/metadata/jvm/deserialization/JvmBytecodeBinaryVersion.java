// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization;

import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import kotlin.jvm.JvmField;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.BinaryVersion;

public final class JvmBytecodeBinaryVersion extends BinaryVersion
{
    @JvmField
    @NotNull
    public static final JvmBytecodeBinaryVersion INSTANCE;
    @JvmField
    @NotNull
    public static final JvmBytecodeBinaryVersion INVALID_VERSION;
    public static final Companion Companion;
    
    public JvmBytecodeBinaryVersion(@NotNull final int... numbers) {
        Intrinsics.checkParameterIsNotNull(numbers, "numbers");
        super(Arrays.copyOf(numbers, numbers.length));
    }
    
    static {
        Companion = new Companion(null);
        INSTANCE = new JvmBytecodeBinaryVersion(new int[] { 1, 0, 3 });
        INVALID_VERSION = new JvmBytecodeBinaryVersion(new int[0]);
    }
    
    public static final class Companion
    {
        private Companion() {
        }
    }
}
