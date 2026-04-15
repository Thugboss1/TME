// 
// Decompiled by Procyon v0.6.0
// 

package mezz.jei.util;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public final class Log
{
    private static final Logger LOGGER;
    
    public static Logger get() {
        return Log.LOGGER;
    }
    
    private Log() {
    }
    
    static {
        LOGGER = LogManager.getLogger("jei");
    }
}
