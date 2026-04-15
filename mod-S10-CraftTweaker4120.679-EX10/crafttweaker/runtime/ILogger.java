// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.runtime;

import stanhebben.zenscript.annotations.ZenSetter;
import stanhebben.zenscript.annotations.ZenGetter;
import crafttweaker.api.player.IPlayer;
import stanhebben.zenscript.annotations.ZenMethod;

public interface ILogger
{
    @ZenMethod
    void logCommand(final String p0);
    
    @ZenMethod
    void logInfo(final String p0);
    
    @ZenMethod
    void logWarning(final String p0);
    
    @ZenMethod
    void logError(final String p0);
    
    @ZenMethod
    void logError(final String p0, final Throwable p1);
    
    @ZenMethod
    void logPlayer(final IPlayer p0);
    
    @ZenMethod
    void logDefault(final String p0);
    
    @ZenGetter("logDisabled")
    boolean isLogDisabled();
    
    @ZenSetter("logDisabled")
    void setLogDisabled(final boolean p0);
}
