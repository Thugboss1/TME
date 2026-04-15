// 
// Decompiled by Procyon v0.6.0
// 

package mcp.mobius.waila.addons.minecraft;

import net.minecraft.entity.passive.EntityVillager;
import mcp.mobius.waila.api.IWailaRegistrar;
import mcp.mobius.waila.api.WailaPlugin;
import mcp.mobius.waila.api.IWailaPlugin;

@WailaPlugin
public class PluginMinecraft implements IWailaPlugin
{
    @Override
    public void register(final IWailaRegistrar registrar) {
        HUDHandlerVanilla.register(registrar);
        HUDHandlerFurnace.register(registrar);
        registrar.registerBodyProvider(HUDHandlerVillager.INSTANCE, EntityVillager.class);
        registrar.registerNBTProvider(HUDHandlerVillager.INSTANCE, EntityVillager.class);
    }
}
