// 
// Decompiled by Procyon v0.6.0
// 

package com.zuxelus.energycontrol.containers;

import com.zuxelus.energycontrol.containers.slots.SlotRange;
import net.minecraft.inventory.Slot;
import com.zuxelus.energycontrol.containers.slots.SlotCard;
import net.minecraft.inventory.IInventory;
import net.minecraft.entity.player.EntityPlayer;
import com.zuxelus.energycontrol.tileentities.TileEntityRangeTrigger;
import com.zuxelus.zlib.containers.ContainerBase;

public class ContainerRangeTrigger extends ContainerBase<TileEntityRangeTrigger>
{
    public ContainerRangeTrigger(final EntityPlayer player, final TileEntityRangeTrigger te) {
        super((IInventory)te);
        this.func_75146_a((Slot)new SlotCard((IInventory)te, 0, 8, 21));
        this.func_75146_a((Slot)new SlotRange((IInventory)te, 1, 8, 39));
        this.addPlayerInventorySlots(player, 190);
    }
}
