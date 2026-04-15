// 
// Decompiled by Procyon v0.6.0
// 

package appeng.fluids.container;

import javax.annotation.Nonnull;
import appeng.api.config.PowerMultiplier;
import net.minecraftforge.fluids.FluidStack;
import net.minecraftforge.fluids.capability.IFluidHandlerItem;
import net.minecraft.item.ItemStack;
import appeng.api.storage.IMEInventory;
import appeng.api.config.Actionable;
import net.minecraftforge.fluids.FluidUtil;
import appeng.helpers.InventoryAction;
import appeng.core.sync.packets.PacketValueConfig;
import appeng.core.sync.packets.PacketTargetFluidStack;
import appeng.fluids.util.AEFluidStack;
import java.io.IOException;
import appeng.core.AELog;
import java.nio.BufferOverflowException;
import appeng.core.sync.AppEngPacket;
import net.minecraft.entity.player.EntityPlayerMP;
import appeng.core.sync.network.NetworkHandler;
import appeng.core.sync.packets.PacketMEFluidInventoryUpdate;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.inventory.IContainerListener;
import java.util.Iterator;
import appeng.api.networking.security.IActionSource;
import appeng.api.networking.storage.IBaseMonitor;
import appeng.api.networking.IGrid;
import appeng.me.helpers.ChannelPowerSrc;
import appeng.api.networking.IGridCache;
import appeng.api.networking.energy.IEnergyGrid;
import appeng.api.util.AEPartLocation;
import appeng.api.networking.security.IActionHost;
import appeng.api.networking.IGridHost;
import appeng.api.networking.energy.IEnergySource;
import appeng.api.storage.IStorageChannel;
import appeng.util.Platform;
import appeng.api.config.ViewItems;
import appeng.api.config.SortDir;
import appeng.api.config.SortOrder;
import appeng.api.config.Settings;
import appeng.util.ConfigManager;
import appeng.api.AEApi;
import appeng.api.storage.channels.IFluidStorageChannel;
import net.minecraft.entity.player.InventoryPlayer;
import appeng.api.networking.IGridNode;
import appeng.api.storage.ITerminalHost;
import appeng.container.guisync.GuiSync;
import appeng.api.storage.data.IItemList;
import appeng.api.storage.IMEMonitor;
import appeng.api.util.IConfigManager;
import appeng.api.storage.data.IAEFluidStack;
import appeng.api.storage.IMEMonitorHandlerReceiver;
import appeng.api.util.IConfigurableObject;
import appeng.util.IConfigManagerHost;
import appeng.container.AEBaseContainer;

public class ContainerFluidTerminal extends AEBaseContainer implements IConfigManagerHost, IConfigurableObject, IMEMonitorHandlerReceiver<IAEFluidStack>
{
    private final IConfigManager clientCM;
    private final IMEMonitor<IAEFluidStack> monitor;
    private final IItemList<IAEFluidStack> fluids;
    @GuiSync(99)
    public boolean hasPower;
    private ITerminalHost terminal;
    private IConfigManager serverCM;
    private IConfigManagerHost gui;
    private IGridNode networkNode;
    private IAEFluidStack clientRequestedTargetFluid;
    
