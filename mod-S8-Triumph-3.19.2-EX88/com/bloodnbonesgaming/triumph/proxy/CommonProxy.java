// 
// Decompiled by Procyon v0.6.0
// 

package com.bloodnbonesgaming.triumph.proxy;

import net.minecraftforge.common.MinecraftForge;
import com.bloodnbonesgaming.triumph.events.TEventHandler;

public class CommonProxy
{
    public void registerEventHandlers() {
        final TEventHandler eventHandler = new TEventHandler();
        MinecraftForge.EVENT_BUS.register((Object)eventHandler);
    }
    
    public void registerCommands() {
    }
    
    public void scheduleAdvancementVisibilityUpdate() {
    }
}
