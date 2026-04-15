// 
// Decompiled by Procyon v0.6.0
// 

package stanhebben.zenscript;

import stanhebben.zenscript.util.ZenPosition;

public interface IZenErrorLogger extends IZenLogger
{
    void error(final ZenPosition p0, final String p1);
    
    void warning(final ZenPosition p0, final String p1);
    
    void info(final ZenPosition p0, final String p1);
}
