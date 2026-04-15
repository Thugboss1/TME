// 
// Decompiled by Procyon v0.6.0
// 

package com.bloodnbonesgaming.lib.proxy;

import net.minecraftforge.fml.common.event.FMLServerStartingEvent;

public abstract class CommonProxy
{
    public abstract void registerCommands(final FMLServerStartingEvent p0);
    
    public abstract boolean client();
    
    public abstract void registerEventHandlers();
}
