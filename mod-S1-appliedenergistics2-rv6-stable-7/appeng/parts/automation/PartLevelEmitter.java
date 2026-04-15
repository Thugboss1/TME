// 
// Decompiled by Procyon v0.6.0
// 

package appeng.parts.automation;

import appeng.api.parts.IPartModel;
import appeng.api.networking.crafting.ICraftingProviderHelper;
import net.minecraft.inventory.InventoryCrafting;
import appeng.api.networking.crafting.ICraftingPatternDetails;
import net.minecraft.nbt.NBTTagCompound;
import appeng.util.inv.InvOperation;
import net.minecraftforge.items.IItemHandler;
import appeng.api.util.IConfigManager;
import appeng.core.sync.GuiBridge;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.EnumParticleTypes;
import java.util.Random;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import appeng.api.parts.IPartCollisionHelper;
import appeng.api.util.AECableType;
import appeng.api.util.AEPartLocation;
import appeng.api.networking.storage.IBaseMonitor;
import appeng.api.networking.energy.IEnergyGrid;
import appeng.api.networking.security.IActionSource;
import appeng.api.storage.data.IItemList;
import java.util.Collection;
import java.util.Iterator;
import appeng.api.storage.IMEMonitor;
import appeng.api.storage.IStorageChannel;
import appeng.api.storage.channels.IItemStorageChannel;
import appeng.api.AEApi;
import appeng.api.storage.data.IAEStack;
import appeng.api.networking.events.MENetworkEvent;
import appeng.api.networking.events.MENetworkCraftingPatternChange;
import appeng.api.networking.crafting.ICraftingGrid;
import appeng.api.networking.events.MENetworkChannelsChanged;
import appeng.me.GridAccessException;
import appeng.api.config.Upgrades;
import net.minecraft.tileentity.TileEntity;
import appeng.util.Platform;
import appeng.api.networking.events.MENetworkEventSubscribe;
import appeng.api.networking.events.MENetworkPowerStatusChange;
import appeng.api.config.YesNo;
import appeng.api.config.LevelType;
import appeng.api.config.FuzzyMode;
import appeng.api.config.RedstoneMode;
import appeng.api.config.Settings;
import appeng.util.inv.IAEAppEngInventory;
import net.minecraft.item.ItemStack;
import appeng.api.networking.crafting.ICraftingWatcher;
import appeng.api.networking.energy.IEnergyWatcher;
import appeng.api.networking.storage.IStackWatcher;
import appeng.tile.inventory.AppEngInternalAEInventory;
import appeng.parts.PartModel;
import appeng.items.parts.PartModels;
import net.minecraft.util.ResourceLocation;
import appeng.api.networking.crafting.ICraftingProvider;
import appeng.api.storage.data.IAEItemStack;
import appeng.api.storage.IMEMonitorHandlerReceiver;
import appeng.api.networking.crafting.ICraftingWatcherHost;
import appeng.api.networking.storage.IStackWatcherHost;
import appeng.api.networking.energy.IEnergyWatcherHost;

public class PartLevelEmitter extends PartUpgradeable implements IEnergyWatcherHost, IStackWatcherHost, ICraftingWatcherHost, IMEMonitorHandlerReceiver<IAEItemStack>, ICraftingProvider
{
    @PartModels
    public static final ResourceLocation MODEL_BASE_OFF;
    @PartModels
    public static final ResourceLocation MODEL_BASE_ON;
    @PartModels
    public static final ResourceLocation MODEL_STATUS_OFF;
    @PartModels
    public static final ResourceLocation MODEL_STATUS_ON;
    @PartModels
    public static final ResourceLocation MODEL_STATUS_HAS_CHANNEL;
    public static final PartModel MODEL_OFF_OFF;
    public static final PartModel MODEL_OFF_ON;
    public static final PartModel MODEL_OFF_HAS_CHANNEL;
    public static final PartModel MODEL_ON_OFF;
    public static final PartModel MODEL_ON_ON;
    public static final PartModel MODEL_ON_HAS_CHANNEL;
    private static final int FLAG_ON = 4;
    private final AppEngInternalAEInventory config;
    private boolean prevState;
    private long lastReportedValue;
    private long reportingValue;
    private IStackWatcher myWatcher;
    private IEnergyWatcher myEnergyWatcher;
    private ICraftingWatcher myCraftingWatcher;
    private double centerX;
    private double centerY;
    private double centerZ;
    
