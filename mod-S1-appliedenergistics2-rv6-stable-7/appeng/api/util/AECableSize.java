// 
// Decompiled by Procyon v0.6.0
// 

package appeng.api.util;

public enum AECableSize
{
    NONE, 
    NORMAL, 
    DENSE;
    
    public static AECableSize min(final AECableSize a, final AECableSize b) {
        return (a.compareTo(b) < 0) ? a : b;
    }
    
    public static AECableSize max(final AECableSize a, final AECableSize b) {
        return (a.compareTo(b) > 0) ? a : b;
    }
}
