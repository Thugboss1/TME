// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.builtins.jvm;

import kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager;
import kotlin.reflect.jvm.internal.impl.storage.StorageManager;
import kotlin.reflect.jvm.internal.impl.descriptors.deserialization.PlatformDependentDeclarationFilter;
import org.jetbrains.annotations.NotNull;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;

final class FallbackBuiltIns extends KotlinBuiltIns
{
    @NotNull
    private static final KotlinBuiltIns Instance;
    public static final Companion Companion;
    
    @NotNull
    @Override
    protected PlatformDependentDeclarationFilter.All getPlatformDependentDeclarationFilter() {
        return PlatformDependentDeclarationFilter.All.INSTANCE;
    }
    
    private FallbackBuiltIns() {
        super(new LockBasedStorageManager("FallbackBuiltIns"));
        this.createBuiltInsModule(true);
    }
    
    static {
        Companion = new Companion(null);
        Instance = new FallbackBuiltIns();
    }
    
    public static final /* synthetic */ KotlinBuiltIns access$getInstance$cp() {
        return FallbackBuiltIns.Instance;
    }
    
    public static final class Companion
    {
        @NotNull
        public final KotlinBuiltIns getInstance() {
            return FallbackBuiltIns.access$getInstance$cp();
        }
        
        private Companion() {
        }
    }
}