    public PartLevelEmitter(final ItemStack is) {
        super(is);
        this.config = new AppEngInternalAEInventory(this, 1);
        this.prevState = false;
        this.lastReportedValue = 0L;
        this.reportingValue = 0L;
        this.getConfigManager().registerSetting(Settings.REDSTONE_EMITTER, RedstoneMode.HIGH_SIGNAL);
        this.getConfigManager().registerSetting(Settings.FUZZY_MODE, FuzzyMode.IGNORE_ALL);
        this.getConfigManager().registerSetting(Settings.LEVEL_TYPE, LevelType.ITEM_LEVEL);
        this.getConfigManager().registerSetting(Settings.CRAFT_VIA_REDSTONE, YesNo.NO);
    }
    
    public long getReportingValue() {
        return this.reportingValue;
    }
    
    public void setReportingValue(final long v) {
        this.reportingValue = v;
        if (this.getConfigManager().getSetting(Settings.LEVEL_TYPE) == LevelType.ENERGY_LEVEL) {
            this.configureWatchers();
        }
        else {
            this.updateState();
        }
    }
    
    @MENetworkEventSubscribe
    public void powerChanged(final MENetworkPowerStatusChange c) {
        this.updateState();
    }
    
    private void updateState() {
        final boolean isOn = this.isLevelEmitterOn();
        if (this.prevState != isOn) {
            this.getHost().markForUpdate();
            final TileEntity te = this.getHost().getTile();
            this.prevState = isOn;
            Platform.notifyBlocksOfNeighbors(te.func_145831_w(), te.func_174877_v());
            Platform.notifyBlocksOfNeighbors(te.func_145831_w(), te.func_174877_v().func_177972_a(this.getSide().getFacing()));
        }
    }
    
    public boolean isLevelEmitterOn() {
        if (Platform.isClient()) {
            return (this.getClientFlags() & 0x4) == 0x4;
        }
        if (!this.getProxy().isActive()) {
            return false;
        }
        if (this.getInstalledUpgrades(Upgrades.CRAFTING) > 0) {
            try {
                return this.getProxy().getCrafting().isRequesting(this.config.getAEStackInSlot(0));
            }
            catch (final GridAccessException ex) {
                return this.prevState;
            }
        }
        final boolean flipState = this.getConfigManager().getSetting(Settings.REDSTONE_EMITTER) == RedstoneMode.LOW_SIGNAL;
        return flipState ? (this.reportingValue >= this.lastReportedValue + 1L) : (this.reportingValue < this.lastReportedValue + 1L);
    }
    
    @MENetworkEventSubscribe
    public void channelChanged(final MENetworkChannelsChanged c) {
        this.updateState();
    }
    
    @Override
    protected int populateFlags(final int cf) {
        return cf | (this.prevState ? 4 : 0);
    }
    
    @Override
    public void updateWatcher(final ICraftingWatcher newWatcher) {
        this.myCraftingWatcher = newWatcher;
        this.configureWatchers();
    }
    
    @Override
    public void onRequestChange(final ICraftingGrid craftingGrid, final IAEItemStack what) {
        this.updateState();
    }
    
