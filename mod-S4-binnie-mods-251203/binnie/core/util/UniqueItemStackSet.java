// 
// Decompiled by Procyon v0.6.0
// 

package binnie.core.util;

import net.minecraft.item.ItemStack;

public class UniqueItemStackSet extends ItemStackSet
{
    @Override
    public boolean add(final ItemStack e) {
        return !e.func_190926_b() && this.getExisting(e).func_190926_b() && this.itemStacks.add(e.func_77946_l());
    }
    
    @Override
    public boolean remove(final Object o) {
        if (this.contains(o)) {
            final ItemStack r = (ItemStack)o;
            final ItemStack existing = this.getExisting(r);
            this.itemStacks.remove(existing);
        }
        return false;
    }
}
