// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.api.itemconfig;

import java.util.Collection;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.item.ItemStack;
import java.util.LinkedHashMap;
import java.util.Map;

public class ItemConfigFieldRegistry
{
    private Map<String, IItemConfigField> fields;
    
    public ItemConfigFieldRegistry() {
        this.fields = new LinkedHashMap<String, IItemConfigField>();
    }
    
    public ItemConfigFieldRegistry register(final ItemStack stack, final IItemConfigField field) {
        this.fields.put(field.getName(), field);
        final NBTTagCompound fieldStorage = ToolConfigHelper.getFieldStorage(stack);
        if (!fieldStorage.func_74764_b(field.getName())) {
            field.writeToNBT(fieldStorage);
        }
        else {
            field.readFromNBT(fieldStorage);
        }
        return this;
    }
    
    public ItemConfigFieldRegistry registerOverridden(final ItemStack stack, final IItemConfigField field) {
        this.fields.put(field.getName(), field);
        final NBTTagCompound fieldStorage = ToolConfigHelper.getFieldStorage(stack);
        field.writeToNBT(fieldStorage);
        return this;
    }
    
    public IItemConfigField getField(final String name) {
        return this.fields.get(name);
    }
    
    public Collection<IItemConfigField> getFields() {
        return this.fields.values();
    }
    
    public void clear() {
        this.fields.clear();
    }
    
    public int size() {
        return this.fields.size();
    }
}