    public ContainerFluidTerminal(final InventoryPlayer ip, final ITerminalHost terminal) {
        super(ip, terminal);
        this.fluids = AEApi.instance().storage().getStorageChannel(IFluidStorageChannel.class).createList();
        this.hasPower = false;
        this.clientRequestedTargetFluid = null;
        this.terminal = terminal;
        (this.clientCM = new ConfigManager(this)).registerSetting(Settings.SORT_BY, SortOrder.NAME);
        this.clientCM.registerSetting(Settings.SORT_DIRECTION, SortDir.ASCENDING);
        this.clientCM.registerSetting(Settings.VIEW_MODE, ViewItems.ALL);
        if (Platform.isServer()) {
            this.serverCM = terminal.getConfigManager();
            this.monitor = terminal.getInventory((IStorageChannel<IAEFluidStack>)AEApi.instance().storage().getStorageChannel((Class<IStorageChannel<T>>)IFluidStorageChannel.class));
            if (this.monitor != null) {
                this.monitor.addListener(this, null);
                if (terminal instanceof IEnergySource) {
                    this.setPowerSource((IEnergySource)terminal);
                }
                else if (terminal instanceof IGridHost || terminal instanceof IActionHost) {
                    IGridNode node;
                    if (terminal instanceof IGridHost) {
                        node = ((IGridHost)terminal).getGridNode(AEPartLocation.INTERNAL);
                    }
                    else if (terminal instanceof IActionHost) {
                        node = ((IActionHost)terminal).getActionableNode();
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
        }
        else {
            this.monitor = null;
        }
        this.bindPlayerInventory(ip, 0, 140);
    }
    
    @Override
    public boolean isValid(final Object verificationToken) {
        return true;
    }
    
    @Override
    public void postChange(final IBaseMonitor<IAEFluidStack> monitor, final Iterable<IAEFluidStack> change, final IActionSource actionSource) {
        for (final IAEFluidStack is : change) {
            this.fluids.add(is);
        }
    }
    
    @Override
    public void onListUpdate() {
        for (final IContainerListener c : this.field_75149_d) {
            this.queueInventory(c);
        }
    }
    
    public void func_75132_a(final IContainerListener listener) {
        super.func_75132_a(listener);
        this.queueInventory(listener);
    }
    
    public void func_75134_a(final EntityPlayer player) {
        super.func_75134_a(player);
        if (this.monitor != null) {
            this.monitor.removeListener(this);
        }
    }
    
    private void queueInventory(final IContainerListener c) {
        if (Platform.isServer() && c instanceof EntityPlayer && this.monitor != null) {
            try {
                PacketMEFluidInventoryUpdate piu = new PacketMEFluidInventoryUpdate();
                final IItemList<IAEFluidStack> monitorCache = this.monitor.getStorageList();
                for (final IAEFluidStack send : monitorCache) {
                    try {
                        piu.appendFluid(send);
                    }
                    catch (final BufferOverflowException boe) {
                        NetworkHandler.instance().sendTo(piu, (EntityPlayerMP)c);
                        piu = new PacketMEFluidInventoryUpdate();
                        piu.appendFluid(send);
                    }
                }
                NetworkHandler.instance().sendTo(piu, (EntityPlayerMP)c);
            }
            catch (final IOException e) {
                AELog.debug(e);
            }
        }
    }
    
    @Override
    public IConfigManager getConfigManager() {
        if (Platform.isServer()) {
            return this.serverCM;
        }
        return this.clientCM;
    }
    
    public void setTargetStack(final IAEFluidStack stack) {
        if (Platform.isClient()) {
            if (stack == null && this.clientRequestedTargetFluid == null) {
                return;
            }
            if (stack != null && this.clientRequestedTargetFluid != null && stack.getFluidStack().isFluidEqual(this.clientRequestedTargetFluid.getFluidStack())) {
                return;
            }
            NetworkHandler.instance().sendToServer(new PacketTargetFluidStack((AEFluidStack)stack));
        }
        this.clientRequestedTargetFluid = ((stack == null) ? null : stack.copy());
    }
    
    @Override
    public void updateSetting(final IConfigManager manager, final Enum settingName, final Enum newValue) {
        if (this.getGui() != null) {
            this.getGui().updateSetting(manager, settingName, newValue);
        }
    }
    
    @Override
    public void func_75142_b() {
        if (Platform.isServer()) {
            if (this.monitor != this.terminal.getInventory((IStorageChannel<IAEFluidStack>)AEApi.instance().storage().getStorageChannel((Class<IStorageChannel<T>>)IFluidStorageChannel.class))) {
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
            if (!this.fluids.isEmpty()) {
                try {
                    final IItemList<IAEFluidStack> monitorCache = this.monitor.getStorageList();
                    final PacketMEFluidInventoryUpdate piu = new PacketMEFluidInventoryUpdate();
                    for (final IAEFluidStack is : this.fluids) {
                        final IAEFluidStack send = monitorCache.findPrecise(is);
                        if (send == null) {
                            is.setStackSize(0L);
                            piu.appendFluid(is);
                        }
                        else {
                            piu.appendFluid(send);
                        }
                    }
                    if (!piu.isEmpty()) {
                        this.fluids.resetStatus();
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
            super.func_75142_b();
        }
    }
    
    @Override
    public void doAction(final EntityPlayerMP player, final InventoryAction action, final int slot, final long id) {
        if (action != InventoryAction.FILL_ITEM && action != InventoryAction.EMPTY_ITEM) {
            super.doAction(player, action, slot, id);
            return;
        }
        final ItemStack held = player.field_71071_by.func_70445_o();
        if (held.func_190916_E() != 1) {
            return;
        }
        final IFluidHandlerItem fh = FluidUtil.getFluidHandler(held);
        if (fh == null) {
            return;
        }
        if (action == InventoryAction.FILL_ITEM && this.clientRequestedTargetFluid != null) {
            final IAEFluidStack stack = this.clientRequestedTargetFluid.copy();
            stack.setStackSize(2147483647L);
            final int amountAllowed = fh.fill(stack.getFluidStack(), false);
            stack.setStackSize(amountAllowed);
            final IAEFluidStack canPull = Platform.poweredExtraction(this.getPowerSource(), this.monitor, stack, this.getActionSource(), Actionable.SIMULATE);
            if (canPull == null || canPull.getStackSize() < 1L) {
                return;
            }
            final int canFill = fh.fill(canPull.getFluidStack(), false);
            if (canFill == 0) {
                return;
            }
            stack.setStackSize(canFill);
            final IAEFluidStack pulled = Platform.poweredExtraction(this.getPowerSource(), this.monitor, stack, this.getActionSource());
            if (pulled == null || pulled.getStackSize() < 1L) {
                AELog.error("Unable to pull fluid out of the ME system even though the simulation said yes ", new Object[0]);
                return;
            }
            final int used = fh.fill(pulled.getFluidStack(), true);
            if (used != canFill) {
                AELog.error("Fluid item [%s] reported a different possible amount than it actually accepted.", held.func_82833_r());
            }
            player.field_71071_by.func_70437_b(fh.getContainer());
            this.updateHeld(player);
        }
        else if (action == InventoryAction.EMPTY_ITEM) {
            final FluidStack extract = fh.drain(Integer.MAX_VALUE, false);
            if (extract == null || extract.amount < 1) {
                return;
            }
            final IAEFluidStack notStorable = Platform.poweredInsert(this.getPowerSource(), this.monitor, AEFluidStack.fromFluidStack(extract), this.getActionSource(), Actionable.SIMULATE);
            if (notStorable != null && notStorable.getStackSize() > 0L) {
                final int toStore = (int)(extract.amount - notStorable.getStackSize());
                final FluidStack storable = fh.drain(toStore, false);
                if (storable == null || storable.amount == 0) {
                    return;
                }
                extract.amount = storable.amount;
            }
            final FluidStack drained = fh.drain(extract, true);
            extract.amount = drained.amount;
            final IAEFluidStack notInserted = Platform.poweredInsert(this.getPowerSource(), this.monitor, AEFluidStack.fromFluidStack(extract), this.getActionSource());
            if (notInserted != null && notInserted.getStackSize() > 0L) {
                AELog.error("Fluid item [%s] reported a different possible amount to drain than it actually provided.", held.func_82833_r());
            }
            player.field_71071_by.func_70437_b(fh.getContainer());
            this.updateHeld(player);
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
        catch (final Exception ex) {}
    }
    
    private IConfigManagerHost getGui() {
        return this.gui;
    }
    
    public void setGui(@Nonnull final IConfigManagerHost gui) {
        this.gui = gui;
    }
    
    public boolean isPowered() {
        return this.hasPower;
    }
    
    private void setPowered(final boolean isPowered) {
        this.hasPower = isPowered;
    }
}
