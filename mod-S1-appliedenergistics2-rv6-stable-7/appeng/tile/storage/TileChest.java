// 
// Decompiled by Procyon v0.6.0
// 

package appeng.tile.storage;

import appeng.fluids.util.AEFluidStack;
import appeng.api.storage.data.IAEFluidStack;
import net.minecraftforge.fluids.FluidStack;
import net.minecraftforge.fluids.capability.FluidTankProperties;
import net.minecraftforge.fluids.capability.IFluidTankProperties;
import appeng.api.storage.IStorageMonitorable;
import appeng.api.storage.IStorageMonitorableAccessor;
import appeng.api.networking.IGrid;
import appeng.api.networking.IGridNode;
import appeng.api.networking.IGridCache;
import appeng.api.networking.security.ISecurityGrid;
import appeng.api.config.SecurityPermissions;
import appeng.me.helpers.MEMonitorHandler;
import appeng.api.networking.storage.IBaseMonitor;
import appeng.core.sync.GuiBridge;
import javax.annotation.Nullable;
import appeng.capabilities.Capabilities;
import net.minecraftforge.fluids.capability.CapabilityFluidHandler;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraft.tileentity.TileEntity;
import appeng.api.storage.ICellInventory;
import appeng.api.storage.ICellGuiHandler;
import appeng.api.implementations.tiles.IChestOrDrive;
import net.minecraft.entity.player.EntityPlayer;
import java.util.Collections;
import java.util.List;
import appeng.api.networking.energy.IEnergySource;
import appeng.util.item.AEItemStack;
import appeng.api.storage.channels.IItemStorageChannel;
import javax.annotation.Nonnull;
import net.minecraft.util.EnumFacing;
import appeng.api.networking.storage.IStorageGrid;
import appeng.util.inv.InvOperation;
import appeng.api.storage.IMEMonitor;
import appeng.api.networking.events.MENetworkChannelsChanged;
import appeng.api.networking.events.MENetworkEventSubscribe;
import appeng.api.networking.events.MENetworkPowerStatusChange;
import net.minecraft.nbt.NBTTagCompound;
import java.io.IOException;
import io.netty.buffer.ByteBuf;
import appeng.util.helpers.ItemHandlerUtil;
import appeng.api.networking.energy.IEnergyGrid;
import appeng.api.config.Actionable;
import appeng.util.Platform;
import appeng.api.storage.IMEMonitorHandlerReceiver;
import appeng.api.storage.IMEInventory;
import appeng.me.storage.MEInventoryHandler;
import appeng.api.storage.ICellInventoryHandler;
import appeng.api.storage.data.IAEStack;
import java.util.Iterator;
import appeng.api.storage.ICellHandler;
import appeng.api.storage.channels.IFluidStorageChannel;
import appeng.api.storage.IMEInventoryHandler;
import appeng.api.storage.data.IAEItemStack;
import appeng.api.storage.ISaveProvider;
import appeng.api.storage.IStorageChannel;
import appeng.api.AEApi;
import appeng.api.networking.events.MENetworkCellArrayUpdate;
import appeng.me.GridAccessException;
import appeng.api.networking.events.MENetworkEvent;
import appeng.api.networking.energy.IAEPowerStorage;
import appeng.api.networking.events.MENetworkPowerStorage;
import net.minecraft.item.ItemStack;
import appeng.util.inv.filter.IAEItemFilter;
import appeng.api.config.AccessRestriction;
import appeng.api.config.SortDir;
import appeng.api.config.ViewItems;
import appeng.api.config.SortOrder;
import appeng.api.config.Settings;
import appeng.api.networking.GridFlags;
import appeng.api.config.PowerMultiplier;
import appeng.util.ConfigManager;
import appeng.api.networking.security.IActionHost;
import appeng.me.helpers.MachineSource;
import appeng.util.inv.WrapperChainedItemHandler;
import appeng.util.inv.IAEAppEngInventory;
import net.minecraftforge.fluids.capability.IFluidHandler;
import appeng.api.util.AEColor;
import appeng.api.util.IConfigManager;
import appeng.api.networking.security.IActionSource;
import net.minecraftforge.items.IItemHandler;
import appeng.tile.inventory.AppEngInternalInventory;
import net.minecraft.util.ITickable;
import appeng.api.implementations.tiles.IColorableTile;
import appeng.util.IConfigManagerHost;
import appeng.helpers.IPriorityHost;
import appeng.api.storage.ITerminalHost;
import appeng.api.implementations.tiles.IMEChest;
import appeng.tile.grid.AENetworkPowerTile;

