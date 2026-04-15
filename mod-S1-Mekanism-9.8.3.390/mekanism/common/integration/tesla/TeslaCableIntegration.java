// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.integration.tesla;

import net.minecraft.util.EnumFacing;
import mekanism.common.tile.transmitter.TileEntityUniversalCable;
import net.minecraftforge.fml.common.Optional;
import net.darkhax.tesla.api.ITeslaConsumer;

@Optional.Interface(iface = "net.darkhax.tesla.api.ITeslaConsumer", modid = "tesla")
public class TeslaCableIntegration implements ITeslaConsumer
{
    public TileEntityUniversalCable tileEntity;
    public EnumFacing side;
    
    public TeslaCableIntegration(final TileEntityUniversalCable tile, final EnumFacing facing) {
        this.tileEntity = tile;
        this.side = facing;
    }
    
    @Optional.Method(modid = "tesla")
    public long givePower(final long power, final boolean simulate) {
        return TeslaIntegration.toTesla(this.tileEntity.acceptEnergy(this.side, TeslaIntegration.fromTesla(power), simulate));
    }
}
