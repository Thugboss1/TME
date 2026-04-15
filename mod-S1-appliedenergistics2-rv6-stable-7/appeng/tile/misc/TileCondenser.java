// 
// Decompiled by Procyon v0.6.0
// 

package appeng.tile.misc;

import appeng.api.storage.channels.IItemStorageChannel;
import appeng.api.storage.IMEMonitor;
import appeng.api.storage.data.IAEStack;
import appeng.api.networking.security.IActionSource;
import appeng.api.storage.IStorageMonitorable;
import appeng.api.storage.IStorageMonitorableAccessor;
import appeng.api.storage.data.IAEFluidStack;
import appeng.api.storage.IStorageChannel;
import appeng.api.storage.channels.IFluidStorageChannel;
import net.minecraftforge.fluids.FluidStack;
import net.minecraftforge.fluids.capability.FluidTankProperties;
import net.minecraftforge.items.CapabilityItemHandler;
import javax.annotation.Nullable;
import appeng.capabilities.Capabilities;
import net.minecraftforge.fluids.capability.CapabilityFluidHandler;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.common.capabilities.Capability;
import appeng.api.util.IConfigManager;
import appeng.util.inv.InvOperation;
import appeng.api.definitions.IMaterials;
import appeng.api.AEApi;
import net.minecraft.item.ItemStack;
import appeng.api.implementations.items.IStorageComponent;
import net.minecraft.nbt.NBTTagCompound;
import appeng.api.config.CondenserOutput;
import appeng.api.config.Settings;
import appeng.util.inv.WrapperChainedItemHandler;
import appeng.util.inv.WrapperFilteredItemHandler;
import appeng.util.inv.filter.AEItemFilters;
import appeng.util.inv.IAEAppEngInventory;
import net.minecraftforge.fluids.capability.IFluidTankProperties;
import net.minecraftforge.fluids.capability.IFluidHandler;
import net.minecraftforge.items.IItemHandler;
import appeng.tile.inventory.AppEngInternalInventory;
import appeng.util.ConfigManager;
import appeng.api.util.IConfigurableObject;
import appeng.util.IConfigManagerHost;
import appeng.tile.AEBaseInvTile;

public class TileCondenser extends AEBaseInvTile implements IConfigManagerHost, IConfigurableObject
{
    public static final int BYTE_MULTIPLIER = 8;
    private final ConfigManager cm;
    private final AppEngInternalInventory outputSlot;
    private final AppEngInternalInventory storageSlot;
    private final IItemHandler inputSlot;
    private final IFluidHandler fluidHandler;
    private final MEHandler meHandler;
    private final IItemHandler externalInv;
    private final IItemHandler combinedInv;
    private double storedPower;
    private static final IFluidTankProperties[] EMPTY;
    
    public TileCondenser() {
        this.cm = new ConfigManager(this);
        this.outputSlot = new AppEngInternalInventory(this, 1);
        this.storageSlot = new AppEngInternalInventory(this, 1);
        this.inputSlot = (IItemHandler)new CondenseItemHandler();
        this.fluidHandler = (IFluidHandler)new FluidHandler();
        this.meHandler = new MEHandler();
        this.externalInv = (IItemHandler)new WrapperChainedItemHandler(new IItemHandler[] { this.inputSlot, (IItemHandler)new WrapperFilteredItemHandler((IItemHandler)this.outputSlot, AEItemFilters.EXTRACT_ONLY) });
        this.combinedInv = (IItemHandler)new WrapperChainedItemHandler(new IItemHandler[] { this.inputSlot, (IItemHandler)this.outputSlot, (IItemHandler)this.storageSlot });
        this.storedPower = 0.0;
        this.cm.registerSetting(Settings.CONDENSER_OUTPUT, CondenserOutput.TRASH);
    }
    
    @Override
    public NBTTagCompound func_189515_b(final NBTTagCompound data) {
        super.func_189515_b(data);
        this.cm.writeToNBT(data);
        data.func_74780_a("storedPower", this.getStoredPower());
        return data;
    }
    
    @Override
    public void func_145839_a(final NBTTagCompound data) {
        super.func_145839_a(data);
        this.cm.readFromNBT(data);
        this.setStoredPower(data.func_74769_h("storedPower"));
    }
    
    public double getStorage() {
        final ItemStack is = this.storageSlot.getStackInSlot(0);
        if (!is.func_190926_b() && is.func_77973_b() instanceof IStorageComponent) {
            final IStorageComponent sc = (IStorageComponent)is.func_77973_b();
            if (sc.isStorageComponent(is)) {
                return sc.getBytes(is) * 8;
            }
        }
        return 0.0;
    }
    
    public void addPower(final double rawPower) {
        this.setStoredPower(this.getStoredPower() + rawPower);
        this.setStoredPower(Math.max(0.0, Math.min(this.getStorage(), this.getStoredPower())));
        final double requiredPower = this.getRequiredPower();
        final ItemStack output = this.getOutput();
        while (requiredPower <= this.getStoredPower() && !output.func_190926_b() && requiredPower > 0.0 && this.canAddOutput(output)) {
            this.setStoredPower(this.getStoredPower() - requiredPower);
            this.addOutput(output);
        }
    }
    
