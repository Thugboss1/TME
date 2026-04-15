// 
// Decompiled by Procyon v0.6.0
// 

package forestry.modules;

import java.util.LinkedHashSet;
import java.util.LinkedHashMap;
import com.google.common.collect.Lists;
import net.minecraft.command.ICommand;
import net.minecraft.command.CommandHandler;
import net.minecraft.server.MinecraftServer;
import net.minecraftforge.fml.common.discovery.ASMDataTable;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import net.minecraftforge.common.config.Configuration;
import forestry.api.core.ForestryAPI;
import forestry.core.utils.Log;
import com.google.common.collect.ImmutableList;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import java.util.function.Function;
import java.util.HashSet;
import java.util.Locale;
import java.util.Map;
import javax.annotation.Nullable;
import java.util.Iterator;
import forestry.api.modules.ForestryModule;
import java.util.List;
import com.google.common.collect.ImmutableSet;
import java.util.Collection;
import com.google.common.base.Preconditions;
import forestry.api.modules.IModuleContainer;
import java.util.Set;
import forestry.api.modules.IForestryModule;
import net.minecraft.util.ResourceLocation;
import java.util.HashMap;
import forestry.core.IResupplyHandler;
import forestry.core.ISaveEventHandler;
import forestry.core.IPickupHandler;
import java.util.ArrayList;
import forestry.api.modules.IModuleManager;

public class ModuleManager implements IModuleManager
{
    private static final String CONFIG_CATEGORY = "modules";
    private static ModuleManager ourInstance;
    public static final ArrayList<IPickupHandler> pickupHandlers;
    public static final ArrayList<ISaveEventHandler> saveEventHandlers;
    public static final ArrayList<IResupplyHandler> resupplyHandlers;
    private static final HashMap<ResourceLocation, IForestryModule> sortedModules;
    private static final Set<IForestryModule> loadedModules;
    private static final Set<IForestryModule> unloadedModules;
    private static final HashMap<String, IModuleContainer> moduleContainers;
    public static final Set<IForestryModule> configDisabledModules;
    public static InternalModuleHandler internalHandler;
    
    private ModuleManager() {
    }
    
    public static ModuleManager getInstance() {
        return ModuleManager.ourInstance;
    }
    
    @Override
    public boolean isModuleEnabled(final ResourceLocation id) {
        return ModuleManager.sortedModules.get(id) != null;
    }
    
    @Override
    public void registerContainers(final IModuleContainer... containers) {
        for (final IModuleContainer container : containers) {
            Preconditions.checkNotNull((Object)container);
            ModuleManager.moduleContainers.put(container.getID(), container);
        }
    }
    
    @Override
    public Collection<IModuleContainer> getContainers() {
        return ModuleManager.moduleContainers.values();
    }
    
    public static Set<IForestryModule> getLoadedModules() {
        return (Set<IForestryModule>)ImmutableSet.copyOf((Collection)ModuleManager.sortedModules.values());
    }
    
    @Nullable
    private static IForestryModule getModuleCore(final List<IForestryModule> forestryModules) {
        for (final IForestryModule module : forestryModules) {
            final ForestryModule info = module.getClass().getAnnotation(ForestryModule.class);
            if (module.isAvailable() && info.coreModule()) {
                return module;
            }
        }
        return null;
    }
    
