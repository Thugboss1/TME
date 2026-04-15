// 
// Decompiled by Procyon v0.6.0
// 

package com.buuz135.industrial.tile.misc;

import javax.annotation.Nullable;
import net.minecraftforge.fluids.FluidStack;
import java.util.List;
import net.minecraftforge.fluids.capability.IFluidHandlerItem;
import java.util.ArrayList;
import net.minecraftforge.fluids.capability.IFluidTankProperties;
import net.minecraftforge.fluids.capability.IFluidHandler;
import javax.annotation.Nonnull;
import net.minecraft.inventory.InventoryHelper;
import net.minecraftforge.fluids.capability.CapabilityFluidHandler;
import net.minecraftforge.items.CapabilityItemHandler;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraft.block.Block;
import net.minecraft.item.Item;
import com.buuz135.industrial.proxy.BlockRegistry;
import net.minecraft.item.ItemStack;
import net.minecraftforge.items.IItemHandler;
import com.buuz135.industrial.tile.CustomColoredItemHandler;
import net.minecraft.item.EnumDyeColor;
import net.minecraftforge.items.ItemStackHandler;
import com.buuz135.industrial.tile.CustomSidedTileEntity;

public class BlackHoleControllerTileReworked extends CustomSidedTileEntity
{
    private ItemStackHandler storage;
    private BlackHoleControllerItemHandler itemHandler;
    private BlackHoleControllerTankHandler tankHandler;
    
    public BlackHoleControllerTileReworked() {
        super(BlackHoleControllerTileReworked.class.getName().hashCode());
        this.itemHandler = new BlackHoleControllerItemHandler(this);
        this.tankHandler = new BlackHoleControllerTankHandler(this);
    }
    
    @Override
    protected void initializeInventories() {
        super.initializeInventories();
        this.storage = new ItemStackHandler(12) {
            protected void onContentsChanged(final int slot) {
                BlackHoleControllerTileReworked.this.func_70296_d();
            }
            
            public int getSlotLimit(final int slot) {
                return 1;
            }
        };
        this.addInventory((IItemHandler)new CustomColoredItemHandler(this.storage, EnumDyeColor.YELLOW, "Black hole units", 60, 22, 4, 3) {
            public boolean canInsertItem(final int slot, final ItemStack stack) {
                return stack.func_77973_b().equals(Item.func_150898_a((Block)BlockRegistry.blackHoleUnitBlock)) || stack.func_77973_b().equals(Item.func_150898_a((Block)BlockRegistry.blackHoleTankBlock));
            }
            
            public boolean canExtractItem(final int slot) {
                return super.canExtractItem(slot);
            }
        });
        this.addInventoryToStorage(this.storage, "storage");
    }
    
    protected boolean supportsAddons() {
        return false;
    }
    
    public ItemStackHandler getStorage() {
        return this.storage;
    }
    
    public boolean hasCapability(final Capability<?> capability, final EnumFacing facing) {
        return capability != null && (capability == CapabilityItemHandler.ITEM_HANDLER_CAPABILITY || capability == CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY || super.hasCapability((Capability)capability, facing));
    }
    
    public <T> T getCapability(final Capability<T> capability, final EnumFacing facing) {
        if (capability == CapabilityItemHandler.ITEM_HANDLER_CAPABILITY) {
            return (T)this.itemHandler;
        }
        if (capability == CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY) {
            return (T)this.tankHandler;
        }
        return (T)super.getCapability((Capability)capability, facing);
    }
    
    public void dropItems() {
        for (int i = 0; i < this.storage.getSlots(); ++i) {
            final ItemStack stack = this.storage.getStackInSlot(i);
            if (!stack.func_190926_b()) {
                InventoryHelper.func_180173_a(this.func_145831_w(), (double)this.field_174879_c.func_177958_n(), (double)this.field_174879_c.func_177956_o(), (double)this.field_174879_c.func_177952_p(), stack);
            }
        }
    }
    
    public boolean getAllowRedstoneControl() {
        return false;
    }
    
    protected boolean getShowPauseDrawerPiece() {
        return false;
    }
    
    protected void innerUpdate() {
    }
    
    private class BlackHoleControllerItemHandler implements IItemHandler
    {
        private BlackHoleControllerTileReworked tile;
        
        public BlackHoleControllerItemHandler(final BlackHoleControllerTileReworked tile) {
            this.tile = tile;
        }
        
        public int getSlots() {
            return 12;
        }
        
        @Nonnull
        public ItemStack getStackInSlot(final int slot) {
            if (this.tile.getStorage().getStackInSlot(slot).func_190926_b()) {
                return ItemStack.field_190927_a;
            }
            if (this.tile.getStorage().getStackInSlot(slot).hasCapability(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY, (EnumFacing)null)) {
                return ((IItemHandler)this.tile.getStorage().getStackInSlot(slot).getCapability(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY, (EnumFacing)null)).getStackInSlot(0);
            }
            return ItemStack.field_190927_a;
        }
        
        @Nonnull
        public ItemStack insertItem(final int slot, @Nonnull final ItemStack stack, final boolean simulate) {
            if (this.tile.getStorage().getStackInSlot(slot).func_190926_b()) {
                return stack;
            }
            if (this.tile.getStorage().getStackInSlot(slot).hasCapability(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY, (EnumFacing)null) && !((IItemHandler)this.tile.getStorage().getStackInSlot(slot).getCapability(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY, (EnumFacing)null)).insertItem(0, stack, true).equals(stack)) {
                return ((IItemHandler)this.tile.getStorage().getStackInSlot(slot).getCapability(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY, (EnumFacing)null)).insertItem(0, stack, simulate);
            }
            return stack;
        }
        
