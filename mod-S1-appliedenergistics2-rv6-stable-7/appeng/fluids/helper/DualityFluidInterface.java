// 
// Decompiled by Procyon v0.6.0
// 

package appeng.fluids.helper;

import appeng.api.config.Actionable;
import net.minecraftforge.fluids.capability.IFluidHandler;
import appeng.me.storage.MEMonitorIFluidHandler;
import java.util.Optional;
import appeng.api.config.Upgrades;
import net.minecraftforge.items.IItemHandler;
import appeng.api.util.IConfigManager;
import net.minecraft.nbt.NBTTagCompound;
import appeng.fluids.util.IAEFluidTank;
import net.minecraftforge.fluids.FluidStack;
import appeng.api.networking.energy.IEnergySource;
import appeng.capabilities.Capabilities;
import net.minecraftforge.fluids.capability.CapabilityFluidHandler;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.common.capabilities.Capability;
import appeng.api.util.DimensionalCoord;
import appeng.api.util.AECableType;
import appeng.api.util.AEPartLocation;
import net.minecraft.tileentity.TileEntity;
import appeng.me.GridAccessException;
import appeng.api.networking.ticking.TickRateModulation;
import appeng.core.settings.TickRates;
import appeng.api.networking.ticking.TickingRequest;
import appeng.api.networking.IGridNode;
import appeng.util.Platform;
import appeng.api.storage.IMEMonitor;
import appeng.api.storage.data.IAEStack;
import appeng.api.networking.security.IActionHost;
import appeng.me.helpers.MachineSource;
import appeng.api.networking.GridFlags;
import appeng.api.storage.channels.IFluidStorageChannel;
import appeng.api.storage.IStorageChannel;
import appeng.api.storage.IMEInventory;
import appeng.api.storage.channels.IItemStorageChannel;
import appeng.api.AEApi;
import appeng.me.storage.NullInventory;
import appeng.api.storage.data.IAEItemStack;
import appeng.me.storage.MEMonitorPassThrough;
import appeng.api.storage.data.IAEFluidStack;
import appeng.fluids.util.AEFluidInventory;
import appeng.api.storage.IStorageMonitorableAccessor;
import appeng.api.networking.security.IActionSource;
import appeng.me.helpers.AENetworkProxy;
import appeng.util.ConfigManager;
import appeng.util.IConfigManagerHost;
import appeng.api.implementations.IUpgradeableHost;
import appeng.fluids.util.IAEFluidInventory;
import appeng.api.storage.IStorageMonitorable;
import appeng.api.networking.ticking.IGridTickable;

public class DualityFluidInterface implements IGridTickable, IStorageMonitorable, IAEFluidInventory, IUpgradeableHost, IConfigManagerHost
{
    public static final int NUMBER_OF_TANKS = 6;
    public static final int TANK_CAPACITY = 4000;
    private final ConfigManager cm;
    private final AENetworkProxy gridProxy;
    private final IFluidInterfaceHost iHost;
    private final IActionSource mySource;
    private final IActionSource interfaceRequestSource;
    private boolean hasConfig;
    private final IStorageMonitorableAccessor accessor;
    private final AEFluidInventory tanks;
    private final AEFluidInventory config;
    private final IAEFluidStack[] requireWork;
    private int isWorking;
    private int priority;
    private final MEMonitorPassThrough<IAEItemStack> items;
    private final MEMonitorPassThrough<IAEFluidStack> fluids;
    
    public DualityFluidInterface(final AENetworkProxy networkProxy, final IFluidInterfaceHost ih) {
        this.cm = new ConfigManager(this);
        this.hasConfig = false;
        this.accessor = this::getMonitorable;
        this.tanks = new AEFluidInventory(this, 6, 4000);
        this.config = new AEFluidInventory(this, 6);
        this.isWorking = -1;
        this.items = new MEMonitorPassThrough<IAEItemStack>(new NullInventory<IAEItemStack>(), AEApi.instance().storage().getStorageChannel(IItemStorageChannel.class));
        this.fluids = new MEMonitorPassThrough<IAEFluidStack>(new NullInventory<IAEFluidStack>(), AEApi.instance().storage().getStorageChannel(IFluidStorageChannel.class));
        (this.gridProxy = networkProxy).setFlags(GridFlags.REQUIRE_CHANNEL);
        this.iHost = ih;
        this.mySource = new MachineSource(this.iHost);
        this.interfaceRequestSource = new InterfaceRequestSource(this.iHost);
        this.fluids.setChangeSource(this.mySource);
        this.items.setChangeSource(this.mySource);
        this.requireWork = new IAEFluidStack[6];
        for (int i = 0; i < 6; ++i) {
            this.requireWork[i] = null;
        }
    }
    