    private void configureWatchers() {
        final IAEItemStack myStack = this.config.getAEStackInSlot(0);
        if (this.myWatcher != null) {
            this.myWatcher.reset();
        }
        if (this.myEnergyWatcher != null) {
            this.myEnergyWatcher.reset();
        }
        if (this.myCraftingWatcher != null) {
            this.myCraftingWatcher.reset();
        }
        try {
            this.getProxy().getGrid().postEvent(new MENetworkCraftingPatternChange(this, this.getProxy().getNode()));
        }
        catch (final GridAccessException ex) {}
        if (this.getInstalledUpgrades(Upgrades.CRAFTING) > 0) {
            if (this.myCraftingWatcher != null && myStack != null) {
                this.myCraftingWatcher.add(myStack);
            }
            return;
        }
        if (this.getConfigManager().getSetting(Settings.LEVEL_TYPE) == LevelType.ENERGY_LEVEL) {
            if (this.myEnergyWatcher != null) {
                this.myEnergyWatcher.add((double)this.reportingValue);
            }
            try {
                this.lastReportedValue = (long)this.getProxy().getEnergy().getStoredPower();
                this.updateState();
                this.getProxy().getStorage().getInventory((IStorageChannel<IAEStack>)AEApi.instance().storage().getStorageChannel((Class<IStorageChannel<T>>)IItemStorageChannel.class)).removeListener((IMEMonitorHandlerReceiver<IAEStack>)this);
            }
            catch (final GridAccessException ex2) {}
            return;
        }
        try {
            if (this.getInstalledUpgrades(Upgrades.FUZZY) > 0 || myStack == null) {
                this.getProxy().getStorage().getInventory((IStorageChannel<IAEStack>)AEApi.instance().storage().getStorageChannel((Class<IStorageChannel<T>>)IItemStorageChannel.class)).addListener((IMEMonitorHandlerReceiver<IAEStack>)this, this.getProxy().getGrid());
            }
            else {
                this.getProxy().getStorage().getInventory((IStorageChannel<IAEStack>)AEApi.instance().storage().getStorageChannel((Class<IStorageChannel<T>>)IItemStorageChannel.class)).removeListener((IMEMonitorHandlerReceiver<IAEStack>)this);
                if (this.myWatcher != null) {
                    this.myWatcher.add(myStack);
                }
            }
            this.updateReportingValue(this.getProxy().getStorage().getInventory((IStorageChannel<IAEItemStack>)AEApi.instance().storage().getStorageChannel((Class<IStorageChannel<T>>)IItemStorageChannel.class)));
        }
        catch (final GridAccessException ex3) {}
    }
    
    private void updateReportingValue(final IMEMonitor<IAEItemStack> monitor) {
        final IAEItemStack myStack = this.config.getAEStackInSlot(0);
        if (myStack == null) {
            this.lastReportedValue = 0L;
            for (final IAEItemStack st : monitor.getStorageList()) {
                this.lastReportedValue += st.getStackSize();
            }
        }
        else if (this.getInstalledUpgrades(Upgrades.FUZZY) > 0) {
            this.lastReportedValue = 0L;
            final FuzzyMode fzMode = (FuzzyMode)this.getConfigManager().getSetting(Settings.FUZZY_MODE);
            final Collection<IAEItemStack> fuzzyList = monitor.getStorageList().findFuzzy(myStack, fzMode);
            for (final IAEItemStack st2 : fuzzyList) {
                this.lastReportedValue += st2.getStackSize();
            }
        }
        else {
            final IAEItemStack r = monitor.getStorageList().findPrecise(myStack);
            if (r == null) {
                this.lastReportedValue = 0L;
            }
            else {
                this.lastReportedValue = r.getStackSize();
            }
        }
        this.updateState();
    }
    
    @Override
    public void updateWatcher(final IStackWatcher newWatcher) {
        this.myWatcher = newWatcher;
        this.configureWatchers();
    }
    
    @Override
    public void onStackChange(final IItemList o, final IAEStack fullStack, final IAEStack diffStack, final IActionSource src, final IStorageChannel chan) {
        if (chan == AEApi.instance().storage().getStorageChannel(IItemStorageChannel.class) && fullStack.equals(this.config.getAEStackInSlot(0)) && this.getInstalledUpgrades(Upgrades.FUZZY) == 0) {
            this.lastReportedValue = fullStack.getStackSize();
            this.updateState();
        }
    }
    
