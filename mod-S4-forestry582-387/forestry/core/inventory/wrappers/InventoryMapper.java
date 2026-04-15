// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.inventory.wrappers;

import net.minecraft.item.ItemStack;
import net.minecraft.inventory.IInventory;

public class InventoryMapper extends InvWrapperBase implements IInventory
{
    private final IInventory inv;
    private final int start;
    private final int size;
    private int stackSizeLimit;
    
    public InventoryMapper(final IInventory inv) {
        this(inv, 0, inv.func_70302_i_(), true);
    }
    
    public InventoryMapper(final IInventory inv, final boolean checkItems) {
        this(inv, 0, inv.func_70302_i_(), checkItems);
    }
    
    public InventoryMapper(final IInventory inv, final int start, final int size) {
        this(inv, start, size, true);
    }
    
    public InventoryMapper(final IInventory inv, final int start, final int size, final boolean checkItems) {
        super(inv, checkItems);
        this.stackSizeLimit = -1;
        this.inv = inv;
        this.start = start;
        this.size = size;
    }
    
    public boolean func_191420_l() {
        return this.inv.func_191420_l();
    }
    
    @Override
    public int func_70302_i_() {
        return this.size;
    }
    
    @Override
    public ItemStack func_70301_a(final int slot) {
        return this.inv.func_70301_a(this.start + slot);
    }
    
    @Override
    public ItemStack func_70298_a(final int slot, final int amount) {
        return this.inv.func_70298_a(this.start + slot, amount);
    }
    
    @Override
    public void func_70299_a(final int slot, final ItemStack itemstack) {
        this.inv.func_70299_a(this.start + slot, itemstack);
    }
    
    public void setStackSizeLimit(final int limit) {
        this.stackSizeLimit = limit;
    }
    
    @Override
    public int func_70297_j_() {
        return (this.stackSizeLimit > 0) ? this.stackSizeLimit : this.inv.func_70297_j_();
    }
    
    @Override
    public boolean func_94041_b(final int slot, final ItemStack stack) {
        return !this.checkItems() || this.inv.func_94041_b(this.start + slot, stack);
    }
}
