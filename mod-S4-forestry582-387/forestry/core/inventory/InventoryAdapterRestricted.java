// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.inventory;

import net.minecraft.util.EnumFacing;
import net.minecraft.item.ItemStack;

public class InventoryAdapterRestricted extends InventoryAdapter
{
    public InventoryAdapterRestricted(final int size, final String name) {
        super(size, name);
    }
    
    public InventoryAdapterRestricted(final int size, final String name, final int stackLimit) {
        super(size, name, stackLimit);
    }
    
    @Override
    public boolean func_94041_b(final int slotIndex, final ItemStack itemStack) {
        return !itemStack.func_190926_b() && this.canSlotAccept(slotIndex, itemStack);
    }
    
    @Override
    public final boolean func_180462_a(final int slotIndex, final ItemStack itemStack, final EnumFacing side) {
        return !itemStack.func_190926_b() && this.func_94041_b(slotIndex, itemStack);
    }
    
    @Override
    public boolean func_180461_b(final int slotIndex, final ItemStack itemStack, final EnumFacing side) {
        return !itemStack.func_190926_b();
    }
}
