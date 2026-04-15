// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.transmitters.grid;

import java.util.Set;
import mekanism.api.transmitters.IGridTransmitter;
import net.minecraftforge.fml.common.FMLCommonHandler;
import mekanism.common.content.transporter.TransporterManager;
import net.minecraft.world.IBlockAccess;
import net.minecraft.util.EnumFacing;
import java.util.EnumSet;
import mekanism.api.Coord4D;
import java.util.ArrayList;
import java.util.List;
import mekanism.common.content.transporter.TransporterStack;
import mekanism.common.content.transporter.TransitRequest;
import java.util.Iterator;
import java.util.Collection;
import net.minecraft.tileentity.TileEntity;
import mekanism.api.transmitters.DynamicNetwork;

public class InventoryNetwork extends DynamicNetwork<TileEntity, InventoryNetwork, Void>
{
    public InventoryNetwork() {
    }
    
    public InventoryNetwork(final Collection<InventoryNetwork> networks) {
        for (final InventoryNetwork net : networks) {
            if (net != null) {
                ((DynamicNetwork<ACCEPTOR, InventoryNetwork, BUFFER>)this).adoptTransmittersAndAcceptorsFrom(net);
                net.deregister();
            }
        }
        this.register();
    }
    
    public List<AcceptorData> calculateAcceptors(final TransitRequest request, final TransporterStack stack) {
        final List<AcceptorData> toReturn = new ArrayList<AcceptorData>();
        for (final Coord4D coord : this.possibleAcceptors) {
            if (coord != null) {
                if (coord.equals(stack.homeLocation)) {
                    continue;
                }
                final EnumSet<EnumFacing> sides = this.acceptorDirections.get(coord);
                if (sides == null) {
                    continue;
                }
                if (sides.isEmpty()) {
                    continue;
                }
                final TileEntity acceptor = coord.getTileEntity((IBlockAccess)this.getWorld());
                if (acceptor == null) {
                    continue;
                }
                AcceptorData data = null;
                for (final EnumFacing side : sides) {
                    final EnumFacing opposite = side.func_176734_d();
                    final TransitRequest.TransitResponse response = TransporterManager.getPredictedInsert(acceptor, stack.color, request, opposite);
                    if (!response.isEmpty()) {
                        if (data == null) {
                            toReturn.add(data = new AcceptorData(coord, response, opposite));
                        }
                        else {
                            data.sides.add(opposite);
                        }
                    }
                }
            }
        }
        return toReturn;
    }
    
    @Override
    public void onUpdate() {
        super.onUpdate();
        if (FMLCommonHandler.instance().getEffectiveSide().isServer()) {}
    }
    
    @Override
    public void absorbBuffer(final IGridTransmitter<TileEntity, InventoryNetwork, Void> transmitter) {
    }
    
    @Override
    public void clampBuffer() {
    }
    
    @Override
    public void updateCapacity() {
    }
    
    @Override
    public String toString() {
        return "[InventoryNetwork] " + this.transmitters.size() + " transmitters, " + this.possibleAcceptors.size() + " acceptors.";
    }
    
    @Override
    public String getNeededInfo() {
        return null;
    }
    
    @Override
    public String getStoredInfo() {
        return null;
    }
    
    @Override
    public String getFlowInfo() {
        return null;
    }
    
    public static class AcceptorData
    {
        private Coord4D location;
        private TransitRequest.TransitResponse response;
        private Set<EnumFacing> sides;
        
        public AcceptorData(final Coord4D coord, final TransitRequest.TransitResponse ret, final EnumFacing side) {
            this.location = coord;
            this.response = ret;
            this.sides = EnumSet.of(side);
        }
        
        public TransitRequest.TransitResponse getResponse() {
            return this.response;
        }
        
        public Coord4D getLocation() {
            return this.location;
        }
        
        public Set<EnumFacing> getSides() {
            return this.sides;
        }
    }
}
