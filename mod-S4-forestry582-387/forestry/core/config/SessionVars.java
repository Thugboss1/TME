// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.config;

import java.util.HashMap;
import javax.annotation.Nullable;
import java.util.Map;

public class SessionVars
{
    private static final Map<String, String> stringVars;
    @Nullable
    private static Class<?> openedLedger;
    
    public static void setOpenedLedger(@Nullable final Class<?> ledgerClass) {
        SessionVars.openedLedger = ledgerClass;
    }
    
    @Nullable
    public static Class<?> getOpenedLedger() {
        return SessionVars.openedLedger;
    }
    
    public static void setStringVar(final String ident, final String val) {
        SessionVars.stringVars.put(ident, val);
    }
    
    @Nullable
    public static String getStringVar(final String ident) {
        return SessionVars.stringVars.get(ident);
    }
    
    public static void clearStringVar(final String ident) {
        SessionVars.stringVars.remove(ident);
    }
    
    static {
        stringVars = new HashMap<String, String>();
    }
}
