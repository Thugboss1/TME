// 
// Decompiled by Procyon v0.6.0
// 

package appeng.fluids.parts;

import appeng.parts.PartModel;
import javax.annotation.Nonnull;
import appeng.core.settings.TickRates;
import appeng.api.networking.ticking.TickingRequest;
import java.util.Objects;
import java.util.Collections;
import appeng.api.storage.IMEInventoryHandler;
import java.util.List;
import appeng.api.parts.IPartHost;
import appeng.helpers.IInterfaceHost;
import appeng.api.util.AEPartLocation;
import appeng.api.networking.ticking.ITickManager;
import appeng.api.networking.events.MENetworkEvent;
import appeng.api.networking.events.MENetworkCellArrayUpdate;
import appeng.util.prioritylist.PrecisePriorityList;
import appeng.util.prioritylist.IPartitionList;
import appeng.util.prioritylist.FuzzyPriorityList;
import appeng.api.config.IncludeExclude;
import appeng.api.config.Upgrades;
import appeng.api.networking.storage.IBaseMonitor;
import net.minecraft.nbt.NBTTagCompound;
import appeng.fluids.util.IAEFluidTank;
import appeng.core.sync.GuiBridge;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import appeng.me.GridAccessException;
import appeng.api.storage.data.IItemList;
import appeng.util.Platform;
import appeng.api.networking.ticking.TickRateModulation;
import appeng.api.networking.IGridNode;
import appeng.api.storage.IStorageMonitorable;
import net.minecraft.util.EnumFacing;
import appeng.me.helpers.IGridProxyable;
import net.minecraftforge.fluids.capability.CapabilityFluidHandler;
import net.minecraftforge.fluids.capability.IFluidHandler;
import appeng.api.storage.data.IAEStack;
import appeng.api.storage.IStorageChannel;
import appeng.api.storage.channels.IFluidStorageChannel;
import appeng.api.AEApi;
import net.minecraftforge.common.capabilities.Capability;
import appeng.capabilities.Capabilities;
import appeng.api.storage.IStorageMonitorableAccessor;
import appeng.api.storage.IMEInventory;
import net.minecraft.tileentity.TileEntity;
import appeng.api.networking.security.IActionHost;
import appeng.me.helpers.MachineSource;
import appeng.api.config.StorageFilter;
import appeng.api.config.FuzzyMode;
import appeng.api.config.AccessRestriction;
import appeng.api.config.Settings;
import net.minecraft.item.ItemStack;
import appeng.me.storage.MEInventoryHandler;
import appeng.me.storage.ITickingMonitor;
import appeng.fluids.util.AEFluidInventory;
import appeng.api.networking.security.IActionSource;
import appeng.items.parts.PartModels;
import appeng.api.parts.IPartModel;
import net.minecraft.util.ResourceLocation;
import appeng.fluids.util.IAEFluidInventory;
import appeng.api.storage.data.IAEFluidStack;
import appeng.api.storage.IMEMonitorHandlerReceiver;
import appeng.parts.misc.PartSharedStorageBus;

public class PartFluidStorageBus extends PartSharedStorageBus implements IMEMonitorHandlerReceiver<IAEFluidStack>, IAEFluidInventory
{
    public static final ResourceLocation MODEL_BASE;
    @PartModels
    public static final IPartModel MODELS_OFF;
    @PartModels
    public static final IPartModel MODELS_ON;
    @PartModels
    public static final IPartModel MODELS_HAS_CHANNEL;
    private final IActionSource source;
    private final AEFluidInventory config;
    private boolean cached;
    private ITickingMonitor monitor;
    private MEInventoryHandler<IAEFluidStack> handler;
    private int handlerHash;
    private byte resetCacheLogic;
    
    public PartFluidStorageBus(final ItemStack is) {
        super(is);
        this.config = new AEFluidInventory(this, 63);
        this.cached = false;
        this.monitor = null;
        this.handler = null;
        this.handlerHash = 0;
        this.resetCacheLogic = 0;
        this.getConfigManager().registerSetting(Settings.ACCESS, AccessRestriction.READ_WRITE);
        this.getConfigManager().registerSetting(Settings.FUZZY_MODE, FuzzyMode.IGNORE_ALL);
        this.getConfigManager().registerSetting(Settings.STORAGE_FILTER, StorageFilter.EXTRACTABLE_ONLY);
        this.source = new MachineSource(this);
    }
    
    private IMEInventory<IAEFluidStack> getInventoryWrapper(final TileEntity target) {
        final EnumFacing targetSide = this.getSide().getFacing().func_176734_d();
        final IStorageMonitorableAccessor accessor = (IStorageMonitorableAccessor)target.getCapability((Capability)Capabilities.STORAGE_MONITORABLE_ACCESSOR, targetSide);
        if (accessor != null) {
            final IStorageMonitorable inventory = accessor.getInventory(this.source);
            if (inventory != null) {
                return (IMEInventory<IAEFluidStack>)inventory.getInventory((IStorageChannel<IAEStack>)AEApi.instance().storage().getStorageChannel((Class<IStorageChannel<T>>)IFluidStorageChannel.class));
            }
            return null;
        }
        else {
            final IFluidHandler handlerExt = (IFluidHandler)target.getCapability(CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY, targetSide);
            if (handlerExt != null) {
                return new FluidHandlerAdapter(handlerExt, this);
            }
            return null;
        }
    }
    
