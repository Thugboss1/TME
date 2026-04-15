// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.altar;

import java.util.Locale;

public enum ComponentType
{
    GLOWSTONE, 
    BLOODSTONE, 
    BEACON, 
    BLOODRUNE, 
    CRYSTAL, 
    NOTAIR;
    
    public static final ComponentType[] VALUES;
    private static final String BASE = "chat.bloodmagic.altar.comp.";
    private String key;
    
    private ComponentType() {
        this.key = "chat.bloodmagic.altar.comp." + this.name().toLowerCase(Locale.ENGLISH);
    }
    
    public String getKey() {
        return this.key;
    }
    
    static {
        VALUES = values();
    }
}
