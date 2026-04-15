// 
// Decompiled by Procyon v0.6.0
// 

package appeng.api.storage;

import net.minecraftforge.items.IItemHandler;
import appeng.api.config.FuzzyMode;
import net.minecraft.item.ItemStack;
import appeng.api.storage.data.IAEStack;

public interface ICellInventory<T extends IAEStack<T>> extends IMEInventory<T>
{
    ItemStack getItemStack();
    
    double getIdleDrain();
    
    FuzzyMode getFuzzyMode();
    
    IItemHandler getConfigInventory();
    
    IItemHandler getUpgradesInventory();
    
    int getBytesPerType();
    
    boolean canHoldNewItem();
    
    long getTotalBytes();
    
    long getFreeBytes();
    
    long getUsedBytes();
    
    long getTotalItemTypes();
    
    long getStoredItemCount();
    
    long getStoredItemTypes();
    
    long getRemainingItemTypes();
    
    long getRemainingItemCount();
    
    int getUnusedItemCount();
    
    int getStatusForCell();
    
    void persist();
}
