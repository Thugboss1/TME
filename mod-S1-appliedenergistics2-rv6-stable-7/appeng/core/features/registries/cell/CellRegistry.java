// 
// Decompiled by Procyon v0.6.0
// 

package appeng.core.features.registries.cell;

import appeng.api.storage.ICellInventoryHandler;
import appeng.api.storage.data.IAEStack;
import appeng.api.storage.IStorageChannel;
import appeng.api.storage.ISaveProvider;
import java.util.Iterator;
import net.minecraft.item.ItemStack;
import com.google.common.base.Verify;
import com.google.common.base.Preconditions;
import java.util.ArrayList;
import appeng.api.storage.ICellGuiHandler;
import appeng.api.storage.ICellHandler;
import java.util.List;
import appeng.api.storage.ICellRegistry;

public class CellRegistry implements ICellRegistry
{
    private final List<ICellHandler> handlers;
    private final List<ICellGuiHandler> guiHandlers;
    
    public CellRegistry() {
        this.handlers = new ArrayList<ICellHandler>();
        this.guiHandlers = new ArrayList<ICellGuiHandler>();
    }
    
    @Override
    public void addCellHandler(final ICellHandler handler) {
        Preconditions.checkNotNull((Object)handler, (Object)"Called before FMLInitializationEvent.");
        Preconditions.checkArgument(!this.handlers.contains(handler), (Object)"Tried to register the same handler instance twice.");
        this.handlers.add(handler);
        Verify.verify(this.handlers.get(0) instanceof BasicCellHandler);
    }
    
    @Override
    public boolean isCellHandled(final ItemStack is) {
        if (is.func_190926_b()) {
            return false;
        }
        for (final ICellHandler ch : this.handlers) {
            if (ch.isCell(is)) {
                return true;
            }
        }
        return false;
    }
    
    @Override
    public ICellHandler getHandler(final ItemStack is) {
        if (is.func_190926_b()) {
            return null;
        }
        for (final ICellHandler ch : this.handlers) {
            if (ch.isCell(is)) {
                return ch;
            }
        }
        return null;
    }
    
    @Override
    public <T extends IAEStack<T>> ICellInventoryHandler<T> getCellInventory(final ItemStack is, final ISaveProvider container, final IStorageChannel<T> chan) {
        if (is.func_190926_b()) {
            return null;
        }
        for (final ICellHandler ch : this.handlers) {
            if (ch.isCell(is)) {
                return ch.getCellInventory(is, container, chan);
            }
        }
        return null;
    }
    
    @Override
    public void addCellGuiHandler(final ICellGuiHandler handler) {
        this.guiHandlers.add(handler);
    }
    
    @Override
    public <T extends IAEStack<T>> ICellGuiHandler getGuiHandler(final IStorageChannel<T> channel, final ItemStack is) {
        ICellGuiHandler fallBack = null;
        for (final ICellGuiHandler ch : this.guiHandlers) {
            if (ch.isHandlerFor(channel)) {
                if (ch.isSpecializedFor(is)) {
                    return ch;
                }
                if (fallBack != null) {
                    continue;
                }
                fallBack = ch;
            }
        }
        return fallBack;
    }
}
