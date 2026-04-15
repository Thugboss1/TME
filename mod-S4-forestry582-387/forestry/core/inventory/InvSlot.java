// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.inventory;

import net.minecraft.item.ItemStack;
import net.minecraftforge.items.IItemHandler;

public class InvSlot implements IInvSlot
{
    private final IItemHandler inv;
    protected final int slot;
    
    public InvSlot(final IItemHandler inv, final int slot) {
        this.inv = inv;
        this.slot = slot;
    }
    
    @Override
    public int getIndex() {
        return this.slot;
    }
    
    @Override
    public boolean canPutStackInSlot(final ItemStack stack) {
        final ItemStack remainder = this.inv.insertItem(this.slot, stack, true);
        return remainder.func_190926_b() || remainder.func_190916_E() < stack.func_190916_E();
    }
    
    @Override
    public boolean canTakeStackFromSlot(final ItemStack stack) {
        return !this.inv.extractItem(this.slot, 1, true).func_190926_b();
    }
    
    @Override
    public ItemStack decreaseStackInSlot() {
        return this.inv.extractItem(this.slot, 1, false);
    }
    
    @Override
    public ItemStack getStackInSlot() {
        return this.inv.getStackInSlot(this.slot);
    }
}
