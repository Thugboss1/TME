// 
// Decompiled by Procyon v0.6.0
// 

package appeng.parts.misc;

import appeng.parts.PartModel;
import appeng.api.storage.ICellInventory;
import java.util.Collections;
import appeng.api.storage.IMEInventoryHandler;
import java.util.List;
import appeng.api.parts.IPartHost;
import appeng.helpers.IInterfaceHost;
import appeng.api.util.AEPartLocation;
import appeng.api.networking.ticking.ITickManager;
import appeng.util.prioritylist.PrecisePriorityList;
import appeng.util.prioritylist.IPartitionList;
import appeng.util.prioritylist.FuzzyPriorityList;
import appeng.api.config.IncludeExclude;
import appeng.api.config.Upgrades;
import appeng.me.storage.MEMonitorIInventory;
import java.util.Objects;
import appeng.api.storage.IStorageMonitorable;
import net.minecraft.util.EnumFacing;
import appeng.me.helpers.IGridProxyable;
import net.minecraftforge.items.CapabilityItemHandler;
import net.minecraftforge.common.capabilities.Capability;
import appeng.capabilities.Capabilities;
import appeng.api.storage.IStorageMonitorableAccessor;
import appeng.api.storage.data.IItemList;
import appeng.api.storage.IMEInventory;
import appeng.api.networking.ticking.TickRateModulation;
import appeng.core.settings.TickRates;
import appeng.api.networking.ticking.TickingRequest;
import appeng.api.networking.IGridNode;
import appeng.core.sync.GuiBridge;
import appeng.util.Platform;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import appeng.api.util.AECableType;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import appeng.api.parts.IPartCollisionHelper;
import appeng.api.storage.data.IAEStack;
import appeng.api.storage.IStorageChannel;
import appeng.api.storage.channels.IItemStorageChannel;
import appeng.api.AEApi;
import appeng.api.networking.storage.IBaseMonitor;
import net.minecraft.nbt.NBTTagCompound;
import appeng.util.inv.InvOperation;
import net.minecraftforge.items.IItemHandler;
import appeng.api.util.IConfigManager;
import appeng.api.networking.events.MENetworkChannelsChanged;
import appeng.me.GridAccessException;
import appeng.api.networking.events.MENetworkEvent;
import appeng.api.networking.events.MENetworkCellArrayUpdate;
import appeng.api.networking.events.MENetworkEventSubscribe;
import appeng.api.networking.events.MENetworkPowerStatusChange;
import appeng.api.networking.security.IActionHost;
import appeng.me.helpers.MachineSource;
import appeng.api.config.StorageFilter;
import appeng.api.config.FuzzyMode;
import appeng.api.config.AccessRestriction;
import appeng.api.config.Settings;
import appeng.util.inv.IAEAppEngInventory;
import net.minecraft.item.ItemStack;
import appeng.me.storage.MEInventoryHandler;
import appeng.me.storage.ITickingMonitor;
import appeng.tile.inventory.AppEngInternalAEInventory;
import appeng.api.networking.security.IActionSource;
import appeng.items.parts.PartModels;
import appeng.api.parts.IPartModel;
import net.minecraft.util.ResourceLocation;
import appeng.helpers.IPriorityHost;
import appeng.api.storage.data.IAEItemStack;
import appeng.api.storage.IMEMonitorHandlerReceiver;
import appeng.api.storage.ICellContainer;
import appeng.api.networking.ticking.IGridTickable;
import appeng.parts.automation.PartUpgradeable;

public class PartStorageBus extends PartUpgradeable implements IGridTickable, ICellContainer, IMEMonitorHandlerReceiver<IAEItemStack>, IPriorityHost
{
    public static final ResourceLocation MODEL_BASE;
    @PartModels
    public static final IPartModel MODELS_OFF;
    @PartModels
    public static final IPartModel MODELS_ON;
    @PartModels
    public static final IPartModel MODELS_HAS_CHANNEL;
    private final IActionSource mySrc;
    private final AppEngInternalAEInventory Config;
    private int priority;
    private boolean cached;
    private ITickingMonitor monitor;
    private MEInventoryHandler<IAEItemStack> handler;
    private int handlerHash;
    private boolean wasActive;
    private byte resetCacheLogic;
    
