// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.integration.tesla;

import mekanism.common.config.MekanismConfig;
import net.minecraft.util.EnumFacing;
import mekanism.common.base.IEnergyWrapper;
import net.minecraftforge.fml.common.Optional;
import net.darkhax.tesla.api.ITeslaProducer;
import net.darkhax.tesla.api.ITeslaConsumer;
import net.darkhax.tesla.api.ITeslaHolder;

@Optional.InterfaceList({ @Optional.Interface(iface = "net.darkhax.tesla.api.ITeslaConsumer", modid = "tesla"), @Optional.Interface(iface = "net.darkhax.tesla.api.ITeslaProducer", modid = "tesla"), @Optional.Interface(iface = "net.darkhax.tesla.api.ITeslaHolder", modid = "tesla") })
public class TeslaIntegration implements ITeslaHolder, ITeslaConsumer, ITeslaProducer
{
    public IEnergyWrapper tileEntity;
    public EnumFacing side;
    
    public TeslaIntegration(final IEnergyWrapper tile, final EnumFacing facing) {
        this.tileEntity = tile;
        this.side = facing;
    }
    
    public static long toTesla(final double joules) {
        return Math.round(joules * MekanismConfig.current().general.TO_TESLA.val());
    }
    
    public static double toTeslaAsDouble(final double joules) {
        return joules * MekanismConfig.current().general.TO_TESLA.val();
    }
    
    public static double fromTesla(final long tesla) {
        return tesla * MekanismConfig.current().general.FROM_TESLA.val();
    }
    
    public static double fromTesla(final double tesla) {
        return tesla * MekanismConfig.current().general.FROM_TESLA.val();
    }
    
    @Optional.Method(modid = "tesla")
    public long getStoredPower() {
        return toTesla(this.tileEntity.getEnergy());
    }
    
    @Optional.Method(modid = "tesla")
    public long getCapacity() {
        return toTesla(this.tileEntity.getMaxEnergy());
    }
    
    @Optional.Method(modid = "tesla")
    public long takePower(final long power, final boolean simulate) {
        return toTesla(this.tileEntity.pullEnergy(this.side, fromTesla(power), simulate));
    }
    
    @Optional.Method(modid = "tesla")
    public long givePower(final long power, final boolean simulate) {
        return toTesla(this.tileEntity.acceptEnergy(this.side, fromTesla(power), simulate));
    }
}
