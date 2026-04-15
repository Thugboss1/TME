// 
// Decompiled by Procyon v0.6.0
// 

package appeng.util.iterators;

import net.minecraft.item.ItemStack;
import appeng.util.inv.ItemSlot;
import java.util.Iterator;

public class StackToSlotIterator implements Iterator<ItemSlot>
{
    private final ItemSlot iss;
    private final Iterator<ItemStack> is;
    private int x;
    
    public StackToSlotIterator(final Iterator<ItemStack> is) {
        this.iss = new ItemSlot();
        this.x = 0;
        this.is = is;
    }
    
    @Override
    public boolean hasNext() {
        return this.is.hasNext();
    }
    
    @Override
    public ItemSlot next() {
        this.iss.setSlot(this.x);
        ++this.x;
        this.iss.setItemStack(this.is.next());
        return this.iss;
    }
    
    @Override
    public void remove() {
    }
}
