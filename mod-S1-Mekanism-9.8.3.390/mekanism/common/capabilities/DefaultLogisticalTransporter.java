// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.capabilities;

import mekanism.api.transmitters.DynamicNetwork;
import mekanism.api.transmitters.IGridTransmitter;
import mekanism.api.transmitters.TransmissionType;
import java.util.Collection;
import net.minecraft.world.World;
import mekanism.common.transmitters.grid.InventoryNetwork;
import net.minecraft.util.EnumFacing;
import net.minecraft.tileentity.TileEntity;
import mekanism.common.content.transporter.TransporterStack;
import mekanism.common.tile.TileEntityLogisticalSorter;
import mekanism.api.EnumColor;
import mekanism.common.content.transporter.TransitRequest;
import mekanism.api.Coord4D;
import java.util.concurrent.Callable;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.common.capabilities.CapabilityManager;
import mekanism.common.base.ILogisticalTransporter;

public class DefaultLogisticalTransporter implements ILogisticalTransporter
{
    public static void register() {
        CapabilityManager.INSTANCE.register((Class)ILogisticalTransporter.class, (Capability.IStorage)new DefaultStorageHelper.NullStorage(), (Callable)DefaultLogisticalTransporter::new);
    }
    
    @Override
    public TransitRequest.TransitResponse insert(final Coord4D original, final TransitRequest request, final EnumColor color, final boolean doEmit, final int min) {
        return TransitRequest.TransitResponse.EMPTY;
    }
    
    @Override
    public TransitRequest.TransitResponse insertRR(final TileEntityLogisticalSorter outputter, final TransitRequest request, final EnumColor color, final boolean doEmit, final int min) {
        return TransitRequest.TransitResponse.EMPTY;
    }
    
    @Override
    public void entityEntering(final TransporterStack stack, final int progress) {
    }
    
    @Override
    public EnumColor getColor() {
        return null;
    }
    
    @Override
    public void setColor(final EnumColor c) {
    }
    
    @Override
    public boolean canEmitTo(final TileEntity tileEntity, final EnumFacing side) {
        return false;
    }
    
    @Override
    public boolean canReceiveFrom(final TileEntity tileEntity, final EnumFacing side) {
        return false;
    }
    
    @Override
    public double getCost() {
        return 0.0;
    }
    
    @Override
    public boolean canConnectMutual(final EnumFacing side) {
        return false;
    }
    
    @Override
    public boolean canConnect(final EnumFacing side) {
        return false;
    }
    
    @Override
    public boolean hasTransmitterNetwork() {
        return false;
    }
    
    @Override
    public InventoryNetwork getTransmitterNetwork() {
        return null;
    }
    
    @Override
    public void setTransmitterNetwork(final InventoryNetwork network) {
    }
    
    @Override
    public int getTransmitterNetworkSize() {
        return 0;
    }
    
    @Override
    public int getTransmitterNetworkAcceptorSize() {
        return 0;
    }
    
    @Override
    public String getTransmitterNetworkNeeded() {
        return null;
    }
    
    @Override
    public String getTransmitterNetworkFlow() {
        return null;
    }
    
    @Override
    public String getTransmitterNetworkBuffer() {
        return null;
    }
    
    @Override
    public double getTransmitterNetworkCapacity() {
        return 0.0;
    }
    
    @Override
    public int getCapacity() {
        return 0;
    }
    
    @Override
    public World world() {
        return null;
    }
    
    @Override
    public Coord4D coord() {
        return null;
    }
    
    @Override
    public Coord4D getAdjacentConnectableTransmitterCoord(final EnumFacing side) {
        return null;
    }
    
    @Override
    public TileEntity getAcceptor(final EnumFacing side) {
        return null;
    }
    
    @Override
    public boolean isValid() {
        return false;
    }
    
    @Override
    public boolean isOrphan() {
        return false;
    }
    
    @Override
    public void setOrphan(final boolean orphaned) {
    }
    
    @Override
    public InventoryNetwork createEmptyNetwork() {
        return null;
    }
    
    @Override
    public InventoryNetwork mergeNetworks(final Collection<InventoryNetwork> toMerge) {
        return null;
    }
    
    @Override
    public InventoryNetwork getExternalNetwork(final Coord4D from) {
        return null;
    }
    
    @Override
    public void takeShare() {
    }
    
    @Override
    public void updateShare() {
    }
    
    @Override
    public Void getBuffer() {
        return null;
    }
    
    @Override
    public void setRequestsUpdate() {
    }
    
    @Override
    public TransmissionType getTransmissionType() {
        return null;
    }
    
    @Override
    public boolean isCompatibleWith(final IGridTransmitter<TileEntity, InventoryNetwork, Void> other) {
        return false;
    }
}
