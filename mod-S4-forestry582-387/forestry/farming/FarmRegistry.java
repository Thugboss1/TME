// 
// Decompiled by Procyon v0.6.0
// 

package forestry.farming;

import forestry.core.utils.ItemStackUtil;
import forestry.core.utils.Log;
import java.util.Iterator;
import com.google.common.collect.ImmutableMap;
import net.minecraftforge.common.config.Property;
import java.util.List;
import forestry.core.utils.Translator;
import java.util.Collections;
import java.util.ArrayList;
import forestry.core.config.LocalizedConfiguration;
import javax.annotation.Nullable;
import java.util.Set;
import forestry.farming.logic.FarmProperties;
import java.util.HashSet;
import java.util.function.BiFunction;
import forestry.farming.logic.FakeFarmProperties;
import forestry.farming.logic.FarmLogicSimple;
import forestry.api.farming.ISimpleFarmLogic;
import java.util.function.Function;
import forestry.farming.logic.farmables.FarmableInfo;
import java.util.Collection;
import java.util.Arrays;
import forestry.api.farming.IFarmLogic;
import java.util.HashMap;
import java.util.LinkedHashMap;
import com.google.common.collect.HashMultimap;
import forestry.api.farming.IFarmProperties;
import net.minecraft.item.ItemStack;
import forestry.api.farming.IFarmableInfo;
import java.util.Map;
import forestry.api.farming.IFarmable;
import com.google.common.collect.Multimap;
import forestry.api.farming.IFarmRegistry;

public final class FarmRegistry implements IFarmRegistry
{
    private static final FarmRegistry INSTANCE;
    private final Multimap<String, IFarmable> farmables;
    private final Map<String, IFarmableInfo> farmableInfo;
    private final Map<ItemStack, Integer> fertilizers;
    private final Map<String, IFarmProperties> farmInstances;
    private FertilizerConfig fertilizer;
    
    public FarmRegistry() {
        this.farmables = (Multimap<String, IFarmable>)HashMultimap.create();
        this.farmableInfo = new LinkedHashMap<String, IFarmableInfo>();
        this.fertilizers = new LinkedHashMap<ItemStack, Integer>();
        this.farmInstances = new HashMap<String, IFarmProperties>();
        this.fertilizer = FertilizerConfig.DUMMY;
    }
    
    public static FarmRegistry getInstance() {
        return FarmRegistry.INSTANCE;
    }
    
    @Deprecated
    @Override
    public void registerLogic(final String identifier, final IFarmLogic logic) {
    }
    
    @Override
    public void registerFarmables(final String identifier, final IFarmable... farmablesArray) {
        final IFarmableInfo info = this.getFarmableInfo(identifier);
        for (final IFarmable farmable : farmablesArray) {
            farmable.addInformation(info);
        }
        this.farmables.putAll((Object)identifier, (Iterable)Arrays.asList(farmablesArray));
    }
    
    @Override
    public Collection<IFarmable> getFarmables(final String identifier) {
        return this.farmables.get((Object)identifier);
    }
    
    @Override
    public IFarmableInfo getFarmableInfo(final String identifier) {
        return this.farmableInfo.computeIfAbsent(identifier, FarmableInfo::new);
    }
    
    @Override
    public IFarmLogic createCropLogic(final IFarmProperties instance, final boolean isManual, final ISimpleFarmLogic simpleFarmLogic) {
        return new FarmLogicSimple(instance, isManual, simpleFarmLogic);
    }
    
    @Override
    public IFarmProperties createFakeInstance(final IFarmLogic logic) {
        return new FakeFarmProperties(logic);
    }
    
    @Override
    public void registerFertilizer(final ItemStack itemStack, final int value) {
        if (itemStack.func_190926_b()) {
            return;
        }
        this.fertilizers.put(itemStack, value);
    }
    
    @Override
    public int getFertilizeValue(final ItemStack itemStack) {
        return this.fertilizer.getFertilizeValue(itemStack);
    }
    
    @Override
    public IFarmProperties registerLogic(final String identifier, final IFarmProperties farmInstance) {
        this.farmInstances.put(identifier, farmInstance);
        return farmInstance;
    }
    
    @Override
    public IFarmProperties registerLogic(final String identifier, final BiFunction<IFarmProperties, Boolean, IFarmLogic> logicFactory, final String... farmablesIdentifiers) {
        final Set<String> identifiers = new HashSet<String>(Arrays.asList(farmablesIdentifiers));
        identifiers.add(identifier);
        final IFarmProperties instance = new FarmProperties(logicFactory, identifiers, identifier);
        this.farmInstances.put(identifier, instance);
        return instance;
    }
    
