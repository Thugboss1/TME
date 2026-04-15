// 
// Decompiled by Procyon v0.6.0
// 

package appeng.fluids.parts;

import net.minecraft.nbt.NBTTagCompound;
import appeng.api.parts.IPartModel;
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
import java.util.Iterator;
import net.minecraft.tileentity.TileEntity;
import appeng.util.Platform;
import appeng.api.storage.IMEMonitor;
import appeng.api.networking.storage.IBaseMonitor;
import appeng.me.GridAccessException;
import appeng.api.networking.events.MENetworkPowerStatusChange;
import appeng.api.networking.events.MENetworkEventSubscribe;
import appeng.api.networking.events.MENetworkChannelsChanged;
import appeng.fluids.util.IAEFluidTank;
import appeng.api.storage.channels.IFluidStorageChannel;
import appeng.api.AEApi;
import appeng.api.storage.IStorageChannel;
import appeng.api.networking.security.IActionSource;
import appeng.api.storage.data.IAEStack;
import appeng.api.storage.data.IItemList;
import appeng.api.util.IConfigManager;
import appeng.api.config.RedstoneMode;
import appeng.api.config.Settings;
import net.minecraft.item.ItemStack;
import appeng.fluids.util.AEFluidInventory;
import appeng.api.networking.storage.IStackWatcher;
import appeng.parts.PartModel;
import appeng.items.parts.PartModels;
import net.minecraft.util.ResourceLocation;
import appeng.api.storage.data.IAEFluidStack;
import appeng.api.storage.IMEMonitorHandlerReceiver;
import appeng.fluids.util.IAEFluidInventory;
import appeng.util.IConfigManagerHost;
import appeng.api.networking.storage.IStackWatcherHost;
import appeng.parts.automation.PartUpgradeable;

