// 
// Decompiled by Procyon v0.6.0
// 

package appeng.tile.storage;

import java.util.List;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import appeng.util.InventoryAdaptor;
import appeng.util.inv.AdaptorItemHandler;
import appeng.api.storage.data.IItemList;
import appeng.util.Platform;
import appeng.api.config.Actionable;
import appeng.api.storage.ISaveProvider;
import java.util.IdentityHashMap;
import appeng.api.storage.IMEMonitor;
import java.util.Iterator;
import appeng.api.networking.energy.IEnergySource;
import appeng.api.storage.data.IAEStack;
import appeng.api.networking.ticking.TickRateModulation;
import appeng.core.settings.TickRates;
import appeng.api.networking.ticking.TickingRequest;
import appeng.api.networking.IGridNode;
import net.minecraft.util.EnumFacing;
import appeng.util.inv.InvOperation;
import appeng.util.helpers.ItemHandlerUtil;
import appeng.api.util.IConfigManager;
import appeng.api.config.Upgrades;
import appeng.me.GridAccessException;
import net.minecraft.tileentity.TileEntity;
import appeng.api.util.DimensionalCoord;
import appeng.api.util.AECableType;
import appeng.api.util.AEPartLocation;
import net.minecraft.nbt.NBTTagCompound;
import appeng.parts.automation.BlockUpgradeInventory;
import appeng.api.AEApi;
import net.minecraft.block.Block;
import appeng.api.networking.security.IActionHost;
import appeng.me.helpers.MachineSource;
import appeng.api.config.OperationMode;
import appeng.api.config.FullnessMode;
import appeng.api.config.RedstoneMode;
import appeng.api.config.Settings;
import appeng.api.networking.GridFlags;
import appeng.util.inv.WrapperFilteredItemHandler;
import appeng.util.inv.filter.AEItemFilters;
import appeng.util.inv.WrapperChainedItemHandler;
import appeng.util.inv.IAEAppEngInventory;
import appeng.api.storage.IMEInventory;
import appeng.api.storage.IStorageChannel;
import java.util.Map;
import net.minecraft.item.ItemStack;
import appeng.api.config.YesNo;
import appeng.api.networking.security.IActionSource;
import appeng.parts.automation.UpgradeInventory;
import net.minecraftforge.items.IItemHandler;
import appeng.tile.inventory.AppEngInternalInventory;
import appeng.util.ConfigManager;
import appeng.api.networking.ticking.IGridTickable;
import appeng.util.IConfigManagerHost;
import appeng.api.implementations.IUpgradeableHost;
import appeng.tile.grid.AENetworkInvTile;

public class TileIOPort extends AENetworkInvTile implements IUpgradeableHost, IConfigManagerHost, IGridTickable
{
    private static final int NUMBER_OF_CELL_SLOTS = 6;
    private static final int NUMBER_OF_UPGRADE_SLOTS = 3;
    private final ConfigManager manager;
    private final AppEngInternalInventory inputCells;
    private final AppEngInternalInventory outputCells;
    private final IItemHandler combinedInventory;
    private final IItemHandler inputCellsExt;
    private final IItemHandler outputCellsExt;
    private final UpgradeInventory upgrades;
    private final IActionSource mySrc;
    private YesNo lastRedstoneState;
    private ItemStack currentCell;
    private Map<IStorageChannel<?>, IMEInventory<?>> cachedInventories;
    
    public TileIOPort() {
        this.inputCells = new AppEngInternalInventory(this, 6);
        this.outputCells = new AppEngInternalInventory(this, 6);
        this.combinedInventory = (IItemHandler)new WrapperChainedItemHandler(new IItemHandler[] { (IItemHandler)this.inputCells, (IItemHandler)this.outputCells });
        this.inputCellsExt = (IItemHandler)new WrapperFilteredItemHandler((IItemHandler)this.inputCells, AEItemFilters.INSERT_ONLY);
        this.outputCellsExt = (IItemHandler)new WrapperFilteredItemHandler((IItemHandler)this.outputCells, AEItemFilters.EXTRACT_ONLY);
        this.getProxy().setFlags(GridFlags.REQUIRE_CHANNEL);
        (this.manager = new ConfigManager(this)).registerSetting(Settings.REDSTONE_CONTROLLED, RedstoneMode.IGNORE);
        this.manager.registerSetting(Settings.FULLNESS_MODE, FullnessMode.EMPTY);
        this.manager.registerSetting(Settings.OPERATION_MODE, OperationMode.EMPTY);
        this.mySrc = new MachineSource(this);
        this.lastRedstoneState = YesNo.UNDECIDED;
        final Block ioPortBlock = AEApi.instance().definitions().blocks().iOPort().maybeBlock().get();
        this.upgrades = new BlockUpgradeInventory(ioPortBlock, this, 3);
    }
    
    @Override
    public NBTTagCompound func_189515_b(final NBTTagCompound data) {
        super.func_189515_b(data);
        this.manager.writeToNBT(data);
        this.upgrades.writeToNBT(data, "upgrades");
        data.func_74768_a("lastRedstoneState", this.lastRedstoneState.ordinal());
        return data;
    }
    
