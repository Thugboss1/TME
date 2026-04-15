// 
// Decompiled by Procyon v0.6.0
// 

package com.meteor.extrabotany.api.orb;

import net.minecraft.item.ItemStack;
import java.util.List;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.fml.common.eventhandler.Event;

public class OrbItemsEvent extends Event
{
    private final EntityPlayer entityPlayer;
    private List<ItemStack> items;
    
    public OrbItemsEvent(final EntityPlayer entityPlayer, final List<ItemStack> items) {
        this.entityPlayer = entityPlayer;
        this.items = items;
    }
    
    public EntityPlayer getEntityPlayer() {
        return this.entityPlayer;
    }
    
    public List<ItemStack> getItems() {
        return this.items;
    }
    
    public void add(final ItemStack item) {
        this.items.add(item);
    }
}
