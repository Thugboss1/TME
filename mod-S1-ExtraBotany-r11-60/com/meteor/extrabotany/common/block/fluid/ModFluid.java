// 
// Decompiled by Procyon v0.6.0
// 

package com.meteor.extrabotany.common.block.fluid;

import net.minecraftforge.fluids.FluidRegistry;
import net.minecraftforge.fluids.Fluid;

public class ModFluid
{
    public static Fluid fluidMana;
    
    public static void init() {
        FluidRegistry.registerFluid(ModFluid.fluidMana = new ManaFluid("fluidedmana"));
        FluidRegistry.addBucketForFluid(ModFluid.fluidMana);
        ModFluid.fluidMana = FluidRegistry.getFluid("fluidedmana");
    }
}
