// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.nei.api;

import codechicken.nei.ItemSorter;
import java.util.Comparator;
import codechicken.nei.widget.SearchField;
import java.util.Iterator;
import codechicken.nei.util.ItemStackSet;
import codechicken.nei.widget.SubsetWidget;
import codechicken.lib.item.filtering.IItemFilter;
import codechicken.nei.util.ItemList;
import codechicken.lib.item.filtering.IItemFilterProvider;
import net.minecraft.client.gui.inventory.GuiContainer;
import net.minecraft.inventory.Slot;
import codechicken.nei.LayoutManager;
import codechicken.nei.layout.LayoutStyle;
import codechicken.nei.NEIClientConfig;
import codechicken.nei.config.Option;
import java.util.Collections;
import net.minecraft.item.Item;
import codechicken.nei.util.ItemInfo;
import net.minecraft.item.ItemStack;

public class API
{
    public static void registerNEIGuiHandler(final INEIGuiHandler handler) {
        GuiInfo.guiHandlers.add(handler);
    }
    
    public static void hideItem(final ItemStack item) {
        ItemInfo.hiddenItems.add(item);
    }
    
    public static void setOverrideName(final ItemStack item, final String name) {
        ItemInfo.nameOverrides.put(item, name);
    }
    
    public static void addItemListEntry(final ItemStack item) {
        ItemInfo.itemOverrides.put((Object)item.func_77973_b(), (Object)item);
    }
    
    public static void setItemListEntries(final Item item, Iterable<ItemStack> items) {
        if (items == null) {
            items = (Iterable<ItemStack>)Collections.emptyList();
        }
        ItemInfo.itemOverrides.replaceValues((Object)item, (Iterable)items);
    }
    
    public static void addOption(final Option option) {
        NEIClientConfig.getOptionList().addOption(option);
    }
    
    public static void addLayoutStyle(final int styleID, final LayoutStyle style) {
        LayoutManager.layoutStyles.put(styleID, style);
    }
    
    public static void addFastTransferExemptSlot(final Class<? extends Slot> slotClass) {
        ItemInfo.fastTransferExemptions.add(slotClass);
    }
    
    public static void addFastTransferExemptContainer(final Class<? extends GuiContainer> guiClass) {
        ItemInfo.fastTransferContainerExemptions.add(guiClass);
    }
    
    public static void addItemFilter(final IItemFilterProvider filterProvider) {
        ItemList.registerIItemFilterProvider(filterProvider);
    }
    
    public static void addSubset(final String name, final IItemFilter filter) {
        addSubset(new SubsetWidget.SubsetTag(name, filter));
    }
    
    public static void addSubset(final String name, final Iterable<ItemStack> items) {
        final ItemStackSet filter = new ItemStackSet();
        for (final ItemStack item : items) {
            filter.add(item);
        }
        addSubset(new SubsetWidget.SubsetTag(name, (IItemFilter)filter));
    }
    
    public static void addSubset(final SubsetWidget.SubsetTag tag) {
        SubsetWidget.addTag(tag);
    }
    
    public static void addSearchProvider(final SearchField.ISearchProvider provider) {
        SearchField.searchProviders.add(provider);
    }
    
    public static void addSortOption(final String name, final Comparator<ItemStack> comparator) {
        ItemSorter.add(name, comparator);
    }
    
    public static void addItemVariant(final Item item, final ItemStack variant) {
        ItemInfo.itemVariants.put((Object)item, (Object)variant);
    }
}
