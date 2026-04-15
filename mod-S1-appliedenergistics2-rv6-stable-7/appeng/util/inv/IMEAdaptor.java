// 
// Decompiled by Procyon v0.6.0
// 

package appeng.util.inv;

import com.google.common.collect.UnmodifiableIterator;
import java.util.Collection;
import com.google.common.collect.ImmutableList;
import appeng.api.config.FuzzyMode;
import appeng.util.item.AEItemStack;
import appeng.api.config.Actionable;
import net.minecraft.item.ItemStack;
import appeng.api.AEApi;
import appeng.api.storage.channels.IItemStorageChannel;
import appeng.api.storage.data.IItemList;
import java.util.Iterator;
import appeng.api.networking.security.IActionSource;
import appeng.api.storage.data.IAEItemStack;
import appeng.api.storage.IMEInventory;
import appeng.util.InventoryAdaptor;

public class IMEAdaptor extends InventoryAdaptor
{
    private final IMEInventory<IAEItemStack> target;
    private final IActionSource src;
    private int maxSlots;
    
    public IMEAdaptor(final IMEInventory<IAEItemStack> input, final IActionSource src) {
        this.maxSlots = 0;
        this.target = input;
        this.src = src;
    }
    
    @Override
    public boolean hasSlots() {
        return true;
    }
    
    @Override
    public Iterator<ItemSlot> iterator() {
        return new IMEAdaptorIterator(this, this.getList());
    }
    
    private IItemList<IAEItemStack> getList() {
        return this.target.getAvailableItems(AEApi.instance().storage().getStorageChannel(IItemStorageChannel.class).createList());
    }
    
    @Override
    public ItemStack removeItems(final int amount, final ItemStack filter, final IInventoryDestination destination) {
        return this.doRemoveItems(amount, filter, destination, Actionable.MODULATE);
    }
    
    private ItemStack doRemoveItems(final int amount, final ItemStack filter, final IInventoryDestination destination, final Actionable type) {
        IAEItemStack req = null;
        if (filter.func_190926_b()) {
            final IItemList<IAEItemStack> list = this.getList();
            if (!list.isEmpty()) {
                req = list.getFirstItem();
            }
        }
        else {
            req = AEItemStack.fromItemStack(filter);
        }
        IAEItemStack out = null;
        if (req != null) {
            req.setStackSize(amount);
            out = this.target.extractItems(req, type, this.src);
        }
        if (out != null) {
            return out.createItemStack();
        }
        return ItemStack.field_190927_a;
    }
    
    @Override
    public ItemStack simulateRemove(final int amount, final ItemStack filter, final IInventoryDestination destination) {
        return this.doRemoveItems(amount, filter, destination, Actionable.SIMULATE);
    }
    
    @Override
    public ItemStack removeSimilarItems(final int amount, final ItemStack filter, final FuzzyMode fuzzyMode, final IInventoryDestination destination) {
        if (filter.func_190926_b()) {
            return this.doRemoveItems(amount, null, destination, Actionable.MODULATE);
        }
        return this.doRemoveItemsFuzzy(amount, filter, destination, Actionable.MODULATE, fuzzyMode);
    }
    
    private ItemStack doRemoveItemsFuzzy(final int amount, final ItemStack filter, final IInventoryDestination destination, final Actionable type, final FuzzyMode fuzzyMode) {
        final IAEItemStack reqFilter = AEItemStack.fromItemStack(filter);
        if (reqFilter == null) {
            return ItemStack.field_190927_a;
        }
        IAEItemStack out = null;
        for (final IAEItemStack req : ImmutableList.copyOf((Collection)this.getList().findFuzzy(reqFilter, fuzzyMode))) {
            if (req != null) {
                req.setStackSize(amount);
                out = this.target.extractItems(req, type, this.src);
                if (out != null) {
                    return out.createItemStack();
                }
                continue;
            }
        }
        return ItemStack.field_190927_a;
    }
    
    @Override
    public ItemStack simulateSimilarRemove(final int amount, final ItemStack filter, final FuzzyMode fuzzyMode, final IInventoryDestination destination) {
        if (filter.func_190926_b()) {
            return this.doRemoveItems(amount, ItemStack.field_190927_a, destination, Actionable.SIMULATE);
        }
        return this.doRemoveItemsFuzzy(amount, filter, destination, Actionable.SIMULATE, fuzzyMode);
    }
    
    @Override
    public ItemStack addItems(final ItemStack toBeAdded) {
        final IAEItemStack in = AEItemStack.fromItemStack(toBeAdded);
        if (in != null) {
            final IAEItemStack out = this.target.injectItems(in, Actionable.MODULATE, this.src);
            if (out != null) {
                return out.createItemStack();
            }
        }
        return ItemStack.field_190927_a;
    }
    
    @Override
    public ItemStack simulateAdd(final ItemStack toBeSimulated) {
        final IAEItemStack in = AEItemStack.fromItemStack(toBeSimulated);
        if (in != null) {
            final IAEItemStack out = this.target.injectItems(in, Actionable.SIMULATE, this.src);
            if (out != null) {
                return out.createItemStack();
            }
        }
        return ItemStack.field_190927_a;
    }
    
    @Override
    public boolean containsItems() {
        return !this.getList().isEmpty();
    }
    
    int getMaxSlots() {
        return this.maxSlots;
    }
    
    void setMaxSlots(final int maxSlots) {
        this.maxSlots = maxSlots;
    }
}
