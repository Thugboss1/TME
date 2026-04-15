// 
// Decompiled by Procyon v0.6.0
// 

package thaumicenergistics.integration.appeng.cell;

import thaumicenergistics.api.storage.IEssentiaStorageChannel;
import appeng.api.AEApi;
import appeng.api.storage.ICellInventoryHandler;
import appeng.api.storage.data.IAEStack;
import appeng.api.storage.IStorageChannel;
import appeng.api.storage.ISaveProvider;
import thaumicenergistics.item.ItemCreativeEssentiaCell;
import net.minecraft.item.ItemStack;
import appeng.api.storage.ICellHandler;

public class CreativeEssentiaCellHandler implements ICellHandler
{
    public boolean isCell(final ItemStack stack) {
        return !stack.func_190926_b() && stack.func_77973_b() instanceof ItemCreativeEssentiaCell;
    }
    
    public <T extends IAEStack<T>> ICellInventoryHandler<T> getCellInventory(final ItemStack stack, final ISaveProvider container, final IStorageChannel<T> channel) {
        return (ICellInventoryHandler<T>)((channel == this.getEssentiaStorageChannel()) ? CreativeEssentiaCellInventory.getCell(stack, container) : null);
    }
    
    public <T extends IAEStack<T>> int getStatusForCell(final ItemStack is, final ICellInventoryHandler<T> handler) {
        return 2;
    }
    
    public <T extends IAEStack<T>> double cellIdleDrain(final ItemStack is, final ICellInventoryHandler<T> handler) {
        return 0.0;
    }
    
    private IStorageChannel getEssentiaStorageChannel() {
        return AEApi.instance().storage().getStorageChannel((Class)IEssentiaStorageChannel.class);
    }
}
