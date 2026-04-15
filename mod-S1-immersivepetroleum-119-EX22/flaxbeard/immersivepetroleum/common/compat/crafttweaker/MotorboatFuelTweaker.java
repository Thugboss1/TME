// 
// Decompiled by Procyon v0.6.0
// 

package flaxbeard.immersivepetroleum.common.compat.crafttweaker;

import stanhebben.zenscript.annotations.ZenMethod;
import net.minecraftforge.fluids.Fluid;
import net.minecraftforge.fluids.FluidStack;
import flaxbeard.immersivepetroleum.api.energy.FuelHandler;
import crafttweaker.api.minecraft.CraftTweakerMC;
import crafttweaker.CraftTweakerAPI;
import crafttweaker.api.liquid.ILiquidStack;
import crafttweaker.annotations.ZenRegister;
import stanhebben.zenscript.annotations.ZenClass;

@ZenClass("mods.immersivepetroleum.Motorboat")
@ZenRegister
public class MotorboatFuelTweaker
{
    @ZenMethod
    public static void registerMotorboatFuel(final ILiquidStack fuelEntry, final int mbPerTick) {
        if (fuelEntry == null) {
            CraftTweakerAPI.logError("Found null FluidStack in fuel entry");
        }
        else {
            final FluidStack mcFluidStack = CraftTweakerMC.getLiquidStack(fuelEntry);
            final Fluid mcFluid = mcFluidStack.getFluid();
            FuelHandler.registerMotorboatFuel(mcFluid, mbPerTick);
        }
    }
}
