// 
// Decompiled by Procyon v0.6.0
// 

package com.supermartijn642.trashcans;

import com.supermartijn642.trashcans.filter.LiquidTrashCanFilters;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraftforge.items.CapabilityItemHandler;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraft.init.Items;
import net.minecraftforge.energy.CapabilityEnergy;
import net.minecraftforge.fluids.capability.IFluidHandlerItem;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.fluids.capability.CapabilityFluidHandler;
import com.supermartijn642.trashcans.compat.Compatibility;
import javax.annotation.Nullable;
import net.minecraftforge.fluids.FluidStack;
import net.minecraftforge.fluids.capability.IFluidTankProperties;
import java.util.Iterator;
import javax.annotation.Nonnull;
import net.minecraftforge.items.IItemHandlerModifiable;
import com.supermartijn642.trashcans.filter.ItemFilter;
import net.minecraft.item.ItemStack;
import java.util.ArrayList;
import net.minecraftforge.energy.IEnergyStorage;
import net.minecraftforge.fluids.capability.IFluidHandler;
import net.minecraftforge.items.IItemHandler;
import net.minecraft.util.ITickable;
import com.supermartijn642.core.block.BaseTileEntity;

public class TrashCanTile extends BaseTileEntity implements ITickable
{
    public static final int DEFAULT_ENERGY_LIMIT = 10000;
    public static final int MAX_ENERGY_LIMIT = 10000000;
    public static final int MIN_ENERGY_LIMIT = 1;
    public final IItemHandler ITEM_HANDLER;
    public final IFluidHandler FLUID_HANDLER;
    public final IItemHandler LIQUID_ITEM_HANDLER;
    public final IEnergyStorage ENERGY_STORAGE;
    public final IItemHandler ENERGY_ITEM_HANDLER;
    public final boolean items;
    public final ArrayList<ItemStack> itemFilter;
    public boolean itemFilterWhitelist;
    public final boolean liquids;
    public final ArrayList<ItemFilter> liquidFilter;
    public boolean liquidFilterWhitelist;
    public ItemStack liquidItem;
    public final boolean energy;
    public int energyLimit;
    public boolean useEnergyLimit;
    public ItemStack energyItem;
    
