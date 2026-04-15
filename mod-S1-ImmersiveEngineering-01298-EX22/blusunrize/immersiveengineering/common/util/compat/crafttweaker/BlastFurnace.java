// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.util.compat.crafttweaker;

import java.util.Iterator;
import java.util.Collection;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.item.ItemStack;
import stanhebben.zenscript.annotations.ZenMethod;
import crafttweaker.IAction;
import crafttweaker.CraftTweakerAPI;
import blusunrize.immersiveengineering.api.crafting.BlastFurnaceRecipe;
import stanhebben.zenscript.annotations.Optional;
import crafttweaker.api.item.IIngredient;
import crafttweaker.api.item.IItemStack;
import stanhebben.zenscript.annotations.ZenClass;

@ZenClass("mods.immersiveengineering.BlastFurnace")
public class BlastFurnace
{
    @ZenMethod
    public static void addRecipe(final IItemStack output, final IIngredient input, final int time, @Optional final IItemStack slag) {
        final Object oInput = CraftTweakerHelper.toObject(input);
        if (oInput == null) {
            return;
        }
        final BlastFurnaceRecipe r = new BlastFurnaceRecipe(CraftTweakerHelper.toStack(output), oInput, time, CraftTweakerHelper.toStack(slag));
        CraftTweakerAPI.apply((IAction)new Add(r));
    }
    
    @ZenMethod
    public static void removeRecipe(final IItemStack output) {
        CraftTweakerAPI.apply((IAction)new Remove(CraftTweakerHelper.toStack(output)));
    }
    
    @ZenMethod
    public static void removeAll() {
        CraftTweakerAPI.apply((IAction)new RemoveAll());
    }
    
    @ZenMethod
    public static void addFuel(final IIngredient input, final int time) {
        final Object oInput = CraftTweakerHelper.toObject(input);
        if (oInput == null) {
            return;
        }
        CraftTweakerAPI.apply((IAction)new AddFuel(oInput, time));
    }
    
    @ZenMethod
    public static void removeFuel(final IItemStack output) {
        CraftTweakerAPI.apply((IAction)new RemoveFuel(CraftTweakerHelper.toStack(output)));
    }
    
    private static class Add implements IAction
    {
        private final BlastFurnaceRecipe recipe;
        
        public Add(final BlastFurnaceRecipe recipe) {
            this.recipe = recipe;
        }
        
        public void apply() {
            BlastFurnaceRecipe.recipeList.add(this.recipe);
        }
        
        public String describe() {
            return "Adding Blast Furnace Recipe for " + this.recipe.output.func_82833_r();
        }
    }
    
    private static class Remove implements IAction
    {
        private final ItemStack output;
        List<BlastFurnaceRecipe> removedRecipes;
        
        public Remove(final ItemStack output) {
            this.output = output;
        }
        
        public void apply() {
            this.removedRecipes = BlastFurnaceRecipe.removeRecipes(this.output);
        }
        
        public String describe() {
            return "Removing Blast Furnace Recipe for " + this.output.func_82833_r();
        }
    }
    
    private static class RemoveAll implements IAction
    {
        List<BlastFurnaceRecipe> removedRecipes;
        
        public RemoveAll() {
        }
        
        public void apply() {
            this.removedRecipes = new ArrayList<BlastFurnaceRecipe>(BlastFurnaceRecipe.recipeList);
            BlastFurnaceRecipe.recipeList.clear();
        }
        
        public String describe() {
            return "Removing all Blast Furnace Recipes";
        }
    }
    
    private static class AddFuel implements IAction
    {
        private final Object fuel;
        private Object fuelRecipeKey;
        private final int burnTime;
        
        public AddFuel(final Object fuel, final int burnTime) {
            this.fuel = fuel;
            this.burnTime = burnTime;
        }
        
        public void apply() {
            this.fuelRecipeKey = BlastFurnaceRecipe.addBlastFuel(this.fuel, this.burnTime);
        }
        
        public String describe() {
            return "Adding " + ((this.fuel instanceof ItemStack) ? ((ItemStack)this.fuel).func_82833_r() : this.fuel) + " as Blast Furnace Fuel";
        }
    }
    
    private static class RemoveFuel implements IAction
    {
        private final ItemStack stack;
        BlastFurnaceRecipe.BlastFurnaceFuel removed;
        
        public RemoveFuel(final ItemStack fuel) {
            this.stack = fuel;
        }
        
        public void apply() {
            final Iterator<BlastFurnaceRecipe.BlastFurnaceFuel> it = BlastFurnaceRecipe.blastFuels.iterator();
            while (it.hasNext()) {
                final BlastFurnaceRecipe.BlastFurnaceFuel e = it.next();
                if (e.input.matchesItemStack(this.stack)) {
                    this.removed = e;
                    it.remove();
                    break;
                }
            }
        }
        
        public String describe() {
            return "Removing " + this.stack + " as Blast Furnace Fuel";
        }
    }
}
