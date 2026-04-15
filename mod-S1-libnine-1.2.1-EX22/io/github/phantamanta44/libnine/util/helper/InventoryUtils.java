// 
// Decompiled by Procyon v0.6.0
// 

package io.github.phantamanta44.libnine.util.helper;

import java.util.Iterator;
import java.util.ArrayList;
import java.util.List;
import java.util.Arrays;
import net.minecraftforge.items.IItemHandlerModifiable;
import java.util.function.Consumer;
import io.github.phantamanta44.libnine.util.collection.Accrue;
import java.util.stream.StreamSupport;
import java.util.function.Function;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.common.capabilities.ICapabilityProvider;
import net.minecraftforge.items.CapabilityItemHandler;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.EntityLivingBase;
import net.minecraftforge.items.IItemHandler;
import java.util.function.IntFunction;
import java.util.stream.IntStream;
import net.minecraft.item.ItemStack;
import java.util.stream.Stream;
import net.minecraft.inventory.IInventory;

public class InventoryUtils
{
    public static Stream<ItemStack> stream(final IInventory inv) {
        return IntStream.range(0, inv.func_70302_i_()).mapToObj((IntFunction<? extends ItemStack>)inv::func_70301_a);
    }
    
    public static Stream<ItemStack> stream(final IItemHandler inv) {
        return IntStream.range(0, inv.getSlots()).mapToObj((IntFunction<? extends ItemStack>)inv::getStackInSlot);
    }
    
    public static Stream<ItemStack> streamInventory(final EntityLivingBase entity) {
        if (entity instanceof EntityPlayer) {
            return stream((IInventory)((EntityPlayer)entity).field_71071_by);
        }
        return OptUtils.capability((ICapabilityProvider)entity, (net.minecraftforge.common.capabilities.Capability<Object>)CapabilityItemHandler.ITEM_HANDLER_CAPABILITY).map((Function<? super Object, ? extends Stream<ItemStack>>)InventoryUtils::stream).orElseGet(() -> StreamSupport.stream(entity.func_184209_aF().spliterator(), false));
    }
    
    public static void accrue(final Accrue<ItemStack> accum, final IItemHandler... invs) {
        for (final IItemHandler inv : invs) {
            stream(inv).forEach(accum);
        }
    }
    
    public static IItemHandlerModifiable restrict(final IItemHandlerModifiable delegate, final boolean allowInsert, final boolean allowExtract) {
        return (IItemHandlerModifiable)new RestrictedItemHandler(delegate, allowInsert, allowExtract);
    }
    
    @Deprecated
    public static IItemHandlerModifiable insertOnly(final IItemHandlerModifiable delegate) {
        return restrict(delegate, true, false);
    }
    
    @Deprecated
    public static IItemHandlerModifiable extractOnly(final IItemHandlerModifiable delegate) {
        return restrict(delegate, false, true);
    }
    
    public static IItemHandler join(final IItemHandler... handlers) {
        return join(Arrays.asList(handlers));
    }
    
    public static IItemHandler join(final List<? extends IItemHandler> handlers) {
        return (IItemHandler)new AppendingItemHandler(handlers);
    }
    
    private static class RestrictedItemHandler implements IItemHandlerModifiable
    {
        private final IItemHandlerModifiable delegate;
        private final boolean allowInsert;
        private final boolean allowExtract;
        
        private RestrictedItemHandler(final IItemHandlerModifiable delegate, final boolean allowInsert, final boolean allowExtract) {
            this.delegate = delegate;
            this.allowInsert = allowInsert;
            this.allowExtract = allowExtract;
        }
        
        public int getSlots() {
            return this.delegate.getSlots();
        }
        
        public ItemStack getStackInSlot(final int slot) {
            return this.delegate.getStackInSlot(slot);
        }
        
        public void setStackInSlot(final int slot, final ItemStack stack) {
            this.delegate.setStackInSlot(slot, stack);
        }
        
        public ItemStack insertItem(final int slot, final ItemStack stack, final boolean simulate) {
            return this.allowInsert ? this.delegate.insertItem(slot, stack, simulate) : stack;
        }
        
        public ItemStack extractItem(final int slot, final int amount, final boolean simulate) {
            return this.allowExtract ? this.delegate.extractItem(slot, amount, simulate) : ItemStack.field_190927_a;
        }
        
        public int getSlotLimit(final int slot) {
            return this.delegate.getSlotLimit(slot);
        }
        
        public boolean isItemValid(final int slot, final ItemStack stack) {
            return this.delegate.isItemValid(slot, stack);
        }
    }
    
    private static class AppendingItemHandler implements IItemHandler
    {
        private final List<DelegateSlot> slots;
        
        public AppendingItemHandler(final List<? extends IItemHandler> delegates) {
            this.slots = new ArrayList<DelegateSlot>();
            for (final IItemHandler delegate : delegates) {
                for (int i = 0; i < delegate.getSlots(); ++i) {
                    this.slots.add(new DelegateSlot(delegate, i));
                }
            }
        }
        
        public int getSlots() {
            return this.slots.size();
        }
        
        public ItemStack getStackInSlot(final int slot) {
            return this.slots.get(slot).getStackInSlot();
        }
        
        public ItemStack insertItem(final int slot, final ItemStack stack, final boolean simulate) {
            return this.slots.get(slot).insertItem(stack, simulate);
        }
        
        public ItemStack extractItem(final int slot, final int amount, final boolean simulate) {
            return this.slots.get(slot).extractItem(amount, simulate);
        }
        
        public int getSlotLimit(final int slot) {
            return this.slots.get(slot).getSlotLimit();
        }
        
        public boolean isItemValid(final int slot, final ItemStack stack) {
            return this.slots.get(slot).isItemValid(stack);
        }
        
        private static class DelegateSlot
        {
            private final IItemHandler delegate;
            private final int slotIndex;
            
            public DelegateSlot(final IItemHandler delegate, final int slotIndex) {
                this.delegate = delegate;
                this.slotIndex = slotIndex;
            }
            
            public ItemStack getStackInSlot() {
                return this.delegate.getStackInSlot(this.slotIndex);
            }
            
            public ItemStack insertItem(final ItemStack stack, final boolean simulate) {
                return this.delegate.insertItem(this.slotIndex, stack, simulate);
            }
            
            public ItemStack extractItem(final int amount, final boolean simulate) {
                return this.delegate.extractItem(this.slotIndex, amount, simulate);
            }
            
            public int getSlotLimit() {
                return this.delegate.getSlotLimit(this.slotIndex);
            }
            
            public boolean isItemValid(final ItemStack stack) {
                return this.delegate.isItemValid(this.slotIndex, stack);
            }
        }
    }
}