    public TrashCanTile(final boolean items, final boolean liquids, final boolean energy) {
        this.ITEM_HANDLER = (IItemHandler)new IItemHandlerModifiable() {
            public void setStackInSlot(final int slot, @Nonnull final ItemStack stack) {
            }
            
            public int getSlots() {
                return 1;
            }
            
            @Nonnull
            public ItemStack getStackInSlot(final int slot) {
                return ItemStack.field_190927_a;
            }
            
            @Nonnull
            public ItemStack insertItem(final int slot, @Nonnull final ItemStack stack, final boolean simulate) {
                for (final ItemStack filter : TrashCanTile.this.itemFilter) {
                    if (!filter.func_190926_b() && ItemStack.func_179545_c(stack, filter)) {
                        return TrashCanTile.this.itemFilterWhitelist ? ItemStack.field_190927_a : stack;
                    }
                }
                return TrashCanTile.this.itemFilterWhitelist ? stack : ItemStack.field_190927_a;
            }
            
            @Nonnull
            public ItemStack extractItem(final int slot, final int amount, final boolean simulate) {
                return ItemStack.field_190927_a;
            }
            
            public int getSlotLimit(final int slot) {
                return Integer.MAX_VALUE;
            }
            
            public boolean isItemValid(final int slot, @Nonnull final ItemStack stack) {
                for (final ItemStack filter : TrashCanTile.this.itemFilter) {
                    if (!filter.func_190926_b() && ItemStack.func_179545_c(stack, filter)) {
                        return TrashCanTile.this.itemFilterWhitelist;
                    }
                }
                return !TrashCanTile.this.itemFilterWhitelist;
            }
        };
        this.FLUID_HANDLER = (IFluidHandler)new IFluidHandler() {
            public IFluidTankProperties[] getTankProperties() {
                return new IFluidTankProperties[] { (IFluidTankProperties)new IFluidTankProperties() {
                        @Nullable
                        public FluidStack getContents() {
                            return null;
                        }
                        
                        public int getCapacity() {
                            return Integer.MAX_VALUE;
                        }
                        
                        public boolean canFill() {
                            return true;
                        }
                        
                        public boolean canDrain() {
                            return false;
                        }
                        
                        public boolean canFillFluidType(final FluidStack fluidStack) {
                            return fluidStack == null || IFluidHandler.this.isFluidValid(0, fluidStack);
                        }
                        
                        public boolean canDrainFluidType(final FluidStack fluidStack) {
                            return false;
                        }
                    } };
            }
            
            public boolean isFluidValid(final int tank, @Nonnull final FluidStack stack) {
                if (stack == null) {
                    return false;
                }
                for (final ItemFilter filter : TrashCanTile.this.liquidFilter) {
                    if (filter != null && filter.matches(stack)) {
                        return TrashCanTile.this.liquidFilterWhitelist;
                    }
                }
                return !TrashCanTile.this.liquidFilterWhitelist;
            }
            
            public int fill(final FluidStack resource, final boolean doFill) {
                if (resource == null) {
                    return 0;
                }
                for (final ItemFilter filter : TrashCanTile.this.liquidFilter) {
                    if (filter != null && filter.matches(resource)) {
                        return TrashCanTile.this.liquidFilterWhitelist ? resource.amount : 0;
                    }
                }
                return TrashCanTile.this.liquidFilterWhitelist ? 0 : resource.amount;
            }
            
            @Nullable
            public FluidStack drain(final FluidStack resource, final boolean doDrain) {
                return null;
            }
            
            @Nullable
            public FluidStack drain(final int maxDrain, final boolean doDrain) {
                return null;
            }
        };
        this.LIQUID_ITEM_HANDLER = (IItemHandler)new IItemHandlerModifiable() {
            public void setStackInSlot(final int slot, @Nonnull final ItemStack stack) {
                TrashCanTile.this.liquidItem = stack;
            }
            
            public int getSlots() {
                return 1;
            }
            
            @Nonnull
            public ItemStack getStackInSlot(final int slot) {
                return TrashCanTile.this.liquidItem;
            }
            
            @Nonnull
            public ItemStack insertItem(final int slot, @Nonnull final ItemStack stack, final boolean simulate) {
                if (!this.isItemValid(slot, stack) || !TrashCanTile.this.liquidItem.func_190926_b() || stack.func_190926_b()) {
                    return stack;
                }
                if (!simulate) {
                    (TrashCanTile.this.liquidItem = stack.func_77946_l()).func_190920_e(1);
                    TrashCanTile.this.dataChanged();
                }
                final ItemStack stack2 = stack.func_77946_l();
                stack2.func_190918_g(1);
                return stack2;
            }
            
            @Nonnull
            public ItemStack extractItem(final int slot, final int amount, final boolean simulate) {
                if (amount <= 0 || TrashCanTile.this.liquidItem.func_190926_b()) {
                    return ItemStack.field_190927_a;
                }
                final ItemStack stack = TrashCanTile.this.liquidItem.func_77946_l();
                stack.func_190920_e(Math.min(amount, stack.func_190916_E()));
                if (!simulate) {
                    TrashCanTile.this.liquidItem.func_190918_g(amount);
                    TrashCanTile.this.dataChanged();
                }
                return stack;
            }
            
            public int getSlotLimit(final int slot) {
                return 1;
            }
            
            public boolean isItemValid(final int slot, @Nonnull final ItemStack stack) {
                boolean filtered = !TrashCanTile.this.liquidFilterWhitelist;
                for (final ItemFilter filter : TrashCanTile.this.liquidFilter) {
                    if (filter != null && filter.matches(stack)) {
                        filtered = TrashCanTile.this.liquidFilterWhitelist;
                        break;
                    }
                }
                if (!filtered) {
                    return false;
                }
                if (Compatibility.MEKANISM.doesItemHaveGasStored(stack)) {
                    return true;
                }
                if (!stack.hasCapability(CapabilityFluidHandler.FLUID_HANDLER_ITEM_CAPABILITY, (EnumFacing)null)) {
                    return false;
                }
                final IFluidHandlerItem handler = (IFluidHandlerItem)stack.getCapability(CapabilityFluidHandler.FLUID_HANDLER_ITEM_CAPABILITY, (EnumFacing)null);
                if (handler == null) {
                    return false;
                }
                final IFluidTankProperties[] properties = handler.getTankProperties();
                if (properties == null) {
                    return false;
                }
                for (final IFluidTankProperties property : properties) {
                    if (property != null && property.canDrain() && property.getContents() != null && property.getContents().amount > 0) {
                        return true;
                    }
                }
                return false;
            }
        };
        this.ENERGY_STORAGE = (IEnergyStorage)new IEnergyStorage() {
            public int receiveEnergy(final int maxReceive, final boolean simulate) {
                return TrashCanTile.this.useEnergyLimit ? Math.min(maxReceive, TrashCanTile.this.energyLimit) : maxReceive;
            }
            
            public int extractEnergy(final int maxExtract, final boolean simulate) {
                return 0;
            }
            
            public int getEnergyStored() {
                return 0;
            }
            
            public int getMaxEnergyStored() {
                return Integer.MAX_VALUE;
            }
            
            public boolean canExtract() {
                return false;
            }
            
            public boolean canReceive() {
                return true;
            }
        };
        this.ENERGY_ITEM_HANDLER = (IItemHandler)new IItemHandlerModifiable() {
            public void setStackInSlot(final int slot, @Nonnull final ItemStack stack) {
                TrashCanTile.this.energyItem = stack;
            }
            
            public int getSlots() {
                return 1;
            }
            
            @Nonnull
            public ItemStack getStackInSlot(final int slot) {
                return TrashCanTile.this.energyItem;
            }
            
            @Nonnull
            public ItemStack insertItem(final int slot, @Nonnull final ItemStack stack, final boolean simulate) {
                if (!this.isItemValid(slot, stack) || !TrashCanTile.this.energyItem.func_190926_b() || stack.func_190926_b()) {
                    return stack;
                }
                if (!simulate) {
                    (TrashCanTile.this.energyItem = stack.func_77946_l()).func_190920_e(1);
                    TrashCanTile.this.dataChanged();
                }
                final ItemStack stack2 = stack.func_77946_l();
                stack2.func_190918_g(1);
                return stack2;
            }
            
            @Nonnull
            public ItemStack extractItem(final int slot, final int amount, final boolean simulate) {
                if (amount <= 0 || TrashCanTile.this.energyItem.func_190926_b()) {
                    return ItemStack.field_190927_a;
                }
                final ItemStack stack = TrashCanTile.this.energyItem.func_77946_l();
                stack.func_190920_e(Math.min(amount, stack.func_190916_E()));
                if (!simulate) {
                    TrashCanTile.this.energyItem.func_190918_g(amount);
                    TrashCanTile.this.dataChanged();
                }
                return stack;
            }
            
            public int getSlotLimit(final int slot) {
                return 1;
            }
            
            public boolean isItemValid(final int slot, @Nonnull final ItemStack stack) {
                if (!stack.hasCapability(CapabilityEnergy.ENERGY, (EnumFacing)null)) {
                    return false;
                }
                final IEnergyStorage storage = (IEnergyStorage)stack.getCapability(CapabilityEnergy.ENERGY, (EnumFacing)null);
                return storage != null && storage.canExtract() && storage.getEnergyStored() > 0;
            }
        };
        this.itemFilter = new ArrayList<ItemStack>();
        this.itemFilterWhitelist = false;
        this.liquidFilter = new ArrayList<ItemFilter>();
        this.liquidFilterWhitelist = false;
        this.liquidItem = ItemStack.field_190927_a;
        this.energyLimit = 10000;
        this.useEnergyLimit = false;
        this.energyItem = ItemStack.field_190927_a;
        this.items = items;
        this.liquids = liquids;
        this.energy = energy;
        for (int i = 0; i < 9; ++i) {
            this.itemFilter.add(ItemStack.field_190927_a);
            this.liquidFilter.add(null);
        }
    }
    
