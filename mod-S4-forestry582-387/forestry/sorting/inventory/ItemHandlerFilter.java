// 
// Decompiled by Procyon v0.6.0
// 

package forestry.sorting.inventory;

import java.util.Iterator;
import net.minecraft.item.ItemStack;
import net.minecraft.inventory.IInventory;
import net.minecraftforge.items.wrapper.InvWrapper;
import net.minecraft.util.EnumFacing;
import forestry.sorting.tiles.TileGeneticFilter;
import net.minecraftforge.items.IItemHandler;

public class ItemHandlerFilter implements IItemHandler
{
    private final TileGeneticFilter filter;
    private final IItemHandler itemHandler;
    private final EnumFacing facing;
    
    public ItemHandlerFilter(final TileGeneticFilter filter, final EnumFacing facing) {
        this.filter = filter;
        this.facing = facing;
        this.itemHandler = (IItemHandler)new InvWrapper((IInventory)filter);
    }
    
    public int getSlots() {
        return 1;
    }
    
    public ItemStack getStackInSlot(final int slot) {
        return ItemStack.field_190927_a;
    }
    
    public ItemStack insertItem(final int slot, final ItemStack stack, final boolean simulate) {
        ItemStack remaining = stack;
        for (final EnumFacing facing : this.filter.getValidDirections(stack, this.facing)) {
            remaining = this.itemHandler.insertItem(facing.func_176745_a(), stack, simulate);
            if (remaining.func_190926_b()) {
                return ItemStack.field_190927_a;
            }
        }
        return remaining;
    }
    
    public ItemStack extractItem(final int slot, final int amount, final boolean simulate) {
        return ItemStack.field_190927_a;
    }
    
    public int getSlotLimit(final int slot) {
        return 64;
    }
}
