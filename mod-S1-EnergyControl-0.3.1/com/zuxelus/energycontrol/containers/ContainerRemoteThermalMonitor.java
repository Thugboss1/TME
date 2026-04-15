// 
// Decompiled by Procyon v0.6.0
// 

package com.zuxelus.energycontrol.containers;

import com.zuxelus.energycontrol.containers.slots.SlotRange;
import net.minecraft.inventory.Slot;
import com.zuxelus.energycontrol.containers.slots.SlotCard;
import net.minecraft.inventory.IInventory;
import net.minecraft.entity.player.EntityPlayer;
import com.zuxelus.energycontrol.tileentities.TileEntityRemoteThermalMonitor;
import com.zuxelus.zlib.containers.ContainerBase;

public class ContainerRemoteThermalMonitor extends ContainerBase<TileEntityRemoteThermalMonitor>
{
    public ContainerRemoteThermalMonitor(final EntityPlayer player, final TileEntityRemoteThermalMonitor remoteThermo) {
        super((IInventory)remoteThermo);
        this.func_75146_a((Slot)new SlotCard((IInventory)remoteThermo, 1, 9, 53));
        this.func_75146_a((Slot)new SlotRange((IInventory)remoteThermo, 2, 27, 53));
        this.addPlayerInventorySlots(player, 180, 166);
    }
}
