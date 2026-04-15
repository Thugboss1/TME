// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.serialization.deserialization;

public interface DeserializationConfiguration
{
    boolean getSkipMetadataVersionCheck();
    
    boolean getReportErrorsOnPreReleaseDependencies();
    
    boolean getTypeAliasesAllowed();
    
    boolean getReleaseCoroutines();
    
    public static final class DefaultImpls
    {
        public static boolean getSkipMetadataVersionCheck(final DeserializationConfiguration $this) {
            return false;
        }
        
        public static boolean getReportErrorsOnPreReleaseDependencies(final DeserializationConfiguration $this) {
            return false;
        }
        
        public static boolean getTypeAliasesAllowed(final DeserializationConfiguration $this) {
            return true;
        }
        
        public static boolean getReleaseCoroutines(final DeserializationConfiguration $this) {
            return false;
        }
    }
    
    public static final class Default implements DeserializationConfiguration
    {
        public static final Default INSTANCE;
        
        private Default() {
        }
        
        static {
            INSTANCE = new Default();
        }
        
        @Override
        public boolean getSkipMetadataVersionCheck() {
            return DefaultImpls.getSkipMetadataVersionCheck(this);
        }
        
        @Override
        public boolean getReportErrorsOnPreReleaseDependencies() {
            return DefaultImpls.getReportErrorsOnPreReleaseDependencies(this);
        }
        
        @Override
        public boolean getTypeAliasesAllowed() {
            return DefaultImpls.getTypeAliasesAllowed(this);
        }
        
        @Override
        public boolean getReleaseCoroutines() {
            return DefaultImpls.getReleaseCoroutines(this);
        }
    }
}
