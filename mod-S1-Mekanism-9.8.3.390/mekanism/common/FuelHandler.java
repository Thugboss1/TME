// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common;

import mekanism.common.integration.redstoneflux.RFIntegration;
import buildcraft.api.mj.MjAPI;
import java.util.HashMap;
import mekanism.common.util.MekanismUtils;
import net.minecraftforge.fml.common.ModAPIManager;
import buildcraft.api.fuels.IFuel;
import net.minecraftforge.fluids.FluidStack;
import buildcraft.api.fuels.BuildcraftFuelRegistry;
import mekanism.api.gas.Gas;
import java.util.Map;

public class FuelHandler
{
    public static Map<String, FuelGas> fuels;
    
    public static void addGas(final Gas gas, final int burnTicks, final double energyPerMilliBucket) {
        FuelHandler.fuels.put(gas.getName(), new FuelGas(burnTicks, energyPerMilliBucket));
    }
    
    public static FuelGas getFuel(final Gas gas) {
        if (FuelHandler.fuels.containsKey(gas.getName())) {
            return FuelHandler.fuels.get(gas.getName());
        }
        if (BCPresent() && gas.hasFluid() && BuildcraftFuelRegistry.fuel != null) {
            final IFuel bcFuel = BuildcraftFuelRegistry.fuel.getFuel(new FluidStack(gas.getFluid(), 1));
            if (bcFuel != null) {
                final FuelGas fuel = new FuelGas(bcFuel);
                FuelHandler.fuels.put(gas.getName(), fuel);
                return fuel;
            }
        }
        return null;
    }
    
    public static boolean BCPresent() {
        return ModAPIManager.INSTANCE.hasAPI("BuildCraftAPI|fuels") && MekanismUtils.classExists("buildcraft.api.fuels.BuildcraftFuelRegistry") && MekanismUtils.classExists("buildcraft.api.fuels.IFuel");
    }
    
    static {
        FuelHandler.fuels = new HashMap<String, FuelGas>();
    }
    
    public static class FuelGas
    {
        public int burnTicks;
        public double energyPerTick;
        
        public FuelGas(final int duration, final double energyDensity) {
            this.burnTicks = duration;
            this.energyPerTick = energyDensity / duration;
        }
        
        public FuelGas(final IFuel bcFuel) {
            this.burnTicks = bcFuel.getTotalBurningTime() / 1000;
            this.energyPerTick = RFIntegration.fromRF(bcFuel.getPowerPerCycle() / (double)MjAPI.MJ * 20.0);
        }
    }
}
