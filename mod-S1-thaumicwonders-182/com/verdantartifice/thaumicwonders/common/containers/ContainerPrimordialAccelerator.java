// 
// Decompiled by Procyon v0.6.0
// 

package com.verdantartifice.thaumicwonders.common.containers;

import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.inventory.Slot;
import net.minecraft.inventory.IInventory;
import com.verdantartifice.thaumicwonders.common.containers.slots.SlotPrimordialPearl;
import com.verdantartifice.thaumicwonders.common.tiles.devices.TilePrimordialAccelerator;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.inventory.Container;

public class ContainerPrimordialAccelerator extends Container
{
    private InventoryPlayer inventoryPlayer;
    private TilePrimordialAccelerator tileEntity;
    
    public ContainerPrimordialAccelerator(final InventoryPlayer inventoryPlayer, final TilePrimordialAccelerator acceleratorTile) {
        this.inventoryPlayer = inventoryPlayer;
        this.tileEntity = acceleratorTile;
        this.func_75146_a((Slot)new SlotPrimordialPearl((IInventory)this.tileEntity, 0, 80, 29));
        for (int i = 0; i < 3; ++i) {
            for (int j = 0; j < 9; ++j) {
                this.func_75146_a(new Slot((IInventory)this.inventoryPlayer, j + i * 9 + 9, 8 + j * 18, 84 + i * 18));
            }
        }
        for (int i = 0; i < 9; ++i) {
            this.func_75146_a(new Slot((IInventory)this.inventoryPlayer, i, 8 + i * 18, 142));
        }
    }
    
    public boolean func_75145_c(final EntityPlayer playerIn) {
        return true;
    }
    
    public ItemStack func_82846_b(final EntityPlayer playerIn, final int index) {
        ItemStack stack = ItemStack.field_190927_a;
        final Slot slotObject = this.field_75151_b.get(index);
        if (slotObject != null && slotObject.func_75216_d()) {
            final ItemStack stackInSlot = slotObject.func_75211_c();
            stack = stackInSlot.func_77946_l();
            if (index == 0) {
                if (!this.func_75135_a(stackInSlot, 1, this.field_75151_b.size(), true)) {
                    return ItemStack.field_190927_a;
                }
            }
            else if (!this.func_75135_a(stackInSlot, 0, 1, false)) {
                return ItemStack.field_190927_a;
            }
            if (stackInSlot.func_190916_E() == 0) {
                slotObject.func_75215_d(ItemStack.field_190927_a);
            }
            else {
                slotObject.func_75218_e();
            }
        }
        return stack;
    }
}
