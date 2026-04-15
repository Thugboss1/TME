// 
// Decompiled by Procyon v0.6.0
// 

package com.bloodnbonesgaming.triumph.events;

import net.minecraft.inventory.IInventory;
import java.util.Iterator;
import net.minecraft.advancements.CriteriaTriggers;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import net.minecraft.inventory.Container;
import net.minecraft.inventory.IContainerListener;

public class InventoryUpdateListener implements IContainerListener
{
    public void func_71110_a(final Container container, final NonNullList<ItemStack> itemsList) {
        for (final IContainerListener listener : container.field_75149_d) {
            if (listener instanceof EntityPlayerMP) {
                final EntityPlayerMP player = (EntityPlayerMP)listener;
                CriteriaTriggers.field_192125_e.func_192208_a(player, player.field_71071_by);
            }
        }
    }
    
    public void func_71111_a(final Container container, final int slotInd, final ItemStack stack) {
        for (final IContainerListener listener : container.field_75149_d) {
            if (listener instanceof EntityPlayerMP) {
                final EntityPlayerMP player = (EntityPlayerMP)listener;
                CriteriaTriggers.field_192125_e.func_192208_a(player, player.field_71071_by);
            }
        }
    }
    
    public void func_71112_a(final Container containerIn, final int varToUpdate, final int newValue) {
    }
    
    public void func_175173_a(final Container containerIn, final IInventory inventory) {
    }
}
