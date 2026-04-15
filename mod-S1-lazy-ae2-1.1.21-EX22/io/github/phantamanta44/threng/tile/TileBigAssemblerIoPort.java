// 
// Decompiled by Procyon v0.6.0
// 

package io.github.phantamanta44.threng.tile;

import net.minecraft.item.ItemStack;
import io.github.phantamanta44.threng.tile.base.IBigAssemblerUnit;
import io.github.phantamanta44.libnine.component.multiblock.MultiBlockCore;
import net.minecraftforge.items.wrapper.EmptyHandler;
import io.github.phantamanta44.threng.util.ConjoinedItemHandler;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.function.Function;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraftforge.items.IItemHandler;
import net.minecraftforge.items.CapabilityItemHandler;
import io.github.phantamanta44.libnine.capability.provider.CapabilityBroker;
import net.minecraftforge.common.capabilities.ICapabilityProvider;
import io.github.phantamanta44.libnine.tile.RegisterTile;

@RegisterTile("threng")
public class TileBigAssemblerIoPort extends TileBigAssemblerPart
{
    private final BigAssemblerIoHandler ioHandler;
    
    public TileBigAssemblerIoPort() {
        this.ioHandler = new BigAssemblerIoHandler();
        this.multiBlock.onConnectionStatusChange(this.ioHandler::invalidateCache);
    }
    
    protected ICapabilityProvider initCapabilities() {
        return (ICapabilityProvider)new CapabilityBroker().with(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY, (Object)this.ioHandler);
    }
    
    private class BigAssemblerIoHandler implements IItemHandler
    {
        @Nullable
        private IItemHandler cachedItemHandler;
        
        private BigAssemblerIoHandler() {
            this.cachedItemHandler = null;
        }
        
        void invalidateCache() {
            this.cachedItemHandler = null;
        }
        
        private IItemHandler getItemHandler() {
            if (this.cachedItemHandler == null) {
                final MultiBlockCore<IBigAssemblerUnit> core = (MultiBlockCore<IBigAssemblerUnit>)TileBigAssemblerIoPort.this.multiBlock.getCore();
                if (core != null) {
                    this.cachedItemHandler = (IItemHandler)new ConjoinedItemHandler((List<IItemHandler>)((TileBigAssemblerCore)core.getUnit()).getPatternStores().stream().map((Function<? super Object, ?>)TileBigAssemblerPatternStore::getPatternInventory).collect((Collector<? super Object, ?, List<? super Object>>)Collectors.toList()));
                }
                else {
                    this.cachedItemHandler = (IItemHandler)new EmptyHandler();
                }
            }
            return this.cachedItemHandler;
        }
        
        public int getSlots() {
            return this.getItemHandler().getSlots();
        }
        
        public ItemStack getStackInSlot(final int slot) {
            return this.getItemHandler().getStackInSlot(slot);
        }
        
        public ItemStack insertItem(final int slot, final ItemStack stack, final boolean simulate) {
            return this.getItemHandler().insertItem(slot, stack, simulate);
        }
        
        public ItemStack extractItem(final int slot, final int amount, final boolean simulate) {
            return this.getItemHandler().extractItem(slot, amount, simulate);
        }
        
        public int getSlotLimit(final int slot) {
            return this.getItemHandler().getSlotLimit(slot);
        }
        
        public boolean isItemValid(final int slot, final ItemStack stack) {
            return this.getItemHandler().isItemValid(slot, stack);
        }
    }
}
