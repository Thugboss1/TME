// 
// Decompiled by Procyon v0.6.0
// 

package appeng.me.storage;

import appeng.api.config.AccessRestriction;
import appeng.api.storage.data.IAEStack;
import appeng.api.networking.security.IActionSource;
import appeng.api.config.Actionable;
import appeng.api.storage.IStorageChannel;
import appeng.api.storage.IMEInventory;
import appeng.api.storage.ICellInventoryHandler;
import java.util.Iterator;
import appeng.util.item.AEItemStack;
import appeng.items.contents.CellConfig;
import appeng.api.AEApi;
import appeng.api.storage.channels.IItemStorageChannel;
import net.minecraft.item.ItemStack;
import appeng.api.storage.data.IItemList;
import appeng.api.storage.data.IAEItemStack;
import appeng.api.storage.IMEInventoryHandler;

public class CreativeCellInventory implements IMEInventoryHandler<IAEItemStack>
{
    private final IItemList<IAEItemStack> itemListCache;
    
    protected CreativeCellInventory(final ItemStack o) {
        this.itemListCache = AEApi.instance().storage().getStorageChannel(IItemStorageChannel.class).createList();
        final CellConfig cc = new CellConfig(o);
        for (final ItemStack is : cc) {
            if (!is.func_190926_b()) {
                final IAEItemStack i = AEItemStack.fromItemStack(is);
                i.setStackSize(2147483647L);
                this.itemListCache.add(i);
            }
        }
    }
    
    public static ICellInventoryHandler getCell(final ItemStack o) {
        return new BasicCellInventoryHandler(new CreativeCellInventory(o), AEApi.instance().storage().getStorageChannel(IItemStorageChannel.class));
    }
    
    @Override
    public IAEItemStack injectItems(final IAEItemStack input, final Actionable mode, final IActionSource src) {
        final IAEItemStack local = this.itemListCache.findPrecise(input);
        if (local == null) {
            return input;
        }
        return null;
    }
    
    @Override
    public IAEItemStack extractItems(final IAEItemStack request, final Actionable mode, final IActionSource src) {
        final IAEItemStack local = this.itemListCache.findPrecise(request);
        if (local == null) {
            return null;
        }
        return request.copy();
    }
    
    @Override
    public IItemList<IAEItemStack> getAvailableItems(final IItemList out) {
        for (final IAEItemStack ais : this.itemListCache) {
            out.add(ais);
        }
        return out;
    }
    
    @Override
    public IStorageChannel getChannel() {
        return AEApi.instance().storage().getStorageChannel(IItemStorageChannel.class);
    }
    
    @Override
    public AccessRestriction getAccess() {
        return AccessRestriction.READ_WRITE;
    }
    
    @Override
    public boolean isPrioritized(final IAEItemStack input) {
        return this.itemListCache.findPrecise(input) != null;
    }
    
    @Override
    public boolean canAccept(final IAEItemStack input) {
        return this.itemListCache.findPrecise(input) != null;
    }
    
    @Override
    public int getPriority() {
        return 0;
    }
    
    @Override
    public int getSlot() {
        return 0;
    }
    
    @Override
    public boolean validForPass(final int i) {
        return true;
    }
}