    public void func_73660_a() {
        if (this.liquids && !this.liquidItem.func_190926_b() && this.liquidItem.func_77973_b() != Items.field_151133_ar) {
            if (this.liquidItem.hasCapability(CapabilityFluidHandler.FLUID_HANDLER_ITEM_CAPABILITY, (EnumFacing)null)) {
                final IFluidHandlerItem fluidHandler = (IFluidHandlerItem)this.liquidItem.getCapability(CapabilityFluidHandler.FLUID_HANDLER_ITEM_CAPABILITY, (EnumFacing)null);
                if (fluidHandler != null) {
                    final IFluidTankProperties[] properties = fluidHandler.getTankProperties();
                    if (properties != null) {
                        boolean changed = false;
                        for (final IFluidTankProperties property : properties) {
                            if (property.getContents() != null && property.canDrain() && property.getContents().amount > 0) {
                                fluidHandler.drain(property.getContents(), true);
                                changed = true;
                            }
                        }
                        if (changed) {
                            this.liquidItem = fluidHandler.getContainer();
                            this.dataChanged();
                        }
                    }
                }
            }
            if (Compatibility.MEKANISM.drainGasFromItem(this.liquidItem)) {
                this.dataChanged();
            }
        }
        if (this.energy && !this.energyItem.func_190926_b() && this.energyItem.hasCapability(CapabilityEnergy.ENERGY, (EnumFacing)null)) {
            final IEnergyStorage energyStorage = (IEnergyStorage)this.energyItem.getCapability(CapabilityEnergy.ENERGY, (EnumFacing)null);
            if (energyStorage != null && energyStorage.canExtract() && energyStorage.getEnergyStored() > 0) {
                energyStorage.extractEnergy(energyStorage.getEnergyStored(), false);
                this.dataChanged();
            }
        }
    }
    
