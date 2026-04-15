// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.nei.util;

import java.util.regex.Pattern;
import codechicken.nei.widget.ItemPanel;
import codechicken.nei.ItemSorter;
import net.minecraft.util.NonNullList;
import net.minecraft.creativetab.CreativeTabs;
import java.util.Collection;
import net.minecraft.init.Items;
import net.minecraft.client.renderer.block.model.IBakedModel;
import codechicken.lib.thread.ThreadOperationTimer;
import codechicken.nei.util.helper.GuiHelper;
import com.google.common.collect.ArrayListMultimap;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Iterator;
import codechicken.lib.item.filtering.IItemFilter;
import codechicken.lib.thread.RestartableTask;
import java.util.HashSet;
import codechicken.lib.item.filtering.IItemFilterProvider;
import net.minecraft.item.Item;
import com.google.common.collect.ListMultimap;
import net.minecraft.item.ItemStack;
import java.util.List;

public class ItemList
{
    public static volatile List<ItemStack> items;
    public static volatile ListMultimap<Item, ItemStack> itemMap;
    private static final List<IItemFilterProvider> itemFilterProviders;
    private static final List<ItemsLoadedCallback> loadCallbacks;
    private static HashSet<Item> erroredItems;
    public static final RestartableTask loadItems;
    public static final RestartableTask updateFilter;
    
    public static synchronized void registerIItemFilterProvider(final IItemFilterProvider provider) {
        synchronized (ItemList.itemFilterProviders) {
            ItemList.itemFilterProviders.add(provider);
        }
    }
    
    public static synchronized void registerLoadCallback(final ItemsLoadedCallback callback) {
        synchronized (ItemList.loadCallbacks) {
            ItemList.loadCallbacks.add(callback);
        }
    }
    
    public static boolean itemMatchesAll(final ItemStack item, final List<IItemFilter> filters) {
        for (final IItemFilter filter : filters) {
            try {
                if (!filter.matches(item)) {
                    return false;
                }
                continue;
            }
            catch (final Exception e) {
                LogHelper.errorError("Exception filtering " + item + " with " + filter, e);
            }
        }
        return true;
    }
    
    public static IItemFilter getItemListFilter() {
        return (IItemFilter)new AllMultiItemFilter(getItemFilters());
    }
    
    public static List<IItemFilter> getItemFilters() {
        final LinkedList<IItemFilter> filters = new LinkedList<IItemFilter>();
        synchronized (ItemList.itemFilterProviders) {
            for (final IItemFilterProvider p : ItemList.itemFilterProviders) {
                filters.add(p.getFilter());
            }
        }
        return filters;
    }
    
