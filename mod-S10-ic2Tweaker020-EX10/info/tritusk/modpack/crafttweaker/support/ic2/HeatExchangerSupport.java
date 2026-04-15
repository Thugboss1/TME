// 
// Decompiled by Procyon v0.6.0
// 

package info.tritusk.modpack.crafttweaker.support.ic2;

import net.minecraftforge.fluids.FluidStack;
import net.minecraftforge.fluids.Fluid;
import ic2.api.recipe.ILiquidHeatExchangerManager;
import crafttweaker.api.liquid.ILiquidDefinition;
import stanhebben.zenscript.annotations.ZenMethod;
import crafttweaker.IAction;
import crafttweaker.api.minecraft.CraftTweakerMC;
import ic2.api.recipe.Recipes;
import crafttweaker.api.liquid.ILiquidStack;
import crafttweaker.annotations.ZenRegister;
import stanhebben.zenscript.annotations.ZenClass;
import crafttweaker.annotations.ModOnly;

@ModOnly("ic2")
@ZenClass("mods.ic2.HeatExchanger")
@ZenRegister
public final class HeatExchangerSupport
{
    @ZenMethod
    public static void addFluidCoolDown(final ILiquidStack output, final ILiquidStack input, final int heat) {
        CraftTweakerActions.apply((IAction)new HeatExchangeAction(Recipes.liquidCooldownManager, CraftTweakerMC.getLiquidStack(input), CraftTweakerMC.getLiquidStack(output), heat));
    }
    
    @ZenMethod
    public static void addFluidCoolDown(final ILiquidDefinition output, final ILiquidDefinition input, final int heat) {
        CraftTweakerActions.apply((IAction)new HeatExchangeAction(Recipes.liquidCooldownManager, CraftTweakerMC.getFluid(input), CraftTweakerMC.getFluid(output), heat));
    }
    
    @ZenMethod
    public static void addFluidHeatUp(final ILiquidStack output, final ILiquidStack input, final int heat) {
        CraftTweakerActions.apply((IAction)new HeatExchangeAction(Recipes.liquidHeatupManager, CraftTweakerMC.getLiquidStack(input), CraftTweakerMC.getLiquidStack(output), heat));
    }
    
    @ZenMethod
    public static void addFluidHeatUp(final ILiquidDefinition output, final ILiquidDefinition input, final int heat) {
        CraftTweakerActions.apply((IAction)new HeatExchangeAction(Recipes.liquidHeatupManager, CraftTweakerMC.getFluid(input), CraftTweakerMC.getFluid(output), heat));
    }
    
    private static final class HeatExchangeAction implements IAction
    {
        private final ILiquidHeatExchangerManager manager;
        private final Fluid input;
        private final Fluid output;
        private final int heat;
        
        HeatExchangeAction(final ILiquidHeatExchangerManager manager, final FluidStack input, final FluidStack output, final int heat) {
            this(manager, input.getFluid(), output.getFluid(), heat);
        }
        
        HeatExchangeAction(final ILiquidHeatExchangerManager manager, final Fluid input, final Fluid output, final int heat) {
            this.manager = manager;
            this.input = input;
            this.output = output;
            this.heat = heat;
        }
        
        public void apply() {
            this.manager.addFluid(this.input.getName(), this.output.getName(), this.heat);
        }
        
        public String describe() {
            return null;
        }
    }
}