    public IUpgradeableHost getHost() {
        if (this.iHost instanceof IUpgradeableHost) {
            return this.iHost;
        }
        if (this.iHost instanceof IUpgradeableHost) {
            return this.iHost;
        }
        return null;
    }
    
    @Override
    public <T extends IAEStack<T>> IMEMonitor<T> getInventory(final IStorageChannel<T> channel) {
        if (channel == AEApi.instance().storage().getStorageChannel(IItemStorageChannel.class)) {
            if (this.hasConfig()) {
                return null;
            }
            return (IMEMonitor<T>)this.items;
        }
        else {
            if (channel != AEApi.instance().storage().getStorageChannel(IFluidStorageChannel.class)) {
                return null;
            }
            if (this.hasConfig()) {
                return (IMEMonitor<T>)new InterfaceInventory(this);
            }
            return (IMEMonitor<T>)this.fluids;
        }
    }
    
    public IStorageMonitorable getMonitorable(final IActionSource src) {
        if (Platform.canAccess(this.gridProxy, src)) {
            return this;
        }
        return null;
    }
    
    @Override
    public TickingRequest getTickingRequest(final IGridNode node) {
        return new TickingRequest(TickRates.Interface.getMin(), TickRates.Interface.getMax(), !this.hasWorkToDo(), true);
    }
    
    @Override
    public TickRateModulation tickingRequest(final IGridNode node, final int ticksSinceLastCall) {
        if (!this.gridProxy.isActive()) {
            return TickRateModulation.SLEEP;
        }
        final boolean couldDoWork = this.updateStorage();
        return this.hasWorkToDo() ? (couldDoWork ? TickRateModulation.URGENT : TickRateModulation.SLOWER) : TickRateModulation.SLEEP;
    }
    
    public void notifyNeighbors() {
        if (this.gridProxy.isActive()) {
            try {
                this.gridProxy.getTick().wakeDevice(this.gridProxy.getNode());
            }
            catch (final GridAccessException ex) {}
        }
        final TileEntity te = this.iHost.getTileEntity();
        if (te != null && te.func_145831_w() != null) {
            Platform.notifyBlocksOfNeighbors(te.func_145831_w(), te.func_174877_v());
        }
    }
    
    public void gridChanged() {
        try {
            this.items.setInternal((IMEInventory<IAEItemStack>)this.gridProxy.getStorage().getInventory((IStorageChannel<IAEStack>)AEApi.instance().storage().getStorageChannel((Class<IStorageChannel<T>>)IItemStorageChannel.class)));
            this.fluids.setInternal((IMEInventory<IAEFluidStack>)this.gridProxy.getStorage().getInventory((IStorageChannel<IAEStack>)AEApi.instance().storage().getStorageChannel((Class<IStorageChannel<T>>)IFluidStorageChannel.class)));
        }
        catch (final GridAccessException gae) {
            this.items.setInternal(new NullInventory<IAEItemStack>());
            this.fluids.setInternal(new NullInventory<IAEFluidStack>());
        }
        this.notifyNeighbors();
    }
    
    public AECableType getCableConnectionType(final AEPartLocation dir) {
        return AECableType.SMART;
    }
    
    public DimensionalCoord getLocation() {
        return new DimensionalCoord(this.iHost.getTileEntity());
    }
    
    public boolean hasCapability(final Capability<?> capabilityClass, final EnumFacing facing) {
        return capabilityClass == CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY || capabilityClass == Capabilities.STORAGE_MONITORABLE_ACCESSOR;
    }
    
    public <T> T getCapability(final Capability<T> capabilityClass, final EnumFacing facing) {
        if (capabilityClass == CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY) {
            return (T)this.tanks;
        }
        if (capabilityClass == Capabilities.STORAGE_MONITORABLE_ACCESSOR) {
            return (T)this.accessor;
        }
        return null;
    }
    
