// 
// Decompiled by Procyon v0.6.0
// 

package appeng.me.storage;

import appeng.api.networking.security.IActionSource;
import appeng.api.config.Actionable;
import appeng.api.storage.IMEInventory;
import appeng.api.storage.ICellInventoryHandler;
import appeng.api.implementations.tiles.IChestOrDrive;
import appeng.api.storage.ICellHandler;
import net.minecraft.item.ItemStack;
import appeng.api.storage.data.IAEStack;

public class DriveWatcher<T extends IAEStack<T>> extends MEInventoryHandler<T>
{
    private int oldStatus;
    private final ItemStack is;
    private final ICellHandler handler;
    private final IChestOrDrive cord;
    
    public DriveWatcher(final ICellInventoryHandler<T> i, final ItemStack is, final ICellHandler han, final IChestOrDrive cod) {
        super((IMEInventory<IAEStack<T>>)i, i.getChannel());
        this.oldStatus = 0;
        this.is = is;
        this.handler = han;
        this.cord = cod;
    }
    
    public int getStatus() {
        return this.handler.getStatusForCell(this.is, (ICellInventoryHandler<IAEStack>)(ICellInventoryHandler)this.getInternal());
    }
    
    @Override
    public T injectItems(final T input, final Actionable type, final IActionSource src) {
        final long size = input.getStackSize();
        final T a = super.injectItems(input, type, src);
        if (type == Actionable.MODULATE && (a == null || a.getStackSize() != size)) {
            final int newStatus = this.getStatus();
            if (newStatus != this.oldStatus) {
                this.cord.blinkCell(this.getSlot());
                this.oldStatus = newStatus;
            }
        }
        return a;
    }
    
    @Override
    public T extractItems(final T request, final Actionable type, final IActionSource src) {
        final T a = super.extractItems(request, type, src);
        if (type == Actionable.MODULATE && a != null) {
            final int newStatus = this.getStatus();
            if (newStatus != this.oldStatus) {
                this.cord.blinkCell(this.getSlot());
                this.oldStatus = newStatus;
            }
        }
        return a;
    }
}
