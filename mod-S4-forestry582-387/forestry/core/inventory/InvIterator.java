// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.inventory;

import java.util.NoSuchElementException;
import net.minecraftforge.items.IItemHandler;
import java.util.Iterator;

public class InvIterator implements Iterator<IInvSlot>
{
    private final IItemHandler inv;
    private int slot;
    
    public InvIterator(final IItemHandler inv) {
        this.slot = 0;
        this.inv = inv;
    }
    
    @Override
    public boolean hasNext() {
        return this.slot < this.inv.getSlots();
    }
    
    @Override
    public IInvSlot next() {
        if (!this.hasNext()) {
            throw new NoSuchElementException();
        }
        return new InvSlot(this.inv, this.slot++);
    }
}
