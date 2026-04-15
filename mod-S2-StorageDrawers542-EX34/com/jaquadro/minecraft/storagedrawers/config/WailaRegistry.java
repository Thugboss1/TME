// 
// Decompiled by Procyon v0.6.0
// 

package com.jaquadro.minecraft.storagedrawers.config;

import java.util.ArrayList;
import com.jaquadro.minecraft.storagedrawers.api.registry.IWailaTooltipHandler;
import java.util.List;
import com.jaquadro.minecraft.storagedrawers.api.registry.IWailaRegistry;

public class WailaRegistry implements IWailaRegistry
{
    private List<IWailaTooltipHandler> registry;
    
    public WailaRegistry() {
        this.registry = new ArrayList<IWailaTooltipHandler>();
    }
    
    @Override
    public void registerTooltipHandler(final IWailaTooltipHandler handler) {
        this.registry.add(handler);
    }
    
    public List<IWailaTooltipHandler> getTooltipHandlers() {
        return this.registry;
    }
}
