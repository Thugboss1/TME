// 
// Decompiled by Procyon v0.6.0
// 

package appeng.api.storage;

import appeng.api.storage.data.IAEStack;
import net.minecraft.item.ItemStack;

public interface ICellHandler
{
    boolean isCell(final ItemStack p0);
    
     <T extends IAEStack<T>> ICellInventoryHandler<T> getCellInventory(final ItemStack p0, final ISaveProvider p1, final IStorageChannel<T> p2);
    
    default <T extends IAEStack<T>> int getStatusForCell(final ItemStack is, final ICellInventoryHandler<T> handler) {
        if (handler.getCellInv() != null) {
            int val = handler.getCellInv().getStatusForCell();
            if (val == 1 && handler.isPreformatted()) {
                val = 2;
            }
            return val;
        }
        return 0;
    }
    
    default <T extends IAEStack<T>> double cellIdleDrain(final ItemStack is, final ICellInventoryHandler<T> handler) {
        if (handler.getCellInv() != null) {
            return handler.getCellInv().getIdleDrain();
        }
        return 1.0;
    }
}
