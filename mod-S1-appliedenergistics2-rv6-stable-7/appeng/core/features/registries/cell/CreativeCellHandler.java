// 
// Decompiled by Procyon v0.6.0
// 

package appeng.core.features.registries.cell;

import appeng.me.storage.CreativeCellInventory;
import appeng.api.storage.channels.IItemStorageChannel;
import appeng.api.AEApi;
import appeng.api.storage.ICellInventoryHandler;
import appeng.api.storage.IStorageChannel;
import appeng.api.storage.ISaveProvider;
import appeng.items.storage.ItemCreativeStorageCell;
import net.minecraft.item.ItemStack;
import appeng.api.storage.ICellHandler;

public final class CreativeCellHandler implements ICellHandler
{
    @Override
    public boolean isCell(final ItemStack is) {
        return !is.func_190926_b() && is.func_77973_b() instanceof ItemCreativeStorageCell;
    }
    
    @Override
    public ICellInventoryHandler getCellInventory(final ItemStack is, final ISaveProvider container, final IStorageChannel channel) {
        if (channel == AEApi.instance().storage().getStorageChannel(IItemStorageChannel.class) && !is.func_190926_b() && is.func_77973_b() instanceof ItemCreativeStorageCell) {
            return CreativeCellInventory.getCell(is);
        }
        return null;
    }
    
    @Override
    public int getStatusForCell(final ItemStack is, final ICellInventoryHandler handler) {
        return 2;
    }
    
    @Override
    public double cellIdleDrain(final ItemStack is, final ICellInventoryHandler handler) {
        return 0.0;
    }
}