    public PartStorageBus(final ItemStack is) {
        super(is);
        this.Config = new AppEngInternalAEInventory(this, 63);
        this.priority = 0;
        this.cached = false;
        this.monitor = null;
        this.handler = null;
        this.handlerHash = 0;
        this.wasActive = false;
        this.resetCacheLogic = 0;
        this.getConfigManager().registerSetting(Settings.ACCESS, AccessRestriction.READ_WRITE);
        this.getConfigManager().registerSetting(Settings.FUZZY_MODE, FuzzyMode.IGNORE_ALL);
        this.getConfigManager().registerSetting(Settings.STORAGE_FILTER, StorageFilter.EXTRACTABLE_ONLY);
        this.mySrc = new MachineSource(this);
    }
    
    @MENetworkEventSubscribe
    @Override
    public void powerRender(final MENetworkPowerStatusChange c) {
        this.updateStatus();
    }
    
    private void updateStatus() {
        final boolean currentActive = this.getProxy().isActive();
        if (this.wasActive != currentActive) {
            this.wasActive = currentActive;
            try {
                this.getProxy().getGrid().postEvent(new MENetworkCellArrayUpdate());
                this.getHost().markForUpdate();
            }
            catch (final GridAccessException ex) {}
        }
    }
    
    @MENetworkEventSubscribe
    public void updateChannels(final MENetworkChannelsChanged changedChannels) {
        this.updateStatus();
    }
    
    @Override
    protected int getUpgradeSlots() {
        return 5;
    }
    
    @Override
    public void updateSetting(final IConfigManager manager, final Enum settingName, final Enum newValue) {
        this.resetCache(true);
        this.getHost().markForSave();
    }
    
    @Override
    public void onChangeInventory(final IItemHandler inv, final int slot, final InvOperation mc, final ItemStack removedStack, final ItemStack newStack) {
        super.onChangeInventory(inv, slot, mc, removedStack, newStack);
        if (inv == this.Config) {
            this.resetCache(true);
        }
    }
    
    @Override
    public void upgradesChanged() {
        super.upgradesChanged();
        this.resetCache(true);
    }
    
    @Override
    public void readFromNBT(final NBTTagCompound data) {
        super.readFromNBT(data);
        this.Config.readFromNBT(data, "config");
        this.priority = data.func_74762_e("priority");
    }
    
    @Override
    public void writeToNBT(final NBTTagCompound data) {
        super.writeToNBT(data);
        this.Config.writeToNBT(data, "config");
        data.func_74768_a("priority", this.priority);
    }
    
    @Override
    public IItemHandler getInventoryByName(final String name) {
        if (name.equals("config")) {
            return (IItemHandler)this.Config;
        }
        return super.getInventoryByName(name);
    }
    
