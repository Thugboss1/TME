// 
// Decompiled by Procyon v0.6.0
// 

package com.zuxelus.energycontrol.containers;

import net.minecraft.item.ItemStack;
import net.minecraft.inventory.ClickType;
import java.util.Iterator;
import com.zuxelus.energycontrol.network.NetworkHelper;
import net.minecraft.inventory.IContainerListener;
import net.minecraft.inventory.Slot;
import com.zuxelus.zlib.containers.slots.SlotFilter;
import net.minecraft.inventory.IInventory;
import net.minecraft.entity.player.EntityPlayer;
import com.zuxelus.energycontrol.tileentities.TileEntityAverageCounter;
import com.zuxelus.zlib.containers.ContainerBase;

public class ContainerAverageCounter extends ContainerBase<TileEntityAverageCounter>
{
    private double lastAverage;
    
    public ContainerAverageCounter(final EntityPlayer player, final TileEntityAverageCounter te) {
        super((IInventory)te);
        this.lastAverage = -1.0;
        this.func_75146_a((Slot)new SlotFilter((IInventory)te, 0, 8, 18));
        this.addPlayerInventorySlots(player, 166);
    }
    
    public void func_75132_a(final IContainerListener listener) {
        super.func_75132_a(listener);
        NetworkHelper.updateClientTileEntity(listener, ((TileEntityAverageCounter)this.te).func_174877_v(), 1, ((TileEntityAverageCounter)this.te).getClientAverage());
    }
    
    public void func_75142_b() {
        super.func_75142_b();
        final double average = ((TileEntityAverageCounter)this.te).getClientAverage();
        for (final IContainerListener listener : this.field_75149_d) {
            if (this.lastAverage != average) {
                NetworkHelper.updateClientTileEntity(listener, ((TileEntityAverageCounter)this.te).func_174877_v(), 1, average);
            }
        }
        this.lastAverage = average;
    }
    
    public ItemStack func_184996_a(final int slotId, final int dragType, final ClickType clickType, final EntityPlayer player) {
        final ItemStack stack = super.func_184996_a(slotId, dragType, clickType, player);
        ((TileEntityAverageCounter)this.te).func_70296_d();
        return stack;
    }
}
