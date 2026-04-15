// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.integration.crafttweaker.handlers;

import crafttweaker.CraftTweakerAPI;
import mekanism.common.recipe.GasConversionHandler;
import mekanism.common.integration.crafttweaker.helpers.GasHelper;
import stanhebben.zenscript.annotations.ZenMethod;
import crafttweaker.IAction;
import mekanism.common.integration.crafttweaker.CrafttweakerIntegration;
import mekanism.common.integration.crafttweaker.helpers.IngredientHelper;
import mekanism.common.integration.crafttweaker.gas.IGasStack;
import crafttweaker.api.item.IIngredient;
import crafttweaker.annotations.ZenRegister;
import stanhebben.zenscript.annotations.ZenClass;

@ZenClass("mods.mekanism.GasConversion")
@ZenRegister
public class GasConversion
{
    public static final String NAME = "Mekanism Gas Conversion";
    
    @ZenMethod
    public static void register(final IIngredient ingredient, final IGasStack gas) {
        if (IngredientHelper.checkNotNull("Mekanism Gas Conversion", ingredient, (IIngredient)gas)) {
            CrafttweakerIntegration.LATE_ADDITIONS.add((IAction)new Add(ingredient, gas));
        }
    }
    
    @ZenMethod
    public static void unregister(final IIngredient ingredient, final IGasStack gas) {
        if (IngredientHelper.checkNotNull("Mekanism Gas Conversion", ingredient, (IIngredient)gas)) {
            CrafttweakerIntegration.LATE_REMOVALS.add((IAction)new Remove(ingredient, gas));
        }
    }
    
    @ZenMethod
    public static void unregisterAll() {
        CrafttweakerIntegration.LATE_REMOVALS.add((IAction)new RemoveAll());
    }
    
    private static class Add implements IAction
    {
        private final IIngredient ingredient;
        private final IGasStack gas;
        
        private Add(final IIngredient ingredient, final IGasStack gas) {
            this.ingredient = ingredient;
            this.gas = gas;
        }
        
        public void apply() {
            final boolean noOverride = GasConversionHandler.addGasMapping(IngredientHelper.getMekanismIngredient(this.ingredient), GasHelper.toGas(this.gas));
            if (!noOverride) {
                CraftTweakerAPI.logWarning(String.format("%s: %s overrides another conversion. It is recommended to manually call unregisterGasItem and then registerGasItem to override conversions as unexpected things may occur.", "Mekanism Gas Conversion", this.ingredient.toCommandString()));
            }
        }
        
        public String describe() {
            return "Adding gas conversion between: " + this.ingredient.toCommandString() + " to " + this.gas.toCommandString();
        }
    }
    
    private static class Remove implements IAction
    {
        private final IIngredient ingredient;
        private final IGasStack gas;
        
        private Remove(final IIngredient ingredient, final IGasStack gas) {
            this.ingredient = ingredient;
            this.gas = gas;
        }
        
        public void apply() {
            final int count = GasConversionHandler.removeGasMapping(IngredientHelper.getMekanismIngredient(this.ingredient), GasHelper.toGas(this.gas));
            CraftTweakerAPI.logInfo("Removing " + count + " gas conversion" + ((count == 1) ? "" : "s") + " between: " + this.ingredient.toCommandString() + " and " + this.gas.toCommandString());
        }
        
        public String describe() {
            return null;
        }
    }
    
    private static class RemoveAll implements IAction
    {
        public void apply() {
            GasConversionHandler.removeAllGasMappings();
        }
        
        public String describe() {
            return "Removing all gas conversions.";
        }
    }
}
