// 
// Decompiled by Procyon v0.6.0
// 

package info.tritusk.modpack.crafttweaker.support.ic2;

import ic2.api.recipe.Recipes;
import net.minecraft.util.EnumFacing;
import java.util.ArrayList;
import crafttweaker.api.minecraft.CraftTweakerMC;
import ic2.api.recipe.IElectrolyzerRecipeManager;
import net.minecraftforge.fluids.FluidStack;
import crafttweaker.IAction;
import stanhebben.zenscript.annotations.Optional;
import crafttweaker.api.liquid.ILiquidStack;
import crafttweaker.annotations.ZenRegister;
import stanhebben.zenscript.annotations.ZenClass;
import crafttweaker.annotations.ModOnly;

@ModOnly("ic2")
@ZenClass("mods.ic2.Electrolyzer")
@ZenRegister
public final class ElectrolyzerSupport
{
    public static void addRecipe(final ILiquidStack[] outputs, final ILiquidStack input, final int power, @Optional(valueLong = 200L) final int time) {
        CraftTweakerActions.apply((IAction)new AddElectrolyzerRecipeAction(input, power, time, outputs));
    }
    
    private static final class AddElectrolyzerRecipeAction implements IAction
    {
        private final FluidStack input;
        private final int power;
        private final int time;
        private final IElectrolyzerRecipeManager.ElectrolyzerOutput[] outputs;
        
        AddElectrolyzerRecipeAction(final ILiquidStack input, final int power, final int time, final ILiquidStack[] outputs) {
            this.input = CraftTweakerMC.getLiquidStack(input);
            this.power = power;
            this.time = time;
            final ArrayList<IElectrolyzerRecipeManager.ElectrolyzerOutput> actualOutputs = new ArrayList<IElectrolyzerRecipeManager.ElectrolyzerOutput>(6);
            for (int i = 0; i < outputs.length && i < 6; ++i) {
                if (outputs[i] != null) {
                    actualOutputs.add(new IElectrolyzerRecipeManager.ElectrolyzerOutput(outputs[i].getName(), outputs[i].getAmount(), EnumFacing.func_82600_a(i)));
                }
            }
            this.outputs = actualOutputs.toArray(new IElectrolyzerRecipeManager.ElectrolyzerOutput[0]);
        }
        
        public void apply() {
            Recipes.electrolyzer.addRecipe(this.input.getFluid().getName(), this.input.amount, this.power, this.time, this.outputs);
        }
        
        public String describe() {
            return null;
        }
    }
}
