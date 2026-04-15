// 
// Decompiled by Procyon v0.6.0
// 

package appeng.container.implementations;

import javax.annotation.Nonnull;
import net.minecraft.item.ItemStack;
import appeng.api.networking.security.IActionSource;
import appeng.api.networking.storage.IBaseMonitor;
import java.nio.BufferOverflowException;
import appeng.api.config.PowerMultiplier;
import appeng.api.config.Actionable;
import java.util.Iterator;
import appeng.api.config.SecurityPermissions;
import net.minecraft.entity.player.EntityPlayer;
import appeng.core.sync.packets.PacketMEInventoryUpdate;
import java.io.IOException;
import appeng.core.AELog;
import appeng.core.sync.AppEngPacket;
import appeng.core.sync.packets.PacketValueConfig;
import appeng.core.sync.network.NetworkHandler;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.inventory.IContainerListener;
import appeng.api.networking.IGrid;
import net.minecraft.inventory.Slot;
import appeng.api.implementations.tiles.IViewCellStorage;
import appeng.me.helpers.ChannelPowerSrc;
import appeng.api.networking.IGridCache;
import appeng.api.networking.energy.IEnergyGrid;
import appeng.api.util.AEPartLocation;
import appeng.api.networking.security.IActionHost;
import appeng.api.networking.IGridHost;
import appeng.api.implementations.tiles.IMEChest;
import appeng.api.networking.energy.IEnergySource;
import appeng.api.implementations.guiobjects.IPortableCell;
import appeng.api.storage.IMEInventoryHandler;
import appeng.api.storage.IStorageChannel;
import appeng.util.Platform;
import appeng.api.config.SortDir;
import appeng.api.config.ViewItems;
import appeng.api.config.SortOrder;
import appeng.api.config.Settings;
import appeng.util.ConfigManager;
import appeng.api.AEApi;
import appeng.api.storage.channels.IItemStorageChannel;
import appeng.api.parts.IPart;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.entity.player.InventoryPlayer;
import appeng.api.networking.IGridNode;
import appeng.container.guisync.GuiSync;
import appeng.api.storage.ITerminalHost;
import appeng.api.util.IConfigManager;
import appeng.api.storage.data.IItemList;
import appeng.api.storage.IMEMonitor;
import appeng.container.slot.SlotRestrictedInput;
import appeng.api.storage.data.IAEItemStack;
import appeng.api.storage.IMEMonitorHandlerReceiver;
import appeng.api.util.IConfigurableObject;
import appeng.util.IConfigManagerHost;
import appeng.container.AEBaseContainer;

public class ContainerMEMonitorable extends AEBaseContainer implements IConfigManagerHost, IConfigurableObject, IMEMonitorHandlerReceiver<IAEItemStack>
{
    private final SlotRestrictedInput[] cellView;
    private final IMEMonitor<IAEItemStack> monitor;
    private final IItemList<IAEItemStack> items;
    private final IConfigManager clientCM;
    private final ITerminalHost host;
    @GuiSync(99)
    public boolean canAccessViewCells;
    @GuiSync(98)
    public boolean hasPower;
    private IConfigManagerHost gui;
    private IConfigManager serverCM;
    private IGridNode networkNode;
    
    public ContainerMEMonitorable(final InventoryPlayer ip, final ITerminalHost monitorable) {
        this(ip, monitorable, true);
    }
    
