// 
// Decompiled by Procyon v0.6.0
// 

package com.zuxelus.energycontrol.containers;

import com.zuxelus.energycontrol.init.ModItems;
import net.minecraft.inventory.Slot;
import com.zuxelus.zlib.containers.slots.SlotFilter;
import net.minecraft.inventory.IInventory;
import net.minecraft.entity.player.EntityPlayer;
import com.zuxelus.energycontrol.items.InventoryCardHolder;
import com.zuxelus.zlib.containers.ContainerBase;

public class ContainerCardHolder extends ContainerBase<InventoryCardHolder>
{
    public ContainerCardHolder(final EntityPlayer player) {
        super((IInventory)new InventoryCardHolder(player.func_184614_ca(), "item.card_holder.name"));
        for (int i = 0; i < 6; ++i) {
            for (int j = 0; j < 9; ++j) {
                this.func_75146_a((Slot)new SlotFilter(this.te, j + i * 9, 8 + j * 18, 18 + i * 18));
            }
        }
        this.addPlayerInventorySlots(player, 221, ModItems.itemCardHolder);
    }
}