    @Override
    public void func_145839_a(final NBTTagCompound data) {
        super.func_145839_a(data);
        this.manager.readFromNBT(data);
        this.upgrades.readFromNBT(data, "upgrades");
        if (data.func_74764_b("lastRedstoneState")) {
            this.lastRedstoneState = YesNo.values()[data.func_74762_e("lastRedstoneState")];
        }
    }
    
    @Override
    public AECableType getCableConnectionType(final AEPartLocation dir) {
        return AECableType.SMART;
    }
    
    @Override
    public DimensionalCoord getLocation() {
        return new DimensionalCoord(this);
    }
    
    private void updateTask() {
        try {
            if (this.hasWork()) {
                this.getProxy().getTick().wakeDevice(this.getProxy().getNode());
            }
            else {
                this.getProxy().getTick().sleepDevice(this.getProxy().getNode());
            }
        }
        catch (final GridAccessException ex) {}
    }
    
    public void updateRedstoneState() {
        final YesNo currentState = (this.field_145850_b.func_175687_A(this.field_174879_c) != 0) ? YesNo.YES : YesNo.NO;
        if (this.lastRedstoneState != currentState) {
            this.lastRedstoneState = currentState;
            this.updateTask();
        }
    }
    
    private boolean getRedstoneState() {
        if (this.lastRedstoneState == YesNo.UNDECIDED) {
            this.updateRedstoneState();
        }
        return this.lastRedstoneState == YesNo.YES;
    }
    
    private boolean isEnabled() {
        if (this.getInstalledUpgrades(Upgrades.REDSTONE) == 0) {
            return true;
        }
        final RedstoneMode rs = (RedstoneMode)this.manager.getSetting(Settings.REDSTONE_CONTROLLED);
        if (rs == RedstoneMode.HIGH_SIGNAL) {
            return this.getRedstoneState();
        }
        return !this.getRedstoneState();
    }
    
    @Override
    public IConfigManager getConfigManager() {
        return this.manager;
    }
    
    @Override
    public IItemHandler getInventoryByName(final String name) {
        if (name.equals("upgrades")) {
            return (IItemHandler)this.upgrades;
        }
        if (name.equals("cells")) {
            return this.combinedInventory;
        }
        return null;
    }
    
    @Override
    public void updateSetting(final IConfigManager manager, final Enum settingName, final Enum newValue) {
        this.updateTask();
    }
    
    private boolean hasWork() {
        return this.isEnabled() && !ItemHandlerUtil.isEmpty((IItemHandler)this.inputCells);
    }
    
    @Override
    public IItemHandler getInternalInventory() {
        return this.combinedInventory;
    }
    
    @Override
    public void onChangeInventory(final IItemHandler inv, final int slot, final InvOperation mc, final ItemStack removed, final ItemStack added) {
        if (this.inputCells == inv) {
            this.updateTask();
        }
    }
    
    @Override
    protected IItemHandler getItemHandlerForSide(final EnumFacing facing) {
        if (facing == this.getUp() || facing == this.getUp().func_176734_d()) {
            return this.inputCellsExt;
        }
        return this.outputCellsExt;
    }
    
    @Override
    public TickingRequest getTickingRequest(final IGridNode node) {
        return new TickingRequest(TickRates.IOPort.getMin(), TickRates.IOPort.getMax(), !this.hasWork(), false);
    }
    
    @Override
    public TickRateModulation tickingRequest(final IGridNode node, final int ticksSinceLastCall) {
        if (!this.getProxy().isActive()) {
            return TickRateModulation.IDLE;
        }
        TickRateModulation ret = TickRateModulation.SLEEP;
        long itemsToMove = 256L;
        switch (this.getInstalledUpgrades(Upgrades.SPEED)) {
            case 1: {
                itemsToMove *= 2L;
                break;
            }
            case 2: {
                itemsToMove *= 4L;
                break;
            }
            case 3: {
                itemsToMove *= 8L;
                break;
            }
        }
        try {
            final IEnergySource energy = this.getProxy().getEnergy();
            for (int x = 0; x < 6; ++x) {
                final ItemStack is = this.inputCells.getStackInSlot(x);
                if (!is.func_190926_b()) {
                    boolean shouldMove = true;
                    for (final IStorageChannel<? extends IAEStack<?>> c : AEApi.instance().storage().storageChannels()) {
                        if (itemsToMove > 0L) {
                            final IMEMonitor<? extends IAEStack<?>> network = this.getProxy().getStorage().getInventory(c);
                            final IMEInventory<?> inv = this.getInv(is, c);
                            if (inv == null) {
                                continue;
                            }
                            if (this.manager.getSetting(Settings.OPERATION_MODE) == OperationMode.EMPTY) {
                                itemsToMove = this.transferContents(energy, inv, network, itemsToMove, c);
                            }
                            else {
                                itemsToMove = this.transferContents(energy, network, inv, itemsToMove, c);
                            }
                            shouldMove &= this.shouldMove(inv);
                            if (itemsToMove > 0L) {
                                ret = TickRateModulation.IDLE;
                            }
                            else {
                                ret = TickRateModulation.URGENT;
                            }
                        }
                    }
                    if (itemsToMove > 0L && shouldMove && this.moveSlot(x)) {
                        ret = TickRateModulation.URGENT;
                    }
                    else {
                        ret = TickRateModulation.URGENT;
                    }
                }
            }
        }
        catch (final GridAccessException e) {
            ret = TickRateModulation.IDLE;
        }
        return ret;
    }
    
