// 
// Decompiled by Procyon v0.6.0
// 

package com.supermartijn642.trashcans.filter;

import java.util.HashMap;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import java.util.Iterator;
import net.minecraft.item.ItemStack;
import java.util.Map;

public class LiquidTrashCanFilters
{
    private static final Map<String, IFilterManager> managers;
    
    public static void register(final IFilterManager manager, final String id) {
        LiquidTrashCanFilters.managers.put(id, manager);
    }
    
    public static ItemFilter createFilter(final ItemStack stack) {
        for (final Map.Entry<String, IFilterManager> entry : LiquidTrashCanFilters.managers.entrySet()) {
            final ItemFilter filter = entry.getValue().createFilter(stack);
            if (filter != null && filter.isValid()) {
                filter.setId(entry.getKey());
                return filter;
            }
        }
        return null;
    }
    
    public static NBTTagCompound write(final ItemFilter filter) {
        final NBTTagCompound compound = new NBTTagCompound();
        compound.func_74778_a("id", filter.getId());
        compound.func_74782_a("filter", (NBTBase)filter.write());
        return compound;
    }
    
    public static ItemFilter read(final NBTTagCompound compound) {
        final String id = compound.func_74779_i("id");
        if (LiquidTrashCanFilters.managers.containsKey(id)) {
            final ItemFilter filter = LiquidTrashCanFilters.managers.get(id).readFilter(compound.func_74775_l("filter"));
            filter.setId(id);
            return filter.isValid() ? filter : null;
        }
        return null;
    }
    
    static {
        managers = new HashMap<String, IFilterManager>();
    }
}