    protected ContainerMEMonitorable(final InventoryPlayer ip, final ITerminalHost monitorable, final boolean bindInventory) {
        super(ip, (monitorable instanceof TileEntity) ? monitorable : null, (monitorable instanceof IPart) ? monitorable : null);
        this.cellView = new SlotRestrictedInput[5];
        this.items = AEApi.instance().storage().getStorageChannel(IItemStorageChannel.class).createList();
        this.canAccessViewCells = false;
        this.hasPower = false;
        this.host = monitorable;
        (this.clientCM = new ConfigManager(this)).registerSetting(Settings.SORT_BY, SortOrder.NAME);
        this.clientCM.registerSetting(Settings.VIEW_MODE, ViewItems.ALL);
        this.clientCM.registerSetting(Settings.SORT_DIRECTION, SortDir.ASCENDING);
        if (Platform.isServer()) {
            this.serverCM = monitorable.getConfigManager();
            this.monitor = monitorable.getInventory((IStorageChannel<IAEItemStack>)AEApi.instance().storage().getStorageChannel((Class<IStorageChannel<T>>)IItemStorageChannel.class));
            if (this.monitor != null) {
                this.monitor.addListener(this, null);
                this.setCellInventory(this.monitor);
                if (monitorable instanceof IPortableCell) {
                    this.setPowerSource((IEnergySource)monitorable);
                }
                else if (monitorable instanceof IMEChest) {
                    this.setPowerSource((IEnergySource)monitorable);
                }
                else if (monitorable instanceof IGridHost || monitorable instanceof IActionHost) {
                    IGridNode node;
                    if (monitorable instanceof IGridHost) {
                        node = ((IGridHost)monitorable).getGridNode(AEPartLocation.INTERNAL);
                    }
                    else if (monitorable instanceof IActionHost) {
                        node = ((IActionHost)monitorable).getActionableNode();
                    }
                    else {
                        node = null;
                    }
                    if (node != null) {
                        this.networkNode = node;
                        final IGrid g = node.getGrid();
                        if (g != null) {
                            this.setPowerSource(new ChannelPowerSrc(this.networkNode, g.getCache(IEnergyGrid.class)));
                        }
                    }
                }
            }
            else {
                this.setValidContainer(false);
            }
        }
        else {
            this.monitor = null;
        }
        this.canAccessViewCells = false;
        if (monitorable instanceof IViewCellStorage) {
            for (int y = 0; y < 5; ++y) {
                (this.cellView[y] = new SlotRestrictedInput(SlotRestrictedInput.PlacableItemType.VIEW_CELL, ((IViewCellStorage)monitorable).getViewCellStorage(), y, 206, y * 18 + 8, this.getInventoryPlayer())).setAllowEdit(this.canAccessViewCells);
                this.func_75146_a(this.cellView[y]);
            }
        }
        if (bindInventory) {
            this.bindPlayerInventory(ip, 0, 0);
        }
    }
    
    public IGridNode getNetworkNode() {
        return this.networkNode;
    }
    
    @Override
    public void func_75142_b() {
        if (Platform.isServer()) {
            if (this.monitor != this.host.getInventory((IStorageChannel<IAEItemStack>)AEApi.instance().storage().getStorageChannel((Class<IStorageChannel<T>>)IItemStorageChannel.class))) {
                this.setValidContainer(false);
            }
            for (final Settings set : this.serverCM.getSettings()) {
                final Enum<?> sideLocal = this.serverCM.getSetting(set);
                final Enum<?> sideRemote = this.clientCM.getSetting(set);
                if (sideLocal != sideRemote) {
                    this.clientCM.putSetting(set, sideLocal);
                    for (final IContainerListener crafter : this.field_75149_d) {
                        if (crafter instanceof EntityPlayerMP) {
                            try {
                                NetworkHandler.instance().sendTo(new PacketValueConfig(set.name(), sideLocal.name()), (EntityPlayerMP)crafter);
                            }
                            catch (final IOException e) {
                                AELog.debug(e);
                            }
                        }
                    }
                }
            }
            if (!this.items.isEmpty()) {
                try {
                    final IItemList<IAEItemStack> monitorCache = this.monitor.getStorageList();
                    final PacketMEInventoryUpdate piu = new PacketMEInventoryUpdate();
                    for (final IAEItemStack is : this.items) {
                        final IAEItemStack send = monitorCache.findPrecise(is);
                        if (send == null) {
                            is.setStackSize(0L);
                            piu.appendItem(is);
                        }
                        else {
                            piu.appendItem(send);
                        }
                    }
                    if (!piu.isEmpty()) {
                        this.items.resetStatus();
                        for (final Object c : this.field_75149_d) {
                            if (c instanceof EntityPlayer) {
                                NetworkHandler.instance().sendTo(piu, (EntityPlayerMP)c);
                            }
                        }
                    }
                }
                catch (final IOException e2) {
                    AELog.debug(e2);
                }
            }
            this.updatePowerStatus();
            final boolean oldAccessible = this.canAccessViewCells;
            this.canAccessViewCells = this.hasAccess(SecurityPermissions.BUILD, false);
            if (this.canAccessViewCells != oldAccessible) {
                for (int y = 0; y < 5; ++y) {
                    if (this.cellView[y] != null) {
                        this.cellView[y].setAllowEdit(this.canAccessViewCells);
                    }
                }
            }
            super.func_75142_b();
        }
    }
    
