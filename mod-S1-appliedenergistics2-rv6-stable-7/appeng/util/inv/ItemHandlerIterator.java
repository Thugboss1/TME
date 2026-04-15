// 
// Decompiled by Procyon v0.6.0
// 

package appeng.util.inv;

import java.util.NoSuchElementException;
import net.minecraftforge.items.IItemHandler;
import java.util.Iterator;

class ItemHandlerIterator implements Iterator<ItemSlot>
{
    private final IItemHandler itemHandler;
    private final ItemSlot itemSlot;
    private int slot;
    
    ItemHandlerIterator(final IItemHandler itemHandler) {
        this.itemSlot = new ItemSlot();
        this.slot = 0;
        this.itemHandler = itemHandler;
    }
    
    @Override
    public boolean hasNext() {
        return this.slot < this.itemHandler.getSlots();
    }
    
    @Override
    public ItemSlot next() {
        if (this.slot >= this.itemHandler.getSlots()) {
            throw new NoSuchElementException();
        }
        this.itemSlot.setExtractable(!this.itemHandler.extractItem(this.slot, 1, true).func_190926_b());
        this.itemSlot.setItemStack(this.itemHandler.getStackInSlot(this.slot));
        this.itemSlot.setSlot(this.slot);
        ++this.slot;
        return this.itemSlot;
    }
}
