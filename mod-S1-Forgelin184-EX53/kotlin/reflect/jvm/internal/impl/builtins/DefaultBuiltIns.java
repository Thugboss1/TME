// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.builtins;

import kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager;
import kotlin.reflect.jvm.internal.impl.storage.StorageManager;
import org.jetbrains.annotations.NotNull;

public final class DefaultBuiltIns extends KotlinBuiltIns
{
    @NotNull
    private static final DefaultBuiltIns Instance;
    public static final Companion Companion;
    
    public DefaultBuiltIns(final boolean loadBuiltInsFromCurrentClassLoader) {
        super(new LockBasedStorageManager("DefaultBuiltIns"));
        if (loadBuiltInsFromCurrentClassLoader) {
            this.createBuiltInsModule(false);
        }
    }
    
    public DefaultBuiltIns() {
        this(false, 1, null);
    }
    
    static {
        Companion = new Companion(null);
        Instance = new DefaultBuiltIns(false, 1, null);
    }
    
    @NotNull
    public static final DefaultBuiltIns getInstance() {
        DefaultBuiltIns.Companion;
        return DefaultBuiltIns.Instance;
    }
    
    public static final class Companion
    {
        private Companion() {
        }
    }
}
