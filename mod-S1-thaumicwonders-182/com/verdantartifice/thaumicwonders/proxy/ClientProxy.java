// 
// Decompiled by Procyon v0.6.0
// 

package com.verdantartifice.thaumicwonders.proxy;

import com.verdantartifice.thaumicwonders.client.config.KeyBindings;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;

public class ClientProxy extends CommonProxy
{
    private ProxyEntities proxyEntities;
    private ProxyTESR proxyTESR;
    
    public ClientProxy() {
        this.proxyEntities = new ProxyEntities();
        this.proxyTESR = new ProxyTESR();
    }
    
    @Override
    public void preInit(final FMLPreInitializationEvent event) {
        super.preInit(event);
        this.proxyEntities.setupEntityRenderers();
    }
    
    @Override
    public void init(final FMLInitializationEvent event) {
        super.init(event);
        KeyBindings.init();
        this.proxyTESR.setupTESR();
    }
}
