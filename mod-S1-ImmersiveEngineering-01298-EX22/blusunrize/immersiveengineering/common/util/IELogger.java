// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.util;

import org.apache.logging.log4j.Level;
import org.apache.logging.log4j.Logger;

public class IELogger
{
    public static boolean debug;
    public static Logger logger;
    
    public static void log(final Level logLevel, final Object object) {
        IELogger.logger.log(logLevel, String.valueOf(object));
    }
    
    public static void error(final Object object) {
        log(Level.ERROR, object);
    }
    
    public static void info(final Object object) {
        log(Level.INFO, object);
    }
    
    public static void warn(final Object object) {
        log(Level.WARN, object);
    }
    
    public static void error(final String message, final Object... params) {
        IELogger.logger.log(Level.ERROR, message, params);
    }
    
    public static void info(final String message, final Object... params) {
        IELogger.logger.log(Level.INFO, message, params);
    }
    
    public static void warn(final String message, final Object... params) {
        IELogger.logger.log(Level.WARN, message, params);
    }
    
    public static void debug(final Object object) {
    }
    
    static {
        IELogger.debug = false;
    }
}