    @Nullable
    @Override
    public IFarmProperties getProperties(final String identifier) {
        return this.farmInstances.get(identifier);
    }
    
    void loadConfig(final LocalizedConfiguration config) {
        final Map<String, String> defaultEntries = this.getItemStrings();
        final List<String> defaultFertilizers = new ArrayList<String>(defaultEntries.values());
        Collections.sort(defaultFertilizers);
        final String[] defaultSortedFertilizers = defaultFertilizers.toArray(new String[defaultFertilizers.size()]);
        final Property property = config.get("fertilizers", "items", defaultSortedFertilizers, Translator.translateToLocal("for.config.farm.fertilizers.items"));
        final ImmutableMap<ItemStack, Integer> fertilizerMap = this.checkConfig(property, defaultEntries);
        this.fertilizer = new FertilizerConfig((Map)fertilizerMap);
    }
    
    private ImmutableMap<ItemStack, Integer> checkConfig(final Property property, final Map<String, String> defaultEntries) {
        final String[] fertilizerList = property.getStringList();
        final ImmutableMap.Builder<ItemStack, Integer> fertilizerMap = (ImmutableMap.Builder<ItemStack, Integer>)new ImmutableMap.Builder();
        final Map<String, String> configEntries = this.parseConfig(fertilizerList, fertilizerMap);
        final List<String> newEntries = new ArrayList<String>(Arrays.asList(fertilizerList));
        for (final Map.Entry<String, String> defaultEntry : defaultEntries.entrySet()) {
            if (!configEntries.containsKey(defaultEntry.getKey())) {
                newEntries.add(defaultEntry.getValue());
            }
        }
        if (newEntries.size() > fertilizerList.length) {
            Collections.sort(newEntries);
            property.set((String[])newEntries.toArray(new String[newEntries.size()]));
            return this.checkConfig(property, defaultEntries);
        }
        return (ImmutableMap<ItemStack, Integer>)fertilizerMap.build();
    }
    
    private Map<String, String> parseConfig(final String[] fertilizerList, final ImmutableMap.Builder<ItemStack, Integer> fertilizerMap) {
        final Map<String, String> configEntries = new HashMap<String, String>();
        for (final String entry : fertilizerList) {
            final String[] spited = entry.split(";");
            if (spited.length < 2) {
                Log.error("Forestry failed to parse a entry of the fertilizer config.", new Object[0]);
            }
            else {
                final String itemName = spited[0];
                final ItemStack fertilizerItem = ItemStackUtil.parseItemStackString(itemName, 32767);
                if (fertilizerItem == null || fertilizerItem.func_190926_b()) {
                    Log.error("Forestry failed to parse a entry of the fertilizer config, because the item doesn't exists.", new Object[0]);
                }
                else {
                    final String value = spited[1];
                    final int fertilizerValue = Integer.parseInt(value);
                    if (fertilizerValue > 0) {
                        fertilizerMap.put((Object)fertilizerItem, (Object)fertilizerValue);
                    }
                    configEntries.put(itemName, value);
                }
            }
        }
        return configEntries;
    }
    
    private Map<String, String> getItemStrings() {
        final Map<String, String> itemStrings = new HashMap<String, String>(this.fertilizers.size());
        for (final Map.Entry<ItemStack, Integer> itemStack : this.fertilizers.entrySet()) {
            final String itemString = ItemStackUtil.getStringForItemStack(itemStack.getKey());
            itemStrings.put(itemString, itemString + ";" + itemStack.getValue());
        }
        return itemStrings;
    }
    
    static {
        INSTANCE = new FarmRegistry();
    }
    
    private static class FertilizerConfig
    {
        private static final FertilizerConfig DUMMY;
        private final Map<ItemStack, Integer> fertilizers;
        
        private FertilizerConfig(final Map<ItemStack, Integer> fertilizers) {
            this.fertilizers = fertilizers;
        }
        
        private int getFertilizeValue(final ItemStack itemStack) {
            for (final Map.Entry<ItemStack, Integer> fertilizer : this.fertilizers.entrySet()) {
                final ItemStack fertilizerStack = fertilizer.getKey();
                if (ItemStackUtil.isIdenticalItem(fertilizerStack, itemStack)) {
                    return fertilizer.getValue();
                }
            }
            return 0;
        }
        
        static {
            DUMMY = new FertilizerConfig(Collections.emptyMap());
        }
    }
}
