// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.inventory.wrappers;

import net.minecraft.item.ItemStack;
import net.minecraft.inventory.IInventory;
import net.minecraft.util.EnumFacing;
import net.minecraft.inventory.ISidedInventory;

public class SidedInventoryMapper extends InvWrapperBase implements ISidedInventory
{
    private final ISidedInventory inv;
    private final EnumFacing side;
    
    public SidedInventoryMapper(final ISidedInventory inv, final EnumFacing side) {
        this(inv, side, true);
    }
    
    public SidedInventoryMapper(final ISidedInventory inv, final EnumFacing side, final boolean checkItems) {
        super((IInventory)inv, checkItems);
        this.inv = inv;
        this.side = side;
    }
    
    public boolean func_191420_l() {
        final int[] func_180463_a;
        final int[] slotsForFace = func_180463_a = this.inv.func_180463_a(this.side);
        for (final int slot : func_180463_a) {
            if (!this.inv.func_70301_a(slot).func_190926_b()) {
                return false;
            }
        }
        return true;
    }
    
    public int[] func_180463_a(final EnumFacing side) {
        return this.inv.func_180463_a(side);
    }
    
    public boolean func_180462_a(final int slot, final ItemStack stack, final EnumFacing s) {
        return !this.checkItems() || this.inv.func_180462_a(slot, stack, this.side);
    }
    
    public boolean func_180461_b(final int slot, final ItemStack stack, final EnumFacing s) {
        return !this.checkItems() || this.inv.func_180461_b(slot, stack, this.side);
    }
}
