// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermaldynamics.gui.slot;

import net.minecraft.inventory.InventoryBasic;
import net.minecraft.item.ItemStack;
import net.minecraft.inventory.IInventory;
import cofh.thermaldynamics.duct.attachments.filter.IFilterConfig;
import cofh.core.gui.slot.SlotFalseCopy;

public class SlotFilter extends SlotFalseCopy
{
    IFilterConfig filter;
    private static final IInventory INV;
    
    public SlotFilter(final IFilterConfig tile, final int slotIndex, final int x, final int y) {
        super(SlotFilter.INV, slotIndex, x, y);
        this.filter = tile;
    }
    
    public boolean func_75214_a(final ItemStack stack) {
        return !stack.func_190926_b();
    }
    
    public ItemStack func_75211_c() {
        return this.filter.getFilterStacks()[this.getSlotIndex()];
    }
    
    public void func_75215_d(final ItemStack stack) {
        synchronized (this.filter.getFilterStacks()) {
            if (!stack.func_190926_b()) {
                stack.func_190920_e(1);
            }
            this.filter.getFilterStacks()[this.getSlotIndex()] = stack;
            this.func_75218_e();
        }
    }
    
    public void func_75218_e() {
        this.filter.onChange();
    }
    
    public int func_75219_a() {
        return 1;
    }
    
    public ItemStack func_75209_a(final int amount) {
        return ItemStack.field_190927_a;
    }
    
    public boolean func_75217_a(final IInventory inv, final int slotIn) {
        return false;
    }
    
    static {
        INV = (IInventory)new InventoryBasic("[FALSE]", false, 0);
    }
}
