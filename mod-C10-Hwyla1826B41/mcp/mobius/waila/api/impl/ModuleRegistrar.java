// 
// Decompiled by Procyon v0.6.0
// 

package mcp.mobius.waila.api.impl;

import java.util.Set;
import java.util.Iterator;
import java.util.TreeMap;
import java.util.List;
import java.util.Map;
import mcp.mobius.waila.Waila;
import mcp.mobius.waila.cbcore.LangUtil;
import mcp.mobius.waila.utils.Constants;
import mcp.mobius.waila.api.IWailaTooltipRenderer;
import mcp.mobius.waila.api.IWailaSummaryProvider;
import mcp.mobius.waila.api.IWailaFMPDecorator;
import mcp.mobius.waila.api.IWailaFMPProvider;
import mcp.mobius.waila.api.IWailaEntityProvider;
import mcp.mobius.waila.api.IWailaBlockDecorator;
import mcp.mobius.waila.api.IWailaDataProvider;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import mcp.mobius.waila.api.IWailaRegistrar;

public class ModuleRegistrar implements IWailaRegistrar
{
    private static ModuleRegistrar instance;
    public LinkedHashMap<Class, ArrayList<IWailaDataProvider>> headBlockProviders;
    public LinkedHashMap<Class, ArrayList<IWailaDataProvider>> bodyBlockProviders;
    public LinkedHashMap<Class, ArrayList<IWailaDataProvider>> tailBlockProviders;
    public LinkedHashMap<Class, ArrayList<IWailaDataProvider>> stackBlockProviders;
    public LinkedHashMap<Class, ArrayList<IWailaDataProvider>> NBTDataProviders;
    public LinkedHashMap<Class, ArrayList<IWailaBlockDecorator>> blockClassDecorators;
    public LinkedHashMap<Class, ArrayList<IWailaEntityProvider>> headEntityProviders;
    public LinkedHashMap<Class, ArrayList<IWailaEntityProvider>> bodyEntityProviders;
    public LinkedHashMap<Class, ArrayList<IWailaEntityProvider>> tailEntityProviders;
    public LinkedHashMap<Class, ArrayList<IWailaEntityProvider>> overrideEntityProviders;
    public LinkedHashMap<Class, ArrayList<IWailaEntityProvider>> NBTEntityProviders;
    public LinkedHashMap<String, ArrayList<IWailaFMPProvider>> headFMPProviders;
    public LinkedHashMap<String, ArrayList<IWailaFMPProvider>> bodyFMPProviders;
    public LinkedHashMap<String, ArrayList<IWailaFMPProvider>> tailFMPProviders;
    public LinkedHashMap<String, ArrayList<IWailaFMPDecorator>> FMPClassDecorators;
    public LinkedHashMap<String, LinkedHashMap<String, LinkedHashMap<String, String>>> wikiDescriptions;
    public LinkedHashMap<Class, ArrayList<IWailaSummaryProvider>> summaryProviders;
    public LinkedHashMap<String, String> IMCRequests;
    public LinkedHashMap<String, IWailaTooltipRenderer> tooltipRenderers;
    
    private ModuleRegistrar() {
        this.headBlockProviders = new LinkedHashMap<Class, ArrayList<IWailaDataProvider>>();
        this.bodyBlockProviders = new LinkedHashMap<Class, ArrayList<IWailaDataProvider>>();
        this.tailBlockProviders = new LinkedHashMap<Class, ArrayList<IWailaDataProvider>>();
        this.stackBlockProviders = new LinkedHashMap<Class, ArrayList<IWailaDataProvider>>();
        this.NBTDataProviders = new LinkedHashMap<Class, ArrayList<IWailaDataProvider>>();
        this.blockClassDecorators = new LinkedHashMap<Class, ArrayList<IWailaBlockDecorator>>();
        this.headEntityProviders = new LinkedHashMap<Class, ArrayList<IWailaEntityProvider>>();
        this.bodyEntityProviders = new LinkedHashMap<Class, ArrayList<IWailaEntityProvider>>();
        this.tailEntityProviders = new LinkedHashMap<Class, ArrayList<IWailaEntityProvider>>();
        this.overrideEntityProviders = new LinkedHashMap<Class, ArrayList<IWailaEntityProvider>>();
        this.NBTEntityProviders = new LinkedHashMap<Class, ArrayList<IWailaEntityProvider>>();
        this.headFMPProviders = new LinkedHashMap<String, ArrayList<IWailaFMPProvider>>();
        this.bodyFMPProviders = new LinkedHashMap<String, ArrayList<IWailaFMPProvider>>();
        this.tailFMPProviders = new LinkedHashMap<String, ArrayList<IWailaFMPProvider>>();
        this.FMPClassDecorators = new LinkedHashMap<String, ArrayList<IWailaFMPDecorator>>();
        this.wikiDescriptions = new LinkedHashMap<String, LinkedHashMap<String, LinkedHashMap<String, String>>>();
        this.summaryProviders = new LinkedHashMap<Class, ArrayList<IWailaSummaryProvider>>();
        this.IMCRequests = new LinkedHashMap<String, String>();
        this.tooltipRenderers = new LinkedHashMap<String, IWailaTooltipRenderer>();
        ModuleRegistrar.instance = this;
    }
    
