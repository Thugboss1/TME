// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.thaumicadditions.init;

import net.minecraftforge.fluids.FluidRegistry;
import net.minecraftforge.fluids.Fluid;
import com.zeitheron.hammercore.utils.OnetimeCaller;
import com.zeitheron.thaumicadditions.fluids.FluidCrystalWater;

public class FluidsTAR
{
    public static final FluidCrystalWater CRYSTAL_WATER;
    public static final OnetimeCaller init;
    
    private static void $init() {
        addFluid(FluidsTAR.CRYSTAL_WATER);
    }
    
    private static void addFluid(final Fluid fl) {
        FluidRegistry.registerFluid(fl);
        FluidRegistry.addBucketForFluid(fl);
    }
    
    static {
        CRYSTAL_WATER = new FluidCrystalWater();
        init = new OnetimeCaller(FluidsTAR::$init);
    }
}
