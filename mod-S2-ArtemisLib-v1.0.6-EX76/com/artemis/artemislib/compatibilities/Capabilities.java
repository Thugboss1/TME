// 
// Decompiled by Procyon v0.6.0
// 

package com.artemis.artemislib.compatibilities;

import com.artemis.artemislib.compatibilities.sizeCap.SizeDefaultCap;
import java.util.concurrent.Callable;
import net.minecraftforge.common.capabilities.Capability;
import com.artemis.artemislib.compatibilities.sizeCap.SizeCapStorage;
import com.artemis.artemislib.compatibilities.sizeCap.ISizeCap;
import net.minecraftforge.common.capabilities.CapabilityManager;

public class Capabilities
{
    public static void init() {
        CapabilityManager.INSTANCE.register((Class)ISizeCap.class, (Capability.IStorage)new SizeCapStorage(), (Callable)new CababilityFactory());
    }
    
    private static class CababilityFactory implements Callable<ISizeCap>
    {
        @Override
        public ISizeCap call() throws Exception {
            return new SizeDefaultCap();
        }
    }
}