    private static void configureModules(final Map<String, List<IForestryModule>> modules) {
        final Locale locale = Locale.getDefault();
        Locale.setDefault(Locale.ENGLISH);
        final Set<ResourceLocation> toLoad = new HashSet<ResourceLocation>();
        final Set<IForestryModule> modulesToLoad = new HashSet<IForestryModule>();
        final ImmutableList<IForestryModule> allModules = (ImmutableList<IForestryModule>)ImmutableList.copyOf((Collection)modules.values().stream().flatMap((Function<? super List<IForestryModule>, ? extends Stream<?>>)Collection::stream).collect((Collector<? super Object, ?, List<? super Object>>)Collectors.toList()));
        final Iterator<IModuleContainer> iterator3 = ModuleManager.moduleContainers.values().iterator();
        IModuleContainer container = null;
        while (iterator3.hasNext()) {
            container = iterator3.next();
            final String containerID = container.getID();
            final List<IForestryModule> containerModules = modules.get(containerID);
            final Configuration config = container.getModulesConfig();
            config.load();
            config.addCustomCategoryComment("modules", "Disabling these modules can greatly change how the mod functions.\nYour mileage may vary, please report any issues.");
            final IForestryModule coreModule = getModuleCore(containerModules);
            if (coreModule != null) {
                containerModules.remove(coreModule);
                containerModules.add(0, coreModule);
            }
            else {
                Log.debug("Could not find core module for the module container: {}", containerID);
            }
            final Iterator<IForestryModule> iterator = containerModules.iterator();
            while (iterator.hasNext()) {
                final IForestryModule module = iterator.next();
                if (!container.isAvailable()) {
                    iterator.remove();
                    Log.info("Module disabled: {}", module);
                }
                else {
                    if (module.canBeDisabled()) {
                        if (!container.isModuleEnabled(module)) {
                            ModuleManager.configDisabledModules.add(module);
                            iterator.remove();
                            Log.info("Module disabled: {}", module);
                            continue;
                        }
                        if (!module.isAvailable()) {
                            iterator.remove();
                            Log.info("Module {} failed to load: {}", module, module.getFailMessage());
                            continue;
                        }
                    }
                    final ForestryModule info = module.getClass().getAnnotation(ForestryModule.class);
                    toLoad.add(new ResourceLocation(containerID, info.moduleID()));
                    modulesToLoad.add(module);
                }
            }
        }
        boolean changed;
        do {
            changed = false;
            final Iterator<IForestryModule> iterator2 = modulesToLoad.iterator();
            while (iterator2.hasNext()) {
                final IForestryModule module2 = iterator2.next();
                final Set<ResourceLocation> dependencies = module2.getDependencyUids();
                if (!toLoad.containsAll(dependencies)) {
                    iterator2.remove();
                    changed = true;
                    final ForestryModule info2 = module2.getClass().getAnnotation(ForestryModule.class);
                    final String moduleId = info2.moduleID();
                    toLoad.remove(new ResourceLocation(moduleId));
                    Log.warning("Module {} is missing dependencies: {}", moduleId, dependencies);
                }
            }
        } while (changed);
        do {
            changed = false;
            final Iterator<IForestryModule> iterator2 = modulesToLoad.iterator();
            while (iterator2.hasNext()) {
                final IForestryModule module2 = iterator2.next();
                if (ModuleManager.sortedModules.keySet().containsAll(module2.getDependencyUids())) {
                    iterator2.remove();
                    final ForestryModule info3 = module2.getClass().getAnnotation(ForestryModule.class);
                    ModuleManager.sortedModules.put(new ResourceLocation(info3.containerID(), info3.moduleID()), module2);
                    changed = true;
                    break;
                }
            }
        } while (changed);
        for (final IModuleContainer container2 : ModuleManager.moduleContainers.values()) {
            final Configuration config = container2.getModulesConfig();
            if (config.hasChanged()) {
                config.save();
            }
        }
        ModuleManager.loadedModules.addAll(ModuleManager.sortedModules.values());
        ModuleManager.unloadedModules.addAll((Collection<? extends IForestryModule>)allModules);
        ModuleManager.unloadedModules.removeAll(ModuleManager.sortedModules.values());
        for (final IModuleContainer container2 : ModuleManager.moduleContainers.values()) {
            final Collection<IForestryModule> loadedModules = ModuleManager.sortedModules.values().stream().filter(m -> {
                final ForestryModule info4 = m.getClass().getAnnotation(ForestryModule.class);
                return info4.containerID().equals(container.getID());
            }).collect((Collector<? super IForestryModule, ?, Collection<IForestryModule>>)Collectors.toList());
            final Collection<IForestryModule> unloadedModules = ModuleManager.unloadedModules.stream().filter(m -> {
                final ForestryModule info5 = m.getClass().getAnnotation(ForestryModule.class);
                return info5.containerID().equals(container.getID());
            }).collect((Collector<? super Object, ?, Collection<IForestryModule>>)Collectors.toList());
            container2.onConfiguredModules(loadedModules, unloadedModules);
        }
        ForestryAPI.enabledModules = new HashSet<ResourceLocation>();
        ForestryAPI.enabledPlugins = new HashSet<String>();
        for (final IForestryModule module3 : ModuleManager.sortedModules.values()) {
            final ForestryModule info2 = module3.getClass().getAnnotation(ForestryModule.class);
            ForestryAPI.enabledModules.add(new ResourceLocation(info2.containerID(), info2.moduleID()));
            if (module3 instanceof BlankForestryModule) {
                ForestryAPI.enabledPlugins.add(info2.containerID() + "." + info2.moduleID());
            }
        }
        Locale.setDefault(locale);
    }
    
    public static void runSetup(final FMLPreInitializationEvent event) {
        final ASMDataTable asmDataTable = event.getAsmData();
        final Map<String, List<IForestryModule>> forestryModules = ForestryPluginUtil.getForestryModules(asmDataTable);
        ModuleManager.internalHandler = new InternalModuleHandler(getInstance());
        configureModules(forestryModules);
    }
    
    public static InternalModuleHandler getInternalHandler() {
        Preconditions.checkNotNull((Object)ModuleManager.internalHandler);
        return ModuleManager.internalHandler;
    }
    
    public static void serverStarting(final MinecraftServer server) {
        final CommandHandler commandManager = (CommandHandler)server.func_71187_D();
        for (final IForestryModule module : ModuleManager.loadedModules) {
            final ICommand[] commands = module.getConsoleCommands();
            if (commands == null) {
                continue;
            }
            for (final ICommand command : commands) {
                commandManager.func_71560_a(command);
            }
        }
    }
    
    public static Set<String> getLootPoolNames() {
        final Set<String> lootPoolNames = new HashSet<String>();
        for (final IForestryModule module : ModuleManager.loadedModules) {
            module.addLootPoolNames(lootPoolNames);
        }
        return lootPoolNames;
    }
    
    public static Set<String> getLootTableFiles() {
        final Set<String> lootTableNames = new HashSet<String>();
        for (final IForestryModule module : ModuleManager.loadedModules) {
            final ForestryModule info = module.getClass().getAnnotation(ForestryModule.class);
            final String lootTableFolder = info.lootTable();
            if (!lootTableFolder.isEmpty()) {
                lootTableNames.add(lootTableFolder);
            }
        }
        return lootTableNames;
    }
    
    static {
        ModuleManager.ourInstance = new ModuleManager();
        pickupHandlers = Lists.newArrayList();
        saveEventHandlers = Lists.newArrayList();
        resupplyHandlers = Lists.newArrayList();
        sortedModules = new LinkedHashMap<ResourceLocation, IForestryModule>();
        loadedModules = new LinkedHashSet<IForestryModule>();
        unloadedModules = new LinkedHashSet<IForestryModule>();
        moduleContainers = new HashMap<String, IModuleContainer>();
        configDisabledModules = new HashSet<IForestryModule>();
    }
}
