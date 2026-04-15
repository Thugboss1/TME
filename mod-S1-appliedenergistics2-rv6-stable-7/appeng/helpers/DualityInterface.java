// 
// Decompiled by Procyon v0.6.0
// 

package appeng.helpers;

import javax.annotation.Nullable;
import appeng.api.storage.IStorageMonitorableAccessor;
import appeng.me.storage.MEMonitorIInventory;
import java.util.Optional;
import java.util.HashSet;
import appeng.capabilities.Capabilities;
import net.minecraftforge.items.CapabilityItemHandler;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.item.Item;
import net.minecraft.init.Items;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.math.Vec3d;
import appeng.util.item.AEItemStack;
import appeng.api.networking.crafting.ICraftingLink;
import com.google.common.collect.ImmutableSet;
import appeng.api.parts.IPart;
import appeng.api.networking.crafting.ICraftingMedium;
import appeng.api.networking.crafting.ICraftingProviderHelper;
import appeng.api.networking.IGrid;
import appeng.api.implementations.tiles.ICraftingMachine;
import net.minecraft.inventory.InventoryCrafting;
import appeng.api.util.IConfigManager;
import appeng.api.storage.IMEMonitor;
import appeng.api.config.Upgrades;
import appeng.util.inv.AdaptorItemHandler;
import net.minecraftforge.items.IItemHandlerModifiable;
import net.minecraftforge.items.wrapper.RangedWrapper;
import appeng.api.networking.energy.IEnergySource;
import net.minecraft.world.World;
import appeng.util.InventoryAdaptor;
import net.minecraft.util.EnumFacing;
import java.util.EnumSet;
import appeng.api.networking.ticking.TickRateModulation;
import appeng.core.settings.TickRates;
import appeng.api.networking.ticking.TickingRequest;
import appeng.api.networking.IGridNode;
import appeng.api.util.DimensionalCoord;
import appeng.api.util.AECableType;
import appeng.api.util.AEPartLocation;
import appeng.api.storage.data.IAEStack;
import appeng.api.config.Actionable;
import appeng.api.implementations.ICraftingPatternItem;
import net.minecraft.tileentity.TileEntity;
import appeng.util.Platform;
import appeng.api.networking.events.MENetworkEvent;
import appeng.api.networking.events.MENetworkCraftingPatternChange;
import java.util.ArrayList;
import java.util.Iterator;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.nbt.NBTTagCompound;
import appeng.me.GridAccessException;
import appeng.util.inv.InvOperation;
import net.minecraftforge.items.IItemHandler;
import appeng.api.networking.security.IActionHost;
import appeng.me.helpers.MachineSource;
import appeng.api.networking.crafting.ICraftingRequester;
import appeng.api.config.YesNo;
import appeng.api.config.Settings;
import appeng.parts.automation.StackUpgradeInventory;
import appeng.api.networking.GridFlags;
import appeng.api.storage.channels.IFluidStorageChannel;
import appeng.api.storage.IStorageChannel;
import appeng.api.storage.channels.IItemStorageChannel;
import appeng.api.AEApi;
import appeng.me.storage.NullInventory;
import appeng.api.storage.IMEInventory;
import net.minecraft.item.ItemStack;
import appeng.api.networking.crafting.ICraftingPatternDetails;
import java.util.List;
import appeng.parts.automation.UpgradeInventory;
import appeng.api.storage.data.IAEFluidStack;
import appeng.me.storage.MEMonitorPassThrough;
import appeng.tile.inventory.AppEngInternalInventory;
import appeng.tile.inventory.AppEngInternalAEInventory;
import appeng.util.ConfigManager;
import appeng.api.networking.security.IActionSource;
import appeng.me.helpers.AENetworkProxy;
import appeng.api.storage.data.IAEItemStack;
import net.minecraft.block.Block;
import java.util.Collection;
import appeng.api.implementations.IUpgradeableHost;
import appeng.api.networking.crafting.ICraftingProvider;
import appeng.util.IConfigManagerHost;
import appeng.util.inv.IAEAppEngInventory;
import appeng.util.inv.IInventoryDestination;
import appeng.api.storage.IStorageMonitorable;
import appeng.api.networking.ticking.IGridTickable;

