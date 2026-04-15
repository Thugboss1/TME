// 
// Decompiled by Procyon v0.6.0
// 

package com.jaquadro.minecraft.storagedrawers.config;

import java.util.ArrayList;
import com.jaquadro.minecraft.storagedrawers.api.render.IRenderLabel;
import java.util.List;
import com.jaquadro.minecraft.storagedrawers.api.registry.IRenderRegistry;

public class RenderRegistry implements IRenderRegistry
{
    private List<IRenderLabel> registry;
    
    public RenderRegistry() {
        this.registry = new ArrayList<IRenderLabel>();
    }
    
    @Override
    public void registerPreLabelRenderHandler(final IRenderLabel renderHandler) {
        this.registry.add(renderHandler);
    }
    
    public List<IRenderLabel> getRenderHandlers() {
        return this.registry;
    }
}
