// 
// Decompiled by Procyon v0.6.0
// 

package com.buuz135.industrial.api.book;

import net.minecraft.util.ResourceLocation;
import java.util.Map;
import net.minecraft.item.ItemStack;

public interface IBookCategory
{
    String getName();
    
    ItemStack getDisplay();
    
    Map<ResourceLocation, CategoryEntry> getEntries();
}
