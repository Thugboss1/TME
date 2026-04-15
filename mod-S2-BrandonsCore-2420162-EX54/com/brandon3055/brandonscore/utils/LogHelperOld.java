// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.brandonscore.utils;

import net.minecraftforge.fml.common.FMLLog;
import org.apache.logging.log4j.Level;

public class LogHelperOld
{
    public static void log(final Level logLevel, final Object object) {
        FMLLog.log("Brandon's Core", logLevel, String.valueOf(object), new Object[0]);
    }
    
    public static void all(final Object object) {
        log(Level.ALL, object);
    }
    
    public static void debug(final Object object) {
        log(Level.DEBUG, object);
    }
    
    public static void error(final Object object) {
        log(Level.ERROR, object);
    }
    
    public static void fatal(final Object object) {
        log(Level.FATAL, object);
    }
    
    public static void info(final Object object) {
        log(Level.INFO, object);
    }
    
    public static void off(final Object object) {
        log(Level.OFF, object);
    }
    
    public static void trace(final Object object) {
        log(Level.TRACE, object);
    }
    
    public static void warn(final Object object) {
        log(Level.WARN, object);
    }
}
