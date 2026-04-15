// 
// Decompiled by Procyon v0.6.0
// 

package com.supermartijn642.trashcans.filter;

import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.item.ItemStack;

public abstract class ItemFilter
{
    private String id;
    
    ItemFilter setId(final String id) {
        this.id = id;
        return this;
    }
    
    public String getId() {
        return this.id;
    }
    
    public abstract boolean matches(final Object p0);
    
    public abstract ItemStack getRepresentingItem();
    
    public abstract NBTTagCompound write();
    
    public abstract boolean isValid();
}
