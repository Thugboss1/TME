// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermaldynamics.duct.fluid;

import cofh.thermaldynamics.block.BlockDuct;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import cofh.core.network.PacketBase;
import cofh.thermaldynamics.duct.Duct;
import cofh.thermaldynamics.duct.tiles.TileGrid;

public class DuctUnitFluidOmni extends DuctUnitFluid
{
    byte fluidMask;
    
    public DuctUnitFluidOmni(final TileGrid parent, final Duct duct) {
        super(parent, duct);
    }
    
    @Override
    public void writeToTilePacket(final PacketBase payload) {
        super.writeToTilePacket(payload);
        byte fluidMask = 0;
        for (int i = 0; i < ((DuctUnitFluid[])this.ductCache).length; ++i) {
            if (((DuctUnitFluid[])this.ductCache)[i] != null) {
                fluidMask |= (byte)(1 << i);
            }
        }
        payload.addByte(fluidMask);
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void handleTilePacket(final PacketBase payload) {
        super.handleTilePacket(payload);
        this.fluidMask = payload.getByte();
    }
    
    @Override
    public int[] getRenderFluidConnections() {
        final int[] renderFluidConnections = super.getRenderFluidConnections();
        for (int i = 0; i < 6; ++i) {
            if ((this.fluidMask & 1 << i) == 0x0) {
                renderFluidConnections[i] = BlockDuct.ConnectionType.STRUCTURE_CONNECTION.ordinal();
            }
        }
        return renderFluidConnections;
    }
}
