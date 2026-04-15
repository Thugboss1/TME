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

@ZenClass("mods.immersivepetroleum.PortableGenerator")
@ZenRegister
public class PortableFuelTweaker
{
    @ZenMethod
    public static void registerPortableGenFuel(final ILiquidStack fuelEntry, final int fluxPerTick, final int mbPerTick) {
        if (fuelEntry == null) {
            CraftTweakerAPI.logError("Found null FluidStack in fuel entry");
        }
        else {
            final FluidStack mcFluidStack = CraftTweakerMC.getLiquidStack(fuelEntry);
            final Fluid mcFluid = mcFluidStack.getFluid();
            FuelHandler.registerPortableGeneratorFuel(mcFluid, fluxPerTick, mbPerTick);
        }
    }
}
