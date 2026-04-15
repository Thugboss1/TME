// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.inventory;

import net.minecraft.item.ItemStack;

public interface IInvSlot
{
    boolean canPutStackInSlot(final ItemStack p0);
    
    boolean canTakeStackFromSlot(final ItemStack p0);
    
    ItemStack decreaseStackInSlot();
    
    ItemStack getStackInSlot();
    
    int getIndex();
}
