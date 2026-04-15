// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.runtime.events;

import crafttweaker.api.network.NetworkSide;
import crafttweaker.runtime.ScriptLoader;

public class CrTLoaderLoadingEvent
{
    private final ScriptLoader loader;
    private final NetworkSide networkSide;
    private final boolean isSyntaxCommand;
    
    public CrTLoaderLoadingEvent(final ScriptLoader loader, final NetworkSide networkSide, final boolean isSyntaxCommand) {
        this.loader = loader;
        this.networkSide = networkSide;
        this.isSyntaxCommand = isSyntaxCommand;
    }
    
    public ScriptLoader getLoader() {
        return this.loader;
    }
    
    public NetworkSide getNetworkSide() {
        return this.networkSide;
    }
    
    public boolean isSyntaxCommand() {
        return this.isSyntaxCommand;
    }
    
    public static class Started extends CrTLoaderLoadingEvent
    {
        public Started(final ScriptLoader loader, final NetworkSide networkSide, final boolean isSyntaxCommand) {
            super(loader, networkSide, isSyntaxCommand);
        }
    }
    
    public static class Finished extends CrTLoaderLoadingEvent
    {
        public Finished(final ScriptLoader loader, final NetworkSide networkSide, final boolean isSyntaxCommand) {
            super(loader, networkSide, isSyntaxCommand);
        }
    }
    
    public static class Aborted extends CrTLoaderLoadingEvent
    {
        private final String message;
        
        public Aborted(final ScriptLoader loader, final NetworkSide networkSide, final boolean isSyntaxCommand, final String message) {
            super(loader, networkSide, isSyntaxCommand);
            this.message = message;
        }
        
        public String getMessage() {
            return this.message;
        }
    }
}
