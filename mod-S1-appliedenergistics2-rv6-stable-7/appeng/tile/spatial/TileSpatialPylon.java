// 
// Decompiled by Procyon v0.6.0
// 

package appeng.tile.spatial;

import appeng.me.cluster.IAECluster;
import appeng.api.networking.events.MENetworkChannelsChanged;
import appeng.api.networking.events.MENetworkEventSubscribe;
import appeng.api.networking.events.MENetworkPowerStatusChange;
import java.io.IOException;
import io.netty.buffer.ByteBuf;
import appeng.me.GridAccessException;
import appeng.api.util.WorldCoord;
import appeng.me.helpers.IGridProxyable;
import appeng.me.helpers.AENetworkProxyMultiblock;
import appeng.me.helpers.AENetworkProxy;
import java.util.EnumSet;
import net.minecraft.util.EnumFacing;
import appeng.api.networking.GridFlags;
import appeng.me.cluster.implementations.SpatialPylonCluster;
import appeng.me.cluster.implementations.SpatialPylonCalculator;
import appeng.me.cluster.IAEMultiBlock;
import appeng.tile.grid.AENetworkTile;

public class TileSpatialPylon extends AENetworkTile implements IAEMultiBlock
{
    public static final int DISPLAY_END_MIN = 1;
    public static final int DISPLAY_END_MAX = 2;
    public static final int DISPLAY_MIDDLE = 3;
    public static final int DISPLAY_X = 4;
    public static final int DISPLAY_Y = 8;
    public static final int DISPLAY_Z = 12;
    public static final int MB_STATUS = 15;
    public static final int DISPLAY_ENABLED = 16;
    public static final int DISPLAY_POWERED_ENABLED = 32;
    public static final int NET_STATUS = 48;
    private final SpatialPylonCalculator calc;
    private int displayBits;
    private SpatialPylonCluster cluster;
    private boolean didHaveLight;
    
    public TileSpatialPylon() {
        this.calc = new SpatialPylonCalculator(this);
        this.displayBits = 0;
        this.didHaveLight = false;
        this.getProxy().setFlags(GridFlags.REQUIRE_CHANNEL, GridFlags.MULTIBLOCK);
        this.getProxy().setIdlePowerUsage(0.5);
        this.getProxy().setValidSides(EnumSet.noneOf(EnumFacing.class));
    }
    
    @Override
    protected AENetworkProxy createProxy() {
        return new AENetworkProxyMultiblock(this, "proxy", this.getItemFromTile(this), true);
    }
    
    @Override
    public void onChunkUnload() {
        this.disconnect(false);
        super.onChunkUnload();
    }
    
    @Override
    public void onReady() {
        super.onReady();
        this.neighborChanged();
    }
    
    @Override
    public void func_145843_s() {
        this.disconnect(false);
        super.func_145843_s();
    }
    
    public void neighborChanged() {
        this.calc.calculateMultiblock(this.field_145850_b, this.getLocation());
    }
    
    @Override
    public void disconnect(final boolean b) {
        if (this.cluster != null) {
            this.cluster.destroy();
            this.updateStatus(null);
        }
    }
    
    @Override
    public SpatialPylonCluster getCluster() {
        return this.cluster;
    }
    
    @Override
    public boolean isValid() {
        return true;
    }
    
    public void updateStatus(final SpatialPylonCluster c) {
        this.cluster = c;
        this.getProxy().setValidSides((c == null) ? EnumSet.noneOf(EnumFacing.class) : EnumSet.allOf(EnumFacing.class));
        this.recalculateDisplay();
    }
    
    public void recalculateDisplay() {
        final int oldBits = this.displayBits;
        this.displayBits = 0;
        if (this.cluster != null) {
            if (this.cluster.getMin().equals(this.getLocation())) {
                this.displayBits = 1;
            }
            else if (this.cluster.getMax().equals(this.getLocation())) {
                this.displayBits = 2;
            }
            else {
                this.displayBits = 3;
            }
            switch (this.cluster.getCurrentAxis()) {
                case X: {
                    this.displayBits |= 0x4;
                    break;
                }
                case Y: {
                    this.displayBits |= 0x8;
                    break;
                }
                case Z: {
                    this.displayBits |= 0xC;
                    break;
                }
                default: {
                    this.displayBits = 0;
                    break;
                }
            }
            try {
                if (this.getProxy().getEnergy().isNetworkPowered()) {
                    this.displayBits |= 0x20;
                }
                if (this.cluster.isValid() && this.getProxy().isActive()) {
                    this.displayBits |= 0x10;
                }
            }
            catch (final GridAccessException ex) {}
        }
        if (oldBits != this.displayBits) {
            this.markForUpdate();
        }
    }
    
    @Override
    public void markForUpdate() {
        super.markForUpdate();
        final boolean hasLight = this.getLightValue() > 0;
        if (hasLight != this.didHaveLight) {
            this.didHaveLight = hasLight;
            this.field_145850_b.func_175664_x(this.field_174879_c);
        }
    }
    
    @Override
    public boolean canBeRotated() {
        return false;
    }
    
    public int getLightValue() {
        if ((this.displayBits & 0x20) == 0x20) {
            return 8;
        }
        return 0;
    }
    
    @Override
    protected boolean readFromStream(final ByteBuf data) throws IOException {
        final boolean c = super.readFromStream(data);
        final int old = this.displayBits;
        this.displayBits = data.readByte();
        return old != this.displayBits || c;
    }
    
    @Override
    protected void writeToStream(final ByteBuf data) throws IOException {
        super.writeToStream(data);
        data.writeByte(this.displayBits);
    }
    
    @MENetworkEventSubscribe
    public void powerRender(final MENetworkPowerStatusChange c) {
        this.recalculateDisplay();
    }
    
    @MENetworkEventSubscribe
    public void activeRender(final MENetworkChannelsChanged c) {
        this.recalculateDisplay();
    }
    
    public int getDisplayBits() {
        return this.displayBits;
    }
}
