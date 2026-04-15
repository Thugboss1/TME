// 
// Decompiled by Procyon v0.6.0
// 

package com.latmod.mods.itemfilters.filters;

import com.latmod.mods.itemfilters.integration.forestry.ForestryIntegration;
import net.minecraftforge.fml.common.Loader;
import java.util.function.Supplier;
import com.latmod.mods.itemfilters.api.ItemFiltersAPI;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.Collection;
import java.util.ArrayList;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.item.Item;
import net.minecraft.util.NonNullList;
import net.minecraft.item.ItemStack;
import java.util.List;
import com.latmod.mods.itemfilters.api.IRegisteredItemFilter;

public abstract class FilterBase implements IRegisteredItemFilter
{
    protected List<ItemStack> cachedItems;
    
    public FilterBase() {
        this.cachedItems = null;
    }
    
    @Override
    public void getValidItems(final List<ItemStack> list) {
        if (this.cachedItems == null) {
            final NonNullList<ItemStack> allItems = (NonNullList<ItemStack>)NonNullList.func_191196_a();
            for (final Item item : Item.field_150901_e) {
                item.func_150895_a(CreativeTabs.field_78027_g, (NonNullList)allItems);
            }
            this.cachedItems = new ArrayList<ItemStack>();
            for (final ItemStack stack : allItems) {
                if (this.filter(stack)) {
                    this.cachedItems.add(stack);
                }
            }
            this.cachedItems = compress(this.cachedItems);
        }
        if (!this.cachedItems.isEmpty()) {
            list.addAll(this.cachedItems);
        }
    }
    
    @Override
    public void clearCache() {
        this.cachedItems = null;
    }
    
    protected static List<ItemStack> compress(final Collection<ItemStack> items) {
        return items.isEmpty() ? Collections.emptyList() : ((items.size() == 1) ? Collections.singletonList(items.iterator().next()) : Arrays.asList((ItemStack[])items.toArray((T[])new ItemStack[0])));
    }
    
    public static void register() {
        ItemFiltersAPI.register("always_true", () -> AlwaysTrueItemFilter.INSTANCE);
        ItemFiltersAPI.register("or", (Supplier<IRegisteredItemFilter>)ORFilter::new);
        ItemFiltersAPI.register("and", (Supplier<IRegisteredItemFilter>)ANDFilter::new);
        ItemFiltersAPI.register("not", (Supplier<IRegisteredItemFilter>)NOTFilter::new);
        ItemFiltersAPI.register("xor", (Supplier<IRegisteredItemFilter>)XORFilter::new);
        ItemFiltersAPI.register("ore", (Supplier<IRegisteredItemFilter>)OreDictionaryFilter::new);
        ItemFiltersAPI.register("mod", (Supplier<IRegisteredItemFilter>)ModFilter::new);
        ItemFiltersAPI.register("creative_tab", (Supplier<IRegisteredItemFilter>)CreativeTabFilter::new);
        if (Loader.isModLoaded("forestry")) {
            ForestryIntegration.init();
        }
    }
}
