// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization;

import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import kotlin.jvm.JvmField;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.BinaryVersion;

public final class JvmMetadataVersion extends BinaryVersion
{
    private final boolean isStrictSemantics;
    @JvmField
    @NotNull
    public static final JvmMetadataVersion INSTANCE;
    @JvmField
    @NotNull
    public static final JvmMetadataVersion INVALID_VERSION;
    public static final Companion Companion;
    
    public boolean isCompatible() {
        return (this.getMajor() != 1 || this.getMinor() != 0) && (this.isStrictSemantics ? this.isCompatibleTo(JvmMetadataVersion.INSTANCE) : (this.getMajor() == 1 && this.getMinor() <= 4));
    }
    
    public JvmMetadataVersion(@NotNull final int[] versionArray, final boolean isStrictSemantics) {
        Intrinsics.checkParameterIsNotNull(versionArray, "versionArray");
        super(Arrays.copyOf(versionArray, versionArray.length));
        this.isStrictSemantics = isStrictSemantics;
    }
    
    public JvmMetadataVersion(@NotNull final int... numbers) {
        Intrinsics.checkParameterIsNotNull(numbers, "numbers");
        this(numbers, false);
    }
    
    static {
        Companion = new Companion(null);
        INSTANCE = new JvmMetadataVersion(new int[] { 1, 1, 15 });
        INVALID_VERSION = new JvmMetadataVersion(new int[0]);
    }
    
    public static final class Companion
    {
        private Companion() {
        }
    }
}
