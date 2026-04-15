// 
// Decompiled by Procyon v0.6.0
// 

package com.zuxelus.hooklib.asm;

import java.util.logging.Level;
import java.util.logging.Logger;

public interface HookLogger
{
    void debug(final String p0);
    
    void warning(final String p0);
    
    void severe(final String p0);
    
    void severe(final String p0, final Throwable p1);
    
    public static class SystemOutLogger implements HookLogger
    {
        @Override
        public void debug(final String message) {
            System.out.println("[DEBUG] " + message);
        }
        
        @Override
        public void warning(final String message) {
            System.out.println("[WARNING] " + message);
        }
        
        @Override
        public void severe(final String message) {
            System.out.println("[SEVERE] " + message);
        }
        
        @Override
        public void severe(final String message, final Throwable cause) {
            this.severe(message);
            cause.printStackTrace();
        }
    }
    
    public static class VanillaLogger implements HookLogger
    {
        private Logger logger;
        
        public VanillaLogger(final Logger logger) {
            this.logger = logger;
        }
        
        @Override
        public void debug(final String message) {
            this.logger.fine(message);
        }
        
        @Override
        public void warning(final String message) {
            this.logger.warning(message);
        }
        
        @Override
        public void severe(final String message) {
            this.logger.severe(message);
        }
        
        @Override
        public void severe(final String message, final Throwable cause) {
            this.logger.log(Level.SEVERE, message, cause);
        }
    }
}
