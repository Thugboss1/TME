// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.descriptors;

import org.jetbrains.annotations.NotNull;

public enum Modality
{
    FINAL, 
    SEALED, 
    OPEN, 
    ABSTRACT;
    
    public static final Companion Companion;
    
    static {
        Companion = new Companion(null);
    }
    
    public static final class Companion
    {
        @NotNull
        public final Modality convertFromFlags(final boolean abstract, final boolean open) {
            if (abstract) {
                return Modality.ABSTRACT;
            }
            if (open) {
                return Modality.OPEN;
            }
            return Modality.FINAL;
        }
        
        private Companion() {
        }
    }
}