    private boolean hasConfig() {
        return this.hasConfig;
    }
    
    private void readConfig() {
        this.hasConfig = false;
        for (int i = 0; i < this.config.getSlots(); ++i) {
            if (this.config.getFluidInSlot(i) != null) {
                this.hasConfig = true;
                break;
            }
        }
        final boolean had = this.hasWorkToDo();
        for (int x = 0; x < 6; ++x) {
            this.updatePlan(x);
        }
        final boolean has = this.hasWorkToDo();
        if (had != has) {
            try {
                if (has) {
                    this.gridProxy.getTick().alertDevice(this.gridProxy.getNode());
                }
                else {
                    this.gridProxy.getTick().sleepDevice(this.gridProxy.getNode());
                }
            }
            catch (final GridAccessException ex) {}
        }
        this.notifyNeighbors();
    }
    
    private boolean updateStorage() {
        boolean didSomething = false;
        for (int x = 0; x < 6; ++x) {
            if (this.requireWork[x] != null) {
                didSomething = (this.usePlan(x) || didSomething);
            }
        }
        return didSomething;
    }
    
    private boolean hasWorkToDo() {
        for (final IAEFluidStack requiredWork : this.requireWork) {
            if (requiredWork != null) {
                return true;
            }
        }
        return false;
    }
    
    private void updatePlan(final int slot) {
        final IAEFluidStack req = this.config.getFluidInSlot(slot);
        final IAEFluidStack stored = this.tanks.getFluidInSlot(slot);
        if (req == null && stored != null && stored.getStackSize() > 0L) {
            final IAEFluidStack work = stored.copy();
            this.requireWork[slot] = work.setStackSize(-work.getStackSize());
            return;
        }
        if (req != null) {
            if (stored == null || stored.getStackSize() == 0L) {
                (this.requireWork[slot] = req.copy()).setStackSize(4000L);
                return;
            }
            if (!req.equals(stored)) {
                final IAEFluidStack work = stored.copy();
                this.requireWork[slot] = work.setStackSize(-work.getStackSize());
                return;
            }
            if (stored.getStackSize() < 4000L) {
                (this.requireWork[slot] = req.copy()).setStackSize(4000L - stored.getStackSize());
                return;
            }
        }
        this.requireWork[slot] = null;
    }
    
    private boolean usePlan(final int slot) {
        final IAEFluidStack work = this.requireWork[slot];
        this.isWorking = slot;
        boolean changed = false;
        try {
            final IMEInventory<IAEFluidStack> dest = (IMEInventory<IAEFluidStack>)this.gridProxy.getStorage().getInventory((IStorageChannel<IAEStack>)AEApi.instance().storage().getStorageChannel((Class<IStorageChannel<T>>)IFluidStorageChannel.class));
            final IEnergySource src = this.gridProxy.getEnergy();
            if (work.getStackSize() > 0L) {
                if (this.tanks.fill(slot, work.getFluidStack(), false) != work.getStackSize()) {
                    changed = true;
                }
                else {
                    final IAEFluidStack acquired = Platform.poweredExtraction(src, dest, work, this.interfaceRequestSource);
                    if (acquired != null) {
                        changed = true;
                        final int filled = this.tanks.fill(slot, acquired.getFluidStack(), true);
                        if (filled != acquired.getStackSize()) {
                            throw new IllegalStateException("bad attempt at managing tanks. ( fill )");
                        }
                    }
                }
            }
            else if (work.getStackSize() < 0L) {
                final IAEFluidStack toStore = work.copy();
                toStore.setStackSize(-toStore.getStackSize());
                final FluidStack canExtract = this.tanks.drain(slot, toStore.getFluidStack(), false);
                if (canExtract == null || canExtract.amount != toStore.getStackSize()) {
                    changed = true;
                }
                else {
                    final IAEFluidStack notStored = Platform.poweredInsert(src, dest, toStore, this.interfaceRequestSource);
                    toStore.setStackSize(toStore.getStackSize() - ((notStored == null) ? 0L : notStored.getStackSize()));
                    if (toStore.getStackSize() > 0L) {
                        changed = true;
                        final FluidStack removed = this.tanks.drain(slot, toStore.getFluidStack(), true);
                        if (removed == null || toStore.getStackSize() != removed.amount) {
                            throw new IllegalStateException("bad attempt at managing tanks. ( drain )");
                        }
                    }
                }
            }
        }
        catch (final GridAccessException ex) {}
        if (changed) {
            this.updatePlan(slot);
        }
        this.isWorking = -1;
        return changed;
    }
    
