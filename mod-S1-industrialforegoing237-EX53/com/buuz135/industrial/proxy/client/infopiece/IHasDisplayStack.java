// 
// Decompiled by Procyon v0.6.0
// 

package com.buuz135.industrial.proxy.client.infopiece;

import net.minecraft.item.ItemStack;

public interface IHasDisplayStack
{
    ItemStack getItemStack();
    
    int getAmount();
    
    String getDisplayNameUnlocalized();
    
    int getDisplayAmount();
}