    @Override
    public void updateWatcher(final IEnergyWatcher newWatcher) {
        this.myEnergyWatcher = newWatcher;
        this.configureWatchers();
    }
    
    @Override
    public void onThresholdPass(final IEnergyGrid energyGrid) {
        this.lastReportedValue = (long)energyGrid.getStoredPower();
        this.updateState();
    }
    
    @Override
    public boolean isValid(final Object effectiveGrid) {
        try {
            return this.getProxy().getGrid() == effectiveGrid;
        }
        catch (final GridAccessException e) {
            return false;
        }
    }
    
    @Override
    public void postChange(final IBaseMonitor<IAEItemStack> monitor, final Iterable<IAEItemStack> change, final IActionSource actionSource) {
        this.updateReportingValue((IMEMonitor)monitor);
    }
    
    @Override
    public void onListUpdate() {
        try {
            this.updateReportingValue(this.getProxy().getStorage().getInventory((IStorageChannel<IAEItemStack>)AEApi.instance().storage().getStorageChannel((Class<IStorageChannel<T>>)IItemStorageChannel.class)));
        }
        catch (final GridAccessException ex) {}
    }
    
    @Override
    public AECableType getCableConnectionType(final AEPartLocation dir) {
        return AECableType.SMART;
    }
    
    @Override
    public void getBoxes(final IPartCollisionHelper bch) {
        bch.addBox(7.0, 7.0, 11.0, 9.0, 9.0, 16.0);
    }
    
    @Override
    public int isProvidingStrongPower() {
        return this.prevState ? 15 : 0;
    }
    
    @Override
    public int isProvidingWeakPower() {
        return this.prevState ? 15 : 0;
    }
    
    @Override
    public void randomDisplayTick(final World world, final BlockPos pos, final Random r) {
        if (this.isLevelEmitterOn()) {
            final AEPartLocation d = this.getSide();
            final double d2 = d.xOffset * 0.45f + (r.nextFloat() - 0.5f) * 0.2;
            final double d3 = d.yOffset * 0.45f + (r.nextFloat() - 0.5f) * 0.2;
            final double d4 = d.zOffset * 0.45f + (r.nextFloat() - 0.5f) * 0.2;
            world.func_175688_a(EnumParticleTypes.REDSTONE, 0.5 + pos.func_177958_n() + d2, 0.5 + pos.func_177956_o() + d3, 0.5 + pos.func_177952_p() + d4, 0.0, 0.0, 0.0, new int[0]);
        }
    }
    
    @Override
    public float getCableConnectionLength(final AECableType cable) {
        return 16.0f;
    }
    
    @Override
    public boolean onPartActivate(final EntityPlayer player, final EnumHand hand, final Vec3d pos) {
        if (Platform.isServer()) {
            Platform.openGUI(player, this.getHost().getTile(), this.getSide(), GuiBridge.GUI_LEVEL_EMITTER);
        }
        return true;
    }
    
    @Override
    public void updateSetting(final IConfigManager manager, final Enum settingName, final Enum newValue) {
        this.configureWatchers();
    }
    
    @Override
    public void onChangeInventory(final IItemHandler inv, final int slot, final InvOperation mc, final ItemStack removedStack, final ItemStack newStack) {
        if (inv == this.config) {
            this.configureWatchers();
        }
        super.onChangeInventory(inv, slot, mc, removedStack, newStack);
    }
    
    @Override
    public void upgradesChanged() {
        this.configureWatchers();
    }
    
    @Override
    public boolean canConnectRedstone() {
        return true;
    }
    
    @Override
    public void readFromNBT(final NBTTagCompound data) {
        super.readFromNBT(data);
        this.lastReportedValue = data.func_74763_f("lastReportedValue");
        this.reportingValue = data.func_74763_f("reportingValue");
        this.prevState = data.func_74767_n("prevState");
        this.config.readFromNBT(data, "config");
    }
    
