// 
// Decompiled by Procyon v0.6.0
// 

package cofh.core.gui.slot;

import net.minecraft.tileentity.TileEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.inventory.IInventory;
import cofh.api.core.IAugmentable;
import net.minecraft.inventory.Slot;

public class SlotAugment extends Slot
{
    IAugmentable myTile;
    
    public SlotAugment(final IAugmentable tile, final IInventory inventory, final int slotIndex, final int x, final int y) {
        super(inventory, slotIndex, x, y);
        this.myTile = tile;
    }
    
    public boolean func_75214_a(final ItemStack stack) {
        return !stack.func_190926_b() && this.myTile.isValidAugment(stack);
    }
    
    public ItemStack func_75211_c() {
        return this.myTile.getAugmentSlots()[this.getSlotIndex()];
    }
    
    public void func_75215_d(final ItemStack stack) {
        this.myTile.getAugmentSlots()[this.getSlotIndex()] = stack;
        this.func_75218_e();
    }
    
    public void func_75218_e() {
        this.myTile.updateAugmentStatus();
        ((TileEntity)this.myTile).func_70296_d();
    }
    
    public int func_75219_a() {
        return 1;
    }
    
    public ItemStack func_75209_a(final int amount) {
        if (this.myTile.getAugmentSlots()[this.getSlotIndex()] == ItemStack.field_190927_a) {
            return ItemStack.field_190927_a;
        }
        final ItemStack stack = this.myTile.getAugmentSlots()[this.getSlotIndex()].func_77979_a(1);
        this.myTile.getAugmentSlots()[this.getSlotIndex()] = ItemStack.field_190927_a;
        return stack;
    }
    
    public boolean func_75217_a(final IInventory inventory, final int slot) {
        return false;
    }
}
