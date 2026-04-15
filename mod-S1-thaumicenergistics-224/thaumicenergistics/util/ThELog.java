// 
// Decompiled by Procyon v0.6.0
// 

package thaumicenergistics.util;

import thaumicenergistics.ThaumicEnergistics;
import org.apache.logging.log4j.Logger;

public class ThELog
{
    public static Logger getLogger() {
        return ThaumicEnergistics.LOGGER;
    }
    
    public static void error(final String message, final Object... args) {
        if (getLogger() != null) {
            getLogger().error(message, args);
        }
    }
    
    public static void warn(final String message, final Object... args) {
        if (getLogger() != null) {
            getLogger().warn(message, args);
        }
    }
    
    public static void info(final String message, final Object... args) {
        if (getLogger() != null) {
            getLogger().info(message, args);
        }
    }
    
    public static void debug(final String message, final Object... args) {
        if (getLogger() != null) {
            getLogger().debug(message, args);
        }
    }
    
    public static void trace(final String message, final Object... args) {
        if (getLogger() != null) {
            getLogger().trace(message, args);
        }
    }
}
