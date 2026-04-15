// 
// Decompiled by Procyon v0.6.0
// 

package appeng.api.util;

public enum AECableVariant
{
    NONE, 
    GLASS, 
    COVERED, 
    SMART;
    
    public static AECableVariant min(final AECableVariant a, final AECableVariant b) {
        return (a.compareTo(b) < 0) ? a : b;
    }
    
    public static AECableVariant max(final AECableVariant a, final AECableVariant b) {
        return (a.compareTo(b) > 0) ? a : b;
    }
}