    @Override
    public void onFluidInventoryChanged(final IAEFluidTank inventory, final int slot) {
        if (this.isWorking == slot) {
            return;
        }
        if (inventory == this.config) {
            this.readConfig();
        }
        else if (inventory == this.tanks) {
            this.saveChanges();
            final boolean had = this.hasWorkToDo();
            this.updatePlan(slot);
            final boolean now = this.hasWorkToDo();
            if (had != now) {
                try {
                    if (now) {
                        this.gridProxy.getTick().alertDevice(this.gridProxy.getNode());
                    }
                    else {
                        this.gridProxy.getTick().sleepDevice(this.gridProxy.getNode());
                    }
                }
                catch (final GridAccessException ex) {}
            }
        }
    }
    
    public int getPriority() {
        return this.priority;
    }
    
    public void setPriority(final int newValue) {
        this.priority = newValue;
    }
    
    public void writeToNBT(final NBTTagCompound data) {
        data.func_74768_a("priority", this.priority);
        this.tanks.writeToNBT(data, "storage");
        this.config.writeToNBT(data, "config");
    }
    
    public void readFromNBT(final NBTTagCompound data) {
        this.config.readFromNBT(data, "config");
        this.tanks.readFromNBT(data, "storage");
        this.priority = data.func_74762_e("priority");
        this.readConfig();
    }
    
    public IAEFluidTank getConfig() {
        return this.config;
    }
    
    public IAEFluidTank getTanks() {
        return this.tanks;
    }
    
    public void saveChanges() {
        this.iHost.saveChanges();
    }
    
    @Override
    public IConfigManager getConfigManager() {
        return this.cm;
    }
    
    @Override
    public IItemHandler getInventoryByName(final String name) {
        return null;
    }
    
    @Override
    public int getInstalledUpgrades(final Upgrades u) {
        return 0;
    }
    
    @Override
    public TileEntity getTile() {
        return (this.iHost instanceof TileEntity) ? this.iHost : null;
    }
    
    @Override
    public void updateSetting(final IConfigManager manager, final Enum settingName, final Enum newValue) {
    }
    
    private class InterfaceRequestSource extends MachineSource
    {
        private final InterfaceRequestContext context;
        
        InterfaceRequestSource(final IActionHost v) {
            super(v);
            this.context = new InterfaceRequestContext();
        }
        
        @Override
        public <T> Optional<T> context(final Class<T> key) {
            if (key == InterfaceRequestContext.class) {
                return Optional.of((T)this.context);
            }
            return super.context(key);
        }
    }
    
    private class InterfaceRequestContext implements Comparable<Integer>
    {
        @Override
        public int compareTo(final Integer o) {
            return Integer.compare(DualityFluidInterface.this.priority, o);
        }
    }
    
    private class InterfaceInventory extends MEMonitorIFluidHandler
    {
        InterfaceInventory(final DualityFluidInterface tileInterface) {
            super((IFluidHandler)tileInterface.tanks);
            this.setActionSource(new MachineSource(tileInterface.iHost));
        }
        
        @Override
        public IAEFluidStack injectItems(final IAEFluidStack input, final Actionable type, final IActionSource src) {
            final Optional<InterfaceRequestContext> context = src.context(InterfaceRequestContext.class);
            final boolean isInterface = context.isPresent();
            if (isInterface) {
                return input;
            }
            return super.injectItems(input, type, src);
        }
        
        @Override
        public IAEFluidStack extractItems(final IAEFluidStack request, final Actionable type, final IActionSource src) {
            final Optional<InterfaceRequestContext> context = src.context(InterfaceRequestContext.class);
            final boolean hasLowerOrEqualPriority = context.map(c -> c.compareTo(Integer.valueOf(DualityFluidInterface.this.priority)) <= 0).orElse(false);
            if (hasLowerOrEqualPriority) {
                return null;
            }
            return super.extractItems(request, type, src);
        }
    }
}
