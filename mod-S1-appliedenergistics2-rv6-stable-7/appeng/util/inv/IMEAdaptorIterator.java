// 
// Decompiled by Procyon v0.6.0
// 

package appeng.util.inv;

import net.minecraft.item.ItemStack;
import appeng.api.storage.data.IItemList;
import appeng.api.storage.data.IAEItemStack;
import java.util.Iterator;

public final class IMEAdaptorIterator implements Iterator<ItemSlot>
{
    private final Iterator<IAEItemStack> stack;
    private final ItemSlot slot;
    private final IMEAdaptor parent;
    private final int containerSize;
    private int offset;
    private boolean hasNext;
    
    public IMEAdaptorIterator(final IMEAdaptor parent, final IItemList<IAEItemStack> availableItems) {
        this.slot = new ItemSlot();
        this.offset = 0;
        this.stack = availableItems.iterator();
        this.containerSize = parent.getMaxSlots();
        this.parent = parent;
    }
    
    @Override
    public boolean hasNext() {
        this.hasNext = this.stack.hasNext();
        return this.offset < this.containerSize || this.hasNext;
    }
    
    @Override
    public ItemSlot next() {
        this.slot.setSlot(this.offset);
        ++this.offset;
        this.slot.setExtractable(true);
        if (this.parent.getMaxSlots() < this.offset) {
            this.parent.setMaxSlots(this.offset);
        }
        if (this.hasNext) {
            final IAEItemStack item = this.stack.next();
            this.slot.setAEItemStack(item);
            return this.slot;
        }
        this.slot.setItemStack(ItemStack.field_190927_a);
        return this.slot;
    }
    
    @Override
    public void remove() {
        throw new UnsupportedOperationException();
    }
}
