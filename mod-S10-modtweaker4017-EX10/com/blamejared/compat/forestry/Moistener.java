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
import java.util.Iterator;
import com.blamejared.mtlib.helpers.StackHelper;
import java.util.Map;
import forestry.api.fuels.FuelManager;
import net.minecraft.item.ItemStack;
import java.util.HashMap;
import com.blamejared.mtlib.helpers.LogHelper;
import forestry.api.fuels.MoistenerFuel;
import crafttweaker.api.item.IIngredient;
import stanhebben.zenscript.annotations.ZenMethod;
import crafttweaker.IAction;
import forestry.api.recipes.IMoistenerRecipe;
import forestry.factory.recipes.MoistenerRecipe;
import com.blamejared.mtlib.helpers.InputHelper;
import com.blamejared.ModTweaker;
import crafttweaker.api.item.IItemStack;
import crafttweaker.annotations.ZenRegister;
import crafttweaker.annotations.ModOnly;
import stanhebben.zenscript.annotations.ZenClass;

@ZenClass("mods.forestry.Moistener")
@ModOnly("forestry")
@ZenRegister
public class Moistener
{
    public static final String name = "Forestry Moistener";
    public static final String nameFuel = "Forestry Moistener (Fuel)";
    
    @ZenMethod
    public static void addRecipe(final IItemStack output, final IItemStack input, final int packagingTime) {
        ModTweaker.LATE_ADDITIONS.add((IAction)new Add((IMoistenerRecipe)new MoistenerRecipe(InputHelper.toStack(input), InputHelper.toStack(output), packagingTime)));
    }
    
    @ZenMethod
    public static void removeRecipe(final IIngredient output) {
        ModTweaker.LATE_REMOVALS.add((IAction)new Remove(output));
    }
    
    @ZenMethod
    public static void addFuel(final IItemStack item, final IItemStack product, final int moistenerValue, final int stage) {
        if (stage >= 0) {
            ModTweaker.LATE_ADDITIONS.add((IAction)new AddFuel(new MoistenerFuel(InputHelper.toStack(item), InputHelper.toStack(product), moistenerValue, stage)));
        }
        else {
            LogHelper.logWarning(String.format("No %s Recipe add for %s. Stage parameter must positive!", "Forestry Moistener", item.toString()));
        }
    }
    
    @ZenMethod
    public static void removeFuel(final IIngredient moistenerItem) {
        final Map<ItemStack, MoistenerFuel> fuelItems = new HashMap<ItemStack, MoistenerFuel>();
        for (final Map.Entry<ItemStack, MoistenerFuel> fuelItem : FuelManager.moistenerResource.entrySet()) {
            if (fuelItem != null && StackHelper.matches(moistenerItem, InputHelper.toIItemStack(fuelItem.getValue().getItem()))) {
                fuelItems.put(fuelItem.getKey(), fuelItem.getValue());
            }
        }
        if (!fuelItems.isEmpty()) {
            ModTweaker.LATE_REMOVALS.add((IAction)new RemoveFuel(fuelItems));
        }
        else {
            LogHelper.logWarning(String.format("No %s Recipe found for %s. Command ignored!", "Forestry Moistener", moistenerItem.toString()));
        }
    }
    
    private static class Add extends BaseAddForestry<IMoistenerRecipe>
    {
        public Add(final IMoistenerRecipe recipe) {
            super("Forestry Moistener", (ICraftingProvider)RecipeManagers.moistenerManager, (IForestryRecipe)recipe);
        }
        
        public String getRecipeInfo() {
            return LogHelper.getStackDescription((Object)((IMoistenerRecipe)this.recipe).getProduct());
        }
    }
    
    private static class Remove extends BaseRemoveForestry<IMoistenerRecipe>
    {
        private IIngredient output;
        
        public Remove(final IIngredient output) {
            super("Forestry Moistener", (ICraftingProvider)RecipeManagers.moistenerManager);
            this.output = output;
        }
        
        public String getRecipeInfo() {
            return this.output.toString();
        }
        
        public boolean checkIsRecipe(final IMoistenerRecipe recipe) {
            return recipe != null && StackHelper.matches(this.output, InputHelper.toIItemStack(recipe.getProduct()));
        }
    }
    
    private static class AddFuel extends BaseMapAddition<ItemStack, MoistenerFuel>
    {
        public AddFuel(final MoistenerFuel fuelEntry) {
            super("Forestry Moistener (Fuel)", FuelManager.moistenerResource);
            this.recipes.put(fuelEntry.getItem(), fuelEntry);
        }
        
        public String getRecipeInfo(final Map.Entry<ItemStack, MoistenerFuel> fuelEntry) {
            return LogHelper.getStackDescription((Object)fuelEntry.getKey());
        }
    }
    
    private static class RemoveFuel extends BaseMapRemoval<ItemStack, MoistenerFuel>
    {
        public RemoveFuel(final Map<ItemStack, MoistenerFuel> recipes) {
            super("Forestry Moistener (Fuel)", FuelManager.moistenerResource, (Map)recipes);
        }
        
        public String getRecipeInfo(final Map.Entry<ItemStack, MoistenerFuel> fuelEntry) {
            return LogHelper.getStackDescription((Object)fuelEntry.getKey());
        }
    }
}
