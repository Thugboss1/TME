// 
// Decompiled by Procyon v0.6.0
// 

package appeng.tile.storage;

import appeng.core.sync.GuiBridge;
import appeng.api.storage.ICellInventory;
import java.util.Collections;
import java.util.Iterator;
import java.util.Collection;
import appeng.api.storage.ICellInventoryHandler;
import appeng.api.storage.ISaveProvider;
import java.util.ArrayList;
import appeng.api.AEApi;
import appeng.api.networking.storage.IStorageGrid;
import net.minecraft.item.ItemStack;
import appeng.util.inv.InvOperation;
import net.minecraftforge.items.IItemHandler;
import net.minecraft.tileentity.TileEntity;
import appeng.api.util.DimensionalCoord;
import appeng.api.util.AECableType;
import appeng.api.util.AEPartLocation;
import appeng.api.networking.events.MENetworkChannelsChanged;
import appeng.me.GridAccessException;
import appeng.api.networking.events.MENetworkEvent;
import appeng.api.networking.events.MENetworkCellArrayUpdate;
import appeng.api.networking.events.MENetworkEventSubscribe;
import appeng.api.networking.events.MENetworkPowerStatusChange;
import net.minecraft.nbt.NBTTagCompound;
import appeng.util.Platform;
import java.io.IOException;
import io.netty.buffer.ByteBuf;
import java.util.IdentityHashMap;
import appeng.util.inv.filter.IAEItemFilter;
import appeng.api.networking.GridFlags;
import appeng.api.networking.security.IActionHost;
import appeng.me.helpers.MachineSource;
import appeng.util.inv.IAEAppEngInventory;
import appeng.api.storage.IMEInventoryHandler;
import java.util.List;
import appeng.api.storage.data.IAEStack;
import appeng.api.storage.IStorageChannel;
import java.util.Map;
import appeng.api.networking.security.IActionSource;
import appeng.api.storage.data.IAEItemStack;
import appeng.me.storage.DriveWatcher;
import appeng.api.storage.ICellHandler;
import appeng.tile.inventory.AppEngCellInventory;
import appeng.helpers.IPriorityHost;
import appeng.api.implementations.tiles.IChestOrDrive;
import appeng.tile.grid.AENetworkInvTile;

public class TileDrive extends AENetworkInvTile implements IChestOrDrive, IPriorityHost
{
    private static final int BIT_POWER_MASK = Integer.MIN_VALUE;
    private static final int BIT_BLINK_MASK = 613566756;
    private static final int BIT_STATE_MASK = -613566757;
    private final AppEngCellInventory inv;
    private final ICellHandler[] handlersBySlot;
    private final DriveWatcher<IAEItemStack>[] invBySlot;
    private final IActionSource mySrc;
    private boolean isCached;
    private Map<IStorageChannel<? extends IAEStack<?>>, List<IMEInventoryHandler>> inventoryHandlers;
    private int priority;
    private boolean wasActive;
    private int state;
    
    public TileDrive() {
        this.inv = new AppEngCellInventory(this, 10);
        this.handlersBySlot = new ICellHandler[10];
        this.invBySlot = new DriveWatcher[10];
        this.isCached = false;
        this.priority = 0;
        this.wasActive = false;
        this.state = 0;
        this.mySrc = new MachineSource(this);
        this.getProxy().setFlags(GridFlags.REQUIRE_CHANNEL);
        this.inv.setFilter(new CellValidInventoryFilter());
        this.inventoryHandlers = new IdentityHashMap<IStorageChannel<? extends IAEStack<?>>, List<IMEInventoryHandler>>();
    }
    
    @Override
    protected void writeToStream(final ByteBuf data) throws IOException {
        super.writeToStream(data);
        int newState = 0;
        if (this.getProxy().isActive()) {
            newState |= Integer.MIN_VALUE;
        }
        for (int x = 0; x < this.getCellCount(); ++x) {
            newState |= this.getCellStatus(x) << 3 * x;
        }
        data.writeInt(newState);
    }
    
    @Override
    protected boolean readFromStream(final ByteBuf data) throws IOException {
        final boolean c = super.readFromStream(data);
        final int oldState = this.state;
        this.state = data.readInt();
        return (this.state & 0xDB6DB6DB) != (oldState & 0xDB6DB6DB) || c;
    }
    
    @Override
    public int getCellCount() {
        return 10;
    }
    
    @Override
    public int getCellStatus(final int slot) {
        if (Platform.isClient()) {
            return this.state >> slot * 3 & 0x3;
        }
        final DriveWatcher handler = this.invBySlot[slot];
        if (handler == null) {
            return 0;
        }
        return handler.getStatus();
    }
    
    @Override
    public boolean isPowered() {
        if (Platform.isClient()) {
            return (this.state & Integer.MIN_VALUE) == Integer.MIN_VALUE;
        }
        return this.getProxy().isActive();
    }
    
    @Override
    public boolean isCellBlinking(final int slot) {
        return (this.state >> slot * 3 + 2 & 0x1) == 0x1;
    }
    
    @Override
    public void func_145839_a(final NBTTagCompound data) {
        super.func_145839_a(data);
        this.isCached = false;
        this.priority = data.func_74762_e("priority");
    }
    
