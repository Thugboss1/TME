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
import com.zuxelus.energycontrol.tileentities.TileEntityEnergyCounter;
import com.zuxelus.zlib.containers.ContainerBase;

public class ContainerEnergyCounter extends ContainerBase<TileEntityEnergyCounter>
{
    private double lastCounter;
    
    public ContainerEnergyCounter(final EntityPlayer player, final TileEntityEnergyCounter te) {
        super((IInventory)te);
        this.lastCounter = -1.0;
        this.func_75146_a((Slot)new SlotFilter((IInventory)te, 0, 8, 18));
        this.addPlayerInventorySlots(player, 166);
    }
    
    public void func_75142_b() {
        super.func_75142_b();
        final double counter = ((TileEntityEnergyCounter)this.te).counter;
        for (final IContainerListener listener : this.field_75149_d) {
            if (this.lastCounter != counter) {
                NetworkHelper.updateClientTileEntity(listener, ((TileEntityEnergyCounter)this.te).func_174877_v(), 1, counter);
            }
        }
        this.lastCounter = counter;
    }
    
    public ItemStack func_184996_a(final int slotId, final int dragType, final ClickType clickTypeIn, final EntityPlayer player) {
        final ItemStack stack = super.func_184996_a(slotId, dragType, clickTypeIn, player);
        ((TileEntityEnergyCounter)this.te).func_70296_d();
        return stack;
    }
}
