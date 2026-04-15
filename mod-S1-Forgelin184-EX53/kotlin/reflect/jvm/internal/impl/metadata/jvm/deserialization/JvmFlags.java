// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization;

import kotlin.reflect.jvm.internal.impl.metadata.deserialization.Flags;

public final class JvmFlags
{
    private static final Flags.BooleanFlagField IS_MOVED_FROM_INTERFACE_COMPANION;
    public static final JvmFlags INSTANCE;
    
    public final Flags.BooleanFlagField getIS_MOVED_FROM_INTERFACE_COMPANION() {
        return JvmFlags.IS_MOVED_FROM_INTERFACE_COMPANION;
    }
    
    private JvmFlags() {
    }
    
    static {
        INSTANCE = new JvmFlags();
        IS_MOVED_FROM_INTERFACE_COMPANION = Flags.FlagField.booleanFirst();
    }
}