public class DualityInterface implements IGridTickable, IStorageMonitorable, IInventoryDestination, IAEAppEngInventory, IConfigManagerHost, ICraftingProvider, IUpgradeableHost
{
    public static final int NUMBER_OF_STORAGE_SLOTS = 9;
    public static final int NUMBER_OF_CONFIG_SLOTS = 9;
    public static final int NUMBER_OF_PATTERN_SLOTS = 9;
    private static final Collection<Block> BAD_BLOCKS;
    private final IAEItemStack[] requireWork;
    private final MultiCraftingTracker craftingTracker;
    private final AENetworkProxy gridProxy;
    private final IInterfaceHost iHost;
    private final IActionSource mySource;
    private final IActionSource interfaceRequestSource;
    private final ConfigManager cm;
    private final AppEngInternalAEInventory config;
    private final AppEngInternalInventory storage;
    private final AppEngInternalInventory patterns;
    private final MEMonitorPassThrough<IAEItemStack> items;
    private final MEMonitorPassThrough<IAEFluidStack> fluids;
    private final UpgradeInventory upgrades;
    private boolean hasConfig;
    private int priority;
    private List<ICraftingPatternDetails> craftingList;
    private List<ItemStack> waitingToSend;
    private IMEInventory<IAEItemStack> destination;
    private int isWorking;
    private final Accessor accessor;
    
    public DualityInterface(final AENetworkProxy networkProxy, final IInterfaceHost ih) {
        this.requireWork = new IAEItemStack[] { null, null, null, null, null, null, null, null, null };
        this.cm = new ConfigManager(this);
        this.config = new AppEngInternalAEInventory(this, 9);
        this.storage = new AppEngInternalInventory(this, 9);
        this.patterns = new AppEngInternalInventory(this, 9);
        this.items = new MEMonitorPassThrough<IAEItemStack>(new NullInventory<IAEItemStack>(), AEApi.instance().storage().getStorageChannel(IItemStorageChannel.class));
        this.fluids = new MEMonitorPassThrough<IAEFluidStack>(new NullInventory<IAEFluidStack>(), AEApi.instance().storage().getStorageChannel(IFluidStorageChannel.class));
        this.hasConfig = false;
        this.craftingList = null;
        this.waitingToSend = null;
        this.isWorking = -1;
        this.accessor = new Accessor();
        (this.gridProxy = networkProxy).setFlags(GridFlags.REQUIRE_CHANNEL);
        this.upgrades = new StackUpgradeInventory(this.gridProxy.getMachineRepresentation(), this, 1);
        this.cm.registerSetting(Settings.BLOCK, YesNo.NO);
        this.cm.registerSetting(Settings.INTERFACE_TERMINAL, YesNo.YES);
        this.iHost = ih;
        this.craftingTracker = new MultiCraftingTracker(this.iHost, 9);
        final MachineSource actionSource = new MachineSource(this.iHost);
        this.mySource = actionSource;
        this.fluids.setChangeSource(actionSource);
        this.items.setChangeSource(actionSource);
        this.interfaceRequestSource = new InterfaceRequestSource(this.iHost);
    }
    
    @Override
    public void saveChanges() {
        this.iHost.saveChanges();
    }
    
