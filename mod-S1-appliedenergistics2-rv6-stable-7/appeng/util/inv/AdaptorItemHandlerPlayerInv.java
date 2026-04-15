// 
// Decompiled by Procyon v0.6.0
// 

package appeng.util.inv;

import appeng.util.Platform;
import net.minecraft.item.ItemStack;
import net.minecraftforge.items.IItemHandler;
import net.minecraftforge.items.wrapper.PlayerMainInvWrapper;
import net.minecraft.entity.player.EntityPlayer;

public class AdaptorItemHandlerPlayerInv extends AdaptorItemHandler
{
    public AdaptorItemHandlerPlayerInv(final EntityPlayer playerInv) {
        super((IItemHandler)new PlayerMainInvWrapper(playerInv.field_71071_by));
    }
    
    @Override
    protected ItemStack addItems(final ItemStack itemsToAdd, final boolean simulate) {
        if (itemsToAdd.func_190926_b()) {
            return ItemStack.field_190927_a;
        }
        ItemStack left = itemsToAdd.func_77946_l();
        for (int slot = 0; slot < this.itemHandler.getSlots(); ++slot) {
            final ItemStack is = this.itemHandler.getStackInSlot(slot);
            if (Platform.itemComparisons().isSameItem(is, left)) {
                left = this.itemHandler.insertItem(slot, left, simulate);
            }
            if (left.func_190926_b()) {
                return ItemStack.field_190927_a;
            }
        }
        for (int slot = 0; slot < this.itemHandler.getSlots(); ++slot) {
            left = this.itemHandler.insertItem(slot, left, simulate);
            if (left.func_190926_b()) {
                return ItemStack.field_190927_a;
            }
        }
        return left;
    }
}
