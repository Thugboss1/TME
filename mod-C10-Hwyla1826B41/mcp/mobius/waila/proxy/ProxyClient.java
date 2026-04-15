// 
// Decompiled by Procyon v0.6.0
// 

package mcp.mobius.waila.proxy;

import mcp.mobius.waila.overlay.tooltiprenderers.TTRenderProgressBar;
import mcp.mobius.waila.overlay.tooltiprenderers.TTRenderStack;
import mcp.mobius.waila.api.IWailaTooltipRenderer;
import mcp.mobius.waila.overlay.tooltiprenderers.TTRenderHealth;
import mcp.mobius.waila.api.impl.ModuleRegistrar;
import net.minecraftforge.fml.common.event.FMLPostInitializationEvent;
import mcp.mobius.waila.client.KeyEvent;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import mcp.mobius.waila.config.ColorConfig;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;

public class ProxyClient extends ProxyCommon
{
    @Override
    public void preInit(final FMLPreInitializationEvent event) {
        super.preInit(event);
        ColorConfig.init();
    }
    
    @Override
    public void init(final FMLInitializationEvent event) {
        super.init(event);
        KeyEvent.init();
    }
    
    @Override
    public void postInit(final FMLPostInitializationEvent event) {
        super.postInit(event);
        ModuleRegistrar.instance().registerTooltipRenderer("waila.health", new TTRenderHealth());
        ModuleRegistrar.instance().registerTooltipRenderer("waila.stack", new TTRenderStack());
        ModuleRegistrar.instance().registerTooltipRenderer("waila.progress", new TTRenderProgressBar());
    }
}