public class TileChest extends AENetworkPowerTile implements IMEChest, ITerminalHost, IPriorityHost, IConfigManagerHost, IColorableTile, ITickable
{
    private final AppEngInternalInventory inputInventory;
    private final AppEngInternalInventory cellInventory;
    private final IItemHandler internalInventory;
    private final IActionSource mySrc;
    private final IConfigManager config;
    private long lastStateChange;
    private int priority;
    private int state;
    private boolean wasActive;
    private AEColor paintedColor;
    private boolean isCached;
    private ChestMonitorHandler cellHandler;
    private Accessor accessor;
    private IFluidHandler fluidHandler;
    
    public TileChest() {
        this.inputInventory = new AppEngInternalInventory(this, 1);
        this.cellInventory = new AppEngInternalInventory(this, 1);
        this.internalInventory = (IItemHandler)new WrapperChainedItemHandler(new IItemHandler[] { (IItemHandler)this.inputInventory, (IItemHandler)this.cellInventory });
        this.mySrc = new MachineSource(this);
        this.config = new ConfigManager(this);
        this.lastStateChange = 0L;
        this.priority = 0;
        this.state = 0;
        this.wasActive = false;
        this.paintedColor = AEColor.TRANSPARENT;
        this.isCached = false;
        this.setInternalMaxPower(PowerMultiplier.CONFIG.multiply(40.0));
        this.getProxy().setFlags(GridFlags.REQUIRE_CHANNEL);
        this.config.registerSetting(Settings.SORT_BY, SortOrder.NAME);
        this.config.registerSetting(Settings.VIEW_MODE, ViewItems.ALL);
        this.config.registerSetting(Settings.SORT_DIRECTION, SortDir.ASCENDING);
        this.setInternalPublicPowerStorage(true);
        this.setInternalPowerFlow(AccessRestriction.WRITE);
        this.inputInventory.setFilter(new InputInventoryFilter());
        this.cellInventory.setFilter(new CellInventoryFilter());
    }
    
    public ItemStack getCell() {
        return this.cellInventory.getStackInSlot(0);
    }
    
    protected void PowerEvent(final MENetworkPowerStorage.PowerEventType x) {
        if (x == MENetworkPowerStorage.PowerEventType.REQUEST_POWER) {
            try {
                this.getProxy().getGrid().postEvent(new MENetworkPowerStorage(this, MENetworkPowerStorage.PowerEventType.REQUEST_POWER));
            }
            catch (final GridAccessException ex) {}
        }
        else {
            this.recalculateDisplay();
        }
    }
    
    private void recalculateDisplay() {
        final int oldState = this.state;
        for (int x = 0; x < this.getCellCount(); ++x) {
            this.state |= this.getCellStatus(x) << 3 * x;
        }
        if (this.isPowered()) {
            this.state |= 0x40;
        }
        else {
            this.state &= 0xFFFFFFBF;
        }
        final boolean currentActive = this.getProxy().isActive();
        if (this.wasActive != currentActive) {
            this.wasActive = currentActive;
            try {
                this.getProxy().getGrid().postEvent(new MENetworkCellArrayUpdate());
            }
            catch (final GridAccessException ex) {}
        }
        if (oldState != this.state) {
            this.markForUpdate();
        }
    }
    
    public int getCellCount() {
        return 1;
    }
    
    private void updateHandler() {
        if (!this.isCached) {
            this.cellHandler = null;
            this.accessor = null;
            this.fluidHandler = null;
            final ItemStack is = this.getCell();
            if (!is.func_190926_b()) {
                this.isCached = true;
                final ICellHandler cellHandler = AEApi.instance().registries().cell().getHandler(is);
                if (cellHandler != null) {
                    double power = 1.0;
                    for (final IStorageChannel channel : AEApi.instance().storage().storageChannels()) {
                        final ICellInventoryHandler<IAEItemStack> newCell = cellHandler.getCellInventory(is, this, (IStorageChannel<IAEItemStack>)channel);
                        if (newCell != null) {
                            power += cellHandler.cellIdleDrain(is, newCell);
                            this.cellHandler = this.wrap(newCell);
                            break;
                        }
                    }
                    this.getProxy().setIdlePowerUsage(power);
                    this.accessor = new Accessor();
                    if (this.cellHandler != null && this.cellHandler.getChannel() == AEApi.instance().storage().getStorageChannel(IFluidStorageChannel.class)) {
                        this.fluidHandler = (IFluidHandler)new FluidHandler();
                    }
                }
            }
        }
    }
    
