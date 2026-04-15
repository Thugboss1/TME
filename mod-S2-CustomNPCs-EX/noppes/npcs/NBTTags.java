// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs;

import java.util.TreeMap;
import noppes.npcs.controllers.ScriptContainer;
import noppes.npcs.controllers.IScriptHandler;
import java.util.Set;
import net.minecraft.nbt.NBTTagDouble;
import java.util.Collection;
import java.util.Iterator;
import net.minecraft.nbt.NBTBase;
import java.util.Vector;
import java.util.List;
import java.util.HashSet;
import java.util.ArrayList;
import net.minecraft.item.crafting.Ingredient;
import noppes.npcs.api.NpcAPI;
import java.util.HashMap;
import noppes.npcs.api.item.IItemStack;
import java.util.Map;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import net.minecraft.nbt.NBTTagList;

public class NBTTags
{
    public static void getItemStackList(final NBTTagList tagList, final NonNullList<ItemStack> items) {
        items.clear();
        for (int i = 0; i < tagList.func_74745_c(); ++i) {
            final NBTTagCompound nbttagcompound = tagList.func_150305_b(i);
            try {
                items.set(nbttagcompound.func_74771_c("Slot") & 0xFF, (Object)new ItemStack(nbttagcompound));
            }
            catch (final ClassCastException e) {
                items.set(nbttagcompound.func_74762_e("Slot"), (Object)new ItemStack(nbttagcompound));
            }
        }
    }
    
    public static Map<Integer, IItemStack> getIItemStackMap(final NBTTagList tagList) {
        final Map<Integer, IItemStack> list = new HashMap<Integer, IItemStack>();
        for (int i = 0; i < tagList.func_74745_c(); ++i) {
            final NBTTagCompound nbttagcompound = tagList.func_150305_b(i);
            final ItemStack item = new ItemStack(nbttagcompound);
            if (!item.func_190926_b()) {
                try {
                    list.put(nbttagcompound.func_74771_c("Slot") & 0xFF, NpcAPI.Instance().getIItemStack(item));
                }
                catch (final ClassCastException e) {
                    list.put(nbttagcompound.func_74762_e("Slot"), NpcAPI.Instance().getIItemStack(item));
                }
            }
        }
        return list;
    }
    
    public static ItemStack[] getItemStackArray(final NBTTagList tagList) {
        final ItemStack[] list = new ItemStack[tagList.func_74745_c()];
        for (int i = 0; i < tagList.func_74745_c(); ++i) {
            final NBTTagCompound nbttagcompound = tagList.func_150305_b(i);
            list[nbttagcompound.func_74771_c("Slot") & 0xFF] = new ItemStack(nbttagcompound);
        }
        return list;
    }
    
    public static NonNullList<Ingredient> getIngredientList(final NBTTagList tagList) {
        final NonNullList<Ingredient> list = (NonNullList<Ingredient>)NonNullList.func_191196_a();
        for (int i = 0; i < tagList.func_74745_c(); ++i) {
            final NBTTagCompound nbttagcompound = tagList.func_150305_b(i);
            list.add(nbttagcompound.func_74771_c("Slot") & 0xFF, (Object)Ingredient.func_193369_a(new ItemStack[] { new ItemStack(nbttagcompound) }));
        }
        return list;
    }
    
    public static ArrayList<int[]> getIntegerArraySet(final NBTTagList tagList) {
        final ArrayList<int[]> set = new ArrayList<int[]>();
        for (int i = 0; i < tagList.func_74745_c(); ++i) {
            final NBTTagCompound compound = tagList.func_150305_b(i);
            set.add(compound.func_74759_k("Array"));
        }
        return set;
    }
    
    public static HashMap<Integer, Boolean> getBooleanList(final NBTTagList tagList) {
        final HashMap<Integer, Boolean> list = new HashMap<Integer, Boolean>();
        for (int i = 0; i < tagList.func_74745_c(); ++i) {
            final NBTTagCompound nbttagcompound = tagList.func_150305_b(i);
            list.put(nbttagcompound.func_74762_e("Slot"), nbttagcompound.func_74767_n("Boolean"));
        }
        return list;
    }
    
