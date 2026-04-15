// 
// Decompiled by Procyon v0.6.0
// 

package flaxbeard.immersivepetroleum.common.compat.crafttweaker;

import stanhebben.zenscript.annotations.ZenMethod;
import flaxbeard.immersivepetroleum.api.crafting.DistillationRecipe;
import net.minecraft.item.ItemStack;
import crafttweaker.api.minecraft.CraftTweakerMC;
import net.minecraftforge.fluids.FluidStack;
import crafttweaker.CraftTweakerAPI;
import crafttweaker.api.item.IItemStack;
import crafttweaker.api.liquid.ILiquidStack;
import crafttweaker.annotations.ZenRegister;
import stanhebben.zenscript.annotations.ZenClass;

@ZenClass("mods.immersivepetroleum.Distillation")
@ZenRegister
public class DistillationRecipeTweaker
{
    @ZenMethod
    public static void addRecipe(final ILiquidStack[] fluidOutputs, final IItemStack[] itemOutputs, final ILiquidStack fluidInput, final int energy, final int time, final float[] chance) {
        if (fluidInput == null) {
            CraftTweakerAPI.logError("Found null FluidStack in distillation recipe fluidInput");
        }
        else {
            final FluidStack[] mcFluidOutputs = new FluidStack[fluidOutputs.length];
            for (int x = 0; x < fluidOutputs.length; ++x) {
                final ILiquidStack currentLiquidStack = fluidOutputs[x];
                if (currentLiquidStack == null) {
                    CraftTweakerAPI.logError("Found null FluidStack in distillation recipe fluidOutputs");
                }
                else {
                    mcFluidOutputs[x] = CraftTweakerMC.getLiquidStack(fluidOutputs[x]);
                }
            }
            final ItemStack[] mcItemOutputs = new ItemStack[itemOutputs.length];
            for (int x2 = 0; x2 < mcItemOutputs.length; ++x2) {
                final IItemStack currentItemStack = itemOutputs[x2];
                if (currentItemStack == null) {
                    CraftTweakerAPI.logError("Found null ItemStack in distillation recipe itemOutputs");
                }
                else {
                    mcItemOutputs[x2] = CraftTweakerMC.getItemStack(itemOutputs[x2]);
                }
            }
            final FluidStack mcFluidInputStack = CraftTweakerMC.getLiquidStack(fluidInput);
            DistillationRecipe.addRecipe(mcFluidOutputs, mcItemOutputs, mcFluidInputStack, energy, time, chance);
        }
    }
}