    private <T extends IAEStack<T>> ChestMonitorHandler<T> wrap(final IMEInventoryHandler<T> h) {
        if (h == null) {
            return null;
        }
        final MEInventoryHandler<T> ih = new MEInventoryHandler<T>(h, h.getChannel());
        ih.setPriority(this.priority);
        final ChestMonitorHandler<T> g = new ChestMonitorHandler<T>(ih);
        g.addListener(new ChestNetNotifier<T>(h.getChannel()), g);
        return g;
    }
    
    public int getCellStatus(final int slot) {
        if (Platform.isClient()) {
            return this.state >> slot * 3 & 0x3;
        }
        this.updateHandler();
        final ItemStack cell = this.getCell();
        final ICellHandler ch = AEApi.instance().registries().cell().getHandler(cell);
        if (this.cellHandler != null && ch != null) {
            return ch.getStatusForCell(cell, (ICellInventoryHandler<IAEStack>)this.cellHandler.getInternalHandler());
        }
        return 0;
    }
    
    public boolean isPowered() {
        if (Platform.isClient()) {
            return (this.state & 0x40) == 0x40;
        }
        boolean gridPowered = this.getAECurrentPower() > 64.0;
        if (!gridPowered) {
            try {
                gridPowered = this.getProxy().getEnergy().isNetworkPowered();
            }
            catch (final GridAccessException ex) {}
        }
        return super.getAECurrentPower() > 1.0 || gridPowered;
    }
    
    public boolean isCellBlinking(final int slot) {
        final long now = this.field_145850_b.func_82737_E();
        return now - this.lastStateChange <= 8L && (this.state >> slot * 3 + 2 & 0x1) == 0x1;
    }
    
    protected double extractAEPower(final double amt, final Actionable mode) {
        double stash = 0.0;
        try {
            final IEnergyGrid eg = this.getProxy().getEnergy();
            stash = eg.extractAEPower(amt, mode, PowerMultiplier.ONE);
            if (stash >= amt) {
                return stash;
            }
        }
        catch (final GridAccessException ex) {}
        return super.extractAEPower(amt - stash, mode) + stash;
    }
    
    public void func_73660_a() {
        if (this.field_145850_b.field_72995_K) {
            return;
        }
        final double idleUsage = this.getProxy().getIdlePowerUsage();
        try {
            if (!this.getProxy().getEnergy().isNetworkPowered()) {
                final double powerUsed = this.extractAEPower(idleUsage, Actionable.MODULATE, PowerMultiplier.CONFIG);
                if (powerUsed + 0.1 >= idleUsage != (this.state & 0x40) > 0) {
                    this.recalculateDisplay();
                }
            }
        }
        catch (final GridAccessException e) {
            final double powerUsed2 = this.extractAEPower(this.getProxy().getIdlePowerUsage(), Actionable.MODULATE, PowerMultiplier.CONFIG);
            if (powerUsed2 + 0.1 >= idleUsage != (this.state & 0x40) > 0) {
                this.recalculateDisplay();
            }
        }
        if (!ItemHandlerUtil.isEmpty((IItemHandler)this.inputInventory)) {
            this.tryToStoreContents();
        }
    }
    
    protected void writeToStream(final ByteBuf data) throws IOException {
        super.writeToStream(data);
        if (this.field_145850_b.func_82737_E() - this.lastStateChange > 8L) {
            this.state = 0;
        }
        else {
            this.state &= 0x24924924;
        }
        for (int x = 0; x < this.getCellCount(); ++x) {
            this.state |= this.getCellStatus(x) << 3 * x;
        }
        if (this.isPowered()) {
            this.state |= 0x40;
        }
        else {
            this.state &= 0xFFFFFFBF;
        }
        data.writeByte(this.state);
        data.writeByte(this.paintedColor.ordinal());
    }
    
