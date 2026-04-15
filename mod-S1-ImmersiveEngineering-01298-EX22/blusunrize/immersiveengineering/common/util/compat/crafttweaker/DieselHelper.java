// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.util.compat.crafttweaker;

import net.minecraftforge.fluids.Fluid;
import blusunrize.immersiveengineering.api.energy.DieselHandler;
import net.minecraftforge.fluids.FluidRegistry;
import stanhebben.zenscript.annotations.ZenMethod;
import crafttweaker.IAction;
import crafttweaker.CraftTweakerAPI;
import crafttweaker.api.liquid.ILiquidStack;
import stanhebben.zenscript.annotations.ZenClass;

@ZenClass("mods.immersiveengineering.DieselHandler")
public class DieselHelper
{
    @ZenMethod
    public static void addFuel(final ILiquidStack fuel, final int time) {
        CraftTweakerAPI.apply((IAction)new AddFuel(fuel, time));
    }
    
    @ZenMethod
    public static void addDrillFuel(final ILiquidStack fuel) {
        CraftTweakerAPI.apply((IAction)new AddDrillFuel(fuel));
    }
    
    @ZenMethod
    public static void removeFuel(final ILiquidStack fuel) {
        CraftTweakerAPI.apply((IAction)new RemoveFuel(fuel));
    }
    
    @ZenMethod
    public static void removeDrillFuel(final ILiquidStack fuel) {
        CraftTweakerAPI.apply((IAction)new RemoveDrillFuel(fuel));
    }
    
    private static class AddFuel implements IAction
    {
        private final ILiquidStack fuel;
        private final int time;
        
        public AddFuel(final ILiquidStack fuel, final int time) {
            this.fuel = fuel;
            this.time = time;
        }
        
        public void apply() {
            final Fluid fuelFluid = FluidRegistry.getFluid(this.fuel.getName());
            DieselHandler.registerFuel(fuelFluid, this.time);
        }
        
        public String describe() {
            return "Registering Diesel Generator Fuel " + this.fuel.getDisplayName();
        }
    }
    
    private static class AddDrillFuel implements IAction
    {
        private final ILiquidStack fuel;
        
        public AddDrillFuel(final ILiquidStack fuel) {
            this.fuel = fuel;
        }
        
        public void apply() {
            final Fluid fuelFluid = FluidRegistry.getFluid(this.fuel.getName());
            DieselHandler.registerDrillFuel(fuelFluid);
        }
        
        public String describe() {
            return "Registering Drill Fuel " + this.fuel.getDisplayName();
        }
    }
    
    private static class RemoveFuel implements IAction
    {
        private final ILiquidStack fuel;
        
        public RemoveFuel(final ILiquidStack fuel) {
            this.fuel = fuel;
        }
        
        public void apply() {
            final Fluid fuelFluid = FluidRegistry.getFluid(this.fuel.getName());
            DieselHandler.removeFuel(fuelFluid);
        }
        
        public String describe() {
            return "Removing Fuel " + this.fuel.getDisplayName();
        }
    }
    
    private static class RemoveDrillFuel implements IAction
    {
        private final ILiquidStack fuel;
        
        public RemoveDrillFuel(final ILiquidStack fuel) {
            this.fuel = fuel;
        }
        
        public void apply() {
            final Fluid fuelFluid = FluidRegistry.getFluid(this.fuel.getName());
            DieselHandler.removeDrillFuel(fuelFluid);
        }
        
        public String describe() {
            return "Removing Drill Fuel " + this.fuel.getDisplayName();
        }
    }
}
