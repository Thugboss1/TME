// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.api;

public interface ILog
{
    void info(final String p0, final Object... p1);
    
    void warn(final String p0, final Object... p1);
    
    void error(final String p0, final Object... p1);
    
    void finer(final String p0, final Object... p1);
}
