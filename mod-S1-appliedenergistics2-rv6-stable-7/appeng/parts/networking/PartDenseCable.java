// 
// Decompiled by Procyon v0.6.0
// 

package appeng.parts.networking;

import appeng.api.networking.events.MENetworkPowerStatusChange;
import appeng.api.networking.events.MENetworkEventSubscribe;
import appeng.api.networking.events.MENetworkChannelsChanged;
import appeng.api.util.AECableType;
import net.minecraft.tileentity.TileEntity;
import appeng.api.networking.IGridHost;
import java.util.Iterator;
import appeng.api.networking.IGridNode;
import appeng.api.util.AEPartLocation;
import appeng.util.Platform;
import appeng.api.parts.IPartCollisionHelper;
import appeng.api.parts.BusSupport;
import appeng.api.networking.GridFlags;
import net.minecraft.item.ItemStack;

public abstract class PartDenseCable extends PartCable
{
    public PartDenseCable(final ItemStack is) {
        super(is);
        this.getProxy().setFlags(GridFlags.DENSE_CAPACITY, GridFlags.PREFERRED);
    }
    
    @Override
    public BusSupport supportsBuses() {
        return BusSupport.DENSE_CABLE;
    }
    
    @Override
    public void getBoxes(final IPartCollisionHelper bch) {
        final boolean noLadder = !bch.isBBCollision();
        final double min = noLadder ? 3.0 : 4.9;
        final double max = noLadder ? 13.0 : 11.1;
        bch.addBox(min, min, min, max, max, max);
        if (Platform.isServer()) {
            final IGridNode n = this.getGridNode();
            if (n != null) {
                this.setConnections(n.getConnectedSides());
            }
            else {
                this.getConnections().clear();
            }
        }
        for (final AEPartLocation of : this.getConnections()) {
            if (this.isDense(of)) {
                switch (of) {
                    case DOWN: {
                        bch.addBox(min, 0.0, min, max, min, max);
                        continue;
                    }
                    case EAST: {
                        bch.addBox(max, min, min, 16.0, max, max);
                        continue;
                    }
                    case NORTH: {
                        bch.addBox(min, min, 0.0, max, max, min);
                        continue;
                    }
                    case SOUTH: {
                        bch.addBox(min, min, max, max, max, 16.0);
                        continue;
                    }
                    case UP: {
                        bch.addBox(min, max, min, max, 16.0, max);
                        continue;
                    }
                    case WEST: {
                        bch.addBox(0.0, min, min, min, max, max);
                        continue;
                    }
                    default: {
                        continue;
                    }
                }
            }
            else {
                switch (of) {
                    case DOWN: {
                        bch.addBox(5.0, 0.0, 5.0, 11.0, 5.0, 11.0);
                        continue;
                    }
                    case EAST: {
                        bch.addBox(11.0, 5.0, 5.0, 16.0, 11.0, 11.0);
                        continue;
                    }
                    case NORTH: {
                        bch.addBox(5.0, 5.0, 0.0, 11.0, 11.0, 5.0);
                        continue;
                    }
                    case SOUTH: {
                        bch.addBox(5.0, 5.0, 11.0, 11.0, 11.0, 16.0);
                        continue;
                    }
                    case UP: {
                        bch.addBox(5.0, 11.0, 5.0, 11.0, 16.0, 11.0);
                        continue;
                    }
                    case WEST: {
                        bch.addBox(0.0, 5.0, 5.0, 5.0, 11.0, 11.0);
                        continue;
                    }
                }
            }
        }
    }
    
    private boolean isDense(final AEPartLocation of) {
        final TileEntity te = this.getTile().func_145831_w().func_175625_s(this.getTile().func_174877_v().func_177972_a(of.getFacing()));
        if (te instanceof IGridHost) {
            final AECableType t = ((IGridHost)te).getCableConnectionType(of.getOpposite());
            return t.isDense();
        }
        return false;
    }
    
    @MENetworkEventSubscribe
    public void channelUpdated(final MENetworkChannelsChanged c) {
        this.getHost().markForUpdate();
    }
    
    @MENetworkEventSubscribe
    public void powerRender(final MENetworkPowerStatusChange c) {
        this.getHost().markForUpdate();
    }
}
