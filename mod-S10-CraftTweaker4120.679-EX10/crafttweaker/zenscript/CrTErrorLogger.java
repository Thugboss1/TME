// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.zenscript;

import crafttweaker.CraftTweakerAPI;
import stanhebben.zenscript.util.ZenPosition;
import stanhebben.zenscript.IZenErrorLogger;

public class CrTErrorLogger implements IZenErrorLogger
{
    @Override
    public void error(final ZenPosition position, final String message) {
        if (position == null) {
            CraftTweakerAPI.logError("system: " + message);
        }
        else {
            CraftTweakerAPI.logError(position + ": " + message);
        }
    }
    
    @Override
    public void warning(final ZenPosition position, final String message) {
        if (position == null) {
            CraftTweakerAPI.logWarning("system: " + message);
        }
        else {
            CraftTweakerAPI.logWarning(position + ": " + message);
        }
    }
    
    @Override
    public void info(final ZenPosition position, final String message) {
        if (position == null) {
            CraftTweakerAPI.logInfo("system: " + message);
        }
        else {
            CraftTweakerAPI.logInfo(position + ": " + message);
        }
    }
    
    @Override
    public void error(final String message) {
        this.error(null, message);
    }
    
    @Override
    public void error(final String message, final Throwable e) {
        CraftTweakerAPI.logError("system: " + message, e);
    }
    
    @Override
    public void warning(final String message) {
        this.warning(null, message);
    }
    
    @Override
    public void info(final String message) {
        this.info(null, message);
    }
}
