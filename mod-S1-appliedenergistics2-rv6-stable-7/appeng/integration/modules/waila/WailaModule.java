// 
// Decompiled by Procyon v0.6.0
// 

package appeng.integration.modules.waila;

import net.minecraftforge.fml.common.event.FMLInterModComms;
import appeng.tile.AEBaseTile;
import mcp.mobius.waila.api.ITaggedList;
import mcp.mobius.waila.api.IWailaDataAccessor;
import mcp.mobius.waila.api.IWailaConfigHandler;
import mcp.mobius.waila.api.IWailaRegistrar;
import appeng.integration.IntegrationHelper;
import mcp.mobius.waila.api.IWailaDataProvider;
import appeng.integration.IIntegrationModule;

public class WailaModule implements IIntegrationModule
{
    public WailaModule() {
        IntegrationHelper.testClassExistence(this, IWailaDataProvider.class);
        IntegrationHelper.testClassExistence(this, IWailaRegistrar.class);
        IntegrationHelper.testClassExistence(this, IWailaConfigHandler.class);
        IntegrationHelper.testClassExistence(this, IWailaDataAccessor.class);
        IntegrationHelper.testClassExistence(this, ITaggedList.class);
    }
    
    public static void register(final IWailaRegistrar registrar) {
        final IWailaDataProvider partHost = (IWailaDataProvider)new PartWailaDataProvider();
        registrar.registerStackProvider(partHost, (Class)AEBaseTile.class);
        registrar.registerBodyProvider(partHost, (Class)AEBaseTile.class);
        registrar.registerNBTProvider(partHost, (Class)AEBaseTile.class);
        final IWailaDataProvider tile = (IWailaDataProvider)new TileWailaDataProvider();
        registrar.registerBodyProvider(tile, (Class)AEBaseTile.class);
        registrar.registerNBTProvider(tile, (Class)AEBaseTile.class);
    }
    
    @Override
    public void init() throws Throwable {
        FMLInterModComms.sendMessage("waila", "register", this.getClass().getName() + ".register");
    }
}
