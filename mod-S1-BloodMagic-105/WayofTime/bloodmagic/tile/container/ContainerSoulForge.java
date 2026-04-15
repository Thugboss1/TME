// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.tile.container;

import WayofTime.bloodmagic.soul.IDemonWillGem;
import WayofTime.bloodmagic.soul.IDemonWill;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.inventory.Slot;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.inventory.IInventory;
import net.minecraft.inventory.Container;

public class ContainerSoulForge extends Container
{
    private final IInventory tileForge;
    
    public ContainerSoulForge(final InventoryPlayer inventoryPlayer, final IInventory tileForge) {
        this.tileForge = tileForge;
        this.func_75146_a(new Slot(tileForge, 0, 8, 15));
        this.func_75146_a(new Slot(tileForge, 1, 80, 15));
        this.func_75146_a(new Slot(tileForge, 2, 8, 87));
        this.func_75146_a(new Slot(tileForge, 3, 80, 87));
        this.func_75146_a((Slot)new SlotSoul(tileForge, 4, 152, 51));
        this.func_75146_a((Slot)new SlotOutput(tileForge, 5, 44, 51));
        for (int i = 0; i < 3; ++i) {
            for (int j = 0; j < 9; ++j) {
                this.func_75146_a(new Slot((IInventory)inventoryPlayer, j + i * 9 + 9, 8 + j * 18, 123 + i * 18));
            }
        }
        for (int i = 0; i < 9; ++i) {
            this.func_75146_a(new Slot((IInventory)inventoryPlayer, i, 8 + i * 18, 181));
        }
    }
    
    public ItemStack func_82846_b(final EntityPlayer playerIn, final int index) {
        ItemStack itemstack = ItemStack.field_190927_a;
        final Slot slot = this.field_75151_b.get(index);
        if (slot != null && slot.func_75216_d()) {
            final ItemStack itemstack2 = slot.func_75211_c();
            itemstack = itemstack2.func_77946_l();
            if (index == 5) {
                if (!this.func_75135_a(itemstack2, 6, 42, true)) {
                    return ItemStack.field_190927_a;
                }
                slot.func_75220_a(itemstack2, itemstack);
            }
            else if (index > 5) {
                if (itemstack2.func_77973_b() instanceof IDemonWill || itemstack2.func_77973_b() instanceof IDemonWillGem) {
                    if (!this.func_75135_a(itemstack2, 4, 5, false)) {
                        return ItemStack.field_190927_a;
                    }
                }
                else if (!this.func_75135_a(itemstack2, 0, 4, false)) {
                    return ItemStack.field_190927_a;
                }
            }
            else if (!this.func_75135_a(itemstack2, 6, 42, false)) {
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
        return this.tileForge.func_70300_a(playerIn);
    }
    
    private class SlotSoul extends Slot
    {
        public SlotSoul(final IInventory inventory, final int slotIndex, final int x, final int y) {
            super(inventory, slotIndex, x, y);
        }
        
        public boolean func_75214_a(final ItemStack itemStack) {
            return itemStack.func_77973_b() instanceof IDemonWillGem || itemStack.func_77973_b() instanceof IDemonWill;
        }
    }
    
    private class SlotOutput extends Slot
    {
        public SlotOutput(final IInventory inventory, final int slotIndex, final int x, final int y) {
            super(inventory, slotIndex, x, y);
        }
        
        public boolean func_75214_a(final ItemStack stack) {
            return false;
        }
    }
}
