// 
// Decompiled by Procyon v0.6.0
// 

package stanhebben.zenscript.impl;

import stanhebben.zenscript.IZenLogger;

public class GenericLogger implements IZenLogger
{
    @Override
    public void error(final String message) {
        System.out.println("[ERROR] " + message);
    }
    
    @Override
    public void error(final String message, final Throwable e) {
        System.out.println("[ERROR] " + message);
        e.printStackTrace();
    }
    
    @Override
    public void warning(final String message) {
        System.out.println("[WARNING] " + message);
    }
    
    @Override
    public void info(final String message) {
        System.out.println("[INFO] " + message);
    }
}
