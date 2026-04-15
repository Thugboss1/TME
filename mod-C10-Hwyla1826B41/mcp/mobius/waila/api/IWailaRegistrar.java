// 
// Decompiled by Procyon v0.6.0
// 

package mcp.mobius.waila.api;

import javax.annotation.ParametersAreNonnullByDefault;

@ParametersAreNonnullByDefault
public interface IWailaRegistrar
{
    void addConfig(final String p0, final String p1, final String p2);
    
    void addConfig(final String p0, final String p1, final String p2, final boolean p3);
    
    void addConfigRemote(final String p0, final String p1, final String p2);
    
    void addConfigRemote(final String p0, final String p1, final String p2, final boolean p3);
    
    void addConfig(final String p0, final String p1);
    
    void addConfig(final String p0, final String p1, final boolean p2);
    
    void addConfigRemote(final String p0, final String p1);
    
    void addConfigRemote(final String p0, final String p1, final boolean p2);
    
    void registerStackProvider(final IWailaDataProvider p0, final Class p1);
    
    void registerHeadProvider(final IWailaDataProvider p0, final Class p1);
    
    void registerBodyProvider(final IWailaDataProvider p0, final Class p1);
    
    void registerTailProvider(final IWailaDataProvider p0, final Class p1);
    
    void registerNBTProvider(final IWailaDataProvider p0, final Class p1);
    
    void registerHeadProvider(final IWailaEntityProvider p0, final Class p1);
    
    void registerBodyProvider(final IWailaEntityProvider p0, final Class p1);
    
    void registerTailProvider(final IWailaEntityProvider p0, final Class p1);
    
    void registerOverrideEntityProvider(final IWailaEntityProvider p0, final Class p1);
    
    void registerNBTProvider(final IWailaEntityProvider p0, final Class p1);
    
    @Deprecated
    void registerHeadProvider(final IWailaFMPProvider p0, final String p1);
    
    @Deprecated
    void registerBodyProvider(final IWailaFMPProvider p0, final String p1);
    
    @Deprecated
    void registerTailProvider(final IWailaFMPProvider p0, final String p1);
    
    void registerDecorator(final IWailaBlockDecorator p0, final Class p1);
    
    @Deprecated
    void registerDecorator(final IWailaFMPDecorator p0, final String p1);
    
    void registerTooltipRenderer(final String p0, final IWailaTooltipRenderer p1);
}