    public static HashMap<Integer, Integer> getIntegerIntegerMap(final NBTTagList tagList) {
        final HashMap<Integer, Integer> list = new HashMap<Integer, Integer>();
        for (int i = 0; i < tagList.func_74745_c(); ++i) {
            final NBTTagCompound nbttagcompound = tagList.func_150305_b(i);
            list.put(nbttagcompound.func_74762_e("Slot"), nbttagcompound.func_74762_e("Integer"));
        }
        return list;
    }
    
    public static HashMap<Integer, Long> getIntegerLongMap(final NBTTagList tagList) {
        final HashMap<Integer, Long> list = new HashMap<Integer, Long>();
        for (int i = 0; i < tagList.func_74745_c(); ++i) {
            final NBTTagCompound nbttagcompound = tagList.func_150305_b(i);
            list.put(nbttagcompound.func_74762_e("Slot"), nbttagcompound.func_74763_f("Long"));
        }
        return list;
    }
    
    public static HashSet<Integer> getIntegerSet(final NBTTagList tagList) {
        final HashSet<Integer> list = new HashSet<Integer>();
        for (int i = 0; i < tagList.func_74745_c(); ++i) {
            final NBTTagCompound nbttagcompound = tagList.func_150305_b(i);
            list.add(nbttagcompound.func_74762_e("Integer"));
        }
        return list;
    }
    
    public static List<Integer> getIntegerList(final NBTTagList tagList) {
        final List<Integer> list = new ArrayList<Integer>();
        for (int i = 0; i < tagList.func_74745_c(); ++i) {
            final NBTTagCompound nbttagcompound = tagList.func_150305_b(i);
            list.add(nbttagcompound.func_74762_e("Integer"));
        }
        return list;
    }
    
    public static HashMap<String, String> getStringStringMap(final NBTTagList tagList) {
        final HashMap<String, String> list = new HashMap<String, String>();
        for (int i = 0; i < tagList.func_74745_c(); ++i) {
            final NBTTagCompound nbttagcompound = tagList.func_150305_b(i);
            list.put(nbttagcompound.func_74779_i("Slot"), nbttagcompound.func_74779_i("Value"));
        }
        return list;
    }
    
    public static HashMap<Integer, String> getIntegerStringMap(final NBTTagList tagList) {
        final HashMap<Integer, String> list = new HashMap<Integer, String>();
        for (int i = 0; i < tagList.func_74745_c(); ++i) {
            final NBTTagCompound nbttagcompound = tagList.func_150305_b(i);
            list.put(nbttagcompound.func_74762_e("Slot"), nbttagcompound.func_74779_i("Value"));
        }
        return list;
    }
    
    public static HashMap<String, Integer> getStringIntegerMap(final NBTTagList tagList) {
        final HashMap<String, Integer> list = new HashMap<String, Integer>();
        for (int i = 0; i < tagList.func_74745_c(); ++i) {
            final NBTTagCompound nbttagcompound = tagList.func_150305_b(i);
            list.put(nbttagcompound.func_74779_i("Slot"), nbttagcompound.func_74762_e("Value"));
        }
        return list;
    }
    
    public static HashMap<String, Vector<String>> getVectorMap(final NBTTagList tagList) {
        final HashMap<String, Vector<String>> map = new HashMap<String, Vector<String>>();
        for (int i = 0; i < tagList.func_74745_c(); ++i) {
            final Vector<String> values = new Vector<String>();
            final NBTTagCompound nbttagcompound = tagList.func_150305_b(i);
            final NBTTagList list = nbttagcompound.func_150295_c("Values", 10);
            for (int j = 0; j < list.func_74745_c(); ++j) {
                final NBTTagCompound value = list.func_150305_b(j);
                values.add(value.func_74779_i("Value"));
            }
            map.put(nbttagcompound.func_74779_i("Key"), values);
        }
        return map;
    }
    
    public static List<String> getStringList(final NBTTagList tagList) {
        final List<String> list = new ArrayList<String>();
        for (int i = 0; i < tagList.func_74745_c(); ++i) {
            final NBTTagCompound nbttagcompound = tagList.func_150305_b(i);
            final String line = nbttagcompound.func_74779_i("Line");
            list.add(line);
        }
        return list;
    }
    
