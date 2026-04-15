// 
// Decompiled by Procyon v0.6.0
// 

package com.jaquadro.minecraft.chameleon.integration;

import java.util.Iterator;
import com.jaquadro.minecraft.chameleon.Chameleon;
import net.minecraftforge.fml.common.Loader;
import java.util.ArrayList;
import java.util.List;

public class IntegrationRegistry
{
    private String modId;
    private List<IntegrationModule> registry;
    
    public IntegrationRegistry(final String modId) {
        this.modId = modId;
        this.registry = new ArrayList<IntegrationModule>();
    }
    
    public void add(final IntegrationModule module) {
        if (module.versionCheck()) {
            this.registry.add(module);
        }
    }
    
    public void init() {
        for (int i = 0; i < this.registry.size(); ++i) {
            final IntegrationModule module = this.registry.get(i);
            if (module.getModID() != null && !Loader.isModLoaded(module.getModID())) {
                this.registry.remove(i--);
            }
            else {
                try {
                    module.init();
                }
                catch (final Throwable t) {
                    this.registry.remove(i--);
                    Chameleon.log.info("Could not load integration module: " + module.getClass().getName());
                }
            }
        }
    }
    
    public void postInit() {
        for (final IntegrationModule module : this.registry) {
            module.postInit();
        }
    }
    
    public boolean isModLoaded(final String mod_id) {
        for (final IntegrationModule module : this.registry) {
            if (module.getModID().equals(mod_id)) {
                return true;
            }
        }
        return false;
    }
}
