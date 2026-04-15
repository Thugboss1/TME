// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.nei;

import net.minecraft.util.text.translation.I18n;
import codechicken.nei.config.Option;
import net.minecraft.client.gui.GuiScreen;
import codechicken.nei.config.OptionOpenGui;
import codechicken.nei.config.GuiItemSorter;
import java.util.List;
import net.minecraft.item.Item;
import codechicken.nei.api.API;
import codechicken.nei.util.ItemInfo;
import codechicken.lib.config.ConfigTagParent;
import java.util.Collection;
import java.util.Iterator;
import codechicken.nei.util.LogHelper;
import java.util.HashMap;
import java.util.ArrayList;
import codechicken.nei.util.ItemList;
import net.minecraft.item.ItemStack;
import java.util.Comparator;

public class ItemSorter implements Comparator<ItemStack>, ItemList.ItemsLoadedCallback
{
    public static ArrayList<SortEntry> entries;
    public static ArrayList<SortEntry> list;
    public static final ItemSorter instance;
    public HashMap<ItemStack, Integer> ordering;
    
    public ItemSorter() {
        this.ordering = null;
    }
    
    public static void sort(final ArrayList<ItemStack> items) {
        try {
            items.sort(ItemSorter.instance);
        }
        catch (final Exception e) {
            LogHelper.errorError("Exception sorting item list", e);
        }
    }
    
    @Override
    public int compare(final ItemStack o1, final ItemStack o2) {
        for (final SortEntry e : ItemSorter.list) {
            final int c = e.comparator.compare(o1, o2);
            if (c != 0) {
                return c;
            }
        }
        return 0;
    }
    
    @Override
    public void itemsLoaded() {
        final HashMap<ItemStack, Integer> newMap = new HashMap<ItemStack, Integer>();
        int i = 0;
        for (final ItemStack stack : ItemList.items) {
            newMap.put(stack, i++);
        }
        this.ordering = newMap;
    }
    
    public static SortEntry find(final String name) {
        for (final SortEntry e : ItemSorter.entries) {
            if (e.name.equals(name)) {
                return e;
            }
        }
        return null;
    }
    
    public static int compareInt(final int a, final int b) {
        return (a == b) ? 0 : ((a < b) ? -1 : 1);
    }
    
    public static void add(final String name, final Comparator<ItemStack> comparator) {
        final SortEntry e = new SortEntry(name, comparator);
        ItemSorter.entries.add(e);
        final ArrayList<SortEntry> nlist = new ArrayList<SortEntry>(ItemSorter.list);
        nlist.add(e);
        ItemSorter.list = nlist;
    }
    
    public static void initConfig(final ConfigTagParent tag) {
        API.addSortOption("nei.itemsort.minecraft", (o1, o2) -> {
            final boolean m1 = "minecraft".equals(ItemInfo.itemOwners.get(o1.func_77973_b()));
            final boolean m2 = "minecraft".equals(ItemInfo.itemOwners.get(o2.func_77973_b()));
            return (m1 == m2) ? 0 : (m1 ? -1 : 1);
        });
        API.addSortOption("nei.itemsort.mod", (o1, o2) -> {
            final String mod1 = ItemInfo.itemOwners.get(o1.func_77973_b());
            final String mod2 = ItemInfo.itemOwners.get(o2.func_77973_b());
            if (mod1 == null) {
                return (mod2 != null) ? 1 : 0;
            }
            else if (mod2 == null) {
                return -1;
            }
            else {
                return mod1.compareTo(mod2);
            }
        });
        API.addSortOption("nei.itemsort.id", (o1, o2) -> {
            final int id1 = Item.func_150891_b(o1.func_77973_b());
            final int id2 = Item.func_150891_b(o2.func_77973_b());
            return compareInt(id1, id2);
        });
        API.addSortOption("nei.itemsort.default", (o1, o2) -> {
            final Integer order1 = ItemSorter.instance.ordering.get(o1);
            final Integer order2 = ItemSorter.instance.ordering.get(o2);
            if (order1 == null) {
                return (order2 != null) ? 1 : 0;
            }
            else if (order2 == null) {
                return -1;
            }
            else {
                return compareInt(order1, order2);
            }
        });
        API.addSortOption("nei.itemsort.damage", (o1, o2) -> {
            final int id3 = o1.func_77952_i();
            final int id4 = o2.func_77952_i();
            return compareInt(id3, id4);
        });
        API.addSortOption("nei.itemsort.name", (o1, o2) -> {
            final String name1 = ItemInfo.getSearchName(o1);
            final String name2 = ItemInfo.getSearchName(o2);
            return name1.compareTo(name2);
        });
        tag.getTag("inventory.itemsort").setDefaultValue(getSaveString(ItemSorter.list));
        API.addOption(new OptionOpenGui("inventory.itemsort", GuiItemSorter.class) {
            @Override
            public void useGlobals() {
                super.useGlobals();
                ItemSorter.list = ItemSorter.fromSaveString(this.activeTag().getValue());
            }
        });
        ItemList.registerLoadCallback(ItemSorter.instance);
    }
    
    public static String getSaveString(final List<SortEntry> list) {
        final StringBuilder sb = new StringBuilder();
        for (final SortEntry e : list) {
            if (sb.length() > 0) {
                sb.append(',');
            }
            sb.append(e.name);
        }
        return sb.toString();
    }
    
    public static ArrayList<SortEntry> fromSaveString(final String s) {
        if (s == null) {
            return new ArrayList<SortEntry>(ItemSorter.entries);
        }
        final ArrayList<SortEntry> list = new ArrayList<SortEntry>();
        for (final String s2 : s.split(",")) {
            final SortEntry e = find(s2.trim());
            if (e != null) {
                list.add(e);
            }
        }
        for (final SortEntry e2 : ItemSorter.entries) {
            if (!list.contains(e2)) {
                list.add(e2);
            }
        }
        return list;
    }
    
    public static void loadConfig() {
        ItemSorter.list = fromSaveString(NEIClientConfig.getStringSetting("inventory.itemsort"));
    }
    
    static {
        ItemSorter.entries = new ArrayList<SortEntry>();
        ItemSorter.list = new ArrayList<SortEntry>();
        instance = new ItemSorter();
    }
    
    public static class SortEntry
    {
        public String name;
        public Comparator<ItemStack> comparator;
        
        public SortEntry(final String name, final Comparator<ItemStack> comparator) {
            this.name = name;
            this.comparator = comparator;
        }
        
        public String getLocalisedName() {
            return I18n.func_74838_a(this.name);
        }
        
        public String getTooltip() {
            final String tipname = this.name + ".tip";
            final String tip = I18n.func_74838_a(tipname);
            return tip.equals(tipname) ? null : tip;
        }
    }
}
