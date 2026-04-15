// 
// Decompiled by Procyon v0.6.0
// 

package appeng.core.features.registries.cell;

import appeng.api.storage.ICellInventory;
import appeng.api.storage.IMEInventory;
import appeng.me.storage.BasicCellInventoryHandler;
import appeng.api.storage.ICellInventoryHandler;
import appeng.api.storage.data.IAEStack;
import appeng.api.storage.IStorageChannel;
import appeng.api.storage.ISaveProvider;
import appeng.me.storage.BasicCellInventory;
import net.minecraft.item.ItemStack;
import appeng.api.storage.ICellHandler;

public class BasicCellHandler implements ICellHandler
{
    @Override
    public boolean isCell(final ItemStack is) {
        return BasicCellInventory.isCell(is);
    }
    
    @Override
    public <T extends IAEStack<T>> ICellInventoryHandler<T> getCellInventory(final ItemStack is, final ISaveProvider container, final IStorageChannel<T> channel) {
        final ICellInventory<T> inv = BasicCellInventory.createInventory(is, container);
        if (inv == null || inv.getChannel() != channel) {
            return null;
        }
        return new BasicCellInventoryHandler<T>(inv, channel);
    }
}
