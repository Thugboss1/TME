// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermaldynamics.gui.slot;

import net.minecraft.inventory.InventoryBasic;
import net.minecraft.item.ItemStack;
import cofh.thermaldynamics.duct.entity.DuctUnitTransport;
import net.minecraft.inventory.IInventory;
import cofh.core.gui.slot.SlotFalseCopy;

public class SlotIcon extends SlotFalseCopy
{
    private static final IInventory INV;
    private final DuctUnitTransport duct;
    
    public SlotIcon(final int x, final int y, final DuctUnitTransport duct) {
        super(SlotIcon.INV, 0, x, y);
        this.duct = duct;
    }
    
    public ItemStack func_75211_c() {
        return this.duct.data.item.func_77946_l();
    }
    
    public void func_75215_d(final ItemStack stack) {
        if (!stack.func_190926_b()) {
            stack.func_190920_e(1);
        }
        this.duct.setIcon(stack);
    }
    
    public void func_75218_e() {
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
