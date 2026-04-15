// 
// Decompiled by Procyon v0.6.0
// 

package appeng.api.util;

public enum AECableType
{
    NONE(AECableVariant.NONE, AECableSize.NONE), 
    GLASS(AECableVariant.GLASS, AECableSize.NORMAL), 
    COVERED(AECableVariant.COVERED, AECableSize.NORMAL), 
    SMART(AECableVariant.SMART, AECableSize.NORMAL), 
    DENSE_COVERED(AECableVariant.COVERED, AECableSize.DENSE), 
    DENSE_SMART(AECableVariant.SMART, AECableSize.DENSE);
    
    public static final AECableType[] VALIDCABLES;
    private final AECableVariant variant;
    private final AECableSize size;
    
    private AECableType(final AECableVariant variant, final AECableSize size) {
        this.variant = variant;
        this.size = size;
    }
    
    public AECableSize size() {
        return this.size;
    }
    
    public AECableVariant variant() {
        return this.variant;
    }
    
    public boolean isValid() {
        return this.variant != AECableVariant.NONE && this.size != AECableSize.NONE;
    }
    
    public boolean isDense() {
        return this.size == AECableSize.DENSE;
    }
    
    public boolean isSmart() {
        return this.variant == AECableVariant.SMART;
    }
    
    public static AECableType min(final AECableType a, final AECableType b) {
        final AECableVariant v = AECableVariant.min(a.variant(), b.variant());
        final AECableSize s = AECableSize.min(a.size(), b.size());
        return from(v, s);
    }
    
    public static AECableType max(final AECableType a, final AECableType b) {
        final AECableVariant v = AECableVariant.max(a.variant(), b.variant());
        final AECableSize s = AECableSize.max(a.size(), b.size());
        return from(v, s);
    }
    
    private static AECableType from(final AECableVariant variant, final AECableSize size) {
        Label_0159: {
            switch (variant) {
                case GLASS: {
                    switch (size) {
                        case NORMAL: {
                            return AECableType.GLASS;
                        }
                        default: {
                            break Label_0159;
                        }
                    }
                    break;
                }
                case COVERED: {
                    switch (size) {
                        case NORMAL: {
                            return AECableType.COVERED;
                        }
                        case DENSE: {
                            return AECableType.DENSE_COVERED;
                        }
                        default: {
                            break Label_0159;
                        }
                    }
                    break;
                }
                case SMART: {
                    switch (size) {
                        case NORMAL: {
                            return AECableType.SMART;
                        }
                        case DENSE: {
                            return AECableType.DENSE_SMART;
                        }
                        default: {
                            break Label_0159;
                        }
                    }
                    break;
                }
            }
        }
        return AECableType.NONE;
    }
    
    static {
        VALIDCABLES = new AECableType[] { AECableType.GLASS, AECableType.COVERED, AECableType.SMART, AECableType.DENSE_COVERED, AECableType.DENSE_SMART };
    }
}