    private boolean canAddOutput(final ItemStack output) {
        return this.outputSlot.insertItem(0, output, true).func_190926_b();
    }
    
    private void addOutput(final ItemStack output) {
        this.outputSlot.insertItem(0, output, false);
    }
    
    IItemHandler getOutputSlot() {
        return (IItemHandler)this.outputSlot;
    }
    
    private ItemStack getOutput() {
        final IMaterials materials = AEApi.instance().definitions().materials();
        switch (this.cm.getSetting(Settings.CONDENSER_OUTPUT)) {
            case MATTER_BALLS: {
                return materials.matterBall().maybeStack(1).orElse(ItemStack.field_190927_a);
            }
            case SINGULARITY: {
                return materials.singularity().maybeStack(1).orElse(ItemStack.field_190927_a);
            }
            default: {
                return ItemStack.field_190927_a;
            }
        }
    }
    
    public double getRequiredPower() {
        return ((CondenserOutput)this.cm.getSetting(Settings.CONDENSER_OUTPUT)).requiredPower;
    }
    
    @Override
    public IItemHandler getInternalInventory() {
        return this.combinedInv;
    }
    
    @Override
    public void onChangeInventory(final IItemHandler inv, final int slot, final InvOperation mc, final ItemStack removed, final ItemStack added) {
        if (inv == this.outputSlot) {
            this.meHandler.outputChanged(added, removed);
        }
    }
    
    @Override
    public void updateSetting(final IConfigManager manager, final Enum settingName, final Enum newValue) {
        this.addPower(0.0);
    }
    
    @Override
    public IConfigManager getConfigManager() {
        return this.cm;
    }
    
    public double getStoredPower() {
        return this.storedPower;
    }
    
    private void setStoredPower(final double storedPower) {
        this.storedPower = storedPower;
    }
    
    @Override
    public boolean hasCapability(final Capability<?> capability, final EnumFacing facing) {
        return capability == CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY || capability == Capabilities.STORAGE_MONITORABLE_ACCESSOR || super.hasCapability(capability, facing);
    }
    
    @Override
    public <T> T getCapability(final Capability<T> capability, @Nullable final EnumFacing facing) {
        if (capability == CapabilityItemHandler.ITEM_HANDLER_CAPABILITY) {
            return (T)this.externalInv;
        }
        if (capability == CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY) {
            return (T)this.fluidHandler;
        }
        if (capability == Capabilities.STORAGE_MONITORABLE_ACCESSOR) {
            return (T)this.meHandler;
        }
        return super.getCapability(capability, facing);
    }
    
    static {
        EMPTY = new IFluidTankProperties[] { (IFluidTankProperties)new FluidTankProperties((FluidStack)null, 1000, true, false) };
    }
    
    private class CondenseItemHandler implements IItemHandler
    {
        public int getSlots() {
            return 1;
        }
        
        public ItemStack getStackInSlot(final int slot) {
            return ItemStack.field_190927_a;
        }
        
        public ItemStack insertItem(final int slot, final ItemStack stack, final boolean simulate) {
            if (slot != 0) {
                return stack;
            }
            if (!simulate && !stack.func_190926_b()) {
                TileCondenser.this.addPower(stack.func_190916_E());
            }
            return ItemStack.field_190927_a;
        }
        
        public ItemStack extractItem(final int slot, final int amount, final boolean simulate) {
            return ItemStack.field_190927_a;
        }
        
        public int getSlotLimit(final int slot) {
            return 64;
        }
    }
    
    private class FluidHandler implements IFluidHandler
    {
        public IFluidTankProperties[] getTankProperties() {
            return TileCondenser.EMPTY;
        }
        
        public int fill(final FluidStack resource, final boolean doFill) {
            if (doFill) {
                final IStorageChannel<IAEFluidStack> chan = AEApi.instance().storage().getStorageChannel(IFluidStorageChannel.class);
                TileCondenser.this.addPower(((resource == null) ? 0.0 : resource.amount) / chan.transferFactor());
            }
            return (resource == null) ? 0 : resource.amount;
        }
        
        @Nullable
        public FluidStack drain(final FluidStack resource, final boolean doDrain) {
            return null;
        }
        
        @Nullable
        public FluidStack drain(final int maxDrain, final boolean doDrain) {
            return null;
        }
    }
    
    private class MEHandler implements IStorageMonitorableAccessor, IStorageMonitorable
    {
        private final CondenserItemInventory itemInventory;
        
        private MEHandler() {
            this.itemInventory = new CondenserItemInventory(TileCondenser.this);
        }
        
        void outputChanged(final ItemStack added, final ItemStack removed) {
            this.itemInventory.updateOutput(added, removed);
        }
        
        @Nullable
        @Override
        public IStorageMonitorable getInventory(final IActionSource src) {
            return this;
        }
        
        @Override
        public <T extends IAEStack<T>> IMEMonitor<T> getInventory(final IStorageChannel<T> channel) {
            if (channel == AEApi.instance().storage().getStorageChannel(IItemStorageChannel.class)) {
                return (IMEMonitor<T>)this.itemInventory;
            }
            return new CondenserVoidInventory<T>(TileCondenser.this, channel);
        }
    }
}
