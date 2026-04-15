// 
// Decompiled by Procyon v0.6.0
// 

package appeng.container.implementations;

import net.minecraft.item.ItemStack;
import appeng.api.networking.IGridBlock;
import appeng.api.storage.data.IItemList;
import java.util.Iterator;
import java.io.IOException;
import appeng.core.sync.AppEngPacket;
import net.minecraft.entity.player.EntityPlayerMP;
import appeng.core.sync.network.NetworkHandler;
import net.minecraft.entity.player.EntityPlayer;
import appeng.api.storage.data.IAEItemStack;
import appeng.util.item.AEItemStack;
import appeng.api.AEApi;
import appeng.api.storage.channels.IItemStorageChannel;
import appeng.core.sync.packets.PacketMEInventoryUpdate;
import appeng.api.networking.IGridCache;
import appeng.api.networking.energy.IEnergyGrid;
import appeng.api.networking.IGridNode;
import appeng.api.networking.IGridHost;
import appeng.util.Platform;
import appeng.api.util.AEPartLocation;
import appeng.api.parts.IPart;
import net.minecraft.tileentity.TileEntity;
import appeng.api.implementations.guiobjects.INetworkTool;
import net.minecraft.entity.player.InventoryPlayer;
import appeng.api.networking.IGrid;
import appeng.container.guisync.GuiSync;
import appeng.container.AEBaseContainer;

public class ContainerNetworkStatus extends AEBaseContainer
{
    @GuiSync(0)
    public long avgAddition;
    @GuiSync(1)
    public long powerUsage;
    @GuiSync(2)
    public long currentPower;
    @GuiSync(3)
    public long maxPower;
    private IGrid network;
    private int delay;
    
    public ContainerNetworkStatus(final InventoryPlayer ip, final INetworkTool te) {
        super(ip, null, null);
        this.delay = 40;
        final IGridHost host = te.getGridHost();
        if (host != null) {
            this.findNode(host, AEPartLocation.INTERNAL);
            for (final AEPartLocation d : AEPartLocation.SIDE_LOCATIONS) {
                this.findNode(host, d);
            }
        }
        if (this.network == null && Platform.isServer()) {
            this.setValidContainer(false);
        }
    }
    
    private void findNode(final IGridHost host, final AEPartLocation d) {
        if (this.network == null) {
            final IGridNode node = host.getGridNode(d);
            if (node != null) {
                this.network = node.getGrid();
            }
        }
    }
    
    @Override
    public void func_75142_b() {
        ++this.delay;
        if (Platform.isServer() && this.delay > 15 && this.network != null) {
            this.delay = 0;
            final IEnergyGrid eg = this.network.getCache(IEnergyGrid.class);
            if (eg != null) {
                this.setAverageAddition((long)(100.0 * eg.getAvgPowerInjection()));
                this.setPowerUsage((long)(100.0 * eg.getAvgPowerUsage()));
                this.setCurrentPower((long)(100.0 * eg.getStoredPower()));
                this.setMaxPower((long)(100.0 * eg.getMaxStoredPower()));
            }
            try {
                final PacketMEInventoryUpdate piu = new PacketMEInventoryUpdate();
                for (final Class<? extends IGridHost> machineClass : this.network.getMachinesClasses()) {
                    final IItemList<IAEItemStack> list = AEApi.instance().storage().getStorageChannel(IItemStorageChannel.class).createList();
                    for (final IGridNode machine : this.network.getMachines(machineClass)) {
                        final IGridBlock blk = machine.getGridBlock();
                        final ItemStack is = blk.getMachineRepresentation();
                        if (!is.func_190926_b()) {
                            final IAEItemStack ais = AEItemStack.fromItemStack(is);
                            ais.setStackSize(1L);
                            ais.setCountRequestable((long)(blk.getIdlePowerUsage() * 100.0));
                            list.add(ais);
                        }
                    }
                    for (final IAEItemStack ais2 : list) {
                        piu.appendItem(ais2);
                    }
                }
                for (final Object c : this.field_75149_d) {
                    if (c instanceof EntityPlayer) {
                        NetworkHandler.instance().sendTo(piu, (EntityPlayerMP)c);
                    }
                }
            }
            catch (final IOException ex) {}
        }
        super.func_75142_b();
    }
    
    public long getCurrentPower() {
        return this.currentPower;
    }
    
    private void setCurrentPower(final long currentPower) {
        this.currentPower = currentPower;
    }
    
    public long getMaxPower() {
        return this.maxPower;
    }
    
    private void setMaxPower(final long maxPower) {
        this.maxPower = maxPower;
    }
    
    public long getAverageAddition() {
        return this.avgAddition;
    }
    
    private void setAverageAddition(final long avgAddition) {
        this.avgAddition = avgAddition;
    }
    
    public long getPowerUsage() {
        return this.powerUsage;
    }
    
    private void setPowerUsage(final long powerUsage) {
        this.powerUsage = powerUsage;
    }
}
