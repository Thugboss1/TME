// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.load.java.lazy;

public interface JavaResolverSettings
{
    public static final Companion Companion = JavaResolverSettings.Companion.$$INSTANCE;
    
    boolean isReleaseCoroutines();
    
    public static final class Default implements JavaResolverSettings
    {
        public static final Default INSTANCE;
        
        @Override
        public boolean isReleaseCoroutines() {
            return false;
        }
        
        private Default() {
        }
        
        static {
            INSTANCE = new Default();
        }
    }
    
    public static final class Companion
    {
        static final /* synthetic */ Companion $$INSTANCE;
        
        private Companion() {
        }
        
        static {
            $$INSTANCE = new Companion();
        }
    }
}