    public boolean hasCapability(final Capability<?> cap, @Nullable final EnumFacing facing) {
        return (this.items && cap == CapabilityItemHandler.ITEM_HANDLER_CAPABILITY) || (this.liquids && (cap == CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY || (Compatibility.MEKANISM.isInstalled() && cap == Compatibility.MEKANISM.getGasHandlerCapability()))) || (this.energy && cap == CapabilityEnergy.ENERGY) || super.hasCapability((Capability)cap, facing);
    }
    
    @Nullable
    public <T> T getCapability(final Capability<T> cap, @Nullable final EnumFacing facing) {
        if (this.items && cap == CapabilityItemHandler.ITEM_HANDLER_CAPABILITY) {
            return (T)CapabilityItemHandler.ITEM_HANDLER_CAPABILITY.cast((Object)this.ITEM_HANDLER);
        }
        if (this.liquids) {
            if (cap == CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY) {
                return (T)CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY.cast((Object)this.FLUID_HANDLER);
            }
            if (Compatibility.MEKANISM.isInstalled() && cap == Compatibility.MEKANISM.getGasHandlerCapability()) {
                return Compatibility.MEKANISM.getGasHandler(this.liquidFilter, () -> this.liquidFilterWhitelist);
            }
        }
        if (this.energy && cap == CapabilityEnergy.ENERGY) {
            return (T)CapabilityEnergy.ENERGY.cast((Object)this.ENERGY_STORAGE);
        }
        return (T)super.getCapability((Capability)cap, facing);
    }
    
