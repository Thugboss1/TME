// 
// Decompiled by Procyon v0.6.0
// 

package forestry.api.mail;

import javax.annotation.Nullable;
import java.util.Locale;

public enum EnumAddressee
{
    PLAYER, 
    TRADER;
    
    @Nullable
    public static EnumAddressee fromString(String ident) {
        ident = ident.toLowerCase(Locale.ENGLISH);
        for (final EnumAddressee addr : values()) {
            if (addr.toString().equals(ident)) {
                return addr;
            }
        }
        return null;
    }
    
    @Override
    public String toString() {
        return super.toString().toLowerCase(Locale.ENGLISH);
    }
}
