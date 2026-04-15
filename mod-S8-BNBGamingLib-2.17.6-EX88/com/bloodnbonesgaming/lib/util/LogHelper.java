// 
// Decompiled by Procyon v0.6.0
// 

package com.bloodnbonesgaming.lib.util;

import net.minecraftforge.fml.common.FMLLog;
import org.apache.logging.log4j.Level;

public class LogHelper
{
    private final String modID;
    
    public LogHelper(final String modID) {
        this.modID = modID;
    }
    
    public void log(final Level logLevel, final Object object) {
        FMLLog.log(this.modID, logLevel, String.valueOf(object), new Object[0]);
    }
    
    public void all(final Object object) {
        this.log(Level.ALL, object);
    }
    
    public void debug(final Object object) {
        this.log(Level.DEBUG, object);
    }
    
    public void error(final Object object) {
        this.log(Level.ERROR, object);
    }
    
    public void fatal(final Object object) {
        this.log(Level.FATAL, object);
    }
    
    public void info(final Object object) {
        this.log(Level.INFO, object);
    }
    
    public void off(final Object object) {
        this.log(Level.OFF, object);
    }
    
    public void trace(final Object object) {
        this.log(Level.TRACE, object);
    }
    
    public void warn(final Object object) {
        this.log(Level.WARN, object);
    }
    
    public String getModID() {
        return this.modID;
    }
}
