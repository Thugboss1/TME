// 
// Decompiled by Procyon v0.6.0
// 

package info.tritusk.modpack.crafttweaker.support.ic2;

import ic2.api.recipe.Recipes;
import net.minecraftforge.fluids.FluidStack;
import stanhebben.zenscript.annotations.ZenMethod;
import crafttweaker.IAction;
import crafttweaker.api.minecraft.CraftTweakerMC;
import crafttweaker.api.liquid.ILiquidStack;
import crafttweaker.annotations.ZenRegister;
import stanhebben.zenscript.annotations.ZenClass;
import crafttweaker.annotations.ModOnly;

@ModOnly("ic2")
@ZenClass("mods.ic2.Fermenter")
@ZenRegister
public final class FermenterSupport
{
    @ZenMethod
    public static void addRecipe(final ILiquidStack output, final ILiquidStack input, final int heat) {
        CraftTweakerActions.apply((IAction)new FermentationAction(CraftTweakerMC.getLiquidStack(input), CraftTweakerMC.getLiquidStack(output), heat));
    }
    
    private static final class FermentationAction implements IAction
    {
        private final FluidStack input;
        private final FluidStack output;
        private final int heat;
        
        FermentationAction(final FluidStack input, final FluidStack output, final int heat) {
            this.input = input;
            this.output = output;
            this.heat = heat;
        }
        
        public void apply() {
            Recipes.fermenter.addRecipe(this.input.getFluid().getName(), this.input.amount, this.heat, this.output.getFluid().getName(), this.output.amount);
        }
        
        public String describe() {
            return null;
        }
    }
}
