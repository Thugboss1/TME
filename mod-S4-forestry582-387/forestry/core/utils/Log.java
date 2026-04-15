// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.utils;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Level;

public class Log
{
    public static void trace(final String message, final Object... params) {
        log(Level.TRACE, message, params);
    }
    
    public static void debug(final String message, final Object... params) {
        log(Level.DEBUG, message, params);
    }
    
    public static void info(final String message, final Object... params) {
        log(Level.INFO, message, params);
    }
    
    public static void warning(final String message, final Object... params) {
        log(Level.WARN, message, params);
    }
    
    public static void error(final String message, final Object... params) {
        log(Level.ERROR, message, params);
    }
    
    private static void log(final Level logLevel, final String message, final Object... params) {
        LogManager.getLogger("forestry").log(logLevel, message, params);
    }
}
