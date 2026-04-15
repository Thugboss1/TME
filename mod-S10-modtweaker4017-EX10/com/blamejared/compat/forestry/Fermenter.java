// 
// Decompiled by Procyon v0.6.0
// 

package com.blamejared.compat.forestry;

import com.blamejared.mtlib.utils.BaseMapRemoval;
import com.blamejared.mtlib.utils.BaseMapAddition;
import com.blamejared.mtlib.utils.BaseRemoveForestry;
import forestry.api.recipes.IForestryRecipe;
import forestry.api.recipes.ICraftingProvider;
import forestry.api.recipes.RecipeManagers;
import com.blamejared.mtlib.utils.BaseAddForestry;
import com.blamejared.mtlib.helpers.LogHelper;
import com.blamejared.mtlib.helpers.StackHelper;
import java.util.Map;
import forestry.api.fuels.FuelManager;
import net.minecraft.item.ItemStack;
import java.util.HashMap;
import forestry.api.fuels.FermenterFuel;
import java.util.Iterator;
import java.util.Objects;
import crafttweaker.api.oredict.IOreDictEntry;
import crafttweaker.api.item.IIngredient;
import stanhebben.zenscript.annotations.ZenMethod;
import crafttweaker.IAction;
import forestry.api.recipes.IFermenterRecipe;
import forestry.factory.recipes.FermenterRecipe;
import com.blamejared.mtlib.helpers.InputHelper;
import com.blamejared.ModTweaker;
import crafttweaker.api.item.IItemStack;
import crafttweaker.api.liquid.ILiquidStack;
import crafttweaker.annotations.ZenRegister;
import crafttweaker.annotations.ModOnly;
import stanhebben.zenscript.annotations.ZenClass;

@ZenClass("mods.forestry.Fermenter")
@ModOnly("forestry")
@ZenRegister
public class Fermenter
{
    public static final String name = "Forestry Fermenter";
    public static final String nameFuel = "Forestry Fermenter (Fuel)";
    
    @ZenMethod
    public static void addRecipe(final ILiquidStack fluidOutput, final IItemStack resource, final ILiquidStack fluidInput, final int fermentationValue, final float fluidOutputModifier) {
        ModTweaker.LATE_ADDITIONS.add((IAction)new Add((IFermenterRecipe)new FermenterRecipe(InputHelper.toStack(resource), fermentationValue, fluidOutputModifier, InputHelper.getFluid(fluidOutput), InputHelper.toFluid(fluidInput))));
    }
    
    @ZenMethod
    public static void removeRecipe(final IIngredient input) {
        ModTweaker.LATE_REMOVALS.add((IAction)new Remove(input));
    }
    
    private static boolean isInOreDictOreIsThatOreDict(final IIngredient ingredient, final String oredict) {
        if (ingredient instanceof IOreDictEntry) {
            return Objects.equals(oredict, ((IOreDictEntry)ingredient).getName());
        }
        if (ingredient instanceof IItemStack) {
            for (final IOreDictEntry iOreDictEntry : ((IItemStack)ingredient).getOres()) {
                if (iOreDictEntry.getName().equals(oredict)) {
                    return true;
                }
            }
        }
        return false;
    }
    
    @ZenMethod
    public static void addFuel(final IItemStack item, final int fermentPerCycle, final int burnDuration) {
        ModTweaker.LATE_ADDITIONS.add((IAction)new AddFuel(new FermenterFuel(InputHelper.toStack(item), fermentPerCycle, burnDuration)));
    }
    
    @ZenMethod
    public static void removeFuel(final IIngredient fermenterItem) {
        final Map<ItemStack, FermenterFuel> fuelItems = new HashMap<ItemStack, FermenterFuel>();
        for (final Map.Entry<ItemStack, FermenterFuel> fuelItem : FuelManager.fermenterFuel.entrySet()) {
            if (fuelItem != null && StackHelper.matches(fermenterItem, InputHelper.toIItemStack(fuelItem.getValue().getItem()))) {
                fuelItems.put(fuelItem.getKey(), fuelItem.getValue());
            }
        }
        if (!fuelItems.isEmpty()) {
            ModTweaker.LATE_REMOVALS.add((IAction)new RemoveFuel(fuelItems));
        }
        else {
            LogHelper.logWarning(String.format("No %s Recipe found for %s. Command ignored!", "Forestry Fermenter", fermenterItem.toString()));
        }
    }
    
    private static class Add extends BaseAddForestry<IFermenterRecipe>
    {
        public Add(final IFermenterRecipe recipe) {
            super("Forestry Fermenter", (ICraftingProvider)RecipeManagers.fermenterManager, (IForestryRecipe)recipe);
        }
        
        public String getRecipeInfo() {
            return ((IFermenterRecipe)this.recipe).getOutput().getName();
        }
    }
    
    private static class Remove extends BaseRemoveForestry<IFermenterRecipe>
    {
        private IIngredient input;
        
        public Remove(final IIngredient input) {
            super("Forestry Fermenter", (ICraftingProvider)RecipeManagers.fermenterManager);
            this.input = input;
        }
        
        protected String getRecipeInfo() {
            return LogHelper.getStackDescription(this.input);
        }
        
        public boolean checkIsRecipe(final IFermenterRecipe recipe) {
            return isInOreDictOreIsThatOreDict(this.input, recipe.getResourceOreName()) || StackHelper.matches(this.input, InputHelper.toIItemStack(recipe.getResource())) || StackHelper.matches(this.input, InputHelper.toILiquidStack(recipe.getFluidResource()));
        }
    }
    
    private static class AddFuel extends BaseMapAddition<ItemStack, FermenterFuel>
    {
        public AddFuel(final FermenterFuel fuelEntry) {
            super("Forestry Fermenter (Fuel)", FuelManager.fermenterFuel);
            this.recipes.put(fuelEntry.getItem(), fuelEntry);
        }
        
        public String getRecipeInfo(final Map.Entry<ItemStack, FermenterFuel> fuelEntry) {
            return LogHelper.getStackDescription((Object)fuelEntry.getKey());
        }
    }
    
    private static class RemoveFuel extends BaseMapRemoval<ItemStack, FermenterFuel>
    {
        public RemoveFuel(final Map<ItemStack, FermenterFuel> recipes) {
            super("Forestry Fermenter (Fuel)", FuelManager.fermenterFuel, (Map)recipes);
        }
        
        public String getRecipeInfo(final Map.Entry<ItemStack, FermenterFuel> fuelEntry) {
            return LogHelper.getStackDescription((Object)fuelEntry.getKey());
        }
    }
}