    protected NBTTagCompound writeData() {
        final NBTTagCompound tag = new NBTTagCompound();
        if (this.items) {
            for (int i = 0; i < this.itemFilter.size(); ++i) {
                tag.func_74782_a("itemFilter" + i, (NBTBase)this.itemFilter.get(i).func_77955_b(new NBTTagCompound()));
            }
            tag.func_74757_a("itemFilterWhitelist", this.itemFilterWhitelist);
        }
        if (this.liquids) {
            for (int i = 0; i < this.liquidFilter.size(); ++i) {
                if (this.liquidFilter.get(i) != null) {
                    tag.func_74782_a("liquidFilter" + i, (NBTBase)LiquidTrashCanFilters.write(this.liquidFilter.get(i)));
                }
            }
            tag.func_74757_a("liquidFilterWhitelist", this.liquidFilterWhitelist);
            if (!this.liquidItem.func_190926_b()) {
                tag.func_74782_a("liquidItem", (NBTBase)this.liquidItem.func_77955_b(new NBTTagCompound()));
            }
        }
        if (this.energy) {
            tag.func_74757_a("useEnergyLimit", this.useEnergyLimit);
            tag.func_74768_a("energyLimit", this.energyLimit);
            if (!this.energyItem.func_190926_b()) {
                tag.func_74782_a("energyItem", (NBTBase)this.energyItem.func_77955_b(new NBTTagCompound()));
            }
        }
        return tag;
    }
    
    protected void readData(final NBTTagCompound tag) {
        if (this.items) {
            for (int i = 0; i < this.itemFilter.size(); ++i) {
                this.itemFilter.set(i, tag.func_74764_b("itemFilter" + i) ? new ItemStack(tag.func_74775_l("itemFilter" + i)) : ItemStack.field_190927_a);
            }
            this.itemFilterWhitelist = (tag.func_74764_b("itemFilterWhitelist") && tag.func_74767_n("itemFilterWhitelist"));
        }
        if (this.liquids) {
            for (int i = 0; i < this.liquidFilter.size(); ++i) {
                this.liquidFilter.set(i, tag.func_74764_b("liquidFilter" + i) ? LiquidTrashCanFilters.read(tag.func_74775_l("liquidFilter" + i)) : null);
            }
            this.liquidFilterWhitelist = (tag.func_74764_b("liquidFilterWhitelist") && tag.func_74767_n("liquidFilterWhitelist"));
            this.liquidItem = (tag.func_74764_b("liquidItem") ? new ItemStack(tag.func_74775_l("liquidItem")) : ItemStack.field_190927_a);
        }
        if (this.energy) {
            this.useEnergyLimit = (tag.func_74764_b("useEnergyLimit") && tag.func_74767_n("useEnergyLimit"));
            this.energyLimit = (tag.func_74764_b("energyLimit") ? tag.func_74762_e("energyLimit") : 10000);
            this.energyItem = (tag.func_74764_b("energyItem") ? new ItemStack(tag.func_74775_l("energyItem")) : ItemStack.field_190927_a);
        }
    }
    
    public static class ItemTrashCanTile extends TrashCanTile
    {
        public ItemTrashCanTile() {
            super(true, false, false);
        }
    }
    
    public static class LiquidTrashCanTile extends TrashCanTile
    {
        public LiquidTrashCanTile() {
            super(false, true, false);
        }
    }
    
    public static class EnergyTrashCanTile extends TrashCanTile
    {
        public EnergyTrashCanTile() {
            super(false, false, true);
        }
    }
    
    public static class UltimateTrashCanTile extends TrashCanTile
    {
        public UltimateTrashCanTile() {
            super(true, true, true);
        }
    }
}