    @Override
    public void writeToNBT(final NBTTagCompound data) {
        super.writeToNBT(data);
        data.func_74772_a("lastReportedValue", this.lastReportedValue);
        data.func_74772_a("reportingValue", this.reportingValue);
        data.func_74757_a("prevState", this.prevState);
        this.config.writeToNBT(data, "config");
    }
    
    @Override
    public IItemHandler getInventoryByName(final String name) {
        if (name.equals("config")) {
            return (IItemHandler)this.config;
        }
        return super.getInventoryByName(name);
    }
    
    @Override
    public boolean pushPattern(final ICraftingPatternDetails patternDetails, final InventoryCrafting table) {
        return false;
    }
    
    @Override
    public boolean isBusy() {
        return true;
    }
    
    @Override
    public void provideCrafting(final ICraftingProviderHelper craftingTracker) {
        if (this.getInstalledUpgrades(Upgrades.CRAFTING) > 0 && this.getConfigManager().getSetting(Settings.CRAFT_VIA_REDSTONE) == YesNo.YES) {
            final IAEItemStack what = this.config.getAEStackInSlot(0);
            if (what != null) {
                craftingTracker.setEmitable(what);
            }
        }
    }
    
    @Override
    public IPartModel getStaticModels() {
        if (this.isActive() && this.isPowered()) {
            return this.isLevelEmitterOn() ? PartLevelEmitter.MODEL_ON_HAS_CHANNEL : PartLevelEmitter.MODEL_OFF_HAS_CHANNEL;
        }
        if (this.isPowered()) {
            return this.isLevelEmitterOn() ? PartLevelEmitter.MODEL_ON_ON : PartLevelEmitter.MODEL_OFF_ON;
        }
        return this.isLevelEmitterOn() ? PartLevelEmitter.MODEL_ON_OFF : PartLevelEmitter.MODEL_OFF_OFF;
    }
    
    static {
        MODEL_BASE_OFF = new ResourceLocation("appliedenergistics2", "part/level_emitter_base_off");
        MODEL_BASE_ON = new ResourceLocation("appliedenergistics2", "part/level_emitter_base_on");
        MODEL_STATUS_OFF = new ResourceLocation("appliedenergistics2", "part/level_emitter_status_off");
        MODEL_STATUS_ON = new ResourceLocation("appliedenergistics2", "part/level_emitter_status_on");
        MODEL_STATUS_HAS_CHANNEL = new ResourceLocation("appliedenergistics2", "part/level_emitter_status_has_channel");
        MODEL_OFF_OFF = new PartModel(new ResourceLocation[] { PartLevelEmitter.MODEL_BASE_OFF, PartLevelEmitter.MODEL_STATUS_OFF });
        MODEL_OFF_ON = new PartModel(new ResourceLocation[] { PartLevelEmitter.MODEL_BASE_OFF, PartLevelEmitter.MODEL_STATUS_ON });
        MODEL_OFF_HAS_CHANNEL = new PartModel(new ResourceLocation[] { PartLevelEmitter.MODEL_BASE_OFF, PartLevelEmitter.MODEL_STATUS_HAS_CHANNEL });
        MODEL_ON_OFF = new PartModel(new ResourceLocation[] { PartLevelEmitter.MODEL_BASE_ON, PartLevelEmitter.MODEL_STATUS_OFF });
        MODEL_ON_ON = new PartModel(new ResourceLocation[] { PartLevelEmitter.MODEL_BASE_ON, PartLevelEmitter.MODEL_STATUS_ON });
        MODEL_ON_HAS_CHANNEL = new PartModel(new ResourceLocation[] { PartLevelEmitter.MODEL_BASE_ON, PartLevelEmitter.MODEL_STATUS_HAS_CHANNEL });
    }
}
