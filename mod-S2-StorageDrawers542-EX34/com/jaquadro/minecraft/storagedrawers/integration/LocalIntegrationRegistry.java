// 
// Decompiled by Procyon v0.6.0
// 

package com.jaquadro.minecraft.storagedrawers.integration;

import com.jaquadro.minecraft.chameleon.integration.IntegrationModule;
import com.jaquadro.minecraft.storagedrawers.StorageDrawers;
import net.minecraftforge.fml.common.Loader;
import com.jaquadro.minecraft.chameleon.integration.IntegrationRegistry;

public class LocalIntegrationRegistry
{
    private static LocalIntegrationRegistry instance;
    private IntegrationRegistry registry;
    
    private LocalIntegrationRegistry() {
        this.registry = new IntegrationRegistry("storagedrawers");
    }
    
    public static IntegrationRegistry instance() {
        if (LocalIntegrationRegistry.instance == null) {
            LocalIntegrationRegistry.instance = new LocalIntegrationRegistry();
        }
        return LocalIntegrationRegistry.instance.registry;
    }
    
    static {
        final IntegrationRegistry reg = instance();
        if (Loader.isModLoaded("waila") && StorageDrawers.config.cache.enableWailaIntegration) {
            reg.add((IntegrationModule)new Waila());
        }
        if (Loader.isModLoaded("thaumcraft") && StorageDrawers.config.cache.enableThaumcraftIntegration) {
            reg.add((IntegrationModule)new Thaumcraft());
        }
    }
}
