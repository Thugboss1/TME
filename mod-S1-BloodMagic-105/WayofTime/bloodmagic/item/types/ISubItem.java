// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.item.types;

import net.minecraft.item.ItemStack;
import javax.annotation.Nonnull;

public interface ISubItem
{
    @Nonnull
    String getInternalName();
    
    @Nonnull
    default ItemStack getStack() {
        return this.getStack(1);
    }
    
    @Nonnull
    ItemStack getStack(final int p0);
}
