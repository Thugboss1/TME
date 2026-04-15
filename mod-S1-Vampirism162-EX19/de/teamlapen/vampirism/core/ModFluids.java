// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.core;

import de.teamlapen.vampirism.fluids.FluidBlood;
import de.teamlapen.vampirism.api.general.BloodConversionRegistry;
import net.minecraftforge.fluids.FluidRegistry;
import net.minecraftforge.fluids.Fluid;

public class ModFluids
{
    public static Fluid blood;
    public static Fluid impure_blood;
    
    static void registerFluids() {
        FluidRegistry.registerFluid(ModFluids.blood);
        FluidRegistry.registerFluid(ModFluids.impure_blood);
        BloodConversionRegistry.registerFluidConversionRatio("impure_vampirismblood", 0.75f);
    }
    
    static {
        ModFluids.blood = new FluidBlood("vampirismblood");
        ModFluids.impure_blood = new FluidBlood("impure_vampirismblood");
    }
}
