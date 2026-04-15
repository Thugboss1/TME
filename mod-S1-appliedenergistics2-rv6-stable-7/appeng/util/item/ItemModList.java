// 
// Decompiled by Procyon v0.6.0
// 

package appeng.util.item;

import appeng.api.storage.data.IAEStack;
import java.util.Collection;
import appeng.api.config.FuzzyMode;
import appeng.api.AEApi;
import appeng.api.storage.channels.IItemStorageChannel;
import appeng.api.storage.data.IAEItemStack;
import appeng.api.storage.data.IItemContainer;

public class ItemModList implements IItemContainer<IAEItemStack>
{
    private final IItemContainer<IAEItemStack> backingStore;
    private final IItemContainer<IAEItemStack> overrides;
    
    public ItemModList(final IItemContainer<IAEItemStack> backend) {
        this.overrides = AEApi.instance().storage().getStorageChannel(IItemStorageChannel.class).createList();
        this.backingStore = backend;
    }
    
    @Override
    public void add(final IAEItemStack option) {
        IAEItemStack over = this.overrides.findPrecise(option);
        if (over == null) {
            over = this.backingStore.findPrecise(option);
            if (over == null) {
                this.overrides.add(option);
            }
            else {
                option.add(over);
                this.overrides.add(option);
            }
        }
        else {
            this.overrides.add(option);
        }
    }
    
    @Override
    public IAEItemStack findPrecise(final IAEItemStack i) {
        final IAEItemStack over = this.overrides.findPrecise(i);
        if (over == null) {
            return this.backingStore.findPrecise(i);
        }
        return over;
    }
    
    @Override
    public Collection<IAEItemStack> findFuzzy(final IAEItemStack input, final FuzzyMode fuzzy) {
        return this.overrides.findFuzzy(input, fuzzy);
    }
    
    @Override
    public boolean isEmpty() {
        return this.overrides.isEmpty() && this.backingStore.isEmpty();
    }
}
