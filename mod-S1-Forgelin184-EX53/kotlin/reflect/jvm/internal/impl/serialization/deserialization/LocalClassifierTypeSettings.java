// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.serialization.deserialization;

import org.jetbrains.annotations.Nullable;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;

public interface LocalClassifierTypeSettings
{
    @Nullable
    SimpleType getReplacementTypeForLocalClassifiers();
    
    public static final class Default implements LocalClassifierTypeSettings
    {
        public static final Default INSTANCE;
        
        @Nullable
        @Override
        public SimpleType getReplacementTypeForLocalClassifiers() {
            return null;
        }
        
        private Default() {
        }
        
        static {
            INSTANCE = new Default();
        }
    }
}
