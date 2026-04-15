// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.backend.entries;

import com.rwtema.extrautils2.utils.helpers.StringHelper;
import net.minecraft.item.Item;

public class ItemClassEntry<T extends Item> extends ItemEntry<T>
{
    Class<T> clazz;
    
    public ItemClassEntry(final Class<T> clazz) {
        this(StringHelper.erasePrefix(clazz.getSimpleName(), "Item"), clazz);
    }
    
    public ItemClassEntry(final String item, final Class<T> clazz) {
        super(item);
        this.clazz = clazz;
    }
    
    public T initValue() {
        try {
            return this.clazz.newInstance();
        }
        catch (final Throwable throwable) {
            throwable.printStackTrace();
            throw new RuntimeException("Could not init " + this.clazz, throwable);
        }
    }
}
