// 
// Decompiled by Procyon v0.6.0
// 

package appeng.container.implementations;

import appeng.api.networking.security.IActionSource;
import appeng.api.networking.storage.IBaseMonitor;
import appeng.core.sync.packets.PacketMEInventoryUpdate;
import net.minecraft.inventory.IContainerListener;
import java.util.Iterator;
import appeng.api.networking.crafting.CraftingItemList;
import java.io.IOException;
import appeng.core.AELog;
import appeng.core.sync.AppEngPacket;
import net.minecraft.entity.player.EntityPlayerMP;
import appeng.core.sync.packets.PacketValueConfig;
import appeng.core.sync.network.NetworkHandler;
import net.minecraft.entity.player.EntityPlayer;
import appeng.util.Platform;
import appeng.me.cluster.IAEMultiBlock;
import appeng.api.networking.crafting.ICraftingCPU;
import appeng.tile.crafting.TileCraftingTile;
import appeng.api.networking.security.IActionHost;
import appeng.api.AEApi;
import appeng.api.storage.channels.IItemStorageChannel;
import net.minecraft.entity.player.InventoryPlayer;
import appeng.container.guisync.GuiSync;
import appeng.me.cluster.implementations.CraftingCPUCluster;
import appeng.api.networking.IGrid;
import appeng.api.storage.data.IItemList;
import appeng.helpers.ICustomNameObject;
import appeng.api.storage.data.IAEItemStack;
import appeng.api.storage.IMEMonitorHandlerReceiver;
import appeng.container.AEBaseContainer;

public class ContainerCraftingCPU extends AEBaseContainer implements IMEMonitorHandlerReceiver<IAEItemStack>, ICustomNameObject
{
    private final IItemList<IAEItemStack> list;
    private IGrid network;
    private CraftingCPUCluster monitor;
    private String cpuName;
    @GuiSync(0)
    public long eta;
    
    public ContainerCraftingCPU(final InventoryPlayer ip, final Object te) {
        super(ip, te);
        this.list = AEApi.instance().storage().getStorageChannel(IItemStorageChannel.class).createList();
        this.monitor = null;
        this.cpuName = null;
        this.eta = -1L;
        final IActionHost host = (IActionHost)((te instanceof IActionHost) ? te : null);
        if (host != null && host.getActionableNode() != null) {
            this.setNetwork(host.getActionableNode().getGrid());
        }
        if (te instanceof TileCraftingTile) {
            this.setCPU((ICraftingCPU)((IAEMultiBlock)te).getCluster());
        }
        if (this.getNetwork() == null && Platform.isServer()) {
            this.setValidContainer(false);
        }
    }
    
    protected void setCPU(final ICraftingCPU c) {
        if (c == this.getMonitor()) {
            return;
        }
        if (this.getMonitor() != null) {
            this.getMonitor().removeListener(this);
        }
        for (final Object g : this.field_75149_d) {
            if (g instanceof EntityPlayer) {
                try {
                    NetworkHandler.instance().sendTo(new PacketValueConfig("CraftingStatus", "Clear"), (EntityPlayerMP)g);
                }
                catch (final IOException e) {
                    AELog.debug(e);
                }
            }
        }
        if (c instanceof CraftingCPUCluster) {
            this.cpuName = c.getName();
            this.setMonitor((CraftingCPUCluster)c);
            this.list.resetStatus();
            this.getMonitor().getListOfItem(this.list, CraftingItemList.ALL);
            this.getMonitor().addListener(this, null);
            this.setEstimatedTime(0L);
        }
        else {
            this.setMonitor(null);
            this.cpuName = "";
            this.setEstimatedTime(-1L);
        }
    }
    
    public void cancelCrafting() {
        if (this.getMonitor() != null) {
            this.getMonitor().cancel();
        }
        this.setEstimatedTime(-1L);
    }
    
    public void func_82847_b(final IContainerListener c) {
        super.func_82847_b(c);
        if (this.field_75149_d.isEmpty() && this.getMonitor() != null) {
            this.getMonitor().removeListener(this);
        }
    }
    
    public void func_75134_a(final EntityPlayer player) {
        super.func_75134_a(player);
        if (this.getMonitor() != null) {
            this.getMonitor().removeListener(this);
        }
    }
    
    @Override
    public void func_75142_b() {
        if (Platform.isServer() && this.getMonitor() != null && !this.list.isEmpty()) {
            try {
                if (this.getEstimatedTime() >= 0L) {
                    final long elapsedTime = this.getMonitor().getElapsedTime();
                    final double remainingItems = (double)this.getMonitor().getRemainingItemCount();
                    final double startItems = (double)this.getMonitor().getStartItemCount();
                    final long eta = (long)(elapsedTime / Math.max(1.0, startItems - remainingItems) * remainingItems);
                    this.setEstimatedTime(eta);
                }
                final PacketMEInventoryUpdate a = new PacketMEInventoryUpdate((byte)0);
                final PacketMEInventoryUpdate b = new PacketMEInventoryUpdate((byte)1);
                final PacketMEInventoryUpdate c = new PacketMEInventoryUpdate((byte)2);
                for (final IAEItemStack out : this.list) {
                    a.appendItem(this.getMonitor().getItemStack(out, CraftingItemList.STORAGE));
                    b.appendItem(this.getMonitor().getItemStack(out, CraftingItemList.ACTIVE));
                    c.appendItem(this.getMonitor().getItemStack(out, CraftingItemList.PENDING));
                }
                this.list.resetStatus();
                for (final Object g : this.field_75149_d) {
                    if (g instanceof EntityPlayer) {
                        if (!a.isEmpty()) {
                            NetworkHandler.instance().sendTo(a, (EntityPlayerMP)g);
                        }
                        if (!b.isEmpty()) {
                            NetworkHandler.instance().sendTo(b, (EntityPlayerMP)g);
                        }
                        if (c.isEmpty()) {
                            continue;
                        }
                        NetworkHandler.instance().sendTo(c, (EntityPlayerMP)g);
                    }
                }
            }
            catch (final IOException ex) {}
        }
        super.func_75142_b();
    }
    
    @Override
    public boolean isValid(final Object verificationToken) {
        return true;
    }
    
    @Override
    public void postChange(final IBaseMonitor<IAEItemStack> monitor, final Iterable<IAEItemStack> change, final IActionSource actionSource) {
        for (IAEItemStack is : change) {
            is = is.copy();
            is.setStackSize(1L);
            this.list.add(is);
        }
    }
    
    @Override
    public void onListUpdate() {
    }
    
    @Override
    public String getCustomInventoryName() {
        return this.cpuName;
    }
    
    @Override
    public boolean hasCustomInventoryName() {
        return this.cpuName != null && this.cpuName.length() > 0;
    }
    
    public long getEstimatedTime() {
        return this.eta;
    }
    
    private void setEstimatedTime(final long eta) {
        this.eta = eta;
    }
    
    CraftingCPUCluster getMonitor() {
        return this.monitor;
    }
    
    private void setMonitor(final CraftingCPUCluster monitor) {
        this.monitor = monitor;
    }
    
    IGrid getNetwork() {
        return this.network;
    }
    
    private void setNetwork(final IGrid network) {
        this.network = network;
    }
}
