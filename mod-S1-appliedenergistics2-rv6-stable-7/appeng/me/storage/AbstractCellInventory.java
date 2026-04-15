// 
// Decompiled by Procyon v0.6.0
// 

package appeng.me.storage;

import net.minecraftforge.items.IItemHandler;
import appeng.api.config.FuzzyMode;
import java.util.Iterator;
import net.minecraft.nbt.NBTBase;
import appeng.util.Platform;
import appeng.api.implementations.items.IStorageCell;
import net.minecraft.item.ItemStack;
import appeng.api.storage.data.IItemList;
import appeng.api.storage.ISaveProvider;
import net.minecraft.nbt.NBTTagCompound;
import appeng.api.storage.ICellInventory;
import appeng.api.storage.data.IAEStack;

public abstract class AbstractCellInventory<T extends IAEStack<T>> implements ICellInventory<T>
{
    private static final int MAX_ITEM_TYPES = 63;
    private static final String ITEM_TYPE_TAG = "it";
    private static final String ITEM_COUNT_TAG = "ic";
    private static final String ITEM_SLOT = "#";
    private static final String ITEM_SLOT_COUNT = "@";
    protected static final String ITEM_PRE_FORMATTED_COUNT = "PF";
    protected static final String ITEM_PRE_FORMATTED_SLOT = "PF#";
    protected static final String ITEM_PRE_FORMATTED_NAME = "PN";
    protected static final String ITEM_PRE_FORMATTED_FUZZY = "FP";
    private static final String[] ITEM_SLOT_KEYS;
    private static final String[] ITEM_SLOT_COUNT_KEYS;
    private final NBTTagCompound tagCompound;
    protected final ISaveProvider container;
    private int maxItemTypes;
    private short storedItems;
    private int storedItemCount;
    protected IItemList<T> cellItems;
    private final ItemStack i;
    protected final IStorageCell<T> cellType;
    protected final int itemsPerByte;
    private boolean isPersisted;
    
    protected AbstractCellInventory(final IStorageCell<T> cellType, final ItemStack o, final ISaveProvider container) {
        this.maxItemTypes = 63;
        this.storedItems = 0;
        this.storedItemCount = 0;
        this.isPersisted = true;
        this.i = o;
        this.cellType = cellType;
        this.itemsPerByte = this.cellType.getChannel().getUnitsPerByte();
        this.maxItemTypes = this.cellType.getTotalTypes(this.i);
        if (this.maxItemTypes > 63) {
            this.maxItemTypes = 63;
        }
        if (this.maxItemTypes < 1) {
            this.maxItemTypes = 1;
        }
        this.container = container;
        this.tagCompound = Platform.openNbtData(o);
        this.storedItems = this.tagCompound.func_74765_d("it");
        this.storedItemCount = this.tagCompound.func_74762_e("ic");
        this.cellItems = null;
    }
    
    protected IItemList<T> getCellItems() {
        if (this.cellItems == null) {
            this.cellItems = this.getChannel().createList();
            this.loadCellItems();
        }
        return this.cellItems;
    }
    
    @Override
    public void persist() {
        if (this.isPersisted) {
            return;
        }
        int itemCount = 0;
        int x = 0;
        for (final T v : this.cellItems) {
            itemCount += (int)v.getStackSize();
            final NBTTagCompound g = new NBTTagCompound();
            v.writeToNBT(g);
            this.tagCompound.func_74782_a(AbstractCellInventory.ITEM_SLOT_KEYS[x], (NBTBase)g);
            this.tagCompound.func_74768_a(AbstractCellInventory.ITEM_SLOT_COUNT_KEYS[x], (int)v.getStackSize());
            ++x;
        }
        final short oldStoredItems = this.storedItems;
        this.storedItems = (short)this.cellItems.size();
        if (this.cellItems.isEmpty()) {
            this.tagCompound.func_82580_o("it");
        }
        else {
            this.tagCompound.func_74777_a("it", this.storedItems);
        }
        this.storedItemCount = itemCount;
        if (itemCount == 0) {
            this.tagCompound.func_82580_o("ic");
        }
        else {
            this.tagCompound.func_74768_a("ic", itemCount);
        }
        while (x < oldStoredItems && x < this.maxItemTypes) {
            this.tagCompound.func_82580_o(AbstractCellInventory.ITEM_SLOT_KEYS[x]);
            this.tagCompound.func_82580_o(AbstractCellInventory.ITEM_SLOT_COUNT_KEYS[x]);
            ++x;
        }
        this.isPersisted = true;
    }
    
