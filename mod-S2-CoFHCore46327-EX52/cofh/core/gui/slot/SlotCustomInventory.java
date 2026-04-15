// 
// Decompiled by Procyon v0.6.0
// 

package cofh.core.gui.slot;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.inventory.IInventory;
import cofh.core.gui.container.ICustomInventory;
import net.minecraft.inventory.Slot;

public class SlotCustomInventory extends Slot
{
    protected ICustomInventory customInv;
    protected int inventoryIndex;
    protected boolean canTake;
    
    public SlotCustomInventory(final ICustomInventory tile, final int invIndex, final IInventory inventory, final int slotIndex, final int x, final int y, final boolean lootable) {
        super(inventory, slotIndex, x, y);
        this.inventoryIndex = 0;
        this.canTake = true;
        this.customInv = tile;
        this.inventoryIndex = invIndex;
        this.canTake = lootable;
    }
    
    public ItemStack func_75211_c() {
        return this.customInv.getInventorySlots(this.inventoryIndex)[this.getSlotIndex()];
    }
    
    public void func_75215_d(final ItemStack stack) {
        this.customInv.getInventorySlots(this.inventoryIndex)[this.getSlotIndex()] = stack;
        this.func_75218_e();
    }
    
    public void func_75218_e() {
        this.customInv.onSlotUpdate(this.getSlotIndex());
    }
    
    public int func_75219_a() {
        return this.customInv.getSlotStackLimit(this.getSlotIndex());
    }
    
    public ItemStack func_75209_a(int amount) {
        if (this.customInv.getInventorySlots(this.inventoryIndex)[this.getSlotIndex()].func_190926_b()) {
            return ItemStack.field_190927_a;
        }
        if (this.customInv.getInventorySlots(this.inventoryIndex)[this.getSlotIndex()].func_190916_E() <= amount) {
            amount = this.customInv.getInventorySlots(this.inventoryIndex)[this.getSlotIndex()].func_190916_E();
        }
        final ItemStack stack = this.customInv.getInventorySlots(this.inventoryIndex)[this.getSlotIndex()].func_77979_a(amount);
        if (this.customInv.getInventorySlots(this.inventoryIndex)[this.getSlotIndex()].func_190916_E() <= 0) {
            this.customInv.getInventorySlots(this.inventoryIndex)[this.getSlotIndex()] = ItemStack.field_190927_a;
        }
        return stack;
    }
    
    public boolean func_75217_a(final IInventory inventory, final int slot) {
        return false;
    }
    
    public boolean func_82869_a(final EntityPlayer player) {
        return this.canTake;
    }
}
