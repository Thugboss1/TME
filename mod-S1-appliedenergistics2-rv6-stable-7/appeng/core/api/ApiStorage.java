// 
// Decompiled by Procyon v0.6.0
// 

package appeng.core.api;

import net.minecraftforge.fluids.FluidUtil;
import appeng.fluids.items.FluidDummyItem;
import appeng.fluids.util.AEFluidStack;
import net.minecraftforge.fluids.FluidStack;
import appeng.fluids.util.FluidList;
import appeng.api.storage.data.IAEFluidStack;
import java.io.IOException;
import io.netty.buffer.ByteBuf;
import appeng.util.item.AEItemStack;
import appeng.util.item.ItemList;
import appeng.api.storage.data.IAEItemStack;
import appeng.api.storage.data.IItemList;
import net.minecraft.item.ItemStack;
import appeng.api.networking.storage.IStorageGrid;
import appeng.util.Platform;
import appeng.api.config.Actionable;
import appeng.api.networking.security.IActionSource;
import appeng.api.storage.IMEInventory;
import appeng.api.networking.energy.IEnergySource;
import appeng.crafting.CraftingLink;
import appeng.api.networking.crafting.ICraftingLink;
import appeng.api.networking.crafting.ICraftingRequester;
import net.minecraft.nbt.NBTTagCompound;
import java.util.Collections;
import java.util.Collection;
import com.google.common.base.Preconditions;
import appeng.api.storage.data.IAEStack;
import appeng.api.storage.channels.IFluidStorageChannel;
import appeng.api.storage.channels.IItemStorageChannel;
import com.google.common.collect.MutableClassToInstanceMap;
import appeng.api.storage.IStorageChannel;
import com.google.common.collect.ClassToInstanceMap;
import appeng.api.storage.IStorageHelper;

public class ApiStorage implements IStorageHelper
{
    private final ClassToInstanceMap<IStorageChannel<?>> channels;
    
    public ApiStorage() {
        this.channels = (ClassToInstanceMap<IStorageChannel<?>>)MutableClassToInstanceMap.create();
        this.registerStorageChannel((Class<ItemStorageChannel>)IItemStorageChannel.class, new ItemStorageChannel());
        this.registerStorageChannel((Class<FluidStorageChannel>)IFluidStorageChannel.class, new FluidStorageChannel());
    }
    
    @Override
    public <T extends IAEStack<T>, C extends IStorageChannel<T>> void registerStorageChannel(final Class<C> channel, final C factory) {
        Preconditions.checkNotNull((Object)channel);
        Preconditions.checkNotNull((Object)factory);
        Preconditions.checkArgument(channel.isInstance(factory));
        Preconditions.checkArgument(!this.channels.containsKey((Object)channel));
        this.channels.putInstance((Class)channel, (Object)factory);
    }
    
    @Override
    public <T extends IAEStack<T>, C extends IStorageChannel<T>> C getStorageChannel(final Class<C> channel) {
        Preconditions.checkNotNull((Object)channel);
        final C type = (C)this.channels.getInstance((Class)channel);
        Preconditions.checkNotNull((Object)type);
        return type;
    }
    
    @Override
    public Collection<IStorageChannel<? extends IAEStack<?>>> storageChannels() {
        return Collections.unmodifiableCollection((Collection<? extends IStorageChannel<? extends IAEStack<?>>>)this.channels.values());
    }
    
    @Override
    public ICraftingLink loadCraftingLink(final NBTTagCompound data, final ICraftingRequester req) {
        Preconditions.checkNotNull((Object)data);
        Preconditions.checkNotNull((Object)req);
        return new CraftingLink(data, req);
    }
    
    @Override
    public <T extends IAEStack<T>> T poweredInsert(final IEnergySource energy, final IMEInventory<T> inv, final T input, final IActionSource src, final Actionable mode) {
        return Platform.poweredInsert(energy, inv, input, src, mode);
    }
    
    @Override
    public <T extends IAEStack<T>> T poweredExtraction(final IEnergySource energy, final IMEInventory<T> inv, final T request, final IActionSource src, final Actionable mode) {
        return Platform.poweredExtraction(energy, inv, request, src, mode);
    }
    
    @Override
    public void postChanges(final IStorageGrid gs, final ItemStack removedCell, final ItemStack addedCell, final IActionSource src) {
        Preconditions.checkNotNull((Object)gs);
        Preconditions.checkNotNull((Object)removedCell);
        Preconditions.checkNotNull((Object)addedCell);
        Preconditions.checkNotNull((Object)src);
        Platform.postChanges(gs, removedCell, addedCell, src);
    }
    
    private static final class ItemStorageChannel implements IItemStorageChannel
    {
        @Override
        public IItemList<IAEItemStack> createList() {
            return new ItemList();
        }
        
        @Override
        public IAEItemStack createStack(final Object input) {
            Preconditions.checkNotNull(input);
            if (input instanceof ItemStack) {
                return AEItemStack.fromItemStack((ItemStack)input);
            }
            return null;
        }
        
        @Override
        public IAEItemStack createFromNBT(final NBTTagCompound nbt) {
            Preconditions.checkNotNull((Object)nbt);
            return AEItemStack.fromNBT(nbt);
        }
        
        @Override
        public IAEItemStack readFromPacket(final ByteBuf input) throws IOException {
            Preconditions.checkNotNull((Object)input);
            return AEItemStack.fromPacket(input);
        }
    }
    
    private static final class FluidStorageChannel implements IFluidStorageChannel
    {
        @Override
        public int transferFactor() {
            return 125;
        }
        
        @Override
        public int getUnitsPerByte() {
            return 8000;
        }
        
        @Override
        public IItemList<IAEFluidStack> createList() {
            return new FluidList();
        }
        
        @Override
        public IAEFluidStack createStack(final Object input) {
            Preconditions.checkNotNull(input);
            if (input instanceof FluidStack) {
                return AEFluidStack.fromFluidStack((FluidStack)input);
            }
            if (!(input instanceof ItemStack)) {
                return null;
            }
            final ItemStack is = (ItemStack)input;
            if (is.func_77973_b() instanceof FluidDummyItem) {
                return AEFluidStack.fromFluidStack(((FluidDummyItem)is.func_77973_b()).getFluidStack(is));
            }
            return AEFluidStack.fromFluidStack(FluidUtil.getFluidContained(is));
        }
        
        @Override
        public IAEFluidStack readFromPacket(final ByteBuf input) throws IOException {
            Preconditions.checkNotNull((Object)input);
            return AEFluidStack.fromPacket(input);
        }
        
        @Override
        public IAEFluidStack createFromNBT(final NBTTagCompound nbt) {
            Preconditions.checkNotNull((Object)nbt);
            return AEFluidStack.fromNBT(nbt);
        }
    }
}
