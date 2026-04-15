// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.mods.jei.actions;

import net.minecraftforge.fluids.FluidStack;
import crafttweaker.mods.jei.JEI;
import crafttweaker.api.minecraft.CraftTweakerMC;
import crafttweaker.CraftTweakerAPI;
import crafttweaker.api.liquid.ILiquidStack;
import crafttweaker.IAction;

public class HideFluidAction implements IAction
{
    private final ILiquidStack stack;
    
    public HideFluidAction(final ILiquidStack stack) {
        this.stack = stack;
    }
    
    @Override
    public void apply() {
        if (this.stack == null) {
            CraftTweakerAPI.logError("Cannot hide null liquids!");
            return;
        }
        final FluidStack fluid = CraftTweakerMC.getLiquidStack(this.stack);
        JEI.HIDDEN_LIQUIDS.add(fluid);
    }
    
    @Override
    public String describe() {
        return "Hiding item in JEI: " + this.stack;
    }
}
