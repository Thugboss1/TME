// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftblib.events;

import com.feed_the_beast.ftblib.lib.data.TeamAction;
import com.feed_the_beast.ftblib.lib.data.AdminPanelAction;
import net.minecraft.util.ResourceLocation;
import com.feed_the_beast.ftblib.lib.data.ISyncData;
import com.feed_the_beast.ftblib.lib.config.ConfigValueProvider;

public class FTBLibPreInitRegistryEvent extends FTBLibEvent
{
    private final Registry registry;
    
    public FTBLibPreInitRegistryEvent(final Registry r) {
        this.registry = r;
    }
    
    public Registry getRegistry() {
        return this.registry;
    }
    
    public interface Registry
    {
        void registerConfigValueProvider(final String p0, final ConfigValueProvider p1);
        
        void registerSyncData(final String p0, final ISyncData p1);
        
        void registerServerReloadHandler(final ResourceLocation p0, final IReloadHandler p1);
        
        void registerAdminPanelAction(final AdminPanelAction p0);
        
        void registerTeamAction(final TeamAction p0);
    }
}
