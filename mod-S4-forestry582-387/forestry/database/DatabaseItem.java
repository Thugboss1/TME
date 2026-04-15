// 
// Decompiled by Procyon v0.6.0
// 

package forestry.database;

import net.minecraft.item.ItemStack;

public class DatabaseItem
{
    public final ItemStack itemStack;
    public final int invIndex;
    
    public DatabaseItem(final ItemStack itemStack, final int invIndex) {
        this.itemStack = itemStack;
        this.invIndex = invIndex;
    }
    
    @Override
    public boolean equals(final Object obj) {
        if (!(obj instanceof DatabaseItem)) {
            return false;
        }
        final DatabaseItem other = (DatabaseItem)obj;
        return other.invIndex == this.invIndex && other.itemStack.func_190926_b() == this.itemStack.func_190926_b();
    }
}
