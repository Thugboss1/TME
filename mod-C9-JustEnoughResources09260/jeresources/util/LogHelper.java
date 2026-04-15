// 
// Decompiled by Procyon v0.6.0
// 

package jeresources.util;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Level;

public class LogHelper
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
    
    public static void warn(final String message, final Throwable t) {
        log(Level.WARN, message, t);
    }
    
    public static void warn(final String message, final Object... params) {
        log(Level.WARN, message, params);
    }
    
    public static void error(final String message, final Object... params) {
        log(Level.ERROR, message, params);
    }
    
    private static void log(final Level logLevel, final String message, final Object... params) {
        LogManager.getLogger("jeresources").log(logLevel, message, params);
    }
    
    private static void log(final Level logLevel, final String message, final Throwable t) {
        LogManager.getLogger("jeresources").log(logLevel, message, t);
    }
}
