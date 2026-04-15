// 
// Decompiled by Procyon v0.6.0
// 

package appeng.api.storage;

import appeng.api.storage.data.IAEStack;
import javax.annotation.Nullable;
import net.minecraft.item.ItemStack;
import javax.annotation.Nonnull;

public interface ICellRegistry
{
    void addCellHandler(@Nonnull final ICellHandler p0);
    
    void addCellGuiHandler(@Nonnull final ICellGuiHandler p0);
    
    boolean isCellHandled(final ItemStack p0);
    
    @Nullable
    ICellHandler getHandler(final ItemStack p0);
    
    @Nullable
     <T extends IAEStack<T>> ICellGuiHandler getGuiHandler(final IStorageChannel<T> p0, final ItemStack p1);
    
    @Nullable
     <T extends IAEStack<T>> ICellInventoryHandler<T> getCellInventory(final ItemStack p0, final ISaveProvider p1, final IStorageChannel<T> p2);
}
