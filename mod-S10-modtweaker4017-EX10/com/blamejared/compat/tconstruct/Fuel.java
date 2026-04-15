// 
// Decompiled by Procyon v0.6.0
// 

package com.blamejared.compat.tconstruct;

import com.blamejared.mtlib.helpers.LogHelper;
import slimeknights.tconstruct.library.TinkerRegistry;
import net.minecraftforge.fluids.FluidStack;
import com.blamejared.mtlib.utils.BaseAction;
import stanhebben.zenscript.annotations.ZenMethod;
import crafttweaker.IAction;
import com.blamejared.mtlib.helpers.InputHelper;
import com.blamejared.ModTweaker;
import crafttweaker.api.liquid.ILiquidStack;
import crafttweaker.annotations.ModOnly;
import crafttweaker.annotations.ZenRegister;
import stanhebben.zenscript.annotations.ZenClass;

@ZenClass("mods.tconstruct.Fuel")
@ZenRegister
@ModOnly("tconstruct")
public class Fuel
{
    @ZenMethod
    public static void registerFuel(final ILiquidStack fluid, final int duration) {
        ModTweaker.LATE_ADDITIONS.add((IAction)new Add(InputHelper.toFluid(fluid), duration));
    }
    
    private static class Add extends BaseAction
    {
        private FluidStack fuel;
        private int duration;
        
        public Add(final FluidStack fuel, final int temp) {
            super("Fuel");
            this.fuel = fuel;
            this.duration = temp;
        }
        
        public void apply() {
            TinkerRegistry.registerSmelteryFuel(this.fuel, this.duration);
        }
        
        protected String getRecipeInfo() {
            return LogHelper.getStackDescription(this.fuel);
        }
    }
}
