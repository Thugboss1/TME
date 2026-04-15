// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.base;

import javax.annotation.Nonnull;
import net.minecraft.item.ItemStack;
import net.minecraft.util.EnumFacing;
import net.minecraft.inventory.ISidedInventory;
import net.minecraftforge.items.wrapper.SidedInvWrapper;

public class ItemHandlerWrapper extends SidedInvWrapper
{
    public ItemHandlerWrapper(final ISidedInventory inv, final EnumFacing side) {
        super(inv, side);
    }
    
    public boolean isItemValid(final int slot, @Nonnull final ItemStack stack) {
        final int sl = getSlot(this.inv, slot, this.side);
        return sl != -1 && this.inv.func_94041_b(sl, stack);
    }
}
