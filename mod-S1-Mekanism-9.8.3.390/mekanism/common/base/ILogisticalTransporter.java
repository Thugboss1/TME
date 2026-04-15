// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.base;

import net.minecraft.util.EnumFacing;
import mekanism.common.content.transporter.TransporterStack;
import mekanism.common.tile.TileEntityLogisticalSorter;
import mekanism.api.EnumColor;
import mekanism.common.content.transporter.TransitRequest;
import mekanism.api.Coord4D;
import mekanism.api.transmitters.IBlockableConnection;
import mekanism.common.transmitters.grid.InventoryNetwork;
import net.minecraft.tileentity.TileEntity;
import mekanism.api.transmitters.IGridTransmitter;

public interface ILogisticalTransporter extends IGridTransmitter<TileEntity, InventoryNetwork, Void>, IBlockableConnection
{
    TransitRequest.TransitResponse insert(final Coord4D p0, final TransitRequest p1, final EnumColor p2, final boolean p3, final int p4);
    
    TransitRequest.TransitResponse insertRR(final TileEntityLogisticalSorter p0, final TransitRequest p1, final EnumColor p2, final boolean p3, final int p4);
    
    void entityEntering(final TransporterStack p0, final int p1);
    
    EnumColor getColor();
    
    void setColor(final EnumColor p0);
    
    boolean canEmitTo(final TileEntity p0, final EnumFacing p1);
    
    boolean canReceiveFrom(final TileEntity p0, final EnumFacing p1);
    
    double getCost();
}
