// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.load.java.components;

public interface SamConversionResolver
{
    public static final class Empty implements SamConversionResolver
    {
        public static final Empty INSTANCE;
        
        private Empty() {
        }
        
        static {
            INSTANCE = new Empty();
        }
    }
}
