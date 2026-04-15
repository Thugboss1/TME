// 
// Decompiled by Procyon v0.6.0
// 

package appeng.core.stats;

import net.minecraft.advancements.ICriterionInstance;
import net.minecraft.advancements.ICriterionTrigger;
import appeng.bootstrap.ICriterionTriggerRegistry;

public class AdvancementTriggers
{
    private AppEngAdvancementTrigger networkApprentice;
    private AppEngAdvancementTrigger networkEngineer;
    private AppEngAdvancementTrigger networkAdmin;
    private AppEngAdvancementTrigger spatialExplorer;
    
    public AdvancementTriggers(final ICriterionTriggerRegistry registry) {
        this.networkApprentice = new AppEngAdvancementTrigger("network_apprentice");
        this.networkEngineer = new AppEngAdvancementTrigger("network_engineer");
        this.networkAdmin = new AppEngAdvancementTrigger("network_admin");
        this.spatialExplorer = new AppEngAdvancementTrigger("spatial_explorer");
        registry.register((ICriterionTrigger<? extends ICriterionInstance>)this.networkApprentice);
        registry.register((ICriterionTrigger<? extends ICriterionInstance>)this.networkEngineer);
        registry.register((ICriterionTrigger<? extends ICriterionInstance>)this.networkAdmin);
        registry.register((ICriterionTrigger<? extends ICriterionInstance>)this.spatialExplorer);
    }
    
    public IAdvancementTrigger getNetworkApprentice() {
        return this.networkApprentice;
    }
    
    public IAdvancementTrigger getNetworkEngineer() {
        return this.networkEngineer;
    }
    
    public IAdvancementTrigger getNetworkAdmin() {
        return this.networkAdmin;
    }
    
    public IAdvancementTrigger getSpatialExplorer() {
        return this.spatialExplorer;
    }
}
