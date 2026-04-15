// 
// Decompiled by Procyon v0.6.0
// 

package com.latmod.mods.itemfilters.api;

import net.minecraft.item.ItemStack;

public class StringValueFilterVariant implements Comparable<StringValueFilterVariant>
{
    public final String id;
    public String title;
    public ItemStack icon;
    
    public StringValueFilterVariant(final String s) {
        this.title = "";
        this.icon = ItemStack.field_190927_a;
        this.id = s;
    }
    
    @Override
    public boolean equals(final Object o) {
        return this.id.equals(String.valueOf(o));
    }
    
    @Override
    public String toString() {
        return this.id;
    }
    
    @Override
    public int hashCode() {
        return this.id.hashCode();
    }
    
    public String getTitle() {
        return this.title.isEmpty() ? this.id : this.title;
    }
    
    @Override
    public int compareTo(final StringValueFilterVariant o) {
        return this.getTitle().compareToIgnoreCase(o.getTitle());
    }
}
