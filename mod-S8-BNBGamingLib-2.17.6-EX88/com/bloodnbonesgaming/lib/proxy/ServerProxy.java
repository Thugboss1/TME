// 
// Decompiled by Procyon v0.6.0
// 

package com.bloodnbonesgaming.lib.proxy;

import net.minecraftforge.fml.common.event.FMLServerStartingEvent;

public class ServerProxy extends CommonProxy
{
    @Override
    public void registerCommands(final FMLServerStartingEvent event) {
    }
    
    @Override
    public boolean client() {
        return false;
    }
    
    @Override
    public void registerEventHandlers() {
    }
}