    public static String[] getStringArray(final NBTTagList tagList, final int size) {
        final String[] arr = new String[size];
        for (int i = 0; i < tagList.func_74745_c(); ++i) {
            final NBTTagCompound nbttagcompound = tagList.func_150305_b(i);
            final String line = nbttagcompound.func_74779_i("Value");
            final int slot = nbttagcompound.func_74762_e("Slot");
            arr[slot] = line;
        }
        return arr;
    }
    
    public static NBTTagList nbtIntegerArraySet(final List<int[]> set) {
        final NBTTagList nbttaglist = new NBTTagList();
        if (set == null) {
            return nbttaglist;
        }
        for (final int[] arr : set) {
            final NBTTagCompound nbttagcompound = new NBTTagCompound();
            nbttagcompound.func_74783_a("Array", arr);
            nbttaglist.func_74742_a((NBTBase)nbttagcompound);
        }
        return nbttaglist;
    }
    
    public static NBTTagList nbtItemStackList(final NonNullList<ItemStack> inventory) {
        final NBTTagList nbttaglist = new NBTTagList();
        for (int slot = 0; slot < inventory.size(); ++slot) {
            final ItemStack item = (ItemStack)inventory.get(slot);
            if (!item.func_190926_b()) {
                final NBTTagCompound nbttagcompound = new NBTTagCompound();
                nbttagcompound.func_74774_a("Slot", (byte)slot);
                item.func_77955_b(nbttagcompound);
                nbttaglist.func_74742_a((NBTBase)nbttagcompound);
            }
        }
        return nbttaglist;
    }
    
    public static NBTTagList nbtIItemStackMap(final Map<Integer, IItemStack> inventory) {
        final NBTTagList nbttaglist = new NBTTagList();
        if (inventory == null) {
            return nbttaglist;
        }
        for (final int slot : inventory.keySet()) {
            final IItemStack item = inventory.get(slot);
            if (item == null) {
                continue;
            }
            final NBTTagCompound nbttagcompound = new NBTTagCompound();
            nbttagcompound.func_74774_a("Slot", (byte)slot);
            item.getMCItemStack().func_77955_b(nbttagcompound);
            nbttaglist.func_74742_a((NBTBase)nbttagcompound);
        }
        return nbttaglist;
    }
    
    public static NBTTagList nbtItemStackArray(final ItemStack[] inventory) {
        final NBTTagList nbttaglist = new NBTTagList();
        if (inventory == null) {
            return nbttaglist;
        }
        for (int slot = 0; slot < inventory.length; ++slot) {
            final ItemStack item = inventory[slot];
            final NBTTagCompound nbttagcompound = new NBTTagCompound();
            nbttagcompound.func_74774_a("Slot", (byte)slot);
            if (item != null) {
                item.func_77955_b(nbttagcompound);
            }
            nbttaglist.func_74742_a((NBTBase)nbttagcompound);
        }
        return nbttaglist;
    }
    
    public static NBTTagList nbtIngredientList(final NonNullList<Ingredient> inventory) {
        final NBTTagList nbttaglist = new NBTTagList();
        if (inventory == null) {
            return nbttaglist;
        }
        for (int slot = 0; slot < inventory.size(); ++slot) {
            final Ingredient ingredient = (Ingredient)inventory.get(slot);
            final NBTTagCompound nbttagcompound = new NBTTagCompound();
            nbttagcompound.func_74774_a("Slot", (byte)slot);
            if (ingredient != null && ingredient.func_193365_a().length > 0) {
                ingredient.func_193365_a()[0].func_77955_b(nbttagcompound);
            }
            nbttaglist.func_74742_a((NBTBase)nbttagcompound);
        }
        return nbttaglist;
    }
    
    public static NBTTagList nbtBooleanList(final HashMap<Integer, Boolean> updatedSlots) {
        final NBTTagList nbttaglist = new NBTTagList();
        if (updatedSlots == null) {
            return nbttaglist;
        }
        final HashMap<Integer, Boolean> inventory2 = updatedSlots;
        for (final Integer slot : inventory2.keySet()) {
            final NBTTagCompound nbttagcompound = new NBTTagCompound();
            nbttagcompound.func_74768_a("Slot", (int)slot);
            nbttagcompound.func_74757_a("Boolean", (boolean)inventory2.get(slot));
            nbttaglist.func_74742_a((NBTBase)nbttagcompound);
        }
        return nbttaglist;
    }
    
