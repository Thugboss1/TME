// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.mc1120.furnace;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import crafttweaker.api.recipes.FurnaceRecipe;
import crafttweaker.mc1120.item.MCItemStack;
import crafttweaker.api.recipes.IFurnaceRecipe;
import net.minecraft.item.crafting.FurnaceRecipes;
import net.minecraft.tileentity.TileEntityFurnace;
import crafttweaker.IAction;
import crafttweaker.mc1120.actions.ActionSetFuel;
import net.minecraft.item.ItemStack;
import crafttweaker.api.minecraft.CraftTweakerMC;
import crafttweaker.CraftTweakerAPI;
import crafttweaker.mc1120.actions.ActionFurnaceRemoveAllRecipes;
import crafttweaker.mc1120.actions.ActionFurnaceRemoveRecipe;
import stanhebben.zenscript.annotations.Optional;
import crafttweaker.api.item.IIngredient;
import crafttweaker.mc1120.actions.IActionFurnaceRemoval;
import crafttweaker.mc1120.actions.ActionAddFurnaceRecipe;
import java.util.List;
import crafttweaker.api.item.IItemStack;
import java.util.Map;
import crafttweaker.api.recipes.IFurnaceManager;

public class MCFurnaceManager implements IFurnaceManager
{
    public static final Map<IItemStack, Integer> fuelMap;
    public static List<ActionAddFurnaceRecipe> recipesToAdd;
    public static List<IActionFurnaceRemoval> recipesToRemove;
    
    @Override
    public void remove(final IIngredient output, @Optional final IIngredient input) {
        if (output == null) {
            throw new IllegalArgumentException("output cannot be null");
        }
        MCFurnaceManager.recipesToRemove.add(new ActionFurnaceRemoveRecipe(output, input));
    }
    
    @Override
    public void removeAll() {
        MCFurnaceManager.recipesToRemove.add(new ActionFurnaceRemoveAllRecipes());
    }
    
    @Override
    public void addRecipe(final IItemStack output, final IIngredient input, @Optional final double xp) {
        final List<IItemStack> items = input.getItems();
        if (items == null) {
            CraftTweakerAPI.logError("Cannot turn " + input.toString() + " into a furnace recipe");
            return;
        }
        final ItemStack[] items2 = CraftTweakerMC.getItemStacks(items);
        final ItemStack output2 = CraftTweakerMC.getItemStack(output);
        MCFurnaceManager.recipesToAdd.add(new ActionAddFurnaceRecipe(input, items2, output2, xp));
    }
    
    @Override
    public void setFuel(final IIngredient item, final int fuel) {
        CraftTweakerAPI.apply(new ActionSetFuel(new SetFuelPattern(item, fuel)));
    }
    
    @Override
    public int getFuel(final IItemStack item) {
        return TileEntityFurnace.func_145952_a(CraftTweakerMC.getItemStack(item));
    }
    
    @Override
    public IItemStack getSmeltingResult(final IItemStack stack) {
        return CraftTweakerMC.getIItemStack(FurnaceRecipes.func_77602_a().func_151395_a(CraftTweakerMC.getItemStack(stack)));
    }
    
    @Override
    public List<IFurnaceRecipe> getAll() {
        return (List)FurnaceRecipes.func_77602_a().func_77599_b().entrySet().stream().filter(ent -> {
            if (!ent.getValue().func_190926_b() && !ent.getKey().func_190926_b()) {
                return true;
            }
            else {
                CraftTweakerAPI.logWarning("Furnace recipe from " + ent.getKey() + " to " + ent.getValue() + " has a empty stack.");
                return false;
            }
        }).map(ent -> new FurnaceRecipe(MCItemStack.createNonCopy(ent.getKey()), MCItemStack.createNonCopy(ent.getValue()), FurnaceRecipes.func_77602_a().func_151398_b((ItemStack)ent.getValue()))).collect(Collectors.toList());
    }
    
    static {
        fuelMap = new HashMap<IItemStack, Integer>();
        MCFurnaceManager.recipesToAdd = new ArrayList<ActionAddFurnaceRecipe>();
        MCFurnaceManager.recipesToRemove = new ArrayList<IActionFurnaceRemoval>();
    }
}