    @Override
    public void onChangeInventory(final IItemHandler inv, final int slot, final InvOperation mc, final ItemStack removed, final ItemStack added) {
        if (this.isWorking == slot) {
            return;
        }
        if (inv == this.config) {
            this.readConfig();
        }
        else if (inv == this.patterns && (!removed.func_190926_b() || !added.func_190926_b())) {
            this.updateCraftingList();
        }
        else if (inv == this.storage && slot >= 0) {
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
    
    public void writeToNBT(final NBTTagCompound data) {
        this.config.writeToNBT(data, "config");
        this.patterns.writeToNBT(data, "patterns");
        this.storage.writeToNBT(data, "storage");
        this.upgrades.writeToNBT(data, "upgrades");
        this.cm.writeToNBT(data);
        this.craftingTracker.writeToNBT(data);
        data.func_74768_a("priority", this.priority);
        final NBTTagList waitingToSend = new NBTTagList();
        if (this.waitingToSend != null) {
            for (final ItemStack is : this.waitingToSend) {
                final NBTTagCompound item = new NBTTagCompound();
                is.func_77955_b(item);
                waitingToSend.func_74742_a((NBTBase)item);
            }
        }
        data.func_74782_a("waitingToSend", (NBTBase)waitingToSend);
    }
    
    public void readFromNBT(final NBTTagCompound data) {
        this.waitingToSend = null;
        final NBTTagList waitingList = data.func_150295_c("waitingToSend", 10);
        if (waitingList != null) {
            for (int x = 0; x < waitingList.func_74745_c(); ++x) {
                final NBTTagCompound c = waitingList.func_150305_b(x);
                if (c != null) {
                    final ItemStack is = new ItemStack(c);
                    this.addToSendList(is);
                }
            }
        }
        this.craftingTracker.readFromNBT(data);
        this.upgrades.readFromNBT(data, "upgrades");
        this.config.readFromNBT(data, "config");
        this.patterns.readFromNBT(data, "patterns");
        this.storage.readFromNBT(data, "storage");
        this.priority = data.func_74762_e("priority");
        this.cm.readFromNBT(data);
        this.readConfig();
        this.updateCraftingList();
    }
    
    private void addToSendList(final ItemStack is) {
        if (is.func_190926_b()) {
            return;
        }
        if (this.waitingToSend == null) {
            this.waitingToSend = new ArrayList<ItemStack>();
        }
        this.waitingToSend.add(is);
        try {
            this.gridProxy.getTick().wakeDevice(this.gridProxy.getNode());
        }
        catch (final GridAccessException ex) {}
    }
    
    private void readConfig() {
        this.hasConfig = false;
        for (final ItemStack p : this.config) {
            if (!p.func_190926_b()) {
                this.hasConfig = true;
                break;
            }
        }
        final boolean had = this.hasWorkToDo();
        for (int x = 0; x < 9; ++x) {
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
    
    private void updateCraftingList() {
        final Boolean[] accountedFor = { false, false, false, false, false, false, false, false, false };
        assert accountedFor.length == this.patterns.getSlots();
        if (!this.gridProxy.isReady()) {
            return;
        }
        if (this.craftingList != null) {
            final Iterator<ICraftingPatternDetails> i = this.craftingList.iterator();
            while (i.hasNext()) {
                final ICraftingPatternDetails details = i.next();
                boolean found = false;
                for (int x = 0; x < accountedFor.length; ++x) {
                    final ItemStack is = this.patterns.getStackInSlot(x);
                    if (details.getPattern() == is) {
                        accountedFor[x] = (found = true);
                    }
                }
                if (!found) {
                    i.remove();
                }
            }
        }
        for (int x2 = 0; x2 < accountedFor.length; ++x2) {
            if (!accountedFor[x2]) {
                this.addToCraftingList(this.patterns.getStackInSlot(x2));
            }
        }
        try {
            this.gridProxy.getGrid().postEvent(new MENetworkCraftingPatternChange(this, this.gridProxy.getNode()));
        }
        catch (final GridAccessException ex) {}
    }
    
    private boolean hasWorkToDo() {
        if (this.hasItemsToSend()) {
            return true;
        }
        for (final IAEItemStack requiredWork : this.requireWork) {
            if (requiredWork != null) {
                return true;
            }
        }
        return false;
    }
    
    private void updatePlan(final int slot) {
        IAEItemStack req = this.config.getAEStackInSlot(slot);
        if (req != null && req.getStackSize() <= 0L) {
            this.config.setStackInSlot(slot, ItemStack.field_190927_a);
            req = null;
        }
        final ItemStack stored = this.storage.getStackInSlot(slot);
        if (req == null && !stored.func_190926_b()) {
            final IAEItemStack work = AEApi.instance().storage().getStorageChannel(IItemStorageChannel.class).createStack(stored);
            this.requireWork[slot] = work.setStackSize(-work.getStackSize());
            return;
        }
        if (req != null) {
            if (stored.func_190926_b()) {
                this.requireWork[slot] = req.copy();
                return;
            }
            if (!req.isSameType(stored)) {
                final IAEItemStack work = AEApi.instance().storage().getStorageChannel(IItemStorageChannel.class).createStack(stored);
                this.requireWork[slot] = work.setStackSize(-work.getStackSize());
                return;
            }
            if (req.getStackSize() != stored.func_190916_E()) {
                (this.requireWork[slot] = req.copy()).setStackSize(req.getStackSize() - stored.func_190916_E());
                return;
            }
        }
        this.requireWork[slot] = null;
    }
    
    public void notifyNeighbors() {
        if (this.gridProxy.isActive()) {
            try {
                this.gridProxy.getGrid().postEvent(new MENetworkCraftingPatternChange(this, this.gridProxy.getNode()));
                this.gridProxy.getTick().wakeDevice(this.gridProxy.getNode());
            }
            catch (final GridAccessException ex) {}
        }
        final TileEntity te = this.iHost.getTileEntity();
        if (te != null && te.func_145831_w() != null) {
            Platform.notifyBlocksOfNeighbors(te.func_145831_w(), te.func_174877_v());
        }
    }
    
    private void addToCraftingList(final ItemStack is) {
        if (is.func_190926_b()) {
            return;
        }
        if (is.func_77973_b() instanceof ICraftingPatternItem) {
            final ICraftingPatternItem cpi = (ICraftingPatternItem)is.func_77973_b();
            final ICraftingPatternDetails details = cpi.getPatternForItem(is, this.iHost.getTileEntity().func_145831_w());
            if (details != null) {
                if (this.craftingList == null) {
                    this.craftingList = new ArrayList<ICraftingPatternDetails>();
                }
                this.craftingList.add(details);
            }
        }
    }
    
    private boolean hasItemsToSend() {
        return this.waitingToSend != null && !this.waitingToSend.isEmpty();
    }
    
    @Override
    public boolean canInsert(final ItemStack stack) {
        final IAEItemStack out = this.destination.injectItems(AEApi.instance().storage().getStorageChannel(IItemStorageChannel.class).createStack(stack), Actionable.SIMULATE, null);
        return out == null || out.getStackSize() != stack.func_190916_E();
    }
    
    public IItemHandler getConfig() {
        return (IItemHandler)this.config;
    }
    
    public IItemHandler getPatterns() {
        return (IItemHandler)this.patterns;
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
    
    public IItemHandler getInternalInventory() {
        return (IItemHandler)this.storage;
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
        if (this.hasItemsToSend()) {
            this.pushItemsOut(this.iHost.getTargets());
        }
        final boolean couldDoWork = this.updateStorage();
        return this.hasWorkToDo() ? (couldDoWork ? TickRateModulation.URGENT : TickRateModulation.SLOWER) : TickRateModulation.SLEEP;
    }
    
    private void pushItemsOut(final EnumSet<EnumFacing> possibleDirections) {
        if (!this.hasItemsToSend()) {
            return;
        }
        final TileEntity tile = this.iHost.getTileEntity();
        final World w = tile.func_145831_w();
        final Iterator<ItemStack> i = this.waitingToSend.iterator();
        while (i.hasNext()) {
            ItemStack whatToSend = i.next();
            for (final EnumFacing s : possibleDirections) {
                final TileEntity te = w.func_175625_s(tile.func_174877_v().func_177972_a(s));
                if (te == null) {
                    continue;
                }
                final InventoryAdaptor ad = InventoryAdaptor.getAdaptor(te, s.func_176734_d());
                if (ad == null) {
                    continue;
                }
                final ItemStack result = ad.addItems(whatToSend);
                if (result.func_190926_b()) {
                    whatToSend = ItemStack.field_190927_a;
                }
                else {
                    whatToSend.func_190920_e(whatToSend.func_190916_E() - (whatToSend.func_190916_E() - result.func_190916_E()));
                }
                if (whatToSend.func_190926_b()) {
                    break;
                }
            }
            if (whatToSend.func_190926_b()) {
                i.remove();
            }
        }
        if (this.waitingToSend.isEmpty()) {
            this.waitingToSend = null;
        }
    }
    
    private boolean updateStorage() {
        boolean didSomething = false;
        for (int x = 0; x < 9; ++x) {
            if (this.requireWork[x] != null) {
                didSomething = (this.usePlan(x, this.requireWork[x]) || didSomething);
            }
        }
        return didSomething;
    }
    
    private boolean usePlan(final int x, final IAEItemStack itemStack) {
        final InventoryAdaptor adaptor = this.getAdaptor(x);
        this.isWorking = x;
        boolean changed = false;
        try {
            this.destination = (IMEInventory<IAEItemStack>)this.gridProxy.getStorage().getInventory((IStorageChannel<IAEStack>)AEApi.instance().storage().getStorageChannel((Class<IStorageChannel<T>>)IItemStorageChannel.class));
            final IEnergySource src = this.gridProxy.getEnergy();
            if (this.craftingTracker.isBusy(x)) {
                changed = (this.handleCrafting(x, adaptor, itemStack) || changed);
            }
            else if (itemStack.getStackSize() > 0L) {
                if (!adaptor.simulateAdd(itemStack.createItemStack()).func_190926_b()) {
                    changed = true;
                    throw new GridAccessException();
                }
                final IAEItemStack acquired = Platform.poweredExtraction(src, this.destination, itemStack, this.interfaceRequestSource);
                if (acquired != null) {
                    changed = true;
                    final ItemStack issue = adaptor.addItems(acquired.createItemStack());
                    if (!issue.func_190926_b()) {
                        throw new IllegalStateException("bad attempt at managing inventory. ( addItems )");
                    }
                }
                else {
                    changed = (this.handleCrafting(x, adaptor, itemStack) || changed);
                }
            }
            else if (itemStack.getStackSize() < 0L) {
                IAEItemStack toStore = itemStack.copy();
                toStore.setStackSize(-toStore.getStackSize());
                long diff = toStore.getStackSize();
                final ItemStack canExtract = adaptor.simulateRemove((int)diff, toStore.getDefinition(), null);
                if (canExtract.func_190926_b() || canExtract.func_190916_E() != diff) {
                    changed = true;
                    throw new GridAccessException();
                }
                toStore = Platform.poweredInsert(src, this.destination, toStore, this.interfaceRequestSource);
                if (toStore != null) {
                    diff -= toStore.getStackSize();
                }
                if (diff != 0L) {
                    changed = true;
                    final ItemStack removed = adaptor.removeItems((int)diff, ItemStack.field_190927_a, null);
                    if (removed.func_190926_b()) {
                        throw new IllegalStateException("bad attempt at managing inventory. ( removeItems )");
                    }
                    if (removed.func_190916_E() != diff) {
                        throw new IllegalStateException("bad attempt at managing inventory. ( removeItems )");
                    }
                }
            }
        }
        catch (final GridAccessException ex) {}
        if (changed) {
            this.updatePlan(x);
        }
        this.isWorking = -1;
        return changed;
    }
    
    private InventoryAdaptor getAdaptor(final int slot) {
        return new AdaptorItemHandler((IItemHandler)new RangedWrapper((IItemHandlerModifiable)this.storage, slot, slot + 1));
    }
    
    private boolean handleCrafting(final int x, final InventoryAdaptor d, final IAEItemStack itemStack) {
        try {
            if (this.getInstalledUpgrades(Upgrades.CRAFTING) > 0 && itemStack != null) {
                return this.craftingTracker.handleCrafting(x, itemStack.getStackSize(), itemStack, d, this.iHost.getTileEntity().func_145831_w(), this.gridProxy.getGrid(), this.gridProxy.getCrafting(), this.mySource);
            }
        }
        catch (final GridAccessException ex) {}
        return false;
    }
    
    @Override
    public int getInstalledUpgrades(final Upgrades u) {
        if (this.upgrades == null) {
            return 0;
        }
        return this.upgrades.getInstalledUpgrades(u);
    }
    
    @Override
    public TileEntity getTile() {
        return (this.iHost instanceof TileEntity) ? this.iHost : null;
    }
    
    @Override
    public <T extends IAEStack<T>> IMEMonitor<T> getInventory(final IStorageChannel<T> channel) {
        if (channel == AEApi.instance().storage().getStorageChannel(IItemStorageChannel.class)) {
            if (this.hasConfig()) {
                return (IMEMonitor<T>)new InterfaceInventory(this);
            }
            return (IMEMonitor<T>)this.items;
        }
        else {
            if (channel != AEApi.instance().storage().getStorageChannel(IFluidStorageChannel.class)) {
                return null;
            }
            if (this.hasConfig()) {
                return null;
            }
            return (IMEMonitor<T>)this.fluids;
        }
    }
    
    private boolean hasConfig() {
        return this.hasConfig;
    }
    
    @Override
    public IItemHandler getInventoryByName(final String name) {
        if (name.equals("storage")) {
            return (IItemHandler)this.storage;
        }
        if (name.equals("patterns")) {
            return (IItemHandler)this.patterns;
        }
        if (name.equals("config")) {
            return (IItemHandler)this.config;
        }
        if (name.equals("upgrades")) {
            return (IItemHandler)this.upgrades;
        }
        return null;
    }
    
    public IItemHandler getStorage() {
        return (IItemHandler)this.storage;
    }
    
    @Override
    public IConfigManager getConfigManager() {
        return this.cm;
    }
    
    @Override
    public void updateSetting(final IConfigManager manager, final Enum settingName, final Enum newValue) {
        if (this.getInstalledUpgrades(Upgrades.CRAFTING) == 0) {
            this.cancelCrafting();
        }
        this.iHost.saveChanges();
    }
    
    private void cancelCrafting() {
        this.craftingTracker.cancel();
    }
    
    public IStorageMonitorable getMonitorable(final IActionSource src, final IStorageMonitorable myInterface) {
        if (Platform.canAccess(this.gridProxy, src)) {
            return myInterface;
        }
        final DualityInterface di = this;
        return new IStorageMonitorable() {
            @Override
            public <T extends IAEStack<T>> IMEMonitor<T> getInventory(final IStorageChannel<T> channel) {
                if (channel == AEApi.instance().storage().getStorageChannel(IItemStorageChannel.class)) {
                    return (IMEMonitor<T>)new InterfaceInventory(di);
                }
                return null;
            }
        };
    }
    
    @Override
    public boolean pushPattern(final ICraftingPatternDetails patternDetails, final InventoryCrafting table) {
        if (this.hasItemsToSend() || !this.gridProxy.isActive() || !this.craftingList.contains(patternDetails)) {
            return false;
        }
        final TileEntity tile = this.iHost.getTileEntity();
        final World w = tile.func_145831_w();
        final EnumSet<EnumFacing> possibleDirections = this.iHost.getTargets();
        for (final EnumFacing s : possibleDirections) {
            final TileEntity te = w.func_175625_s(tile.func_174877_v().func_177972_a(s));
            if (te instanceof IInterfaceHost) {
                try {
                    if (((IInterfaceHost)te).getInterfaceDuality().sameGrid(this.gridProxy.getGrid())) {
                        continue;
                    }
                }
                catch (final GridAccessException e) {
                    continue;
                }
            }
            if (te instanceof ICraftingMachine) {
                final ICraftingMachine cm = (ICraftingMachine)te;
                if (cm.acceptsPlans()) {
                    if (cm.pushPattern(patternDetails, table, s.func_176734_d())) {
                        return true;
                    }
                    continue;
                }
            }
            final InventoryAdaptor ad = InventoryAdaptor.getAdaptor(te, s.func_176734_d());
            if (ad != null) {
                if (this.isBlocking() && !ad.simulateRemove(1, ItemStack.field_190927_a, null).func_190926_b()) {
                    continue;
                }
                if (this.acceptsItems(ad, table)) {
                    for (int x = 0; x < table.func_70302_i_(); ++x) {
                        final ItemStack is = table.func_70301_a(x);
                        if (!is.func_190926_b()) {
                            final ItemStack added = ad.addItems(is);
                            this.addToSendList(added);
                        }
                    }
                    this.pushItemsOut(possibleDirections);
                    return true;
                }
                continue;
            }
        }
        return false;
    }
    
    @Override
    public boolean isBusy() {
        if (this.hasItemsToSend()) {
            return true;
        }
        boolean busy = false;
        if (this.isBlocking()) {
            final EnumSet<EnumFacing> possibleDirections = this.iHost.getTargets();
            final TileEntity tile = this.iHost.getTileEntity();
            final World w = tile.func_145831_w();
            boolean allAreBusy = true;
            for (final EnumFacing s : possibleDirections) {
                final TileEntity te = w.func_175625_s(tile.func_174877_v().func_177972_a(s));
                final InventoryAdaptor ad = InventoryAdaptor.getAdaptor(te, s.func_176734_d());
                if (ad != null && ad.simulateRemove(1, ItemStack.field_190927_a, null).func_190926_b()) {
                    allAreBusy = false;
                    break;
                }
            }
            busy = allAreBusy;
        }
        return busy;
    }
    
    private boolean sameGrid(final IGrid grid) throws GridAccessException {
        return grid == this.gridProxy.getGrid();
    }
    
    private boolean isBlocking() {
        return this.cm.getSetting(Settings.BLOCK) == YesNo.YES;
    }
    
    private boolean acceptsItems(final InventoryAdaptor ad, final InventoryCrafting table) {
        for (int x = 0; x < table.func_70302_i_(); ++x) {
            final ItemStack is = table.func_70301_a(x);
            if (!is.func_190926_b()) {
                if (!ad.simulateAdd(is.func_77946_l()).func_190926_b()) {
                    return false;
                }
            }
        }
        return true;
    }
    
    @Override
    public void provideCrafting(final ICraftingProviderHelper craftingTracker) {
        if (this.gridProxy.isActive() && this.craftingList != null) {
            for (final ICraftingPatternDetails details : this.craftingList) {
                details.setPriority(this.priority);
                craftingTracker.addCraftingOption(this, details);
            }
        }
    }
    
    public void addDrops(final List<ItemStack> drops) {
        if (this.waitingToSend != null) {
            for (final ItemStack is : this.waitingToSend) {
                if (!is.func_190926_b()) {
                    drops.add(is);
                }
            }
        }
        for (final ItemStack is : this.upgrades) {
            if (!is.func_190926_b()) {
                drops.add(is);
            }
        }
        for (final ItemStack is : this.storage) {
            if (!is.func_190926_b()) {
                drops.add(is);
            }
        }
        for (final ItemStack is : this.patterns) {
            if (!is.func_190926_b()) {
                drops.add(is);
            }
        }
    }
    
    public IUpgradeableHost getHost() {
        if (this.getPart() instanceof IUpgradeableHost) {
            return (IUpgradeableHost)this.getPart();
        }
        if (this.getTile() instanceof IUpgradeableHost) {
            return (IUpgradeableHost)this.getTile();
        }
        return null;
    }
    
    private IPart getPart() {
        return (this.iHost instanceof IPart) ? this.iHost : null;
    }
    
    public ImmutableSet<ICraftingLink> getRequestedJobs() {
        return this.craftingTracker.getRequestedJobs();
    }
    
    public IAEItemStack injectCraftedItems(final ICraftingLink link, final IAEItemStack acquired, final Actionable mode) {
        final int slot = this.craftingTracker.getSlot(link);
        if (acquired == null || slot < 0 || slot > this.requireWork.length) {
            return acquired;
        }
        final InventoryAdaptor adaptor = this.getAdaptor(slot);
        if (mode == Actionable.SIMULATE) {
            return AEItemStack.fromItemStack(adaptor.simulateAdd(acquired.createItemStack()));
        }
        final IAEItemStack is = AEItemStack.fromItemStack(adaptor.addItems(acquired.createItemStack()));
        this.updatePlan(slot);
        return is;
    }
    
    public void jobStateChange(final ICraftingLink link) {
        this.craftingTracker.jobStateChange(link);
    }
    
    public String getTermName() {
        final TileEntity hostTile = this.iHost.getTileEntity();
        final World hostWorld = hostTile.func_145831_w();
        if (((ICustomNameObject)this.iHost).hasCustomInventoryName()) {
            return ((ICustomNameObject)this.iHost).getCustomInventoryName();
        }
        final EnumSet<EnumFacing> possibleDirections = this.iHost.getTargets();
        for (final EnumFacing direction : possibleDirections) {
            final BlockPos targ = hostTile.func_174877_v().func_177972_a(direction);
            final TileEntity directedTile = hostWorld.func_175625_s(targ);
            if (directedTile == null) {
                continue;
            }
            if (directedTile instanceof IInterfaceHost) {
                try {
                    if (((IInterfaceHost)directedTile).getInterfaceDuality().sameGrid(this.gridProxy.getGrid())) {
                        continue;
                    }
                }
                catch (final GridAccessException e) {
                    continue;
                }
            }
            final InventoryAdaptor adaptor = InventoryAdaptor.getAdaptor(directedTile, direction.func_176734_d());
            if (!(directedTile instanceof ICraftingMachine) && adaptor == null) {
                continue;
            }
            if (adaptor != null && !adaptor.hasSlots()) {
                continue;
            }
            final IBlockState directedBlockState = hostWorld.func_180495_p(targ);
            final Block directedBlock = directedBlockState.func_177230_c();
            ItemStack what = new ItemStack(directedBlock, 1, directedBlock.func_176201_c(directedBlockState));
            try {
                Vec3d from = new Vec3d(hostTile.func_174877_v().func_177958_n() + 0.5, hostTile.func_174877_v().func_177956_o() + 0.5, hostTile.func_174877_v().func_177952_p() + 0.5);
                from = from.func_72441_c(direction.func_82601_c() * 0.501, direction.func_96559_d() * 0.501, direction.func_82599_e() * 0.501);
                final Vec3d to = from.func_72441_c((double)direction.func_82601_c(), (double)direction.func_96559_d(), (double)direction.func_82599_e());
                final RayTraceResult mop = hostWorld.func_72901_a(from, to, true);
                if (mop != null && !DualityInterface.BAD_BLOCKS.contains(directedBlock) && mop.func_178782_a().equals((Object)directedTile.func_174877_v())) {
                    final ItemStack g = directedBlock.getPickBlock(directedBlockState, mop, hostWorld, directedTile.func_174877_v(), (EntityPlayer)null);
                    if (!g.func_190926_b()) {
                        what = g;
                    }
                }
            }
            catch (final Throwable t) {
                DualityInterface.BAD_BLOCKS.add(directedBlock);
            }
            if (what.func_77973_b() != Items.field_190931_a) {
                return what.func_77977_a();
            }
            final Item item = Item.func_150898_a(directedBlock);
            if (item == Items.field_190931_a) {
                return directedBlock.func_149739_a();
            }
        }
        return "Nothing";
    }
    
    public long getSortValue() {
        final TileEntity te = this.iHost.getTileEntity();
        return te.func_174877_v().func_177952_p() << 24 ^ te.func_174877_v().func_177958_n() << 8 ^ te.func_174877_v().func_177956_o();
    }
    
    public void initialize() {
        this.updateCraftingList();
    }
    
    public int getPriority() {
        return this.priority;
    }
    
    public void setPriority(final int newValue) {
        this.priority = newValue;
        this.iHost.saveChanges();
        try {
            this.gridProxy.getGrid().postEvent(new MENetworkCraftingPatternChange(this, this.gridProxy.getNode()));
        }
        catch (final GridAccessException ex) {}
    }
    
    public boolean hasCapability(final Capability<?> capabilityClass, final EnumFacing facing) {
        return capabilityClass == CapabilityItemHandler.ITEM_HANDLER_CAPABILITY || capabilityClass == Capabilities.STORAGE_MONITORABLE_ACCESSOR;
    }
    
    public <T> T getCapability(final Capability<T> capabilityClass, final EnumFacing facing) {
        if (capabilityClass == CapabilityItemHandler.ITEM_HANDLER_CAPABILITY) {
            return (T)this.storage;
        }
        if (capabilityClass == Capabilities.STORAGE_MONITORABLE_ACCESSOR) {
            return (T)this.accessor;
        }
        return null;
    }
    
    static {
        BAD_BLOCKS = new HashSet<Block>(100);
    }
    
    private class InterfaceRequestSource extends MachineSource
    {
        private final InterfaceRequestContext context;
        
        public InterfaceRequestSource(final IActionHost v) {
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
            return Integer.compare(DualityInterface.this.priority, o);
        }
    }
    
    private class InterfaceInventory extends MEMonitorIInventory
    {
        public InterfaceInventory(final DualityInterface tileInterface) {
            super(new AdaptorItemHandler((IItemHandler)tileInterface.storage));
            this.setActionSource(new MachineSource(DualityInterface.this.iHost));
        }
        
        @Override
        public IAEItemStack injectItems(final IAEItemStack input, final Actionable type, final IActionSource src) {
            final Optional<InterfaceRequestContext> context = src.context(InterfaceRequestContext.class);
            final boolean isInterface = context.isPresent();
            if (isInterface) {
                return input;
            }
            return super.injectItems(input, type, src);
        }
        
        @Override
        public IAEItemStack extractItems(final IAEItemStack request, final Actionable type, final IActionSource src) {
            final Optional<InterfaceRequestContext> context = src.context(InterfaceRequestContext.class);
            final boolean hasLowerOrEqualPriority = context.map(c -> c.compareTo(Integer.valueOf(DualityInterface.this.priority)) <= 0).orElse(false);
            if (hasLowerOrEqualPriority) {
                return null;
            }
            return super.extractItems(request, type, src);
        }
    }
    
    private class Accessor implements IStorageMonitorableAccessor
    {
        @Nullable
        @Override
        public IStorageMonitorable getInventory(final IActionSource src) {
            return DualityInterface.this.getMonitorable(src, DualityInterface.this);
        }
    }
}
