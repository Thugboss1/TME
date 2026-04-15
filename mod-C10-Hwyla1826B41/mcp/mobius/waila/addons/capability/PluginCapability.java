// 
// Decompiled by Procyon v0.6.0
// 

package mcp.mobius.waila.addons.capability;

import net.minecraft.tileentity.TileEntity;
import mcp.mobius.waila.api.IWailaRegistrar;
import mcp.mobius.waila.api.WailaPlugin;
import mcp.mobius.waila.api.IWailaPlugin;

@WailaPlugin
public class PluginCapability implements IWailaPlugin
{
    @Override
    public void register(final IWailaRegistrar registrar) {
        registrar.registerBodyProvider(HUDHandlerTank.INSTANCE, TileEntity.class);
        registrar.registerNBTProvider(HUDHandlerTank.INSTANCE, TileEntity.class);
        registrar.registerBodyProvider(HUDHandlerEnergy.INSTANCE, TileEntity.class);
        registrar.registerNBTProvider(HUDHandlerEnergy.INSTANCE, TileEntity.class);
        registrar.addConfig("Capability", "capability.tankinfo", false);
        registrar.addConfig("Capability", "capability.energyinfo", false);
    }
}
