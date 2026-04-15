// 
// Decompiled by Procyon v0.6.0
// 

package appeng.tile.misc;

import appeng.util.Platform;
import appeng.me.GridAccessException;
import java.io.IOException;
import io.netty.buffer.ByteBuf;
import appeng.api.util.AECableType;
import appeng.api.util.AEPartLocation;
import appeng.api.networking.events.MENetworkEventSubscribe;
import appeng.api.networking.events.MENetworkPowerStatusChange;
import appeng.api.networking.GridFlags;
import java.util.EnumSet;
import net.minecraft.util.EnumFacing;
import appeng.api.implementations.tiles.ICrystalGrowthAccelerator;
import appeng.api.implementations.IPowerChannelState;
import appeng.tile.grid.AENetworkTile;

public class TileQuartzGrowthAccelerator extends AENetworkTile implements IPowerChannelState, ICrystalGrowthAccelerator
{
    private boolean hasPower;
    
    public TileQuartzGrowthAccelerator() {
        this.hasPower = false;
        this.getProxy().setValidSides(EnumSet.noneOf(EnumFacing.class));
        this.getProxy().setFlags(new GridFlags[0]);
        this.getProxy().setIdlePowerUsage(8.0);
    }
    
    @MENetworkEventSubscribe
    public void onPower(final MENetworkPowerStatusChange ch) {
        this.markForUpdate();
    }
    
    @Override
    public AECableType getCableConnectionType(final AEPartLocation dir) {
        return AECableType.COVERED;
    }
    
    public boolean readFromStream(final ByteBuf data) throws IOException {
        final boolean c = super.readFromStream(data);
        final boolean hadPower = this.isPowered();
        this.setPowered(data.readBoolean());
        return this.isPowered() != hadPower || c;
    }
    
    public void writeToStream(final ByteBuf data) throws IOException {
        super.writeToStream(data);
        try {
            data.writeBoolean(this.getProxy().getEnergy().isNetworkPowered());
        }
        catch (final GridAccessException e) {
            data.writeBoolean(false);
        }
    }
    
    @Override
    public void setOrientation(final EnumFacing inForward, final EnumFacing inUp) {
        super.setOrientation(inForward, inUp);
        this.getProxy().setValidSides(EnumSet.of(this.getUp(), this.getUp().func_176734_d()));
    }
    
    @Override
    public boolean isPowered() {
        if (Platform.isServer()) {
            try {
                return this.getProxy().getEnergy().isNetworkPowered();
            }
            catch (final GridAccessException e) {
                return false;
            }
        }
        return this.hasPower;
    }
    
    @Override
    public boolean isActive() {
        return this.isPowered();
    }
    
    private void setPowered(final boolean hasPower) {
        this.hasPower = hasPower;
    }
}
