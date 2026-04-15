// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.api.energy;

import java.util.HashSet;
import blusunrize.immersiveengineering.api.ApiUtils;
import java.util.Map;
import net.minecraftforge.fluids.Fluid;
import java.util.Set;
import java.util.HashMap;

public class DieselHandler
{
    static final HashMap<String, Integer> dieselGenBurnTime;
    static final Set<Fluid> drillFuel;
    
    public static void registerFuel(final Fluid fuel, final int time) {
        if (fuel != null) {
            DieselHandler.dieselGenBurnTime.put(fuel.getName(), time);
        }
    }
    
    public static int getBurnTime(final Fluid fuel) {
        if (fuel != null) {
            final String s = fuel.getName();
            if (DieselHandler.dieselGenBurnTime.containsKey(s)) {
                return DieselHandler.dieselGenBurnTime.get(s);
            }
        }
        return 0;
    }
    
    public static boolean isValidFuel(final Fluid fuel) {
        return fuel != null && DieselHandler.dieselGenBurnTime.containsKey(fuel.getName());
    }
    
    public static HashMap<String, Integer> getFuelValues() {
        return DieselHandler.dieselGenBurnTime;
    }
    
    public static Map<String, Integer> getFuelValuesSorted(final boolean inverse) {
        return ApiUtils.sortMap(DieselHandler.dieselGenBurnTime, inverse);
    }
    
    public static void registerDrillFuel(final Fluid fuel) {
        if (fuel != null) {
            DieselHandler.drillFuel.add(fuel);
        }
    }
    
    public static boolean isValidDrillFuel(final Fluid fuel) {
        return fuel != null && DieselHandler.drillFuel.contains(fuel);
    }
    
    public static void removeFuel(final Fluid fuel) {
        if (fuel != null) {
            DieselHandler.dieselGenBurnTime.remove(fuel.getName());
        }
    }
    
    public static void removeDrillFuel(final Fluid fuel) {
        DieselHandler.drillFuel.remove(fuel);
    }
    
    static {
        dieselGenBurnTime = new HashMap<String, Integer>();
        drillFuel = new HashSet<Fluid>();
    }
}
