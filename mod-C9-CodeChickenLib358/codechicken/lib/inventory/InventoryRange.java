// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.lib.inventory;

import javax.annotation.Nonnull;
import net.minecraft.item.ItemStack;
import net.minecraft.inventory.ISidedInventory;
import net.minecraft.util.EnumFacing;
import net.minecraft.inventory.IInventory;

public class InventoryRange
{
    public IInventory inv;
    public EnumFacing face;
    public ISidedInventory sidedInv;
    public int[] slots;
    
    @Deprecated
    public InventoryRange(final IInventory inv, final int side) {
        this(inv, EnumFacing.values()[side]);
    }
    
    public InventoryRange(final IInventory inv, final EnumFacing side) {
        this.inv = inv;
        this.face = side;
        if (inv instanceof ISidedInventory) {
            this.sidedInv = (ISidedInventory)inv;
            this.slots = this.sidedInv.func_180463_a(this.face);
        }
        else {
            this.slots = new int[inv.func_70302_i_()];
            for (int i = 0; i < this.slots.length; ++i) {
                this.slots[i] = i;
            }
        }
    }
    
    public InventoryRange(final IInventory inv) {
        this(inv, EnumFacing.DOWN);
    }
    
    public InventoryRange(final IInventory inv, final int fslot, final int lslot) {
        this.inv = inv;
        this.slots = new int[lslot - fslot];
        for (int i = 0; i < this.slots.length; ++i) {
            this.slots[i] = fslot + i;
        }
    }
    
    public InventoryRange(final IInventory inv, final InventoryRange access) {
        this.inv = inv;
        this.slots = access.slots;
        this.face = access.face;
        if (inv instanceof ISidedInventory) {
            this.sidedInv = (ISidedInventory)inv;
        }
    }
    
    public boolean canInsertItem(final int slot, @Nonnull final ItemStack item) {
        return (this.sidedInv == null) ? this.inv.func_94041_b(slot, item) : this.sidedInv.func_180462_a(slot, item, this.face);
    }
    
    public boolean canExtractItem(final int slot, @Nonnull final ItemStack item) {
        return (this.sidedInv == null) ? this.inv.func_94041_b(slot, item) : this.sidedInv.func_180461_b(slot, item, this.face);
    }
    
    public int lastSlot() {
        int last = 0;
        for (final int slot : this.slots) {
            if (slot > last) {
                last = slot;
            }
        }
        return last;
    }
}