    @Override
    public TickRateModulation tickingRequest(final IGridNode node, final int ticksSinceLastCall) {
        if (this.resetCacheLogic != 0) {
            this.resetCache();
        }
        if (this.monitor != null) {
            return this.monitor.onTick();
        }
        return TickRateModulation.SLEEP;
    }
    
    @Override
    protected void resetCache() {
        final boolean fullReset = this.resetCacheLogic == 2;
        this.resetCacheLogic = 0;
        final IMEInventory<IAEFluidStack> in = this.getInternalHandler();
        IItemList<IAEFluidStack> before = AEApi.instance().storage().getStorageChannel(IFluidStorageChannel.class).createList();
        if (in != null) {
            before = in.getAvailableItems(before);
        }
        this.cached = false;
        if (fullReset) {
            this.handlerHash = 0;
        }
        final IMEInventory<IAEFluidStack> out = this.getInternalHandler();
        if (in != out) {
            IItemList<IAEFluidStack> after = AEApi.instance().storage().getStorageChannel(IFluidStorageChannel.class).createList();
            if (out != null) {
                after = out.getAvailableItems(after);
            }
            Platform.postListChanges(before, after, this, this.source);
        }
    }
    
    @Override
    protected void resetCache(final boolean fullReset) {
        if (this.getHost() == null || this.getHost().getTile() == null || this.getHost().getTile().func_145831_w() == null || this.getHost().getTile().func_145831_w().field_72995_K) {
            return;
        }
        if (fullReset) {
            this.resetCacheLogic = 2;
        }
        else {
            this.resetCacheLogic = 1;
        }
        try {
            this.getProxy().getTick().alertDevice(this.getProxy().getNode());
        }
        catch (final GridAccessException ex) {}
    }
    
    @Override
    public boolean onPartActivate(final EntityPlayer player, final EnumHand hand, final Vec3d pos) {
        if (Platform.isServer()) {
            Platform.openGUI(player, this.getHost().getTile(), this.getSide(), GuiBridge.GUI_STORAGEBUS_FLUID);
        }
        return true;
    }
    
    @Override
    public void onFluidInventoryChanged(final IAEFluidTank inv, final int slot) {
        if (inv == this.config) {
            this.resetCache(true);
        }
    }
    
    @Override
    public void readFromNBT(final NBTTagCompound data) {
        super.readFromNBT(data);
        this.config.readFromNBT(data, "config");
    }
    
    @Override
    public void writeToNBT(final NBTTagCompound data) {
        super.writeToNBT(data);
        this.config.writeToNBT(data, "config");
    }
    
    @Override
    public boolean isValid(final Object verificationToken) {
        return this.handler == verificationToken;
    }
    
    @Override
    public void postChange(final IBaseMonitor<IAEFluidStack> monitor, final Iterable<IAEFluidStack> change, final IActionSource source) {
        try {
            if (this.getProxy().isActive()) {
                this.getProxy().getStorage().postAlterationOfStoredItems(AEApi.instance().storage().getStorageChannel(IFluidStorageChannel.class), change, this.source);
            }
        }
        catch (final GridAccessException ex) {}
    }
    
    public MEInventoryHandler<IAEFluidStack> getInternalHandler() {
        if (this.cached) {
            return this.handler;
        }
        final boolean wasSleeping = this.monitor == null;
        this.cached = true;
        final TileEntity self = this.getHost().getTile();
        final TileEntity target = self.func_145831_w().func_175625_s(self.func_174877_v().func_177972_a(this.getSide().getFacing()));
        final int newHandlerHash = this.createHandlerHash(target);
        if (newHandlerHash != 0 && newHandlerHash == this.handlerHash) {
            return this.handler;
        }
        this.handlerHash = newHandlerHash;
        this.handler = null;
        this.monitor = null;
        if (target != null) {
            final IMEInventory<IAEFluidStack> inv = this.getInventoryWrapper(target);
            if (inv instanceof ITickingMonitor) {
                (this.monitor = (ITickingMonitor)inv).setActionSource(new MachineSource(this));
            }
            if (inv != null) {
                this.checkInterfaceVsStorageBus(target, this.getSide().getOpposite());
                (this.handler = new MEInventoryHandler<IAEFluidStack>(inv, AEApi.instance().storage().getStorageChannel(IFluidStorageChannel.class))).setBaseAccess((AccessRestriction)this.getConfigManager().getSetting(Settings.ACCESS));
                this.handler.setWhitelist((this.getInstalledUpgrades(Upgrades.INVERTER) > 0) ? IncludeExclude.BLACKLIST : IncludeExclude.WHITELIST);
                this.handler.setPriority(this.getPriority());
                final IItemList<IAEFluidStack> priorityList = AEApi.instance().storage().getStorageChannel(IFluidStorageChannel.class).createList();
                for (int slotsToUse = 18 + this.getInstalledUpgrades(Upgrades.CAPACITY) * 9, x = 0; x < this.config.getSlots() && x < slotsToUse; ++x) {
                    final IAEFluidStack is = this.config.getFluidInSlot(x);
                    if (is != null) {
                        priorityList.add(is);
                    }
                }
                if (this.getInstalledUpgrades(Upgrades.FUZZY) > 0) {
                    this.handler.setPartitionList(new FuzzyPriorityList<IAEFluidStack>(priorityList, (FuzzyMode)this.getConfigManager().getSetting(Settings.FUZZY_MODE)));
                }
                else {
                    this.handler.setPartitionList(new PrecisePriorityList<IAEFluidStack>(priorityList));
                }
                if (inv instanceof IBaseMonitor) {
                    ((IBaseMonitor)inv).addListener(this, this.handler);
                }
            }
        }
        if (wasSleeping != (this.monitor == null)) {
            try {
                final ITickManager tm = this.getProxy().getTick();
                if (this.monitor == null) {
                    tm.sleepDevice(this.getProxy().getNode());
                }
                else {
                    tm.wakeDevice(this.getProxy().getNode());
                }
            }
            catch (final GridAccessException ex) {}
        }
        try {
            this.getProxy().getGrid().postEvent(new MENetworkCellArrayUpdate());
        }
        catch (final GridAccessException ex2) {}
        return this.handler;
    }
    