    @Override
    public NBTTagCompound func_189515_b(final NBTTagCompound data) {
        super.func_189515_b(data);
        data.func_74768_a("priority", this.priority);
        return data;
    }
    
    @MENetworkEventSubscribe
    public void powerRender(final MENetworkPowerStatusChange c) {
        this.recalculateDisplay();
    }
    
    private void recalculateDisplay() {
        final boolean currentActive = this.getProxy().isActive();
        int newState = 0;
        if (currentActive) {
            newState |= Integer.MIN_VALUE;
        }
        if (this.wasActive != currentActive) {
            this.wasActive = currentActive;
            try {
                this.getProxy().getGrid().postEvent(new MENetworkCellArrayUpdate());
            }
            catch (final GridAccessException ex) {}
        }
        for (int x = 0; x < this.getCellCount(); ++x) {
            newState |= this.getCellStatus(x) << 3 * x;
        }
        if (newState != this.state) {
            this.state = newState;
            this.markForUpdate();
        }
    }
    
    @MENetworkEventSubscribe
    public void channelRender(final MENetworkChannelsChanged c) {
        this.recalculateDisplay();
    }
    
    @Override
    public AECableType getCableConnectionType(final AEPartLocation dir) {
        return AECableType.SMART;
    }
    
    @Override
    public DimensionalCoord getLocation() {
        return new DimensionalCoord(this);
    }
    
    @Override
    public IItemHandler getInternalInventory() {
        return (IItemHandler)this.inv;
    }
    
    @Override
    public void onChangeInventory(final IItemHandler inv, final int slot, final InvOperation mc, final ItemStack removed, final ItemStack added) {
        if (this.isCached) {
            this.isCached = false;
            this.updateState();
        }
        try {
            this.getProxy().getGrid().postEvent(new MENetworkCellArrayUpdate());
            final IStorageGrid gs = this.getProxy().getStorage();
            Platform.postChanges(gs, removed, added, this.mySrc);
        }
        catch (final GridAccessException ex) {}
        this.markForUpdate();
    }
    
    private void updateState() {
        if (!this.isCached) {
            final Collection<IStorageChannel<? extends IAEStack<?>>> storageChannels = AEApi.instance().storage().storageChannels();
            IStorageChannel<? extends IAEStack<?>> channel = null;
            storageChannels.forEach(channel -> {
                final List list = this.inventoryHandlers.put(channel, new ArrayList<IMEInventoryHandler>(10));
                return;
            });
            double power = 2.0;
            for (int x = 0; x < this.inv.getSlots(); ++x) {
                final ItemStack is = this.inv.getStackInSlot(x);
                this.invBySlot[x] = null;
                this.handlersBySlot[x] = null;
                if (!is.func_190926_b()) {
                    this.handlersBySlot[x] = AEApi.instance().registries().cell().getHandler(is);
                    if (this.handlersBySlot[x] != null) {
                        final Iterator<IStorageChannel<? extends IAEStack<?>>> iterator = storageChannels.iterator();
                        while (iterator.hasNext()) {
                            channel = iterator.next();
                            final ICellInventoryHandler cell = this.handlersBySlot[x].getCellInventory(is, this, channel);
                            if (cell != null) {
                                this.inv.setHandler(x, cell);
                                power += this.handlersBySlot[x].cellIdleDrain(is, (ICellInventoryHandler<IAEStack>)cell);
                                final DriveWatcher<IAEItemStack> ih = new DriveWatcher<IAEItemStack>(cell, is, this.handlersBySlot[x], this);
                                ih.setPriority(this.priority);
                                this.invBySlot[x] = ih;
                                this.inventoryHandlers.get(channel).add((Object)ih);
                                break;
                            }
                        }
                    }
                }
            }
            this.getProxy().setIdlePowerUsage(power);
            this.isCached = true;
        }
    }
    
    @Override
    public void onReady() {
        super.onReady();
        this.updateState();
    }
    
    @Override
    public List<IMEInventoryHandler> getCellArray(final IStorageChannel channel) {
        if (this.getProxy().isActive()) {
            this.updateState();
            return this.inventoryHandlers.get(channel);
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
        this.saveChanges();
        this.isCached = false;
        this.updateState();
        try {
            this.getProxy().getGrid().postEvent(new MENetworkCellArrayUpdate());
        }
        catch (final GridAccessException ex) {}
    }
    
    @Override
    public void blinkCell(final int slot) {
        this.state |= 1 << slot * 3 + 2;
        this.recalculateDisplay();
    }
    
    @Override
    public void saveChanges(final ICellInventory<?> cellInventory) {
        this.field_145850_b.func_175646_b(this.field_174879_c, (TileEntity)this);
    }
    
    @Override
    public ItemStack getItemStackRepresentation() {
        return AEApi.instance().definitions().blocks().drive().maybeStack(1).orElse(ItemStack.field_190927_a);
    }
    
    @Override
    public GuiBridge getGuiBridge() {
        return GuiBridge.GUI_DRIVE;
    }
    
    private class CellValidInventoryFilter implements IAEItemFilter
    {
        @Override
        public boolean allowExtract(final IItemHandler inv, final int slot, final int amount) {
            return true;
        }
        
        @Override
        public boolean allowInsert(final IItemHandler inv, final int slot, final ItemStack stack) {
            return !stack.func_190926_b() && AEApi.instance().registries().cell().isCellHandled(stack);
        }
    }
}
