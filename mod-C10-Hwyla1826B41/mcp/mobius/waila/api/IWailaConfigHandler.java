// 
// Decompiled by Procyon v0.6.0
// 

package mcp.mobius.waila.api;

import java.util.HashMap;
import javax.annotation.Nonnull;
import java.util.Set;

public interface IWailaConfigHandler
{
    @Nonnull
    Set<String> getModuleNames();
    
    @Nonnull
    HashMap<String, String> getConfigKeys(final String p0);
    
    boolean getConfig(final String p0, final boolean p1);
    
    boolean getConfig(final String p0);
}
