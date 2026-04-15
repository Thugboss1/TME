// 
// Decompiled by Procyon v0.6.0
// 

package appeng.util.iterators;

import net.minecraftforge.items.IItemHandler;
import net.minecraft.item.ItemStack;
import java.util.Iterator;

public final class InvIterator implements Iterator<ItemStack>
{
    private final IItemHandler inventory;
    private final int size;
    private int counter;
    
    public InvIterator(final IItemHandler inventory) {
        this.counter = 0;
        this.inventory = inventory;
        this.size = this.inventory.getSlots();
    }
    
    @Override
    public boolean hasNext() {
        return this.counter < this.size;
    }
    
    @Override
    public ItemStack next() {
        final ItemStack result = this.inventory.getStackInSlot(this.counter);
        ++this.counter;
        return result;
    }
    
    @Override
    public void remove() {
        throw new UnsupportedOperationException();
    }
}
