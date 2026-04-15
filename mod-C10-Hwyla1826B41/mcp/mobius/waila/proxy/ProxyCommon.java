// 
// Decompiled by Procyon v0.6.0
// 

package mcp.mobius.waila.proxy;

import java.util.Iterator;
import java.util.List;
import java.util.Map;
import com.google.common.collect.Lists;
import mcp.mobius.waila.api.IWailaRegistrar;
import mcp.mobius.waila.api.impl.ModuleRegistrar;
import mcp.mobius.waila.addons.core.PluginCore;
import mcp.mobius.waila.api.IWailaPlugin;
import mcp.mobius.waila.utils.PluginUtil;
import com.google.common.collect.Maps;
import com.google.common.base.Stopwatch;
import net.minecraftforge.fml.common.event.FMLLoadCompleteEvent;
import mcp.mobius.waila.utils.ModIdentification;
import net.minecraftforge.fml.common.event.FMLPostInitializationEvent;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import mcp.mobius.waila.config.OverlayConfig;
import mcp.mobius.waila.api.impl.ConfigHandler;
import java.io.File;
import mcp.mobius.waila.Waila;
import mcp.mobius.waila.api.WailaPlugin;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;

public class ProxyCommon implements IProxy
{
    @Override
    public void preInit(final FMLPreInitializationEvent event) {
        Waila.plugins = event.getAsmData().getAll(WailaPlugin.class.getCanonicalName());
        Waila.configDir = new File(event.getModConfigurationDirectory(), "waila");
        Waila.themeDir = new File(Waila.configDir, "theme");
        ConfigHandler.instance().loadDefaultConfig(event);
        OverlayConfig.updateColors();
    }
    
    @Override
    public void init(final FMLInitializationEvent event) {
    }
    
    @Override
    public void postInit(final FMLPostInitializationEvent event) {
        ModIdentification.init();
    }
    
    @Override
    public void loadComplete(final FMLLoadCompleteEvent event) {
        final Stopwatch stopwatch = Stopwatch.createStarted();
        Waila.LOGGER.info("Starting Waila...");
        final Map<Class<?>, IWailaPlugin> plugins = Maps.newHashMap();
        Waila.LOGGER.info("Gathering annotated plugins...");
        PluginUtil.gatherAnnotatedPlugins(plugins);
        Waila.LOGGER.info("Gathering wrapped IMC plugins...");
        PluginUtil.gatherIMCPlugins(plugins);
        Waila.LOGGER.info("Registering plugins...");
        plugins.remove(PluginCore.class).register(ModuleRegistrar.instance());
        Waila.LOGGER.info("Registering plugin at {}", (Object)PluginCore.class.getCanonicalName());
        final List<Map.Entry<Class<?>, IWailaPlugin>> sortedPlugins = Lists.newArrayList((Iterable)plugins.entrySet());
        sortedPlugins.sort((o1, o2) -> {
            if (o1.getKey().getCanonicalName().startsWith("mcp.mobius.waila")) {
                return -1;
            }
            else {
                return o1.getKey().getCanonicalName().compareToIgnoreCase(o2.getKey().getCanonicalName());
            }
        });
        for (final Map.Entry<Class<?>, IWailaPlugin> plugin : sortedPlugins) {
            Waila.LOGGER.info("Registering plugin at {}", (Object)plugin.getKey().getCanonicalName());
            plugin.getValue().register(ModuleRegistrar.instance());
        }
        Waila.LOGGER.info("Starting Waila took {}", (Object)stopwatch.stop());
    }
}