    public void addIMCRequest(final String method, final String modname) {
        this.IMCRequests.put(method, modname);
    }
    
    @Override
    public void addConfig(final String modname, final String key, final String configname) {
        this.addConfig(modname, key, configname, Constants.CFG_DEFAULT_VALUE);
    }
    
    @Override
    public void addConfigRemote(final String modname, final String key, final String configname) {
        this.addConfigRemote(modname, key, configname, Constants.CFG_DEFAULT_VALUE);
    }
    
    @Override
    public void addConfig(final String modname, final String key) {
        this.addConfig(modname, key, Constants.CFG_DEFAULT_VALUE);
    }
    
    @Override
    public void addConfigRemote(final String modname, final String key) {
        this.addConfigRemote(modname, key, Constants.CFG_DEFAULT_VALUE);
    }
    
    @Override
    public void addConfig(final String modname, final String key, final String configname, final boolean defvalue) {
        ConfigHandler.instance().addConfig(modname, key, LangUtil.translateG(configname, new Object[0]), defvalue);
    }
    
    @Override
    public void addConfigRemote(final String modname, final String key, final String configname, final boolean defvalue) {
        ConfigHandler.instance().addConfigServer(modname, key, LangUtil.translateG(configname, new Object[0]), defvalue);
    }
    
    @Override
    public void addConfig(final String modname, final String key, final boolean defvalue) {
        ConfigHandler.instance().addConfig(modname, key, "option." + key, defvalue);
    }
    
    @Override
    public void addConfigRemote(final String modname, final String key, final boolean defvalue) {
        ConfigHandler.instance().addConfigServer(modname, key, "option." + key, defvalue);
    }
    
    @Override
    public void registerHeadProvider(final IWailaDataProvider dataProvider, final Class block) {
        this.registerProvider(dataProvider, block, this.headBlockProviders);
    }
    
    @Override
    public void registerBodyProvider(final IWailaDataProvider dataProvider, final Class block) {
        this.registerProvider(dataProvider, block, this.bodyBlockProviders);
    }
    
    @Override
    public void registerTailProvider(final IWailaDataProvider dataProvider, final Class block) {
        this.registerProvider(dataProvider, block, this.tailBlockProviders);
    }
    
    @Override
    public void registerStackProvider(final IWailaDataProvider dataProvider, final Class block) {
        this.registerProvider(dataProvider, block, this.stackBlockProviders);
    }
    
    @Override
    public void registerNBTProvider(final IWailaDataProvider dataProvider, final Class entity) {
        this.registerProvider(dataProvider, entity, this.NBTDataProviders);
    }
    
    @Override
    public void registerHeadProvider(final IWailaEntityProvider dataProvider, final Class entity) {
        this.registerProvider(dataProvider, entity, this.headEntityProviders);
    }
    
    @Override
    public void registerBodyProvider(final IWailaEntityProvider dataProvider, final Class entity) {
        this.registerProvider(dataProvider, entity, this.bodyEntityProviders);
    }
    
    @Override
    public void registerTailProvider(final IWailaEntityProvider dataProvider, final Class entity) {
        this.registerProvider(dataProvider, entity, this.tailEntityProviders);
    }
    
    @Override
    public void registerNBTProvider(final IWailaEntityProvider dataProvider, final Class entity) {
        this.registerProvider(dataProvider, entity, this.NBTEntityProviders);
    }
    
    @Override
    public void registerHeadProvider(final IWailaFMPProvider dataProvider, final String name) {
        this.registerProvider(dataProvider, name, this.headFMPProviders);
    }
    
    @Override
    public void registerBodyProvider(final IWailaFMPProvider dataProvider, final String name) {
        this.registerProvider(dataProvider, name, this.bodyFMPProviders);
    }
    
    @Override
    public void registerTailProvider(final IWailaFMPProvider dataProvider, final String name) {
        this.registerProvider(dataProvider, name, this.tailFMPProviders);
    }
    
    @Override
    public void registerOverrideEntityProvider(final IWailaEntityProvider dataProvider, final Class entity) {
        this.registerProvider(dataProvider, entity, this.overrideEntityProviders);
    }
    