        @Nonnull
        public ItemStack extractItem(final int slot, final int amount, final boolean simulate) {
            if (this.tile.getStorage().getStackInSlot(slot).func_190926_b()) {
                return ItemStack.field_190927_a;
            }
            if (this.tile.getStorage().getStackInSlot(slot).hasCapability(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY, (EnumFacing)null)) {
                return ((IItemHandler)this.tile.getStorage().getStackInSlot(slot).getCapability(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY, (EnumFacing)null)).extractItem(0, amount, simulate);
            }
            return ItemStack.field_190927_a;
        }
        
        public int getSlotLimit(final int slot) {
            return Integer.MAX_VALUE;
        }
    }
    
    private class BlackHoleControllerTankHandler implements IFluidHandler
    {
        private final BlackHoleControllerTileReworked tileReworked;
        
        private BlackHoleControllerTankHandler(final BlackHoleControllerTileReworked tileReworked) {
            this.tileReworked = tileReworked;
        }
        
        public IFluidTankProperties[] getTankProperties() {
            final List<IFluidTankProperties> propertiesList = new ArrayList<IFluidTankProperties>();
            for (int i = 0; i < BlackHoleControllerTileReworked.this.storage.getSlots(); ++i) {
                if (!BlackHoleControllerTileReworked.this.storage.getStackInSlot(i).func_190926_b()) {
                    if (BlackHoleControllerTileReworked.this.storage.getStackInSlot(i).hasCapability(CapabilityFluidHandler.FLUID_HANDLER_ITEM_CAPABILITY, (EnumFacing)null)) {
                        for (final IFluidTankProperties tankProperty : ((IFluidHandlerItem)BlackHoleControllerTileReworked.this.storage.getStackInSlot(i).getCapability(CapabilityFluidHandler.FLUID_HANDLER_ITEM_CAPABILITY, (EnumFacing)null)).getTankProperties()) {
                            propertiesList.add(tankProperty);
                        }
                    }
                }
            }
            return propertiesList.toArray(new IFluidTankProperties[propertiesList.size()]);
        }
        
        public int fill(final FluidStack resource, final boolean doFill) {
            for (int i = 0; i < BlackHoleControllerTileReworked.this.storage.getSlots(); ++i) {
                if (!BlackHoleControllerTileReworked.this.storage.getStackInSlot(i).func_190926_b()) {
                    if (BlackHoleControllerTileReworked.this.storage.getStackInSlot(i).hasCapability(CapabilityFluidHandler.FLUID_HANDLER_ITEM_CAPABILITY, (EnumFacing)null)) {
                        if (((IFluidHandlerItem)BlackHoleControllerTileReworked.this.storage.getStackInSlot(i).getCapability(CapabilityFluidHandler.FLUID_HANDLER_ITEM_CAPABILITY, (EnumFacing)null)).fill(resource, false) != 0) {
                            return ((IFluidHandlerItem)BlackHoleControllerTileReworked.this.storage.getStackInSlot(i).getCapability(CapabilityFluidHandler.FLUID_HANDLER_ITEM_CAPABILITY, (EnumFacing)null)).fill(resource, doFill);
                        }
                    }
                }
            }
            return 0;
        }
        
        @Nullable
        public FluidStack drain(final FluidStack resource, final boolean doDrain) {
            for (int i = 0; i < BlackHoleControllerTileReworked.this.storage.getSlots(); ++i) {
                if (!BlackHoleControllerTileReworked.this.storage.getStackInSlot(i).func_190926_b()) {
                    if (BlackHoleControllerTileReworked.this.storage.getStackInSlot(i).hasCapability(CapabilityFluidHandler.FLUID_HANDLER_ITEM_CAPABILITY, (EnumFacing)null)) {
                        if (((IFluidHandlerItem)BlackHoleControllerTileReworked.this.storage.getStackInSlot(i).getCapability(CapabilityFluidHandler.FLUID_HANDLER_ITEM_CAPABILITY, (EnumFacing)null)).drain(resource, false) != null) {
                            return ((IFluidHandlerItem)BlackHoleControllerTileReworked.this.storage.getStackInSlot(i).getCapability(CapabilityFluidHandler.FLUID_HANDLER_ITEM_CAPABILITY, (EnumFacing)null)).drain(resource, doDrain);
                        }
                    }
                }
            }
            return null;
        }
        
        @Nullable
        public FluidStack drain(final int maxDrain, final boolean doDrain) {
            for (int i = 0; i < BlackHoleControllerTileReworked.this.storage.getSlots(); ++i) {
                if (!BlackHoleControllerTileReworked.this.storage.getStackInSlot(i).func_190926_b()) {
                    if (BlackHoleControllerTileReworked.this.storage.getStackInSlot(i).hasCapability(CapabilityFluidHandler.FLUID_HANDLER_ITEM_CAPABILITY, (EnumFacing)null)) {
                        if (((IFluidHandlerItem)BlackHoleControllerTileReworked.this.storage.getStackInSlot(i).getCapability(CapabilityFluidHandler.FLUID_HANDLER_ITEM_CAPABILITY, (EnumFacing)null)).drain(maxDrain, false) != null) {
                            return ((IFluidHandlerItem)BlackHoleControllerTileReworked.this.storage.getStackInSlot(i).getCapability(CapabilityFluidHandler.FLUID_HANDLER_ITEM_CAPABILITY, (EnumFacing)null)).drain(maxDrain, doDrain);
                        }
                    }
                }
            }
            return null;
        }
    }
}
