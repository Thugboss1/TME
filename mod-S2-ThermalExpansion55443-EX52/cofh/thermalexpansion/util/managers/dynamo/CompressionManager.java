// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalexpansion.util.managers.dynamo;

import net.minecraftforge.fluids.FluidRegistry;
import net.minecraftforge.fluids.FluidStack;
import java.util.Collection;
import com.google.common.collect.ImmutableSet;
import java.util.Set;
import it.unimi.dsi.fastutil.objects.Object2IntOpenHashMap;

public class CompressionManager
{
    private static Object2IntOpenHashMap<String> fuelMap;
    public static int DEFAULT_ENERGY;
    
    public static Set<String> getFuels() {
        return (Set<String>)ImmutableSet.copyOf((Collection)CompressionManager.fuelMap.keySet());
    }
    
    public static boolean isValidFuel(final FluidStack stack) {
        return stack != null && CompressionManager.fuelMap.containsKey((Object)stack.getFluid().getName());
    }
    
    public static int getFuelEnergy(final FluidStack stack) {
        return (stack == null) ? 0 : CompressionManager.fuelMap.getInt((Object)stack.getFluid().getName());
    }
    
    public static int getFuelEnergy100mB(final FluidStack stack) {
        return (stack == null) ? 0 : (CompressionManager.fuelMap.getInt((Object)stack.getFluid().getName()) / 10);
    }
    
    public static void refresh() {
    }
    
    public static boolean addFuel(final String fluidName, final int energy) {
        if (!FluidRegistry.isFluidRegistered(fluidName) || energy < 10000 || energy > 200000000) {
            return false;
        }
        if (CompressionManager.fuelMap.containsKey((Object)fluidName)) {
            return false;
        }
        CompressionManager.fuelMap.put((Object)fluidName, energy);
        return true;
    }
    
    public static boolean removeFuel(final String fluidName) {
        if (!FluidRegistry.isFluidRegistered(fluidName)) {
            return false;
        }
        CompressionManager.fuelMap.removeInt((Object)fluidName);
        return true;
    }
    
    static {
        CompressionManager.fuelMap = (Object2IntOpenHashMap<String>)new Object2IntOpenHashMap();
        CompressionManager.DEFAULT_ENERGY = 100000;
    }
}