    @Override
    public void registerDecorator(final IWailaBlockDecorator decorator, final Class block) {
        this.registerProvider(decorator, block, this.blockClassDecorators);
    }
    
    @Override
    public void registerDecorator(final IWailaFMPDecorator decorator, final String name) {
        this.registerProvider(decorator, name, this.FMPClassDecorators);
    }
    
    private <T, V> void registerProvider(final T dataProvider, final V clazz, final LinkedHashMap<V, ArrayList<T>> target) {
        if (clazz == null || dataProvider == null) {
            throw new RuntimeException(String.format("Trying to register a null provider or null block ! Please check the stacktrace to know what was the original registration method. [Provider : %s, Target : %s]", dataProvider.getClass().getName(), clazz));
        }
        if (!target.containsKey(clazz)) {
            target.put(clazz, new ArrayList<T>());
        }
        final ArrayList<T> providers = target.get(clazz);
        if (providers.contains(dataProvider)) {
            return;
        }
        target.get(clazz).add(dataProvider);
    }
    
    @Override
    public void registerTooltipRenderer(final String name, final IWailaTooltipRenderer renderer) {
        if (!this.tooltipRenderers.containsKey(name)) {
            this.tooltipRenderers.put(name, renderer);
        }
        else {
            Waila.LOGGER.warn(String.format("A renderer named %s already exists (Class : %s). Skipping new renderer.", name, renderer.getClass().getName()));
        }
    }
    
    public Map<Integer, List<IWailaDataProvider>> getHeadProviders(final Object block) {
        return this.getProviders(block, this.headBlockProviders);
    }
    
    public Map<Integer, List<IWailaDataProvider>> getBodyProviders(final Object block) {
        return this.getProviders(block, this.bodyBlockProviders);
    }
    
    public Map<Integer, List<IWailaDataProvider>> getTailProviders(final Object block) {
        return this.getProviders(block, this.tailBlockProviders);
    }
    
    public Map<Integer, List<IWailaDataProvider>> getStackProviders(final Object block) {
        return this.getProviders(block, this.stackBlockProviders);
    }
    
    public Map<Integer, List<IWailaDataProvider>> getNBTProviders(final Object block) {
        return this.getProviders(block, this.NBTDataProviders);
    }
    
    public Map<Integer, List<IWailaEntityProvider>> getHeadEntityProviders(final Object entity) {
        return this.getProviders(entity, this.headEntityProviders);
    }
    
    public Map<Integer, List<IWailaEntityProvider>> getBodyEntityProviders(final Object entity) {
        return this.getProviders(entity, this.bodyEntityProviders);
    }
    
    public Map<Integer, List<IWailaEntityProvider>> getTailEntityProviders(final Object entity) {
        return this.getProviders(entity, this.tailEntityProviders);
    }
    
    public Map<Integer, List<IWailaEntityProvider>> getOverrideEntityProviders(final Object entity) {
        return this.getProviders(entity, this.overrideEntityProviders);
    }
    
    public Map<Integer, List<IWailaEntityProvider>> getNBTEntityProviders(final Object entity) {
        return this.getProviders(entity, this.NBTEntityProviders);
    }
    
    public Map<Integer, List<IWailaFMPProvider>> getHeadFMPProviders(final String name) {
        return this.getProviders(name, this.headFMPProviders);
    }
    
    public Map<Integer, List<IWailaFMPProvider>> getBodyFMPProviders(final String name) {
        return this.getProviders(name, this.bodyFMPProviders);
    }
    
    public Map<Integer, List<IWailaFMPProvider>> getTailFMPProviders(final String name) {
        return this.getProviders(name, this.tailFMPProviders);
    }
    
    public Map<Integer, List<IWailaSummaryProvider>> getSummaryProvider(final Object item) {
        return this.getProviders(item, this.summaryProviders);
    }
    
    public Map<Integer, List<IWailaBlockDecorator>> getBlockDecorators(final Object block) {
        return this.getProviders(block, this.blockClassDecorators);
    }
    
    public Map<Integer, List<IWailaFMPDecorator>> getFMPDecorators(final String name) {
        return this.getProviders(name, this.FMPClassDecorators);
    }
    
    public IWailaTooltipRenderer getTooltipRenderer(final String name) {
        return this.tooltipRenderers.get(name);
    }
    
    private <T> Map<Integer, List<T>> getProviders(final Object obj, final LinkedHashMap<Class, ArrayList<T>> target) {
        final Map<Integer, List<T>> returnList = new TreeMap<Integer, List<T>>();
        Integer index = 0;
        for (final Class clazz : target.keySet()) {
            if (clazz.isInstance(obj)) {
                returnList.put(index, target.get(clazz));
            }
            ++index;
        }
        return returnList;
    }
    
