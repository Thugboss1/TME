// 
// Decompiled by Procyon v0.6.0
// 

package cofh.core.util.oredict;

import com.google.common.base.Strings;
import java.util.Iterator;
import java.util.List;
import cofh.core.util.helpers.ItemHelper;
import java.util.Collection;
import net.minecraftforge.oredict.OreDictionary;
import it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap;
import com.google.common.collect.HashBiMap;
import cofh.core.util.ItemWrapper;
import net.minecraft.item.ItemStack;
import java.util.ArrayList;
import java.util.Map;
import com.google.common.collect.BiMap;

public class OreDictionaryArbiter
{
    private static BiMap<String, Integer> oreIDs;
    private static Map<Integer, ArrayList<ItemStack>> oreStacks;
    private static Map<ItemWrapper, ArrayList<Integer>> stackIDs;
    private static Map<ItemWrapper, ArrayList<String>> stackNames;
    private static String[] oreNames;
    public static final String UNKNOWN = "Unknown";
    public static final int UNKNOWN_ID = -1;
    public static final int WILDCARD_VALUE = 32767;
    
    public static void initialize() {
        OreDictionaryArbiter.oreIDs = (BiMap<String, Integer>)HashBiMap.create(OreDictionaryArbiter.oreIDs.size());
        OreDictionaryArbiter.oreStacks = (Map<Integer, ArrayList<ItemStack>>)new Object2ObjectOpenHashMap(OreDictionaryArbiter.oreStacks.size());
        OreDictionaryArbiter.stackIDs = (Map<ItemWrapper, ArrayList<Integer>>)new Object2ObjectOpenHashMap(OreDictionaryArbiter.stackIDs.size());
        OreDictionaryArbiter.stackNames = (Map<ItemWrapper, ArrayList<String>>)new Object2ObjectOpenHashMap(OreDictionaryArbiter.stackNames.size());
        OreDictionaryArbiter.oreNames = OreDictionary.getOreNames();
        for (final String name : OreDictionaryArbiter.oreNames) {
            final List<ItemStack> ores = (List<ItemStack>)OreDictionary.getOres(name, false);
            for (final ItemStack ore : ores) {
                registerOreDictionaryEntry(ore, name);
            }
        }
        for (final ItemWrapper wrapper : OreDictionaryArbiter.stackIDs.keySet()) {
            if (wrapper.metadata != 32767) {
                final ItemWrapper wildItem = new ItemWrapper(wrapper.item, 32767);
                if (!OreDictionaryArbiter.stackIDs.containsKey(wildItem)) {
                    continue;
                }
                OreDictionaryArbiter.stackIDs.get(wrapper).addAll(OreDictionaryArbiter.stackIDs.get(wildItem));
                OreDictionaryArbiter.stackNames.get(wrapper).addAll(OreDictionaryArbiter.stackNames.get(wildItem));
            }
        }
        ItemHelper.oreProxy = new OreDictionaryArbiterProxy();
    }
    
    public static void refresh() {
        initialize();
    }
    
    public static void registerOreDictionaryEntry(final ItemStack stack, final String name) {
        if (Strings.isNullOrEmpty(name)) {
            return;
        }
        final int id = OreDictionary.getOreID(name);
        OreDictionaryArbiter.oreIDs.put((Object)name, (Object)id);
        if (!OreDictionaryArbiter.oreStacks.containsKey(id)) {
            OreDictionaryArbiter.oreStacks.put(id, new ArrayList<ItemStack>());
        }
        OreDictionaryArbiter.oreStacks.get(id).add(stack);
        final ItemWrapper item = ItemWrapper.fromItemStack(stack);
        if (!OreDictionaryArbiter.stackIDs.containsKey(item)) {
            OreDictionaryArbiter.stackIDs.put(item, new ArrayList<Integer>());
            OreDictionaryArbiter.stackNames.put(item, new ArrayList<String>());
        }
        OreDictionaryArbiter.stackIDs.get(item).add(id);
        OreDictionaryArbiter.stackNames.get(item).add(name);
    }
    
    public static int getOreID(final String name) {
        final Integer id = (Integer)OreDictionaryArbiter.oreIDs.get((Object)name);
        return (id == null) ? -1 : id;
    }
    
    public static int getOreID(final ItemStack stack) {
        if (stack.func_190926_b()) {
            return -1;
        }
        ArrayList<Integer> ids = OreDictionaryArbiter.stackIDs.get(new ItemWrapper(stack));
        if (ids == null) {
            ids = OreDictionaryArbiter.stackIDs.get(new ItemWrapper(stack.func_77973_b(), 32767));
        }
        return (ids == null) ? -1 : ids.get(0);
    }
    
    public static List<Integer> getAllOreIDs(final ItemStack stack) {
        List<Integer> ids = OreDictionaryArbiter.stackIDs.get(new ItemWrapper(stack));
        if (ids == null) {
            ids = OreDictionaryArbiter.stackIDs.get(new ItemWrapper(stack.func_77973_b(), 32767));
        }
        if (ids == null) {
            ids = new ArrayList<Integer>();
        }
        return ids;
    }
    
    public static String getOreName(final int id) {
        final String oreName = (String)OreDictionaryArbiter.oreIDs.inverse().get((Object)id);
        return (oreName == null) ? "Unknown" : oreName;
    }
    
    public static String getOreName(final ItemStack stack) {
        final int id = getOreID(stack);
        return (id == -1) ? "Unknown" : getOreName(id);
    }
    
    public static ArrayList<String> getAllOreNames(final ItemStack stack) {
        ArrayList<String> names = OreDictionaryArbiter.stackNames.get(new ItemWrapper(stack));
        if (names == null) {
            names = OreDictionaryArbiter.stackNames.get(new ItemWrapper(stack.func_77973_b(), 32767));
        }
        if (names == null) {
            names = new ArrayList<String>();
        }
        return names;
    }
    
    public static ArrayList<ItemStack> getOres(final ItemStack stack) {
        return OreDictionaryArbiter.oreStacks.get(getOreID(stack));
    }
    
    public static ArrayList<ItemStack> getOres(final String name) {
        return OreDictionaryArbiter.oreStacks.get(getOreID(name));
    }
    
    public static String[] getOreNames() {
        return OreDictionaryArbiter.oreNames;
    }
    
    private OreDictionaryArbiter() {
        throw new IllegalArgumentException();
    }
    
    static {
        OreDictionaryArbiter.oreIDs = (BiMap<String, Integer>)HashBiMap.create(32);
        OreDictionaryArbiter.oreStacks = (Map<Integer, ArrayList<ItemStack>>)new Object2ObjectOpenHashMap(128);
        OreDictionaryArbiter.stackIDs = (Map<ItemWrapper, ArrayList<Integer>>)new Object2ObjectOpenHashMap(128);
        OreDictionaryArbiter.stackNames = (Map<ItemWrapper, ArrayList<String>>)new Object2ObjectOpenHashMap(128);
        OreDictionaryArbiter.oreNames = new String[0];
    }
}