    private void checkInterfaceVsStorageBus(final TileEntity target, final AEPartLocation side) {
        IInterfaceHost achievement = null;
        if (target instanceof IInterfaceHost) {
            achievement = (IInterfaceHost)target;
        }
        if (target instanceof IPartHost) {
            final Object part = ((IPartHost)target).getPart(side);
            if (part instanceof IInterfaceHost) {
                achievement = (IInterfaceHost)part;
            }
        }
        if (achievement == null || achievement.getActionableNode() != null) {}
    }
    
    @Override
    public List<IMEInventoryHandler> getCellArray(final IStorageChannel channel) {
        if (channel == this.getStorageChannel()) {
            final IMEInventoryHandler<IAEFluidStack> out = this.getProxy().isActive() ? this.getInternalHandler() : null;
            if (out != null) {
                return (List<IMEInventoryHandler>)Collections.singletonList(out);
            }
        }
        return super.getCellArray(channel);
    }
    
    private int createHandlerHash(final TileEntity target) {
        if (target == null) {
            return 0;
        }
        final EnumFacing targetSide = this.getSide().getFacing().func_176734_d();
        if (target.hasCapability((Capability)Capabilities.STORAGE_MONITORABLE_ACCESSOR, targetSide)) {
            return Objects.hash(target, target.getCapability((Capability)Capabilities.STORAGE_MONITORABLE_ACCESSOR, targetSide));
        }
        final IFluidHandler fluidHandler = (IFluidHandler)target.getCapability(CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY, targetSide);
        if (fluidHandler != null) {
            return Objects.hash(target, fluidHandler, fluidHandler.getTankProperties().length);
        }
        return 0;
    }
    
    @Override
    public TickingRequest getTickingRequest(final IGridNode node) {
        return new TickingRequest(TickRates.FluidStorageBus.getMin(), TickRates.FluidStorageBus.getMax(), this.isSleeping(), true);
    }
    
    @Override
    public void onListUpdate() {
    }
    
    @Override
    public IStorageChannel getStorageChannel() {
        return AEApi.instance().storage().getStorageChannel(IFluidStorageChannel.class);
    }
    
    public IAEFluidTank getConfig() {
        return this.config;
    }
    
    @Nonnull
    @Override
    public IPartModel getStaticModels() {
        if (this.isActive() && this.isPowered()) {
            return PartFluidStorageBus.MODELS_HAS_CHANNEL;
        }
        if (this.isPowered()) {
            return PartFluidStorageBus.MODELS_ON;
        }
        return PartFluidStorageBus.MODELS_OFF;
    }
    
    @Override
    public ItemStack getItemStackRepresentation() {
        return AEApi.instance().definitions().parts().fluidStorageBus().maybeStack(1).orElse(ItemStack.field_190927_a);
    }
    
    @Override
    public GuiBridge getGuiBridge() {
        return GuiBridge.GUI_STORAGEBUS_FLUID;
    }
    
    static {
        MODEL_BASE = new ResourceLocation("appliedenergistics2", "part/fluid_storage_bus_base");
        MODELS_OFF = new PartModel(new ResourceLocation[] { PartFluidStorageBus.MODEL_BASE, new ResourceLocation("appliedenergistics2", "part/fluid_storage_bus_off") });
        MODELS_ON = new PartModel(new ResourceLocation[] { PartFluidStorageBus.MODEL_BASE, new ResourceLocation("appliedenergistics2", "part/fluid_storage_bus_on") });
        MODELS_HAS_CHANNEL = new PartModel(new ResourceLocation[] { PartFluidStorageBus.MODEL_BASE, new ResourceLocation("appliedenergistics2", "part/fluid_storage_bus_has_channel") });
    }
}
