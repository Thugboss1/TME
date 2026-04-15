// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.runtime;

import crafttweaker.runtime.events.CrTScriptLoadingEvent;
import crafttweaker.runtime.events.CrTLoaderLoadingEvent;
import crafttweaker.util.IEventHandler;
import crafttweaker.api.network.NetworkSide;
import crafttweaker.preprocessor.PreprocessorManager;
import java.util.List;
import crafttweaker.IAction;
import crafttweaker.annotations.ZenRegister;
import stanhebben.zenscript.annotations.ZenClass;

@ZenClass("crafttweaker.ICraftTweaker")
@ZenRegister
public interface ITweaker
{
    void apply(final IAction p0);
    
    void setScriptProvider(final IScriptProvider p0);
    
    void load();
    
    boolean loadScript(final boolean p0, final String p1);
    
    void loadScript(final boolean p0, final ScriptLoader p1);
    
    List<IAction> getActions();
    
    void enableDebug();
    
    PreprocessorManager getPreprocessorManager();
    
    NetworkSide getNetworkSide();
    
    void setNetworkSide(final NetworkSide p0);
    
    void registerLoadStartedEvent(final IEventHandler<CrTLoaderLoadingEvent.Started> p0);
    
    void registerLoadFinishedEvent(final IEventHandler<CrTLoaderLoadingEvent.Finished> p0);
    
    void registerLoadAbortedEvent(final IEventHandler<CrTLoaderLoadingEvent.Aborted> p0);
    
    void registerScriptLoadPreEvent(final IEventHandler<CrTScriptLoadingEvent.Pre> p0);
    
    void registerScriptLoadPostEvent(final IEventHandler<CrTScriptLoadingEvent.Post> p0);
    
    List<ScriptLoader> getLoaders();
    
    ScriptLoader getOrCreateLoader(final String... p0);
}
