// 
// Decompiled by Procyon v0.6.0
// 

package flaxbeard.immersivepetroleum.api.energy;

import net.minecraftforge.fluids.Fluid;
import java.util.HashMap;

public class FuelHandler
{
    static final HashMap<String, Integer> portableGenAmountTick;
    static final HashMap<String, Integer> portableGenPowerTick;
    static final HashMap<String, Integer> motorboatAmountTick;
    
    public static void registerPortableGeneratorFuel(final Fluid fuel, final int fluxPerTick, final int mbPerTick) {
        if (fuel != null) {
            FuelHandler.portableGenAmountTick.put(fuel.getName(), mbPerTick);
            FuelHandler.portableGenPowerTick.put(fuel.getName(), fluxPerTick);
        }
    }
    
    public static void registerMotorboatFuel(final Fluid fuel, final int mbPerTick) {
        if (fuel != null) {
            FuelHandler.motorboatAmountTick.put(fuel.getName(), mbPerTick);
        }
    }
    
    public static boolean isValidBoatFuel(final Fluid fuel) {
        return fuel != null && FuelHandler.motorboatAmountTick.containsKey(fuel.getName());
    }
    
    public static int getBoatFuelUsedPerTick(final Fluid fuel) {
        if (!isValidBoatFuel(fuel)) {
            return 0;
        }
        return FuelHandler.motorboatAmountTick.get(fuel.getName());
    }
    
    public static int getFuelUsedPerTick(final Fluid fuel) {
        if (!isValidFuel(fuel)) {
            return 0;
        }
        return FuelHandler.portableGenAmountTick.get(fuel.getName());
    }
    
    public static int getFluxGeneratedPerTick(final Fluid fuel) {
        if (!isValidFuel(fuel)) {
            return 0;
        }
        return FuelHandler.portableGenPowerTick.get(fuel.getName());
    }
    
    public static boolean isValidFuel(final Fluid fuel) {
        return fuel != null && FuelHandler.portableGenAmountTick.containsKey(fuel.getName());
    }
    
    public static HashMap<String, Integer> getFuelAmountsPerTick() {
        return FuelHandler.portableGenAmountTick;
    }
    
    public static HashMap<String, Integer> getFuelFluxesPerTick() {
        return FuelHandler.portableGenPowerTick;
    }
    
    static {
        portableGenAmountTick = new HashMap<String, Integer>();
        portableGenPowerTick = new HashMap<String, Integer>();
        motorboatAmountTick = new HashMap<String, Integer>();
    }
}