public class PartFluidLevelEmitter extends PartUpgradeable implements IStackWatcherHost, IConfigManagerHost, IAEFluidInventory, IMEMonitorHandlerReceiver<IAEFluidStack>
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
    private boolean prevState;
    private long lastReportedValue;
    private long reportingValue;
    private IStackWatcher stackWatcher;
    private final AEFluidInventory config;
    
    public PartFluidLevelEmitter(final ItemStack is) {
        super(is);
        this.prevState = false;
        this.lastReportedValue = 0L;
        this.reportingValue = 0L;
        this.stackWatcher = null;
        this.config = new AEFluidInventory(this, 1);
        this.getConfigManager().registerSetting(Settings.REDSTONE_EMITTER, RedstoneMode.HIGH_SIGNAL);
    }
    
    public long getReportingValue() {
        return this.reportingValue;
    }
    
    public void setReportingValue(final long v) {
        this.reportingValue = v;
        this.updateState();
    }
    
    @Override
    public void updateSetting(final IConfigManager manager, final Enum settingName, final Enum newValue) {
        this.configureWatchers();
    }
    
    @Override
    public void updateWatcher(final IStackWatcher newWatcher) {
        this.stackWatcher = newWatcher;
        this.configureWatchers();
    }
    
    @Override
    public void onStackChange(final IItemList<?> o, final IAEStack<?> fullStack, final IAEStack<?> diffStack, final IActionSource src, final IStorageChannel<?> chan) {
        if (chan == AEApi.instance().storage().getStorageChannel(IFluidStorageChannel.class) && fullStack.equals(this.config.getFluidInSlot(0))) {
            this.lastReportedValue = fullStack.getStackSize();
            this.updateState();
        }
    }
    
    @Override
    public void onFluidInventoryChanged(final IAEFluidTank inv, final int slot) {
        this.configureWatchers();
    }
    
    @MENetworkEventSubscribe
    public void channelChanged(final MENetworkChannelsChanged c) {
        this.updateState();
    }
    
    @MENetworkEventSubscribe
    public void powerChanged(final MENetworkPowerStatusChange c) {
        this.updateState();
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
    protected int populateFlags(final int cf) {
        return cf | (this.prevState ? 4 : 0);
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
    public void postChange(final IBaseMonitor<IAEFluidStack> monitor, final Iterable<IAEFluidStack> change, final IActionSource actionSource) {
        this.updateReportingValue((IMEMonitor)monitor);
    }
    
    @Override
    public void onListUpdate() {
        try {
            final IStorageChannel<IAEFluidStack> channel = AEApi.instance().storage().getStorageChannel(IFluidStorageChannel.class);
            final IMEMonitor<IAEFluidStack> inventory = this.getProxy().getStorage().getInventory(channel);
            this.updateReportingValue(inventory);
        }
        catch (final GridAccessException ex) {}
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
    
    private void configureWatchers() {
        final IFluidStorageChannel channel = AEApi.instance().storage().getStorageChannel(IFluidStorageChannel.class);
        if (this.stackWatcher != null) {
            this.stackWatcher.reset();
            final IAEFluidStack myStack = this.config.getFluidInSlot(0);
            try {
                if (myStack != null) {
                    this.getProxy().getStorage().getInventory((IStorageChannel<IAEStack>)channel).removeListener((IMEMonitorHandlerReceiver<IAEStack>)this);
                    this.stackWatcher.add(myStack);
                }
                else {
                    this.getProxy().getStorage().getInventory((IStorageChannel<IAEStack>)channel).addListener((IMEMonitorHandlerReceiver<IAEStack>)this, this.getProxy().getGrid());
                }
                final IMEMonitor<IAEFluidStack> inventory = this.getProxy().getStorage().getInventory((IStorageChannel<IAEFluidStack>)channel);
                this.updateReportingValue(inventory);
            }
            catch (final GridAccessException ex) {}
        }
    }
    
    private void updateReportingValue(final IMEMonitor<IAEFluidStack> monitor) {
        final IAEFluidStack myStack = this.config.getFluidInSlot(0);
        if (myStack == null) {
            this.lastReportedValue = 0L;
            for (final IAEFluidStack st : monitor.getStorageList()) {
                this.lastReportedValue += st.getStackSize();
            }
        }
        else {
            final IAEFluidStack r = monitor.getStorageList().findPrecise(myStack);
            if (r == null) {
                this.lastReportedValue = 0L;
            }
            else {
                this.lastReportedValue = r.getStackSize();
            }
        }
        this.updateState();
    }
    
    private boolean isLevelEmitterOn() {
        if (Platform.isClient()) {
            return (this.getClientFlags() & 0x4) == 0x4;
        }
        if (!this.getProxy().isActive()) {
            return false;
        }
        final boolean flipState = this.getConfigManager().getSetting(Settings.REDSTONE_EMITTER) == RedstoneMode.LOW_SIGNAL;
        return flipState ? (this.reportingValue > this.lastReportedValue) : (this.reportingValue <= this.lastReportedValue);
    }
    
    @Override
    public AECableType getCableConnectionType(final AEPartLocation dir) {
        return AECableType.SMART;
    }
    
    @Override
    public float getCableConnectionLength(final AECableType cable) {
        return 16.0f;
    }
    
    @Override
    public boolean canConnectRedstone() {
        return true;
    }
    
    @Override
    public void getBoxes(final IPartCollisionHelper bch) {
        bch.addBox(7.0, 7.0, 11.0, 9.0, 9.0, 16.0);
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
    public boolean onPartActivate(final EntityPlayer player, final EnumHand hand, final Vec3d pos) {
        if (Platform.isServer()) {
            Platform.openGUI(player, this.getHost().getTile(), this.getSide(), GuiBridge.GUI_FLUID_LEVEL_EMITTER);
        }
        return true;
    }
    
    @Override
    public IPartModel getStaticModels() {
        if (this.isActive() && this.isPowered()) {
            return this.isLevelEmitterOn() ? PartFluidLevelEmitter.MODEL_ON_HAS_CHANNEL : PartFluidLevelEmitter.MODEL_OFF_HAS_CHANNEL;
        }
        if (this.isPowered()) {
            return this.isLevelEmitterOn() ? PartFluidLevelEmitter.MODEL_ON_ON : PartFluidLevelEmitter.MODEL_OFF_ON;
        }
        return this.isLevelEmitterOn() ? PartFluidLevelEmitter.MODEL_ON_OFF : PartFluidLevelEmitter.MODEL_OFF_OFF;
    }
    
    public IAEFluidTank getConfig() {
        return this.config;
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
    
    static {
        MODEL_BASE_OFF = new ResourceLocation("appliedenergistics2", "part/level_emitter_base_off");
        MODEL_BASE_ON = new ResourceLocation("appliedenergistics2", "part/level_emitter_base_on");
        MODEL_STATUS_OFF = new ResourceLocation("appliedenergistics2", "part/level_emitter_status_off");
        MODEL_STATUS_ON = new ResourceLocation("appliedenergistics2", "part/level_emitter_status_on");
        MODEL_STATUS_HAS_CHANNEL = new ResourceLocation("appliedenergistics2", "part/level_emitter_status_has_channel");
        MODEL_OFF_OFF = new PartModel(new ResourceLocation[] { PartFluidLevelEmitter.MODEL_BASE_OFF, PartFluidLevelEmitter.MODEL_STATUS_OFF });
        MODEL_OFF_ON = new PartModel(new ResourceLocation[] { PartFluidLevelEmitter.MODEL_BASE_OFF, PartFluidLevelEmitter.MODEL_STATUS_ON });
        MODEL_OFF_HAS_CHANNEL = new PartModel(new ResourceLocation[] { PartFluidLevelEmitter.MODEL_BASE_OFF, PartFluidLevelEmitter.MODEL_STATUS_HAS_CHANNEL });
        MODEL_ON_OFF = new PartModel(new ResourceLocation[] { PartFluidLevelEmitter.MODEL_BASE_ON, PartFluidLevelEmitter.MODEL_STATUS_OFF });
        MODEL_ON_ON = new PartModel(new ResourceLocation[] { PartFluidLevelEmitter.MODEL_BASE_ON, PartFluidLevelEmitter.MODEL_STATUS_ON });
        MODEL_ON_HAS_CHANNEL = new PartModel(new ResourceLocation[] { PartFluidLevelEmitter.MODEL_BASE_ON, PartFluidLevelEmitter.MODEL_STATUS_HAS_CHANNEL });
    }
}
