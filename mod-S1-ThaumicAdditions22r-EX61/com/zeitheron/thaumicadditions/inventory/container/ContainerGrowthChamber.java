// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.thaumicadditions.inventory.container;

import com.zeitheron.hammercore.client.gui.impl.container.SlotScaled;
import net.minecraft.item.ItemStack;
import net.minecraft.inventory.IInventory;
import net.minecraft.inventory.Slot;
import net.minecraft.entity.player.EntityPlayer;
import com.zeitheron.thaumicadditions.tiles.TileGrowthChamber;
import com.zeitheron.hammercore.client.gui.impl.container.ItemTransferHelper;

public class ContainerGrowthChamber extends ItemTransferHelper.TransferableContainer<TileGrowthChamber>
{
    public ContainerGrowthChamber(final EntityPlayer player, final TileGrowthChamber t) {
        super(player, (Object)t, 8, 84);
    }
    
    protected void addCustomSlots() {
        this.func_75146_a((Slot)new Slot(((TileGrowthChamber)this.t).growthInventory, 0, 21, 30) {
            public boolean func_75214_a(final ItemStack stack) {
                return ((TileGrowthChamber)ContainerGrowthChamber.this.t).growthInventory.validSlots.test(0, stack);
            }
            
            public int func_75219_a() {
                return 1;
            }
        });
        this.func_75146_a((Slot)new SlotScaled((IInventory)((TileGrowthChamber)this.t).growthInventory, 1, 131, 26, 24, 24));
    }
    
    protected void addTransfer() {
        this.transfer.addInTransferRule(0, s -> ((TileGrowthChamber)this.t).growthInventory.validSlots.test(0, s));
        this.transfer.addOutTransferRule(0, i -> i > 1);
        this.transfer.addOutTransferRule(1, i -> i > 1);
    }
}