    public static NBTTagList nbtIntegerIntegerMap(final Map<Integer, Integer> lines) {
        final NBTTagList nbttaglist = new NBTTagList();
        if (lines == null) {
            return nbttaglist;
        }
        for (final int slot : lines.keySet()) {
            final NBTTagCompound nbttagcompound = new NBTTagCompound();
            nbttagcompound.func_74768_a("Slot", slot);
            nbttagcompound.func_74768_a("Integer", (int)lines.get(slot));
            nbttaglist.func_74742_a((NBTBase)nbttagcompound);
        }
        return nbttaglist;
    }
    
    public static NBTTagList nbtIntegerLongMap(final HashMap<Integer, Long> lines) {
        final NBTTagList nbttaglist = new NBTTagList();
        if (lines == null) {
            return nbttaglist;
        }
        for (final int slot : lines.keySet()) {
            final NBTTagCompound nbttagcompound = new NBTTagCompound();
            nbttagcompound.func_74768_a("Slot", slot);
            nbttagcompound.func_74772_a("Long", (long)lines.get(slot));
            nbttaglist.func_74742_a((NBTBase)nbttagcompound);
        }
        return nbttaglist;
    }
    
    public static NBTTagList nbtIntegerCollection(final Collection<Integer> set) {
        final NBTTagList nbttaglist = new NBTTagList();
        if (set == null) {
            return nbttaglist;
        }
        for (final int slot : set) {
            final NBTTagCompound nbttagcompound = new NBTTagCompound();
            nbttagcompound.func_74768_a("Integer", slot);
            nbttaglist.func_74742_a((NBTBase)nbttagcompound);
        }
        return nbttaglist;
    }
    
    public static NBTTagList nbtVectorMap(final HashMap<String, Vector<String>> map) {
        final NBTTagList list = new NBTTagList();
        if (map == null) {
            return list;
        }
        for (final String key : map.keySet()) {
            final NBTTagCompound compound = new NBTTagCompound();
            compound.func_74778_a("Key", key);
            final NBTTagList values = new NBTTagList();
            for (final String value : map.get(key)) {
                final NBTTagCompound comp = new NBTTagCompound();
                comp.func_74778_a("Value", value);
                values.func_74742_a((NBTBase)comp);
            }
            compound.func_74782_a("Values", (NBTBase)values);
            list.func_74742_a((NBTBase)compound);
        }
        return list;
    }
    
    public static NBTTagList nbtStringStringMap(final HashMap<String, String> map) {
        final NBTTagList nbttaglist = new NBTTagList();
        if (map == null) {
            return nbttaglist;
        }
        for (final String slot : map.keySet()) {
            final NBTTagCompound nbttagcompound = new NBTTagCompound();
            nbttagcompound.func_74778_a("Slot", slot);
            nbttagcompound.func_74778_a("Value", (String)map.get(slot));
            nbttaglist.func_74742_a((NBTBase)nbttagcompound);
        }
        return nbttaglist;
    }
    
    public static NBTTagList nbtStringIntegerMap(final Map<String, Integer> map) {
        final NBTTagList nbttaglist = new NBTTagList();
        if (map == null) {
            return nbttaglist;
        }
        for (final String slot : map.keySet()) {
            final NBTTagCompound nbttagcompound = new NBTTagCompound();
            nbttagcompound.func_74778_a("Slot", slot);
            nbttagcompound.func_74768_a("Value", (int)map.get(slot));
            nbttaglist.func_74742_a((NBTBase)nbttagcompound);
        }
        return nbttaglist;
    }
    
