// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.api.energy.wires.redstone;

import java.util.Arrays;
import blusunrize.immersiveengineering.api.energy.wires.IImmersiveConnectable;
import blusunrize.immersiveengineering.api.energy.wires.ImmersiveNetHandler;
import blusunrize.immersiveengineering.api.ApiUtils;
import net.minecraft.world.World;
import java.util.Set;
import java.util.HashSet;
import net.minecraft.util.math.BlockPos;
import java.util.Iterator;
import blusunrize.immersiveengineering.common.util.Utils;
import java.util.ArrayList;
import java.lang.ref.WeakReference;
import java.util.List;

public class RedstoneWireNetwork
{
    public byte[] channelValues;
    public List<WeakReference<IRedstoneConnector>> connectors;
    
    public RedstoneWireNetwork() {
        this.channelValues = new byte[16];
        this.connectors = new ArrayList<WeakReference<IRedstoneConnector>>();
    }
    
    public RedstoneWireNetwork add(final IRedstoneConnector connector) {
        this.connectors.add(new WeakReference<IRedstoneConnector>(connector));
        return this;
    }
    
    public void mergeNetwork(final RedstoneWireNetwork wireNetwork) {
        List<WeakReference<IRedstoneConnector>> conns = null;
        if (this.connectors.size() > 0) {
            conns = this.connectors;
        }
        else if (wireNetwork.connectors.size() > 0) {
            conns = wireNetwork.connectors;
        }
        if (conns == null) {
            return;
        }
        IRedstoneConnector start = null;
        for (final WeakReference<IRedstoneConnector> conn : conns) {
            if (conn.get() != null) {
                start = conn.get();
                break;
            }
        }
        if (start != null) {
            final BlockPos startPos = Utils.toCC(start);
            updateConnectors(startPos, start.getConnectorWorld(), this);
            this.updateValues();
        }
    }
    
    public void removeFromNetwork(final IRedstoneConnector removedConnector) {
        final Iterator<WeakReference<IRedstoneConnector>> iterator = this.connectors.iterator();
        final Set<RedstoneWireNetwork> knownNets = new HashSet<RedstoneWireNetwork>();
        while (iterator.hasNext()) {
            final WeakReference<IRedstoneConnector> conn = iterator.next();
            final IRedstoneConnector start = conn.get();
            if (start != null && !knownNets.contains(start.getNetwork())) {
                final RedstoneWireNetwork newNet = new RedstoneWireNetwork();
                updateConnectors(Utils.toCC(start), start.getConnectorWorld(), newNet);
                knownNets.add(newNet);
            }
        }
    }
    
    public static void updateConnectors(final BlockPos start, final World world, final RedstoneWireNetwork network) {
        final int dimension = world.field_73011_w.getDimension();
        final Set<BlockPos> open = new HashSet<BlockPos>();
        open.add(start);
        final Set<BlockPos> closed = new HashSet<BlockPos>();
        network.connectors.clear();
        while (!open.isEmpty()) {
            final Iterator<BlockPos> it = open.iterator();
            final BlockPos next = it.next();
            it.remove();
            final IImmersiveConnectable iic = ApiUtils.toIIC(next, world);
            closed.add(next);
            final Set<ImmersiveNetHandler.Connection> connsAtBlock = ImmersiveNetHandler.INSTANCE.getConnections(dimension, next);
            if (iic instanceof IRedstoneConnector) {
                ((IRedstoneConnector)iic).setNetwork(network);
                network.connectors.add(new WeakReference<IRedstoneConnector>((IRedstoneConnector)iic));
            }
            if (connsAtBlock != null && iic != null) {
                for (final ImmersiveNetHandler.Connection c : connsAtBlock) {
                    if (iic.allowEnergyToPass(c) && "REDSTONE".equals(c.cableType.getCategory()) && !closed.contains(c.end)) {
                        open.add(c.end);
                    }
                }
            }
        }
        network.channelValues = null;
        network.updateValues();
    }
    
    public void updateValues() {
        final byte[] oldValues = this.channelValues;
        this.channelValues = new byte[16];
        for (final WeakReference<IRedstoneConnector> connectorRef : this.connectors) {
            final IRedstoneConnector connector = connectorRef.get();
            if (connector != null) {
                connector.updateInput(this.channelValues);
            }
        }
        if (!Arrays.equals(oldValues, this.channelValues)) {
            for (final WeakReference<IRedstoneConnector> connectorRef : this.connectors) {
                final IRedstoneConnector connector = connectorRef.get();
                if (connector != null) {
                    connector.onChange();
                }
            }
        }
    }
    
    public int getPowerOutput(final int redstoneChannel) {
        return this.channelValues[redstoneChannel];
    }
    
    public byte[] getByteValues() {
        final byte[] values = new byte[16];
        for (int i = 0; i < values.length; ++i) {
            values[i] = (byte)(this.channelValues[i] * 16);
        }
        return values;
    }
}