    protected boolean readFromStream(final ByteBuf data) throws IOException {
        final boolean c = super.readFromStream(data);
        final int oldState = this.state;
        this.state = data.readByte();
        final AEColor oldPaintedColor = this.paintedColor;
        this.paintedColor = AEColor.values()[data.readByte()];
        this.lastStateChange = this.field_145850_b.func_82737_E();
        return oldPaintedColor != this.paintedColor || (this.state & 0xDB6DB6DB) != (oldState & 0xDB6DB6DB) || c;
    }
    
    @Override
    public void func_145839_a(final NBTTagCompound data) {
        super.func_145839_a(data);
        this.config.readFromNBT(data);
        this.priority = data.func_74762_e("priority");
        if (data.func_74764_b("paintedColor")) {
            this.paintedColor = AEColor.values()[data.func_74771_c("paintedColor")];
        }
    }
    
    @Override
    public NBTTagCompound func_189515_b(final NBTTagCompound data) {
        super.func_189515_b(data);
        this.config.writeToNBT(data);
        data.func_74768_a("priority", this.priority);
        data.func_74774_a("paintedColor", (byte)this.paintedColor.ordinal());
        return data;
    }
    
    @MENetworkEventSubscribe
    public void powerRender(final MENetworkPowerStatusChange c) {
        this.recalculateDisplay();
    }
    
    @MENetworkEventSubscribe
    public void channelRender(final MENetworkChannelsChanged c) {
        this.recalculateDisplay();
    }
    
    public <T extends IAEStack<T>> IMEMonitor<T> getInventory(final IStorageChannel<T> channel) {
        this.updateHandler();
        if (this.cellHandler != null && this.cellHandler.getChannel() == channel) {
            return this.cellHandler;
        }
        return null;
    }
    
    public IItemHandler getInternalInventory() {
        return this.internalInventory;
    }
    
    public void onChangeInventory(final IItemHandler inv, final int slot, final InvOperation mc, final ItemStack removed, final ItemStack added) {
        if (inv == this.cellInventory) {
            this.cellHandler = null;
            this.isCached = false;
            try {
                this.getProxy().getGrid().postEvent(new MENetworkCellArrayUpdate());
                final IStorageGrid gs = this.getProxy().getStorage();
                Platform.postChanges(gs, removed, added, this.mySrc);
            }
            catch (final GridAccessException ex) {}
            if (this.field_145850_b != null) {
                Platform.notifyBlocksOfNeighbors(this.field_145850_b, this.field_174879_c);
                this.markForUpdate();
            }
        }
        if (inv == this.inputInventory && mc == InvOperation.INSERT) {
            this.tryToStoreContents();
        }
    }
    
    protected IItemHandler getItemHandlerForSide(@Nonnull final EnumFacing side) {
        if (side == this.getForward()) {
            return (IItemHandler)this.cellInventory;
        }
        return (IItemHandler)this.inputInventory;
    }
    
    private void tryToStoreContents() {
        if (!ItemHandlerUtil.isEmpty((IItemHandler)this.inputInventory)) {
            this.updateHandler();
            if (this.cellHandler != null && this.cellHandler.getChannel() == AEApi.instance().storage().getStorageChannel(IItemStorageChannel.class)) {
                final IAEItemStack returns = Platform.poweredInsert(this, this.cellHandler, AEItemStack.fromItemStack(this.inputInventory.getStackInSlot(0)), this.mySrc);
                if (returns == null) {
                    this.inputInventory.setStackInSlot(0, ItemStack.field_190927_a);
                }
                else {
                    this.inputInventory.setStackInSlot(0, returns.createItemStack());
                }
            }
        }
    }
    
