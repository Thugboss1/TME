// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.api;

import net.minecraftforge.fml.common.FMLLog;
import org.apache.logging.log4j.Level;

public class WrappedFMLLog implements ILog
{
    public final String owner;
    
    public WrappedFMLLog(final String owner) {
        this.owner = owner;
    }
    
    @Override
    public void info(final String message, final Object... params) {
        FMLLog.log("HammerCore|" + this.owner, Level.INFO, message, params);
    }
    
    @Override
    public void warn(final String message, final Object... params) {
        FMLLog.log("HammerCore|" + this.owner, Level.WARN, message, params);
    }
    
    @Override
    public void error(final String message, final Object... params) {
        FMLLog.log("HammerCore|" + this.owner, Level.ERROR, message, params);
    }
    
    @Override
    public void finer(final String message, final Object... params) {
        FMLLog.log("HammerCore|" + this.owner, Level.TRACE, message, params);
    }
}