    private <T> Map<Integer, List<T>> getProviders(final String name, final LinkedHashMap<String, ArrayList<T>> target) {
        final Map<Integer, List<T>> returnList = new TreeMap<Integer, List<T>>();
        returnList.put(0, target.get(name));
        return returnList;
    }
    
    public boolean hasStackProviders(final Object block) {
        return this.hasProviders(block, this.stackBlockProviders);
    }
    
    public boolean hasHeadProviders(final Object block) {
        return this.hasProviders(block, this.headBlockProviders);
    }
    
    public boolean hasBodyProviders(final Object block) {
        return this.hasProviders(block, this.bodyBlockProviders);
    }
    
    public boolean hasTailProviders(final Object block) {
        return this.hasProviders(block, this.tailBlockProviders);
    }
    
    public boolean hasNBTProviders(final Object block) {
        return this.hasProviders(block, this.NBTDataProviders);
    }
    
    public boolean hasHeadEntityProviders(final Object entity) {
        return this.hasProviders(entity, this.headEntityProviders);
    }
    
    public boolean hasBodyEntityProviders(final Object entity) {
        return this.hasProviders(entity, this.bodyEntityProviders);
    }
    
    public boolean hasTailEntityProviders(final Object entity) {
        return this.hasProviders(entity, this.tailEntityProviders);
    }
    
    public boolean hasOverrideEntityProviders(final Object entity) {
        return this.hasProviders(entity, this.overrideEntityProviders);
    }
    
    public boolean hasNBTEntityProviders(final Object entity) {
        return this.hasProviders(entity, this.NBTEntityProviders);
    }
    
    public boolean hasHeadFMPProviders(final String name) {
        return this.hasProviders(name, this.headFMPProviders);
    }
    
    public boolean hasBodyFMPProviders(final String name) {
        return this.hasProviders(name, this.bodyFMPProviders);
    }
    
    public boolean hasTailFMPProviders(final String name) {
        return this.hasProviders(name, this.tailFMPProviders);
    }
    
    public boolean hasBlockDecorator(final Object block) {
        return this.hasProviders(block, this.blockClassDecorators);
    }
    
    public boolean hasFMPDecorator(final String name) {
        return this.hasProviders(name, this.FMPClassDecorators);
    }
    
    private <T> boolean hasProviders(final Object obj, final LinkedHashMap<Class, ArrayList<T>> target) {
        for (final Class clazz : target.keySet()) {
            if (clazz.isInstance(obj)) {
                return true;
            }
        }
        return false;
    }
    
    private <T> boolean hasProviders(final String name, final LinkedHashMap<String, ArrayList<T>> target) {
        return target.containsKey(name);
    }
    
    public boolean hasSummaryProvider(final Class item) {
        return this.summaryProviders.containsKey(item);
    }
    
    public boolean hasDocTextModID(final String modid) {
        return this.wikiDescriptions.containsKey(modid);
    }
    
    public boolean hasDocTextItem(final String modid, final String item) {
        return this.hasDocTextModID(modid) && this.wikiDescriptions.get(modid).containsKey(item);
    }
    
    public boolean hasDocTextMeta(final String modid, final String item, final String meta) {
        return this.hasDocTextItem(modid, item) && ((LinkedHashMap)this.wikiDescriptions.get(modid).get(item)).containsKey(meta);
    }
    
    public LinkedHashMap<String, String> getDocText(final String modid, final String name) {
        return (LinkedHashMap)this.wikiDescriptions.get(modid).get(name);
    }
    
    public String getDocText(final String modid, final String name, final String meta) {
        return ((LinkedHashMap)this.wikiDescriptions.get(modid).get(name)).get(meta);
    }
    
    public boolean hasDocTextSpecificMeta(final String modid, final String name, final String meta) {
        for (final String s : this.getDocText(modid, name).keySet()) {
            if (s.equals(meta)) {
                return true;
            }
        }
        return false;
    }
    
    public String getDoxTextWildcardMatch(final String modid, final String name) {
        final Set<String> keys = this.wikiDescriptions.get(modid).keySet();
        for (String regexed : keys) {
            final String s = regexed;
            regexed = regexed.replace(".", "\\.");
            regexed = regexed.replace("*", ".*");
            if (name.matches(s)) {
                return s;
            }
        }
        return null;
    }
    
    public static ModuleRegistrar instance() {
        if (ModuleRegistrar.instance == null) {
            ModuleRegistrar.instance = new ModuleRegistrar();
        }
        return ModuleRegistrar.instance;
    }
    
    static {
        ModuleRegistrar.instance = null;
    }
}