    static {
        ItemList.items = new ArrayList<ItemStack>();
        ItemList.itemMap = (ListMultimap<Item, ItemStack>)ArrayListMultimap.create();
        itemFilterProviders = new LinkedList<IItemFilterProvider>();
        loadCallbacks = new LinkedList<ItemsLoadedCallback>();
        ItemList.erroredItems = new HashSet<Item>();
        loadItems = new RestartableTask("NEI Item Loading") {
            private void damageSearch(final Item item, final List<ItemStack> permutations) {
                final HashSet<String> damageIconSet = new HashSet<String>();
                for (int damage = 0; damage < 16; ++damage) {
                    try {
                        final ItemStack stack = new ItemStack(item, 1, damage);
                        final IBakedModel model = GuiHelper.getRenderItem().func_175037_a().func_178089_a(stack);
                        final String name = GuiHelper.concatenatedDisplayName(stack, false);
                        final String s = name + "@" + ((model == null) ? 0 : model.hashCode());
                        if (!damageIconSet.contains(s)) {
                            damageIconSet.add(s);
                            permutations.add(stack);
                        }
                    }
                    catch (final ThreadOperationTimer.TimeoutException t) {
                        throw t;
                    }
                    catch (final Throwable t2) {
                        LogHelper.errorOnce(t2, item.toString(), "Omitting %s:%s %s", item, damage, item.getClass().getSimpleName());
                    }
                }
            }
            
            public void execute() {
                final ThreadOperationTimer timer = this.getTimer(500);
                final LinkedList<ItemStack> items = new LinkedList<ItemStack>();
                final LinkedList<ItemStack> permutations = new LinkedList<ItemStack>();
                final ListMultimap<Item, ItemStack> itemMap = (ListMultimap<Item, ItemStack>)ArrayListMultimap.create();
                timer.setLimit(500);
                for (final Item item : Item.field_150901_e) {
                    if (this.interrupted()) {
                        return;
                    }
                    if (item == null || ItemList.erroredItems.contains(item)) {
                        continue;
                    }
                    if (item == Items.field_190931_a) {
                        continue;
                    }
                    try {
                        timer.reset((Object)item);
                        permutations.clear();
                        permutations.addAll(ItemInfo.itemOverrides.get((Object)item));
                        if (permutations.isEmpty()) {
                            item.func_150895_a(CreativeTabs.field_78027_g, new NonNullList((List)permutations, (Object)null));
                        }
                        permutations.addAll(ItemInfo.itemVariants.get((Object)item));
                        timer.reset();
                        items.addAll(permutations);
                        itemMap.putAll((Object)item, (Iterable)permutations);
                    }
                    catch (final Throwable t) {
                        LogHelper.errorError("Removing item: %s from list.", t, item);
                        ItemList.erroredItems.add(item);
                    }
                }
                if (this.interrupted()) {
                    return;
                }
                ItemList.items = items;
                ItemList.itemMap = itemMap;
                synchronized (ItemList.loadCallbacks) {
                    for (final ItemsLoadedCallback callback : ItemList.loadCallbacks) {
                        callback.itemsLoaded();
                    }
                }
                ItemList.updateFilter.restart();
            }
        };
        updateFilter = new RestartableTask("NEI Item Filtering") {
            public void execute() {
                final ArrayList<ItemStack> filtered = new ArrayList<ItemStack>();
                final IItemFilter filter = ItemList.getItemListFilter();
                for (final ItemStack item : ItemList.items) {
                    if (this.interrupted()) {
                        return;
                    }
                    try {
                        if (!filter.matches(item)) {
                            continue;
                        }
                        filtered.add(item);
                    }
                    catch (final Throwable e) {
                        LogHelper.errorOnce(e, item.toString(), "Error whilst filtering: %s", item.toString());
                    }
                }
                if (this.interrupted()) {
                    return;
                }
                ItemSorter.sort(filtered);
                if (this.interrupted()) {
                    return;
                }
                ItemPanel.updateItemList(filtered);
            }
        };
    }
    
    public static class EverythingItemFilter implements IItemFilter
    {
        public boolean matches(final ItemStack item) {
            return true;
        }
    }
    
    public static class NothingItemFilter implements IItemFilter
    {
        public boolean matches(final ItemStack item) {
            return false;
        }
    }
    
    public static class PatternItemFilter implements IItemFilter
    {
        public Pattern pattern;
        
        public PatternItemFilter(final Pattern pattern) {
            this.pattern = pattern;
        }
        
        public boolean matches(final ItemStack item) {
            return this.pattern.matcher(ItemInfo.getSearchName(item)).find();
        }
    }
    
    public static class AllMultiItemFilter implements IItemFilter
    {
        public List<IItemFilter> filters;
        
        public AllMultiItemFilter(final List<IItemFilter> filters) {
            this.filters = new LinkedList<IItemFilter>();
            this.filters = filters;
        }
        
        public AllMultiItemFilter() {
            this(new LinkedList<IItemFilter>());
        }
        
        public boolean matches(final ItemStack item) {
            for (final IItemFilter filter : this.filters) {
                try {
                    if (!filter.matches(item)) {
                        return false;
                    }
                    continue;
                }
                catch (final Exception e) {
                    LogHelper.errorError("Exception filtering " + item + " with " + filter, e);
                }
            }
            return true;
        }
    }
    
    public static class AnyMultiItemFilter implements IItemFilter
    {
        public List<IItemFilter> filters;
        
        public AnyMultiItemFilter(final List<IItemFilter> filters) {
            this.filters = new LinkedList<IItemFilter>();
            this.filters = filters;
        }
        
        public AnyMultiItemFilter() {
            this(new LinkedList<IItemFilter>());
        }
        
        public boolean matches(final ItemStack item) {
            for (final IItemFilter filter : this.filters) {
                try {
                    if (filter.matches(item)) {
                        return true;
                    }
                    continue;
                }
                catch (final Exception e) {
                    LogHelper.errorError("Exception filtering " + item + " with " + filter, e);
                }
            }
            return false;
        }
    }
    
    public interface ItemsLoadedCallback
    {
        void itemsLoaded();
    }
}
