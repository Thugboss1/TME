// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.runtime.events;

import crafttweaker.runtime.ScriptLoader;
import crafttweaker.CraftTweakerAPI;
import crafttweaker.api.network.NetworkSide;

@Deprecated
public class CrTLoadingStartedEvent extends Started
{
    @Deprecated
    public CrTLoadingStartedEvent(final String loaderName, final boolean isSyntaxCommand, final NetworkSide networkSide) {
        super(CraftTweakerAPI.tweaker.getOrCreateLoader(loaderName), networkSide, isSyntaxCommand);
    }
    
    public CrTLoadingStartedEvent(final ScriptLoader loader, final boolean isSyntaxCommand, final NetworkSide networkSide) {
        super(loader, networkSide, isSyntaxCommand);
    }
    
    public String getLoaderName() {
        return this.getLoader().getMainName();
    }
    
    @Override
    public ScriptLoader getLoader() {
        return super.getLoader();
    }
    
    @Override
    public NetworkSide getNetworkSide() {
        return super.getNetworkSide();
    }
    
    @Override
    public boolean isSyntaxCommand() {
        return super.isSyntaxCommand();
    }
}
