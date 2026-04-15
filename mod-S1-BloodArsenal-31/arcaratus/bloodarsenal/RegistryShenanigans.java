// 
// Decompiled by Procyon v0.6.0
// 

package arcaratus.bloodarsenal;

import net.minecraftforge.fluids.FluidRegistry;
import arcaratus.bloodarsenal.core.RegistrarBloodArsenalItems;
import arcaratus.bloodarsenal.ritual.RitualBloodBurner;

public class RegistryShenanigans
{
    public static void init() {
        RitualBloodBurner.IGNITERS.add(RegistrarBloodArsenalItems.BOUND_IGNITER);
        RitualBloodBurner.ACCEPTABLE_FLUIDS.add(FluidRegistry.getFluid("refined_life_essence"));
    }
}