    @Override
    public int getInstalledUpgrades(final Upgrades u) {
        return this.upgrades.getInstalledUpgrades(u);
    }
    
    private IMEInventory<?> getInv(final ItemStack is, final IStorageChannel<?> chan) {
        if (this.currentCell != is) {
            this.currentCell = is;
            this.cachedInventories = new IdentityHashMap<IStorageChannel<?>, IMEInventory<?>>();
            for (final IStorageChannel<? extends IAEStack<?>> c : AEApi.instance().storage().storageChannels()) {
                this.cachedInventories.put(c, AEApi.instance().registries().cell().getCellInventory(is, null, c));
            }
        }
        return this.cachedInventories.get(chan);
    }
    
    private long transferContents(final IEnergySource energy, final IMEInventory src, final IMEInventory destination, long itemsToMove, final IStorageChannel chan) {
        IItemList<? extends IAEStack> myList;
        if (src instanceof IMEMonitor) {
            myList = ((IMEMonitor)src).getStorageList();
        }
        else {
            myList = src.getAvailableItems(src.getChannel().createList());
        }
        itemsToMove *= chan.transferFactor();
        boolean didStuff;
        do {
            didStuff = false;
            for (final IAEStack s : myList) {
                final long totalStackSize = s.getStackSize();
                if (totalStackSize > 0L) {
                    final IAEStack stack = destination.injectItems(s, Actionable.SIMULATE, this.mySrc);
                    long possible = 0L;
                    if (stack == null) {
                        possible = totalStackSize;
                    }
                    else {
                        possible = totalStackSize - stack.getStackSize();
                    }
                    if (possible <= 0L) {
                        continue;
                    }
                    possible = Math.min(possible, itemsToMove);
                    s.setStackSize(possible);
                    final IAEStack extracted = src.extractItems(s, Actionable.MODULATE, this.mySrc);
                    if (extracted == null) {
                        continue;
                    }
                    possible = extracted.getStackSize();
                    final IAEStack failed = Platform.poweredInsert(energy, (IMEInventory<IAEStack>)destination, extracted, this.mySrc);
                    if (failed != null) {
                        possible -= failed.getStackSize();
                        src.injectItems(failed, Actionable.MODULATE, this.mySrc);
                    }
                    if (possible > 0L) {
                        itemsToMove -= possible;
                        didStuff = true;
                        break;
                    }
                    break;
                }
            }
        } while (itemsToMove > 0L && didStuff);
        return itemsToMove / chan.transferFactor();
    }
    
    private boolean shouldMove(final IMEInventory<?> inv) {
        final FullnessMode fm = (FullnessMode)this.manager.getSetting(Settings.FULLNESS_MODE);
        return inv == null || this.matches(fm, inv);
    }
    
    private boolean moveSlot(final int x) {
        final InventoryAdaptor ad = new AdaptorItemHandler((IItemHandler)this.outputCells);
        if (ad.addItems(this.inputCells.getStackInSlot(x)).func_190926_b()) {
            this.inputCells.setStackInSlot(x, ItemStack.field_190927_a);
            return true;
        }
        return false;
    }
    
    private boolean matches(final FullnessMode fm, final IMEInventory src) {
        if (fm == FullnessMode.HALF) {
            return true;
        }
        IItemList<? extends IAEStack> myList;
        if (src instanceof IMEMonitor) {
            myList = ((IMEMonitor)src).getStorageList();
        }
        else {
            myList = src.getAvailableItems(src.getChannel().createList());
        }
        if (fm == FullnessMode.EMPTY) {
            return myList.isEmpty();
        }
        final IAEStack test = (IAEStack)myList.getFirstItem();
        if (test != null) {
            test.setStackSize(1L);
            return src.injectItems(test, Actionable.SIMULATE, this.mySrc) != null;
        }
        return false;
    }
    
    @Override
    public void getDrops(final World w, final BlockPos pos, final List<ItemStack> drops) {
        super.getDrops(w, pos, drops);
        for (int upgradeIndex = 0; upgradeIndex < this.upgrades.getSlots(); ++upgradeIndex) {
            final ItemStack stackInSlot = this.upgrades.getStackInSlot(upgradeIndex);
            if (!stackInSlot.func_190926_b()) {
                drops.add(stackInSlot);
            }
        }
    }
}
