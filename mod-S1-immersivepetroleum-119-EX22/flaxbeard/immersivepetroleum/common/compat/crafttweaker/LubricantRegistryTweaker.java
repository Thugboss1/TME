// 
// Decompiled by Procyon v0.6.0
// 

package flaxbeard.immersivepetroleum.common.compat.crafttweaker;

import stanhebben.zenscript.annotations.ZenMethod;
import net.minecraftforge.fluids.Fluid;
import net.minecraftforge.fluids.FluidStack;
import flaxbeard.immersivepetroleum.api.crafting.LubricantHandler;
import crafttweaker.api.minecraft.CraftTweakerMC;
import crafttweaker.CraftTweakerAPI;
import crafttweaker.api.liquid.ILiquidStack;
import crafttweaker.annotations.ZenRegister;
import stanhebben.zenscript.annotations.ZenClass;

@ZenClass("mods.immersivepetroleum.Lubricant")
@ZenRegister
public class LubricantRegistryTweaker
{
    @ZenMethod
    public static void registerLubricant(final ILiquidStack lubricantEntry, final int amount) {
        if (lubricantEntry == null) {
            CraftTweakerAPI.logError("Found null FluidStack in lubricant entry");
        }
        else {
            final FluidStack mcFluidStack = CraftTweakerMC.getLiquidStack(lubricantEntry);
            final Fluid mcFluid = mcFluidStack.getFluid();
            LubricantHandler.registerLubricant(mcFluid, amount);
        }
    }
}
