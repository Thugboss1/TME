// 
// Decompiled by Procyon v0.6.0
// 

package arcaratus.bloodarsenal.tile.container;

import WayofTime.bloodmagic.orb.IBloodOrb;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.inventory.Slot;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.inventory.IInventory;
import net.minecraft.inventory.Container;

public class ContainerAltareAenigmatica extends Container
{
    private final IInventory tileAltareAenigmatica;
    
    public ContainerAltareAenigmatica(final InventoryPlayer inventoryPlayer, final IInventory tileAltareAenigmatica) {
        this.tileAltareAenigmatica = tileAltareAenigmatica;
        for (int rowIndex = 0; rowIndex < 3; ++rowIndex) {
            for (int columnIndex = 0; columnIndex < 3; ++columnIndex) {
                this.func_75146_a(new Slot(tileAltareAenigmatica, columnIndex + rowIndex * 3, 8 + columnIndex * 18, 16 + rowIndex * 18));
            }
        }
        this.func_75146_a((Slot)new SlotOrb(tileAltareAenigmatica, 9, 116, 52));
        for (int rowIndex = 0; rowIndex < 3; ++rowIndex) {
            for (int columnIndex = 0; columnIndex < 9; ++columnIndex) {
                this.func_75146_a(new Slot((IInventory)inventoryPlayer, columnIndex + rowIndex * 9 + 9, 8 + columnIndex * 18, 81 + rowIndex * 18));
            }
        }
        for (int actionBarIndex = 0; actionBarIndex < 9; ++actionBarIndex) {
            this.func_75146_a(new Slot((IInventory)inventoryPlayer, actionBarIndex, 8 + actionBarIndex * 18, 139));
        }
    }
    
    public ItemStack func_82846_b(final EntityPlayer playerIn, final int index) {
        ItemStack itemstack = ItemStack.field_190927_a;
        final Slot slot = this.field_75151_b.get(index);
        if (slot != null && slot.func_75216_d()) {
            final ItemStack itemstack2 = slot.func_75211_c();
            itemstack = itemstack2.func_77946_l();
            if (index > 9) {
                if (itemstack2.func_77973_b() instanceof IBloodOrb) {
                    if (!this.func_75135_a(itemstack2, 9, 10, false)) {
                        return ItemStack.field_190927_a;
                    }
                }
                else if (!this.func_75135_a(itemstack2, 0, 9, false)) {
                    return ItemStack.field_190927_a;
                }
            }
            else if (!this.func_75135_a(itemstack2, 10, 46, false)) {
                return ItemStack.field_190927_a;
            }
            if (itemstack2.func_190916_E() == 0) {
                slot.func_75215_d(ItemStack.field_190927_a);
            }
            else {
                slot.func_75218_e();
            }
            if (itemstack2.func_190916_E() == itemstack.func_190916_E()) {
                return ItemStack.field_190927_a;
            }
            slot.func_190901_a(playerIn, itemstack2);
        }
        return itemstack;
    }
    
    public boolean func_75145_c(final EntityPlayer playerIn) {
        return this.tileAltareAenigmatica.func_70300_a(playerIn);
    }
    
    private class SlotOrb extends Slot
    {
        public SlotOrb(final IInventory inventory, final int slotIndex, final int x, final int y) {
            super(inventory, slotIndex, x, y);
        }
        
        public boolean func_75214_a(final ItemStack itemStack) {
            return itemStack.func_77973_b() instanceof IBloodOrb;
        }
    }
}