    public List<IMEInventoryHandler> getCellArray(final IStorageChannel channel) {
        if (this.getProxy().isActive()) {
            this.updateHandler();
            if (this.cellHandler != null && this.cellHandler.getChannel() == channel) {
                return (List<IMEInventoryHandler>)Collections.singletonList(this.cellHandler);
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
        this.cellHandler = null;
        this.isCached = false;
        try {
            this.getProxy().getGrid().postEvent(new MENetworkCellArrayUpdate());
        }
        catch (final GridAccessException ex) {}
    }
    
    public void blinkCell(final int slot) {
        final long now = this.field_145850_b.func_82737_E();
        if (now - this.lastStateChange > 8L) {
            this.state = 0;
        }
        this.lastStateChange = now;
        this.state |= 1 << slot * 3 + 2;
        this.recalculateDisplay();
    }
    
    public IConfigManager getConfigManager() {
        return this.config;
    }
    
    @Override
    public void updateSetting(final IConfigManager manager, final Enum settingName, final Enum newValue) {
    }
    
    public boolean openGui(final EntityPlayer p) {
        this.updateHandler();
        if (this.cellHandler != null) {
            final ICellHandler ch = AEApi.instance().registries().cell().getHandler(this.getCell());
            if (ch != null) {
                final ICellGuiHandler chg = AEApi.instance().registries().cell().getGuiHandler((IStorageChannel<IAEStack>)this.cellHandler.getChannel(), this.getCell());
                if (chg != null) {
                    chg.openChestGui(p, this, ch, this.cellHandler, this.getCell(), (IStorageChannel<IAEStack>)this.cellHandler.getChannel());
                    return true;
                }
            }
        }
        return false;
    }
    
    @Override
    public AEColor getColor() {
        return this.paintedColor;
    }
    
    @Override
    public boolean recolourBlock(final EnumFacing side, final AEColor newPaintedColor, final EntityPlayer who) {
        if (this.paintedColor == newPaintedColor) {
            return false;
        }
        this.paintedColor = newPaintedColor;
        this.saveChanges();
        this.markForUpdate();
        return true;
    }
    
    public void saveChanges(final ICellInventory<?> cellInventory) {
        if (cellInventory != null) {
            cellInventory.persist();
        }
        this.field_145850_b.func_175646_b(this.field_174879_c, (TileEntity)this);
    }
    
    public boolean hasCapability(final Capability<?> capability, final EnumFacing facing) {
        this.updateHandler();
        return (capability == CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY && this.fluidHandler != null && facing != this.getForward()) || (capability == Capabilities.STORAGE_MONITORABLE_ACCESSOR && this.accessor != null && facing != this.getForward()) || super.hasCapability(capability, facing);
    }
    
    public <T> T getCapability(final Capability<T> capability, @Nullable final EnumFacing facing) {
        this.updateHandler();
        if (capability == CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY && this.fluidHandler != null && facing != this.getForward()) {
            return (T)this.fluidHandler;
        }
        if (capability == Capabilities.STORAGE_MONITORABLE_ACCESSOR && this.accessor != null && facing != this.getForward()) {
            return (T)this.accessor;
        }
        return super.getCapability(capability, facing);
    }
    
    @Override
    public ItemStack getItemStackRepresentation() {
        return AEApi.instance().definitions().blocks().chest().maybeStack(1).orElse(ItemStack.field_190927_a);
    }
    
    @Override
    public GuiBridge getGuiBridge() {
        this.updateHandler();
        if (this.cellHandler != null) {
            if (this.cellHandler.getChannel() == AEApi.instance().storage().getStorageChannel(IItemStorageChannel.class)) {
                return GuiBridge.GUI_ME;
            }
            if (this.cellHandler.getChannel() == AEApi.instance().storage().getStorageChannel(IFluidStorageChannel.class)) {
                return GuiBridge.GUI_FLUID_TERMINAL;
            }
        }
        return null;
    }
    
    private class ChestNetNotifier<T extends IAEStack<T>> implements IMEMonitorHandlerReceiver<T>
    {
        private final IStorageChannel<T> chan;
        
        public ChestNetNotifier(final IStorageChannel<T> chan) {
            this.chan = chan;
        }
        
        @Override
        public boolean isValid(final Object verificationToken) {
            TileChest.this.updateHandler();
            return TileChest.this.cellHandler != null && this.chan == TileChest.this.cellHandler.getChannel() && verificationToken == TileChest.this.cellHandler;
        }
        
        @Override
        public void postChange(final IBaseMonitor<T> monitor, final Iterable<T> change, final IActionSource source) {
            Label_0087: {
                if (source != TileChest.this.mySrc) {
                    if (!source.machine().map(machine -> machine == TileChest.this).orElse(false)) {
                        break Label_0087;
                    }
                }
                try {
                    if (TileChest.this.getProxy().isActive()) {
                        TileChest.this.getProxy().getStorage().postAlterationOfStoredItems(this.chan, change, TileChest.this.mySrc);
                    }
                }
                catch (final GridAccessException ex) {}
            }
            TileChest.this.blinkCell(0);
        }
        
        @Override
        public void onListUpdate() {
        }
    }
    
    private class ChestMonitorHandler<T extends IAEStack<T>> extends MEMonitorHandler<T>
    {
        public ChestMonitorHandler(final IMEInventoryHandler<T> t) {
            super(t);
        }
        
        private ICellInventoryHandler<T> getInternalHandler() {
            final IMEInventoryHandler<T> h = this.getHandler();
            if (h instanceof MEInventoryHandler) {
                return (ICellInventoryHandler)((MEInventoryHandler)h).getInternal();
            }
            return (ICellInventoryHandler)this.getHandler();
        }
        
        @Override
        public T injectItems(final T input, final Actionable mode, final IActionSource src) {
            if (src.player().map(player -> !this.securityCheck(player, SecurityPermissions.INJECT)).orElse(false)) {
                return input;
            }
            return super.injectItems(input, mode, src);
        }
        
        private boolean securityCheck(final EntityPlayer player, final SecurityPermissions requiredPermission) {
            if (TileChest.this.getTile() instanceof IActionHost && requiredPermission != null) {
                final IGridNode gn = ((IActionHost)TileChest.this.getTile()).getActionableNode();
                if (gn != null) {
                    final IGrid g = gn.getGrid();
                    if (g != null) {
                        final boolean requirePower = false;
                        final ISecurityGrid sg = g.getCache(ISecurityGrid.class);
                        if (sg.hasPermission(player, requiredPermission)) {
                            return true;
                        }
                    }
                }
                return false;
            }
            return true;
        }
        
        @Override
        public T extractItems(final T request, final Actionable mode, final IActionSource src) {
            if (src.player().map(player -> !this.securityCheck(player, SecurityPermissions.EXTRACT)).orElse(false)) {
                return null;
            }
            return super.extractItems(request, mode, src);
        }
    }
    
    private class Accessor implements IStorageMonitorableAccessor
    {
        @Nullable
        @Override
        public IStorageMonitorable getInventory(final IActionSource src) {
            if (Platform.canAccess(TileChest.this.getProxy(), src)) {
                return TileChest.this;
            }
            return null;
        }
    }
    
    private class FluidHandler implements IFluidHandler
    {
        private final IFluidTankProperties[] TANK_PROPS;
        
        private FluidHandler() {
            this.TANK_PROPS = new IFluidTankProperties[] { (IFluidTankProperties)new FluidTankProperties((FluidStack)null, 1000) };
        }
        
        public int fill(final FluidStack resource, final boolean doFill) {
            TileChest.this.updateHandler();
            if (TileChest.this.cellHandler == null || TileChest.this.cellHandler.getChannel() != AEApi.instance().storage().getStorageChannel(IFluidStorageChannel.class)) {
                return 0;
            }
            final IAEFluidStack results = Platform.poweredInsert(TileChest.this, TileChest.this.cellHandler, AEFluidStack.fromFluidStack(resource), TileChest.this.mySrc, doFill ? Actionable.MODULATE : Actionable.SIMULATE);
            if (results == null) {
                return resource.amount;
            }
            return resource.amount - (int)results.getStackSize();
        }
        
        public FluidStack drain(final FluidStack resource, final boolean doDrain) {
            return null;
        }
        
        public FluidStack drain(final int maxDrain, final boolean doDrain) {
            return null;
        }
        
        public IFluidTankProperties[] getTankProperties() {
            TileChest.this.updateHandler();
            if (TileChest.this.cellHandler != null && TileChest.this.cellHandler.getChannel() == AEApi.instance().storage().getStorageChannel(IFluidStorageChannel.class)) {
                return this.TANK_PROPS;
            }
            return null;
        }
    }
    
    private class InputInventoryFilter implements IAEItemFilter
    {
        @Override
        public boolean allowExtract(final IItemHandler inv, final int slot, final int amount) {
            return false;
        }
        
        @Override
        public boolean allowInsert(final IItemHandler inv, final int slot, final ItemStack stack) {
            if (TileChest.this.isPowered()) {
                TileChest.this.updateHandler();
                return TileChest.this.cellHandler != null && TileChest.this.cellHandler.getChannel() == AEApi.instance().storage().getStorageChannel(IItemStorageChannel.class);
            }
            return false;
        }
    }
    
    private class CellInventoryFilter implements IAEItemFilter
    {
        @Override
        public boolean allowExtract(final IItemHandler inv, final int slot, final int amount) {
            return true;
        }
        
        @Override
        public boolean allowInsert(final IItemHandler inv, final int slot, final ItemStack stack) {
            return AEApi.instance().registries().cell().getHandler(stack) != null;
        }
    }
}
