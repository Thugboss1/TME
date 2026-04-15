// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalexpansion.util.managers.device;

import net.minecraftforge.fluids.FluidRegistry;
import java.util.Collection;
import com.google.common.collect.ImmutableSet;
import java.util.Set;
import net.minecraftforge.fluids.FluidStack;
import net.minecraftforge.fluids.Fluid;
import it.unimi.dsi.fastutil.objects.Object2IntOpenHashMap;

public class CoolantManager
{
    private static Object2IntOpenHashMap<String> coolantMap;
    private static Object2IntOpenHashMap<String> coolantFactorMap;
    public static final int WATER_RF = 250000;
    public static final int WATER_FACTOR = 20;
    
    public static boolean isValidCoolant(final Fluid fluid) {
        return fluid != null && CoolantManager.coolantMap.containsKey((Object)fluid.getName());
    }
    
    public static boolean isValidCoolant(final FluidStack stack) {
        return stack != null && CoolantManager.coolantMap.containsKey((Object)stack.getFluid().getName());
    }
    
    public static Set<String> getCoolantFluids() {
        return (Set<String>)ImmutableSet.copyOf((Collection)CoolantManager.coolantMap.keySet());
    }
    
    public static int getCoolantRF(final Fluid fluid) {
        return CoolantManager.coolantMap.get((Object)fluid.getName());
    }
    
    public static int getCoolantRF(final FluidStack stack) {
        return getCoolantRF(stack.getFluid());
    }
    
    public static int getCoolantRF100mB(final Fluid fluid) {
        return (fluid == null) ? 0 : (getCoolantRF(fluid) / 10);
    }
    
    public static int getCoolantRF100mB(final FluidStack stack) {
        return (stack == null) ? 0 : getCoolantRF100mB(stack.getFluid());
    }
    
    public static int getCoolantFactor(final Fluid fluid) {
        return CoolantManager.coolantFactorMap.get((Object)fluid.getName());
    }
    
    public static int getCoolantFactor(final FluidStack stack) {
        return (stack == null) ? 0 : getCoolantFactor(stack.getFluid());
    }
    
    public static void initialize() {
        addCoolant("water", 250000, 20);
        addCoolant("cryotheum", 3000000, 60);
        loadMappings();
    }
    
    public static void loadMappings() {
        addCoolant("ice", 1500000, 40);
        addCoolant("ic2distilled_water", 300000, 30);
        addCoolant("ic2coolant", 2000000, 50);
    }
    
    public static boolean addCoolant(final String fluidName, final int coolantRF, final int coolantFactor) {
        if (!FluidRegistry.isFluidRegistered(fluidName) || coolantRF < 0 || coolantFactor < 1 || coolantFactor > 100) {
            return false;
        }
        CoolantManager.coolantMap.put((Object)fluidName, coolantRF);
        CoolantManager.coolantFactorMap.put((Object)fluidName, coolantFactor);
        return true;
    }
    
    public static boolean removeCoolant(final String fluidName) {
        if (!FluidRegistry.isFluidRegistered(fluidName)) {
            return false;
        }
        CoolantManager.coolantMap.remove((Object)fluidName);
        CoolantManager.coolantFactorMap.remove((Object)fluidName);
        return true;
    }
    
    static {
        CoolantManager.coolantMap = (Object2IntOpenHashMap<String>)new Object2IntOpenHashMap();
        CoolantManager.coolantFactorMap = (Object2IntOpenHashMap<String>)new Object2IntOpenHashMap();
    }
}
