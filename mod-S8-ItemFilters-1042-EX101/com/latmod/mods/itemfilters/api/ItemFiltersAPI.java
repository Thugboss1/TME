// 
// Decompiled by Procyon v0.6.0
// 

package com.latmod.mods.itemfilters.api;

import net.minecraft.init.Blocks;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.util.EnumFacing;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Item;
import java.util.function.Supplier;
import java.util.Map;
import net.minecraftforge.common.capabilities.CapabilityInject;
import net.minecraftforge.common.capabilities.Capability;

public class ItemFiltersAPI
{
    @CapabilityInject(IItemFilter.class)
    public static Capability<IItemFilter> CAPABILITY;
    private static final Map<String, Supplier<IRegisteredItemFilter>> REGISTRY0;
    public static final Map<String, Supplier<IRegisteredItemFilter>> REGISTRY;
    public static final Item NULL_ITEM;
    
    @Nullable
    public static IItemFilter getFilter(final ItemStack stack) {
        return (IItemFilter)stack.getCapability((Capability)ItemFiltersAPI.CAPABILITY, (EnumFacing)null);
    }
    
    public static boolean isFilter(final ItemStack stack) {
        return stack.hasCapability((Capability)ItemFiltersAPI.CAPABILITY, (EnumFacing)null);
    }
    
    public static boolean areItemStacksEqual(final ItemStack stackA, final ItemStack stackB) {
        if (stackA == stackB) {
            return true;
        }
        if (stackA.func_77973_b() != stackB.func_77973_b()) {
            return false;
        }
        if (stackA.func_77981_g()) {
            if (stackA.func_77960_j() != stackB.func_77960_j()) {
                return false;
            }
        }
        else if (stackA.func_77952_i() != stackB.func_77952_i()) {
            return false;
        }
        return ItemStack.areItemStackShareTagsEqual(stackA, stackB);
    }
    
    public static boolean filter(final ItemStack filter, final ItemStack stack) {
        if (filter == stack || filter.func_190926_b()) {
            return true;
        }
        final IItemFilter f = getFilter(filter);
        return (f == null) ? areItemStacksEqual(filter, stack) : f.filter(stack);
    }
    
    public static void getValidItems(final ItemStack filter, final List<ItemStack> list) {
        if (filter.func_190926_b()) {
            return;
        }
        final IItemFilter f = getFilter(filter);
        if (f == null) {
            list.add(filter);
        }
        else {
            f.getValidItems(list);
        }
    }
    
    public static void register(final String id, final Supplier<IRegisteredItemFilter> supplier) {
        ItemFiltersAPI.REGISTRY0.put(id, supplier);
    }
    
    @Nullable
    public static IRegisteredItemFilter createFromID(final String id) {
        final Supplier<IRegisteredItemFilter> supplier = ItemFiltersAPI.REGISTRY0.get(id);
        return (supplier == null) ? null : supplier.get();
    }
    
    static {
        REGISTRY0 = new LinkedHashMap<String, Supplier<IRegisteredItemFilter>>();
        REGISTRY = Collections.unmodifiableMap((Map<? extends String, ? extends Supplier<IRegisteredItemFilter>>)ItemFiltersAPI.REGISTRY0);
        NULL_ITEM = Item.func_150898_a(Blocks.field_180401_cv);
    }
}
