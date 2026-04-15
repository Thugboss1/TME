// 
// Decompiled by Procyon v0.6.0
// 

package appeng.api.implementations.items;

import appeng.api.storage.IStorageChannel;
import javax.annotation.Nonnull;
import net.minecraft.item.ItemStack;
import appeng.api.storage.ICellWorkbenchItem;
import appeng.api.storage.data.IAEStack;

public interface IStorageCell<T extends IAEStack<T>> extends ICellWorkbenchItem
{
    int getBytes(@Nonnull final ItemStack p0);
    
    int getBytesPerType(@Nonnull final ItemStack p0);
    
    int getTotalTypes(@Nonnull final ItemStack p0);
    
    boolean isBlackListed(@Nonnull final ItemStack p0, @Nonnull final T p1);
    
    boolean storableInStorageCell();
    
    boolean isStorageCell(@Nonnull final ItemStack p0);
    
    double getIdleDrain();
    
    @Nonnull
    IStorageChannel<T> getChannel();
}