    protected void saveChanges() {
        this.storedItems = (short)this.cellItems.size();
        this.storedItemCount = 0;
        for (final T v : this.cellItems) {
            this.storedItemCount += (int)v.getStackSize();
        }
        this.isPersisted = false;
        if (this.container != null) {
            this.container.saveChanges(this);
        }
        else {
            this.persist();
        }
    }
    
    private void loadCellItems() {
        if (this.cellItems == null) {
            this.cellItems = this.getChannel().createList();
        }
        this.cellItems.resetStatus();
        final int types = (int)this.getStoredItemTypes();
        boolean needsUpdate = false;
        for (int slot = 0; slot < types; ++slot) {
            final NBTTagCompound compoundTag = this.tagCompound.func_74775_l(AbstractCellInventory.ITEM_SLOT_KEYS[slot]);
            final int stackSize = this.tagCompound.func_74762_e(AbstractCellInventory.ITEM_SLOT_COUNT_KEYS[slot]);
            needsUpdate |= !this.loadCellItem(compoundTag, stackSize);
        }
        if (needsUpdate) {
            this.saveChanges();
        }
    }
    
    protected abstract boolean loadCellItem(final NBTTagCompound p0, final int p1);
    
    @Override
    public IItemList<T> getAvailableItems(final IItemList<T> out) {
        for (final T item : this.getCellItems()) {
            out.add(item);
        }
        return out;
    }
    
    @Override
    public ItemStack getItemStack() {
        return this.i;
    }
    
    @Override
    public double getIdleDrain() {
        return this.cellType.getIdleDrain();
    }
    
    @Override
    public FuzzyMode getFuzzyMode() {
        return this.cellType.getFuzzyMode(this.i);
    }
    
    @Override
    public IItemHandler getConfigInventory() {
        return this.cellType.getConfigInventory(this.i);
    }
    
    @Override
    public IItemHandler getUpgradesInventory() {
        return this.cellType.getUpgradesInventory(this.i);
    }
    
    @Override
    public int getBytesPerType() {
        return this.cellType.getBytesPerType(this.i);
    }
    
    @Override
    public boolean canHoldNewItem() {
        final long bytesFree = this.getFreeBytes();
        return (bytesFree > this.getBytesPerType() || (bytesFree == this.getBytesPerType() && this.getUnusedItemCount() > 0)) && this.getRemainingItemTypes() > 0L;
    }
    
    @Override
    public long getTotalBytes() {
        return this.cellType.getBytes(this.i);
    }
    
    @Override
    public long getFreeBytes() {
        return this.getTotalBytes() - this.getUsedBytes();
    }
    
    @Override
    public long getTotalItemTypes() {
        return this.maxItemTypes;
    }
    
    @Override
    public long getStoredItemCount() {
        return this.storedItemCount;
    }
    
    @Override
    public long getStoredItemTypes() {
        return this.storedItems;
    }
    
    @Override
    public long getRemainingItemTypes() {
        final long basedOnStorage = this.getFreeBytes() / this.getBytesPerType();
        final long baseOnTotal = this.getTotalItemTypes() - this.getStoredItemTypes();
        return (basedOnStorage > baseOnTotal) ? baseOnTotal : basedOnStorage;
    }
    
    @Override
    public long getUsedBytes() {
        final long bytesForItemCount = (this.getStoredItemCount() + this.getUnusedItemCount()) / this.itemsPerByte;
        return this.getStoredItemTypes() * this.getBytesPerType() + bytesForItemCount;
    }
    
    @Override
    public long getRemainingItemCount() {
        final long remaining = this.getFreeBytes() * this.itemsPerByte + this.getUnusedItemCount();
        return (remaining > 0L) ? remaining : 0L;
    }
    
    @Override
    public int getUnusedItemCount() {
        final int div = (int)(this.getStoredItemCount() % 8L);
        if (div == 0) {
            return 0;
        }
        return this.itemsPerByte - div;
    }
    
    @Override
    public int getStatusForCell() {
        if (this.canHoldNewItem()) {
            return 1;
        }
        if (this.getRemainingItemCount() > 0L) {
            return 2;
        }
        return 3;
    }
    
    static {
        ITEM_SLOT_KEYS = new String[63];
        ITEM_SLOT_COUNT_KEYS = new String[63];
        for (int x = 0; x < 63; ++x) {
            AbstractCellInventory.ITEM_SLOT_KEYS[x] = "#" + x;
            AbstractCellInventory.ITEM_SLOT_COUNT_KEYS[x] = "@" + x;
        }
    }
}
