// 
// Decompiled by Procyon v0.6.0
// 

package io.github.phantamanta44.threng.integration;

import java.util.Iterator;
import io.github.phantamanta44.threng.ThrEng;
import net.minecraftforge.fml.common.Loader;
import net.minecraftforge.fml.common.discovery.ASMDataTable;
import java.util.ArrayList;
import java.util.List;

public class IntegrationManager
{
    private final List<IntegrationModule> integrations;
    
    public IntegrationManager() {
        this.integrations = new ArrayList<IntegrationModule>();
    }
    
    public void load(final ASMDataTable asmTable) {
        for (final ASMDataTable.ASMData asmData : asmTable.getAll(IntegrationModule.Register.class.getName())) {
            final String modId = asmData.getAnnotationInfo().get("value");
            if (Loader.isModLoaded(modId)) {
                ThrEng.LOGGER.info("Loading mod integration: {}", (Object)modId);
                try {
                    this.integrations.add((IntegrationModule)Class.forName(asmData.getClassName()).newInstance());
                }
                catch (final Exception e) {
                    ThrEng.LOGGER.error("Failed to load integration!", (Throwable)e);
                }
            }
            else {
                ThrEng.LOGGER.info("Skipping missing mod for integration: {}", (Object)modId);
            }
        }
    }
    
    public void init() {
        for (final IntegrationModule module : this.integrations) {
            try {
                ThrEng.LOGGER.info("Initializing mod integration: {}", (Object)module.getClass().getSimpleName());
                module.init();
            }
            catch (final Exception e) {
                ThrEng.LOGGER.error("Failed to initialize integration!", (Throwable)e);
            }
        }
    }
}
