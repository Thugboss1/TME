// 
// Decompiled by Procyon v0.6.0
// 

package appeng.util.inv;

import java.util.Iterator;
import appeng.api.config.FuzzyMode;
import appeng.util.Platform;
import net.minecraft.item.ItemStack;
import net.minecraftforge.items.IItemHandler;
import appeng.util.InventoryAdaptor;

public class AdaptorItemHandler extends InventoryAdaptor
{
    protected final IItemHandler itemHandler;
    
    public AdaptorItemHandler(final IItemHandler itemHandler) {
        this.itemHandler = itemHandler;
    }
    
    @Override
    public boolean hasSlots() {
        return this.itemHandler.getSlots() > 0;
    }
    
    @Override
    public ItemStack removeItems(int amount, ItemStack filter, final IInventoryDestination destination) {
        final int slots = this.itemHandler.getSlots();
        ItemStack rv = ItemStack.field_190927_a;
        for (int slot = 0; slot < slots && amount > 0; ++slot) {
            final ItemStack is = this.itemHandler.getStackInSlot(slot);
            if (!is.func_190926_b()) {
                if (filter.func_190926_b() || Platform.itemComparisons().isSameItem(is, filter)) {
                    if (destination != null) {
                        final ItemStack extracted = this.itemHandler.extractItem(slot, amount, true);
                        if (extracted.func_190926_b()) {
                            continue;
                        }
                        if (!destination.canInsert(extracted)) {
                            continue;
                        }
                    }
                    final ItemStack extracted = this.itemHandler.extractItem(slot, amount, false);
                    if (!extracted.func_190926_b()) {
                        if (rv.func_190926_b()) {
                            rv = extracted;
                            filter = extracted;
                            amount -= extracted.func_190916_E();
                        }
                        else {
                            rv.func_190917_f(extracted.func_190916_E());
                            amount -= extracted.func_190916_E();
                        }
                    }
                }
            }
        }
        return rv;
    }
    
    @Override
    public ItemStack simulateRemove(int amount, ItemStack filter, final IInventoryDestination destination) {
        final int slots = this.itemHandler.getSlots();
        ItemStack rv = ItemStack.field_190927_a;
        for (int slot = 0; slot < slots && amount > 0; ++slot) {
            final ItemStack is = this.itemHandler.getStackInSlot(slot);
            if (!is.func_190926_b() && (filter.func_190926_b() || Platform.itemComparisons().isSameItem(is, filter))) {
                final ItemStack extracted = this.itemHandler.extractItem(slot, amount, true);
                if (!extracted.func_190926_b()) {
                    if (destination == null || destination.canInsert(extracted)) {
                        if (rv.func_190926_b()) {
                            rv = extracted.func_77946_l();
                            filter = extracted;
                            amount -= extracted.func_190916_E();
                        }
                        else {
                            rv.func_190917_f(extracted.func_190916_E());
                            amount -= extracted.func_190916_E();
                        }
                    }
                }
            }
        }
        return rv;
    }
    
    @Override
    public ItemStack removeSimilarItems(final int amount, final ItemStack filter, final FuzzyMode fuzzyMode, final IInventoryDestination destination) {
        final int slots = this.itemHandler.getSlots();
        ItemStack extracted = ItemStack.field_190927_a;
        for (int slot = 0; slot < slots && extracted.func_190926_b(); ++slot) {
            final ItemStack is = this.itemHandler.getStackInSlot(slot);
            if (!is.func_190926_b()) {
                if (filter.func_190926_b() || Platform.itemComparisons().isFuzzyEqualItem(is, filter, fuzzyMode)) {
                    if (destination != null) {
                        final ItemStack simulated = this.itemHandler.extractItem(slot, amount, true);
                        if (simulated.func_190926_b()) {
                            continue;
                        }
                        if (!destination.canInsert(simulated)) {
                            continue;
                        }
                    }
                    extracted = this.itemHandler.extractItem(slot, amount, false);
                }
            }
        }
        return extracted;
    }
    
    @Override
    public ItemStack simulateSimilarRemove(final int amount, final ItemStack filter, final FuzzyMode fuzzyMode, final IInventoryDestination destination) {
        final int slots = this.itemHandler.getSlots();
        ItemStack extracted = ItemStack.field_190927_a;
        for (int slot = 0; slot < slots && extracted.func_190926_b(); ++slot) {
            final ItemStack is = this.itemHandler.getStackInSlot(slot);
            if (!is.func_190926_b()) {
                if (filter.func_190926_b() || Platform.itemComparisons().isFuzzyEqualItem(is, filter, fuzzyMode)) {
                    extracted = this.itemHandler.extractItem(slot, amount, true);
                    if (!extracted.func_190926_b() && destination != null && !destination.canInsert(extracted)) {
                        extracted = ItemStack.field_190927_a;
                    }
                }
            }
        }
        return extracted;
    }
    
    @Override
    public ItemStack addItems(final ItemStack toBeAdded) {
        return this.addItems(toBeAdded, false);
    }
    
    @Override
    public ItemStack simulateAdd(final ItemStack toBeSimulated) {
        return this.addItems(toBeSimulated, true);
    }
    
    protected ItemStack addItems(final ItemStack itemsToAdd, final boolean simulate) {
        if (itemsToAdd.func_190926_b()) {
            return ItemStack.field_190927_a;
        }
        ItemStack left = itemsToAdd.func_77946_l();
        for (int slot = 0; slot < this.itemHandler.getSlots(); ++slot) {
            left = this.itemHandler.insertItem(slot, left, simulate);
            if (left.func_190926_b()) {
                return ItemStack.field_190927_a;
            }
        }
        return left;
    }
    
    @Override
    public boolean containsItems() {
        for (int slots = this.itemHandler.getSlots(), slot = 0; slot < slots; ++slot) {
            if (!this.itemHandler.getStackInSlot(slot).func_190926_b()) {
                return true;
            }
        }
        return false;
    }
    
    @Override
    public Iterator<ItemSlot> iterator() {
        return new ItemHandlerIterator(this.itemHandler);
    }
}
