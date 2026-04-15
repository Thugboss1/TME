// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.api.ward.tile;

import net.minecraftforge.items.IItemHandler;
import javax.annotation.Nonnull;
import net.minecraft.item.ItemStack;

public interface IWardedInventory
{
    @Nonnull
    ItemStack extractItem(final int p0, final int p1, final boolean p2);
    
    int getSlotLimit(final int p0);
    
    int getSlots();
    
    @Nonnull
    ItemStack getStackInSlot(final int p0);
    
    @Nonnull
    ItemStack insertItem(final int p0, final ItemStack p1, final boolean p2);
    
    IItemHandler getItemHandler();
}
