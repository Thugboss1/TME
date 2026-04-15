// 
// Decompiled by Procyon v0.6.0
// 

package appeng.me.storage;

import appeng.core.AEConfig;
import net.minecraft.nbt.NBTTagCompound;
import appeng.api.networking.security.IActionSource;
import appeng.api.config.Actionable;
import appeng.api.storage.data.IAEItemStack;
import appeng.util.item.AEStack;
import net.minecraft.item.Item;
import appeng.core.AELog;
import appeng.api.exceptions.AppEngException;
import appeng.api.storage.ICellInventory;
import appeng.api.storage.ISaveProvider;
import net.minecraft.item.ItemStack;
import appeng.api.implementations.items.IStorageCell;
import appeng.api.storage.IStorageChannel;
import appeng.api.storage.data.IAEStack;

public class BasicCellInventory<T extends IAEStack<T>> extends AbstractCellInventory<T>
{
    private final IStorageChannel<T> channel;
    
    private BasicCellInventory(final IStorageCell<T> cellType, final ItemStack o, final ISaveProvider container) {
        super(cellType, o, container);
        this.channel = cellType.getChannel();
    }
    
    public static <T extends IAEStack<T>> ICellInventory<T> createInventory(final ItemStack o, final ISaveProvider container) {
        try {
            if (o == null) {
                throw new AppEngException("ItemStack was used as a cell, but was not a cell!");
            }
            final Item type = o.func_77973_b();
            if (!(type instanceof IStorageCell)) {
                throw new AppEngException("ItemStack was used as a cell, but was not a cell!");
            }
            final IStorageCell<T> cellType = (IStorageCell<T>)type;
            if (!cellType.isStorageCell(o)) {
                throw new AppEngException("ItemStack was used as a cell, but was not a cell!");
            }
            return new BasicCellInventory<T>(cellType, o, container);
        }
        catch (final AppEngException e) {
            AELog.error(e);
            return null;
        }
    }
    
    public static <T extends AEStack<T>> boolean isCellOfType(final ItemStack input, final IStorageChannel<?> channel) {
        final IStorageCell<?> type = getStorageCell(input);
        return type != null && type.getChannel() == channel;
    }
    
    public static boolean isCell(final ItemStack input) {
        return getStorageCell(input) != null;
    }
    
    private boolean isStorageCell(final T input) {
        if (input instanceof IAEItemStack) {
            final IAEItemStack stack = (IAEItemStack)input;
            final IStorageCell<?> type = getStorageCell(stack.getDefinition());
            return type != null && !type.storableInStorageCell();
        }
        return false;
    }
    
    private static IStorageCell<?> getStorageCell(final ItemStack input) {
        if (input != null) {
            final Item type = input.func_77973_b();
            if (type instanceof IStorageCell) {
                return (IStorageCell)type;
            }
        }
        return null;
    }
    
    private static boolean isCellEmpty(final ICellInventory inv) {
        return inv == null || inv.getAvailableItems(inv.getChannel().createList()).isEmpty();
    }
    
    @Override
    public T injectItems(final T input, final Actionable mode, final IActionSource src) {
        if (input == null) {
            return null;
        }
        if (input.getStackSize() == 0L) {
            return null;
        }
        if (this.cellType.isBlackListed(this.getItemStack(), input)) {
            return input;
        }
        if (this.isStorageCell(input)) {
            final ICellInventory<?> meInventory = createInventory(((IAEItemStack)input).createItemStack(), null);
            if (!isCellEmpty(meInventory)) {
                return input;
            }
        }
        final T l = this.getCellItems().findPrecise(input);
        if (l == null) {
            if (this.canHoldNewItem()) {
                final int remainingItemCount = (int)this.getRemainingItemCount() - this.getBytesPerType() * this.itemsPerByte;
                if (remainingItemCount > 0) {
                    if (input.getStackSize() > remainingItemCount) {
                        final T toReturn = input.copy();
                        toReturn.setStackSize(input.getStackSize() - remainingItemCount);
                        if (mode == Actionable.MODULATE) {
                            final T toWrite = input.copy();
                            toWrite.setStackSize(remainingItemCount);
                            this.cellItems.add(toWrite);
                            this.saveChanges();
                        }
                        return toReturn;
                    }
                    if (mode == Actionable.MODULATE) {
                        this.cellItems.add(input);
                        this.saveChanges();
                    }
                    return null;
                }
            }
            return input;
        }
        final long remainingItemCount2 = this.getRemainingItemCount();
        if (remainingItemCount2 <= 0L) {
            return input;
        }
        if (input.getStackSize() > remainingItemCount2) {
            final T r = input.copy();
            r.setStackSize(r.getStackSize() - remainingItemCount2);
            if (mode == Actionable.MODULATE) {
                l.setStackSize(l.getStackSize() + remainingItemCount2);
                this.saveChanges();
            }
            return r;
        }
        if (mode == Actionable.MODULATE) {
            l.setStackSize(l.getStackSize() + input.getStackSize());
            this.saveChanges();
        }
        return null;
    }
    
    @Override
    public T extractItems(final T request, final Actionable mode, final IActionSource src) {
        if (request == null) {
            return null;
        }
        final long size = Math.min(2147483647L, request.getStackSize());
        T Results = null;
        final T l = this.getCellItems().findPrecise(request);
        if (l != null) {
            Results = l.copy();
            if (l.getStackSize() <= size) {
                Results.setStackSize(l.getStackSize());
                if (mode == Actionable.MODULATE) {
                    l.setStackSize(0L);
                    this.saveChanges();
                }
            }
            else {
                Results.setStackSize(size);
                if (mode == Actionable.MODULATE) {
                    l.setStackSize(l.getStackSize() - size);
                    this.saveChanges();
                }
            }
        }
        return Results;
    }
    
    @Override
    public IStorageChannel<T> getChannel() {
        return this.channel;
    }
    
    @Override
    protected boolean loadCellItem(final NBTTagCompound compoundTag, final int stackSize) {
        T t;
        try {
            t = this.getChannel().createFromNBT(compoundTag);
            if (t == null) {
                AELog.warn("Removing item " + compoundTag + " from storage cell because the associated item type couldn't be found.", new Object[0]);
                return false;
            }
        }
        catch (final Throwable ex) {
            if (AEConfig.instance().isRemoveCrashingItemsOnLoad()) {
                AELog.warn(ex, "Removing item " + compoundTag + " from storage cell because loading the ItemStack crashed.");
                return false;
            }
            throw ex;
        }
        t.setStackSize(stackSize);
        if (stackSize > 0) {
            this.cellItems.add(t);
        }
        return true;
    }
}