    protected void updatePowerStatus() {
        try {
            if (this.networkNode != null) {
                this.setPowered(this.networkNode.isActive());
            }
            else if (this.getPowerSource() instanceof IEnergyGrid) {
                this.setPowered(((IEnergyGrid)this.getPowerSource()).isNetworkPowered());
            }
            else {
                this.setPowered(this.getPowerSource().extractAEPower(1.0, Actionable.SIMULATE, PowerMultiplier.CONFIG) > 0.8);
            }
        }
        catch (final Throwable t) {}
    }
    
    @Override
    public void onUpdate(final String field, final Object oldValue, final Object newValue) {
        if (field.equals("canAccessViewCells")) {
            for (int y = 0; y < 5; ++y) {
                if (this.cellView[y] != null) {
                    this.cellView[y].setAllowEdit(this.canAccessViewCells);
                }
            }
        }
        super.onUpdate(field, oldValue, newValue);
    }
    
    public void func_75132_a(final IContainerListener c) {
        super.func_75132_a(c);
        this.queueInventory(c);
    }
    
    private void queueInventory(final IContainerListener c) {
        if (Platform.isServer() && c instanceof EntityPlayer && this.monitor != null) {
            try {
                PacketMEInventoryUpdate piu = new PacketMEInventoryUpdate();
                final IItemList<IAEItemStack> monitorCache = this.monitor.getStorageList();
                for (final IAEItemStack send : monitorCache) {
                    try {
                        piu.appendItem(send);
                    }
                    catch (final BufferOverflowException boe) {
                        NetworkHandler.instance().sendTo(piu, (EntityPlayerMP)c);
                        piu = new PacketMEInventoryUpdate();
                        piu.appendItem(send);
                    }
                }
                NetworkHandler.instance().sendTo(piu, (EntityPlayerMP)c);
            }
            catch (final IOException e) {
                AELog.debug(e);
            }
        }
    }
    
    public void func_82847_b(final IContainerListener c) {
        super.func_82847_b(c);
        if (this.field_75149_d.isEmpty() && this.monitor != null) {
            this.monitor.removeListener(this);
        }
    }
    
    public void func_75134_a(final EntityPlayer player) {
        super.func_75134_a(player);
        if (this.monitor != null) {
            this.monitor.removeListener(this);
        }
    }
    
    @Override
    public boolean isValid(final Object verificationToken) {
        return true;
    }
    
    @Override
    public void postChange(final IBaseMonitor<IAEItemStack> monitor, final Iterable<IAEItemStack> change, final IActionSource source) {
        for (final IAEItemStack is : change) {
            this.items.add(is);
        }
    }
    
    @Override
    public void onListUpdate() {
        for (final IContainerListener c : this.field_75149_d) {
            this.queueInventory(c);
        }
    }
    
    @Override
    public void updateSetting(final IConfigManager manager, final Enum settingName, final Enum newValue) {
        if (this.getGui() != null) {
            this.getGui().updateSetting(manager, settingName, newValue);
        }
    }
    
    @Override
    public IConfigManager getConfigManager() {
        if (Platform.isServer()) {
            return this.serverCM;
        }
        return this.clientCM;
    }
    
    public ItemStack[] getViewCells() {
        final ItemStack[] list = new ItemStack[this.cellView.length];
        for (int x = 0; x < this.cellView.length; ++x) {
            list[x] = this.cellView[x].func_75211_c();
        }
        return list;
    }
    
    public SlotRestrictedInput getCellViewSlot(final int index) {
        return this.cellView[index];
    }
    
    public boolean isPowered() {
        return this.hasPower;
    }
    
    private void setPowered(final boolean isPowered) {
        this.hasPower = isPowered;
    }
    
    private IConfigManagerHost getGui() {
        return this.gui;
    }
    
    public void setGui(@Nonnull final IConfigManagerHost gui) {
        this.gui = gui;
    }
}