    public static NBTBase nbtIntegerStringMap(final Map<Integer, String> map) {
        final NBTTagList nbttaglist = new NBTTagList();
        if (map == null) {
            return (NBTBase)nbttaglist;
        }
        for (final int slot : map.keySet()) {
            final NBTTagCompound nbttagcompound = new NBTTagCompound();
            nbttagcompound.func_74768_a("Slot", slot);
            nbttagcompound.func_74778_a("Value", (String)map.get(slot));
            nbttaglist.func_74742_a((NBTBase)nbttagcompound);
        }
        return (NBTBase)nbttaglist;
    }
    
    public static NBTTagList nbtStringArray(final String[] list) {
        final NBTTagList nbttaglist = new NBTTagList();
        if (list == null) {
            return nbttaglist;
        }
        for (int i = 0; i < list.length; ++i) {
            if (list[i] != null) {
                final NBTTagCompound nbttagcompound = new NBTTagCompound();
                nbttagcompound.func_74778_a("Value", list[i]);
                nbttagcompound.func_74768_a("Slot", i);
                nbttaglist.func_74742_a((NBTBase)nbttagcompound);
            }
        }
        return nbttaglist;
    }
    
    public static NBTTagList nbtStringList(final List<String> list) {
        final NBTTagList nbttaglist = new NBTTagList();
        for (final String s : list) {
            final NBTTagCompound nbttagcompound = new NBTTagCompound();
            nbttagcompound.func_74778_a("Line", s);
            nbttaglist.func_74742_a((NBTBase)nbttagcompound);
        }
        return nbttaglist;
    }
    
    public static NBTTagList nbtDoubleList(final double... par1ArrayOfDouble) {
        final NBTTagList nbttaglist = new NBTTagList();
        final double[] adouble = par1ArrayOfDouble;
        for (int i = par1ArrayOfDouble.length, j = 0; j < i; ++j) {
            final double d1 = adouble[j];
            nbttaglist.func_74742_a((NBTBase)new NBTTagDouble(d1));
        }
        return nbttaglist;
    }
    
    public static NBTTagCompound NBTMerge(final NBTTagCompound data, final NBTTagCompound merge) {
        final NBTTagCompound compound = data.func_74737_b();
        final Set<String> names = merge.func_150296_c();
        for (final String name : names) {
            NBTBase base = merge.func_74781_a(name);
            if (base.func_74732_a() == 10) {
                base = (NBTBase)NBTMerge(compound.func_74775_l(name), (NBTTagCompound)base);
            }
            compound.func_74782_a(name, base);
        }
        return compound;
    }
    
    public static List<ScriptContainer> GetScript(final NBTTagList list, final IScriptHandler handler) {
        final List<ScriptContainer> scripts = new ArrayList<ScriptContainer>();
        for (int i = 0; i < list.func_74745_c(); ++i) {
            final NBTTagCompound compoundd = list.func_150305_b(i);
            final ScriptContainer script = new ScriptContainer(handler);
            script.readFromNBT(compoundd);
            scripts.add(script);
        }
        return scripts;
    }
    
    public static NBTTagList NBTScript(final List<ScriptContainer> scripts) {
        final NBTTagList list = new NBTTagList();
        for (final ScriptContainer script : scripts) {
            final NBTTagCompound compound = new NBTTagCompound();
            script.writeToNBT(compound);
            list.func_74742_a((NBTBase)compound);
        }
        return list;
    }
    
    public static TreeMap<Long, String> GetLongStringMap(final NBTTagList tagList) {
        final TreeMap<Long, String> list = new TreeMap<Long, String>();
        for (int i = 0; i < tagList.func_74745_c(); ++i) {
            final NBTTagCompound nbttagcompound = tagList.func_150305_b(i);
            list.put(nbttagcompound.func_74763_f("Long"), nbttagcompound.func_74779_i("String"));
        }
        return list;
    }
    
    public static NBTTagList NBTLongStringMap(final Map<Long, String> map) {
        final NBTTagList nbttaglist = new NBTTagList();
        if (map == null) {
            return nbttaglist;
        }
        for (final long slot : map.keySet()) {
            final NBTTagCompound nbttagcompound = new NBTTagCompound();
            nbttagcompound.func_74772_a("Long", slot);
            nbttagcompound.func_74778_a("String", (String)map.get(slot));
            nbttaglist.func_74742_a((NBTBase)nbttagcompound);
        }
        return nbttaglist;
    }
}
