// 
// Decompiled by Procyon v0.6.0
// 

package info.tritusk.modpack.crafttweaker.support.ic2;

import ic2.api.recipe.Recipes;
import crafttweaker.api.minecraft.CraftTweakerMC;
import net.minecraftforge.fluids.FluidStack;
import stanhebben.zenscript.annotations.ZenMethod;
import crafttweaker.IAction;
import crafttweaker.api.liquid.ILiquidStack;
import crafttweaker.annotations.ZenRegister;
import stanhebben.zenscript.annotations.ZenClass;
import crafttweaker.annotations.ModOnly;

@ModOnly("ic2")
@ZenClass("mods.ic2.SemiFluidGenerator")
@ZenRegister
public final class SemiFluidGeneratorSupport
{
    @ZenMethod
    public static void addFluid(final ILiquidStack liquid, final double powerOutput) {
        CraftTweakerActions.apply((IAction)new SemiFluidGeneratorFuelAction(liquid, powerOutput));
    }
    
    private static final class SemiFluidGeneratorFuelAction implements IAction
    {
        private final FluidStack fluid;
        private final double power;
        
        SemiFluidGeneratorFuelAction(final ILiquidStack liquid, final double power) {
            this.fluid = CraftTweakerMC.getLiquidStack(liquid);
            this.power = power;
        }
        
        public void apply() {
            Recipes.semiFluidGenerator.addFluid(this.fluid.getFluid().getName(), this.fluid.amount, this.power);
        }
        
        public String describe() {
            return null;
        }
    }
}
