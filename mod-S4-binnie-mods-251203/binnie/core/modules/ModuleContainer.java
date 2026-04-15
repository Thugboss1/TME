// 
// Decompiled by Procyon v0.6.0
// 

package binnie.core.modules;

import java.util.Collection;
import net.minecraftforge.common.config.Property;
import forestry.modules.ForestryPluginUtil;
import forestry.api.modules.ForestryModule;
import net.minecraftforge.fml.client.event.ConfigChangedEvent;
import net.minecraftforge.fml.common.event.FMLPostInitializationEvent;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import java.util.Iterator;
import java.util.HashSet;
import net.minecraftforge.fml.common.Loader;
import java.util.LinkedHashSet;
import net.minecraftforge.common.config.Configuration;
import java.io.File;
import forestry.api.modules.IForestryModule;
import java.util.Set;
import forestry.api.modules.IModuleContainer;

public class ModuleContainer implements IModuleContainer
{
    private static final String CONFIG_CATEGORY = "modules";
    protected final Set<IForestryModule> loadedModules;
    protected final Set<IForestryModule> unloadedModules;
    protected final File configFolder;
    protected final Configuration configModules;
    protected final String containerID;
    protected final ContainerState state;
    protected final Set<IConfigHandler> configHandlers;
    
    public ModuleContainer(final String containerID, final ContainerState state) {
        this.containerID = containerID;
        this.state = state;
        this.loadedModules = new LinkedHashSet<IForestryModule>();
        this.unloadedModules = new LinkedHashSet<IForestryModule>();
        this.configFolder = new File(Loader.instance().getConfigDir(), "forestry/" + containerID);
        this.configModules = new Configuration(new File(this.configFolder, "modules.cfg"));
        this.configHandlers = new HashSet<IConfigHandler>();
    }
    
    public void setupAPI() {
        for (final IForestryModule module : this.loadedModules) {
            module.setupAPI();
        }
        for (final IForestryModule module : this.unloadedModules) {
            module.disabledSetupAPI();
        }
    }
    
    protected void runPreInit(final FMLPreInitializationEvent event) {
        for (final IConfigHandler handler : this.configHandlers) {
            handler.loadConfig();
        }
        for (final IForestryModule module : this.loadedModules) {
            module.registerItemsAndBlocks();
        }
        for (final IForestryModule module : this.loadedModules) {
            module.preInit();
        }
    }
    
    public void runInit(final FMLInitializationEvent event) {
        for (final IForestryModule module : this.loadedModules) {
            module.doInit();
            module.registerRecipes();
        }
    }
    
    public void runPostInit(final FMLPostInitializationEvent event) {
        for (final IForestryModule module : this.loadedModules) {
            module.postInit();
        }
    }
    
    public void onConfigChanged(final ConfigChangedEvent.OnConfigChangedEvent event) {
        for (final IConfigHandler handler : this.configHandlers) {
            handler.loadConfig();
        }
    }
    
    public boolean isModuleEnabled(final IForestryModule module) {
        final ForestryModule info = module.getClass().getAnnotation(ForestryModule.class);
        final String comment = ForestryPluginUtil.getComment(module);
        final Property prop = this.getModulesConfig().get("modules", info.moduleID(), true, comment);
        return prop.getBoolean();
    }
    
    public void onConfiguredModules(final Collection<IForestryModule> activeModules, final Collection<IForestryModule> unloadedModules) {
        this.loadedModules.addAll(activeModules);
        this.unloadedModules.addAll(unloadedModules);
    }
    
    public String getID() {
        return this.containerID;
    }
    
    public File getConfigFolder() {
        return this.configFolder;
    }
    
    public Configuration getModulesConfig() {
        return this.configModules;
    }
    
    public void registerConfigHandler(final IConfigHandler handler) {
        this.configHandlers.add(handler);
    }
    
    public boolean isAvailable() {
        return this.state.isAvailable();
    }
    
    public interface ContainerState
    {
        boolean isAvailable();
    }
}
