// 
// Decompiled by Procyon v0.6.0
// 

package com.buuz135.industrial.api.book;

import java.util.List;
import net.minecraft.item.ItemStack;

public class CategoryEntry
{
    private String name;
    private ItemStack display;
    private List<IPage> pages;
    
    public CategoryEntry(final String name, final ItemStack display, final List<IPage> pages) {
        this.name = name;
        this.display = display;
        this.pages = pages;
    }
    
    public String getName() {
        return this.name;
    }
    
    public ItemStack getDisplay() {
        return this.display;
    }
    
    public List<IPage> getPages() {
        return this.pages;
    }
}
