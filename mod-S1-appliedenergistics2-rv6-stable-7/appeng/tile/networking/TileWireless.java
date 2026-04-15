// 
// Decompiled by Procyon v0.6.0
// 

package appeng.tile.networking;

import appeng.api.networking.IGrid;
import appeng.util.Platform;
import appeng.core.AEConfig;
import net.minecraft.item.ItemStack;
import appeng.util.inv.InvOperation;
import net.minecraftforge.items.IItemHandler;
import net.minecraft.tileentity.TileEntity;
import appeng.api.util.DimensionalCoord;
import appeng.api.util.AECableType;
import appeng.api.util.AEPartLocation;
import appeng.me.GridAccessException;
import java.io.IOException;
import io.netty.buffer.ByteBuf;
import appeng.api.networking.events.MENetworkPowerStatusChange;
import appeng.api.networking.events.MENetworkEventSubscribe;
import appeng.api.networking.events.MENetworkChannelsChanged;
import java.util.EnumSet;
import net.minecraft.util.EnumFacing;
import appeng.api.networking.GridFlags;
import appeng.util.inv.filter.IAEItemFilter;
import appeng.util.inv.filter.AEItemDefinitionFilter;
import appeng.api.AEApi;
import appeng.util.inv.IAEAppEngInventory;
import appeng.tile.inventory.AppEngInternalInventory;
import appeng.api.implementations.IPowerChannelState;
import appeng.api.implementations.tiles.IWirelessAccessPoint;
import appeng.tile.grid.AENetworkInvTile;

public class TileWireless extends AENetworkInvTile implements IWirelessAccessPoint, IPowerChannelState
{
    public static final int POWERED_FLAG = 1;
    public static final int CHANNEL_FLAG = 2;
    private final AppEngInternalInventory inv;
    private int clientFlags;
    
    public TileWireless() {
        this.inv = new AppEngInternalInventory(this, 1);
        this.clientFlags = 0;
        this.inv.setFilter(new AEItemDefinitionFilter(AEApi.instance().definitions().materials().wirelessBooster()));
        this.getProxy().setFlags(GridFlags.REQUIRE_CHANNEL);
        this.getProxy().setValidSides(EnumSet.noneOf(EnumFacing.class));
    }
    
    @Override
    public void setOrientation(final EnumFacing inForward, final EnumFacing inUp) {
        super.setOrientation(inForward, inUp);
        this.getProxy().setValidSides(EnumSet.of(this.getForward().func_176734_d()));
    }
    
    @MENetworkEventSubscribe
    public void chanRender(final MENetworkChannelsChanged c) {
        this.markForUpdate();
    }
    
    @MENetworkEventSubscribe
    public void powerRender(final MENetworkPowerStatusChange c) {
        this.markForUpdate();
    }
    
    @Override
    protected boolean readFromStream(final ByteBuf data) throws IOException {
        final boolean c = super.readFromStream(data);
        final int old = this.getClientFlags();
        this.setClientFlags(data.readByte());
        return old != this.getClientFlags() || c;
    }
    
    @Override
    protected void writeToStream(final ByteBuf data) throws IOException {
        super.writeToStream(data);
        this.setClientFlags(0);
        try {
            if (this.getProxy().getEnergy().isNetworkPowered()) {
                this.setClientFlags(this.getClientFlags() | 0x1);
            }
            if (this.getProxy().getNode().meetsChannelRequirements()) {
                this.setClientFlags(this.getClientFlags() | 0x2);
            }
        }
        catch (final GridAccessException ex) {}
        data.writeByte((int)(byte)this.getClientFlags());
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
    }
    
    @Override
    public void onReady() {
        this.updatePower();
        super.onReady();
    }
    
    private void updatePower() {
        this.getProxy().setIdlePowerUsage(AEConfig.instance().wireless_getPowerDrain(this.getBoosters()));
    }
    
    private int getBoosters() {
        final ItemStack boosters = this.inv.getStackInSlot(0);
        return (boosters == null) ? 0 : boosters.func_190916_E();
    }
    
    @Override
    public void saveChanges() {
        this.updatePower();
        super.saveChanges();
    }
    
    @Override
    public double getRange() {
        return AEConfig.instance().wireless_getMaxRange(this.getBoosters());
    }
    
    @Override
    public boolean isActive() {
        if (Platform.isClient()) {
            return this.isPowered() && 0x2 == (this.getClientFlags() & 0x2);
        }
        return this.getProxy().isActive();
    }
    
    @Override
    public IGrid getGrid() {
        try {
            return this.getProxy().getGrid();
        }
        catch (final GridAccessException e) {
            return null;
        }
    }
    
    @Override
    public boolean isPowered() {
        return 0x1 == (this.getClientFlags() & 0x1);
    }
    
    public int getClientFlags() {
        return this.clientFlags;
    }
    
    private void setClientFlags(final int clientFlags) {
        this.clientFlags = clientFlags;
    }
}