    private void resetCache(final boolean fullReset) {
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
    public boolean isValid(final Object verificationToken) {
        return this.handler == verificationToken;
    }
    
    @Override
    public void postChange(final IBaseMonitor<IAEItemStack> monitor, final Iterable<IAEItemStack> change, final IActionSource source) {
        try {
            if (this.getProxy().isActive()) {
                this.getProxy().getStorage().postAlterationOfStoredItems(AEApi.instance().storage().getStorageChannel(IItemStorageChannel.class), change, this.mySrc);
            }
        }
        catch (final GridAccessException ex) {}
    }
    
    @Override
    public void onListUpdate() {
    }
    
    @Override
    public void getBoxes(final IPartCollisionHelper bch) {
        bch.addBox(3.0, 3.0, 15.0, 13.0, 13.0, 16.0);
        bch.addBox(2.0, 2.0, 14.0, 14.0, 14.0, 15.0);
        bch.addBox(5.0, 5.0, 12.0, 11.0, 11.0, 14.0);
    }
    
    @Override
    public void onNeighborChanged(final IBlockAccess w, final BlockPos pos, final BlockPos neighbor) {
        if (pos.func_177972_a(this.getSide().getFacing()).equals((Object)neighbor)) {
            final TileEntity te = w.func_175625_s(neighbor);
            if (te == null) {
                this.resetCache(true);
                this.resetCache();
            }
            else {
                this.resetCache(false);
            }
        }
    }
    
    @Override
    public float getCableConnectionLength(final AECableType cable) {
        return 4.0f;
    }
    
    @Override
    public boolean onPartActivate(final EntityPlayer player, final EnumHand hand, final Vec3d pos) {
        if (Platform.isServer()) {
            Platform.openGUI(player, this.getHost().getTile(), this.getSide(), GuiBridge.GUI_STORAGEBUS);
        }
        return true;
    }
    
    @Override
    public TickingRequest getTickingRequest(final IGridNode node) {
        return new TickingRequest(TickRates.StorageBus.getMin(), TickRates.StorageBus.getMax(), this.monitor == null, true);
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
    
    private void resetCache() {
        final boolean fullReset = this.resetCacheLogic == 2;
        this.resetCacheLogic = 0;
        final IMEInventory<IAEItemStack> in = this.getInternalHandler();
        IItemList<IAEItemStack> before = AEApi.instance().storage().getStorageChannel(IItemStorageChannel.class).createList();
        if (in != null) {
            before = in.getAvailableItems(before);
        }
        this.cached = false;
        if (fullReset) {
            this.handlerHash = 0;
        }
        final IMEInventory<IAEItemStack> out = this.getInternalHandler();
        if (in != out) {
            IItemList<IAEItemStack> after = AEApi.instance().storage().getStorageChannel(IItemStorageChannel.class).createList();
            if (out != null) {
                after = out.getAvailableItems(after);
            }
            Platform.postListChanges(before, after, this, this.mySrc);
        }
    }
    
    private IMEInventory<IAEItemStack> getInventoryWrapper(final TileEntity target) {
        final EnumFacing targetSide = this.getSide().getFacing().func_176734_d();
        final IStorageMonitorableAccessor accessor = (IStorageMonitorableAccessor)target.getCapability((Capability)Capabilities.STORAGE_MONITORABLE_ACCESSOR, targetSide);
        if (accessor != null) {
            final IStorageMonitorable inventory = accessor.getInventory(this.mySrc);
            if (inventory != null) {
                return (IMEInventory<IAEItemStack>)inventory.getInventory((IStorageChannel<IAEStack>)AEApi.instance().storage().getStorageChannel((Class<IStorageChannel<T>>)IItemStorageChannel.class));
            }
            return null;
        }
        else {
            final IItemHandler handlerExt = (IItemHandler)target.getCapability(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY, targetSide);
            if (handlerExt != null) {
                return new ItemHandlerAdapter(handlerExt, this);
            }
            return null;
        }
    }
    
    private int createHandlerHash(final TileEntity target) {
        if (target == null) {
            return 0;
        }
        final EnumFacing targetSide = this.getSide().getFacing().func_176734_d();
        if (target.hasCapability((Capability)Capabilities.STORAGE_MONITORABLE_ACCESSOR, targetSide)) {
            return Objects.hash(target, target.getCapability((Capability)Capabilities.STORAGE_MONITORABLE_ACCESSOR, targetSide));
        }
        final IItemHandler itemHandler = (IItemHandler)target.getCapability(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY, targetSide);
        if (itemHandler != null) {
            return Objects.hash(target, itemHandler, itemHandler.getSlots());
        }
        return 0;
    }
    
    public MEInventoryHandler<IAEItemStack> getInternalHandler() {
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
            final IMEInventory<IAEItemStack> inv = this.getInventoryWrapper(target);
            if (inv instanceof MEMonitorIInventory) {
                final MEMonitorIInventory h = (MEMonitorIInventory)inv;
                h.setMode((StorageFilter)this.getConfigManager().getSetting(Settings.STORAGE_FILTER));
            }
            if (inv instanceof ITickingMonitor) {
                (this.monitor = (ITickingMonitor)inv).setActionSource(new MachineSource(this));
            }
            if (inv != null) {
                this.checkInterfaceVsStorageBus(target, this.getSide().getOpposite());
                (this.handler = new MEInventoryHandler<IAEItemStack>(inv, AEApi.instance().storage().getStorageChannel(IItemStorageChannel.class))).setBaseAccess((AccessRestriction)this.getConfigManager().getSetting(Settings.ACCESS));
                this.handler.setWhitelist((this.getInstalledUpgrades(Upgrades.INVERTER) > 0) ? IncludeExclude.BLACKLIST : IncludeExclude.WHITELIST);
                this.handler.setPriority(this.priority);
                final IItemList<IAEItemStack> priorityList = AEApi.instance().storage().getStorageChannel(IItemStorageChannel.class).createList();
                for (int slotsToUse = 18 + this.getInstalledUpgrades(Upgrades.CAPACITY) * 9, x = 0; x < this.Config.getSlots() && x < slotsToUse; ++x) {
                    final IAEItemStack is = this.Config.getAEStackInSlot(x);
                    if (is != null) {
                        priorityList.add(is);
                    }
                }
                if (this.getInstalledUpgrades(Upgrades.FUZZY) > 0) {
                    this.handler.setPartitionList(new FuzzyPriorityList<IAEItemStack>(priorityList, (FuzzyMode)this.getConfigManager().getSetting(Settings.FUZZY_MODE)));
                }
                else {
                    this.handler.setPartitionList(new PrecisePriorityList<IAEItemStack>(priorityList));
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
        if (channel == AEApi.instance().storage().getStorageChannel(IItemStorageChannel.class)) {
            final IMEInventoryHandler<IAEItemStack> out = this.getProxy().isActive() ? this.getInternalHandler() : null;
            if (out != null) {
                return (List<IMEInventoryHandler>)Collections.singletonList(out);
            }
        }
        return (List<IMEInventoryHandler>)Collections.emptyList();
    }
    
    @Override
    public int getPriority() {
        return this.priority;
    }
    
    @Override
    public void setPriority(final int newValue) {
        this.priority = newValue;
        this.getHost().markForSave();
        this.resetCache(true);
    }
    
    @Override
    public void blinkCell(final int slot) {
    }
    
    @Override
    public void saveChanges(final ICellInventory<?> cellInventory) {
    }
    
    @Override
    public IPartModel getStaticModels() {
        if (this.isActive() && this.isPowered()) {
            return PartStorageBus.MODELS_HAS_CHANNEL;
        }
        if (this.isPowered()) {
            return PartStorageBus.MODELS_ON;
        }
        return PartStorageBus.MODELS_OFF;
    }
    
    @Override
    public ItemStack getItemStackRepresentation() {
        return AEApi.instance().definitions().parts().storageBus().maybeStack(1).orElse(ItemStack.field_190927_a);
    }
    
    @Override
    public GuiBridge getGuiBridge() {
        return GuiBridge.GUI_STORAGEBUS;
    }
    
    static {
        MODEL_BASE = new ResourceLocation("appliedenergistics2", "part/storage_bus_base");
        MODELS_OFF = new PartModel(new ResourceLocation[] { PartStorageBus.MODEL_BASE, new ResourceLocation("appliedenergistics2", "part/storage_bus_off") });
        MODELS_ON = new PartModel(new ResourceLocation[] { PartStorageBus.MODEL_BASE, new ResourceLocation("appliedenergistics2", "part/storage_bus_on") });
        MODELS_HAS_CHANNEL = new PartModel(new ResourceLocation[] { PartStorageBus.MODEL_BASE, new ResourceLocation("appliedenergistics2", "part/storage_bus_has_channel") });
    }
}
