// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.util.compat.crafttweaker;

import blusunrize.immersiveengineering.api.energy.ThermoelectricHandler;
import blusunrize.immersiveengineering.api.crafting.IngredientStack;
import stanhebben.zenscript.annotations.ZenMethod;
import crafttweaker.IAction;
import crafttweaker.CraftTweakerAPI;
import crafttweaker.api.item.IIngredient;
import stanhebben.zenscript.annotations.ZenClass;

@ZenClass("mods.immersiveengineering.Thermoelectric")
public class Thermoelectric
{
    @ZenMethod
    public static void addTemperatureSource(final IIngredient source, final int temperature) {
        try {
            CraftTweakerAPI.apply((IAction)new Add(CraftTweakerHelper.toIEIngredientStack(source), temperature));
        }
        catch (final Exception e) {
            e.printStackTrace();
        }
    }
    
    @ZenMethod
    public static void removeTemperatureSource(final IIngredient source) {
        try {
            CraftTweakerAPI.apply((IAction)new Remove(CraftTweakerHelper.toIEIngredientStack(source)));
        }
        catch (final Exception e) {
            e.printStackTrace();
        }
    }
    
    private static class Add implements IAction
    {
        private final IngredientStack ingredientStack;
        private final int temperature;
        
        public Add(final IngredientStack ingredientStack, final int temperature) {
            this.ingredientStack = ingredientStack;
            this.temperature = temperature;
        }
        
        public void apply() {
            ThermoelectricHandler.registerSource(this.ingredientStack, this.temperature);
        }
        
        public String describe() {
            return "Adding Thermoelectric temperature value for " + ((this.ingredientStack.oreName != null) ? this.ingredientStack.oreName : this.ingredientStack.getExampleStack().func_82833_r());
        }
    }
    
    private static class Remove implements IAction
    {
        private final IngredientStack ingredientStack;
        
        public Remove(final IngredientStack ingredientStack) {
            this.ingredientStack = ingredientStack;
        }
        
        public void apply() {
            if (ThermoelectricHandler.temperatureMap.containsKey(this.ingredientStack)) {
                ThermoelectricHandler.temperatureMap.remove(this.ingredientStack);
            }
        }
        
        public String describe() {
            return "Removing Thermoelectric temperature value for " + ((this.ingredientStack.oreName != null) ? this.ingredientStack.oreName : this.ingredientStack.getExampleStack().func_82833_r());
        }
    }
}
