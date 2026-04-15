// 
// Decompiled by Procyon v0.6.0
// 

package org.rhino.fpg.side.client;

import org.rhino.fpg.side.client.verify.BlockOpacityVerifier;
import net.minecraftforge.fml.common.event.FMLPostInitializationEvent;
import org.rhino.fpg.common.Proxy;

public class CProxy extends Proxy
{
    @Override
    public void postInit(final FMLPostInitializationEvent event) {
        super.postInit(event);
        BlockOpacityVerifier.initialize();
    }
}
