// 
// Decompiled by Procyon v0.6.0
// 

package binnie.extratrees.integration.crafttweaker.handlers;

import binnie.extratrees.machines.brewery.recipes.BrewedGrainRecipe;
import crafttweaker.api.oredict.IOreDictEntry;
import stanhebben.zenscript.annotations.ZenMethod;
import net.minecraft.item.ItemStack;
import net.minecraftforge.fluids.FluidStack;
import binnie.extratrees.api.recipes.ExtraTreesRecipeManager;
import binnie.extratrees.machines.brewery.recipes.BreweryRecipe;
import binnie.extratrees.items.ExtraTreeItems;
import crafttweaker.api.item.IIngredient;
import binnie.extratrees.integration.crafttweaker.CraftTweakerUtil;
import stanhebben.zenscript.annotations.Optional;
import crafttweaker.api.item.IItemStack;
import crafttweaker.api.liquid.ILiquidStack;
import stanhebben.zenscript.annotations.ZenClass;
import crafttweaker.annotations.ZenRegister;

@ZenRegister
@ZenClass("mods.extratrees.Brewery")
public class BreweryRecipeHandler extends GenericRecipeHandler
{
    @ZenMethod
    public static void addRecipe(final ILiquidStack input, final ILiquidStack output, @Optional final IItemStack yeast) {
        final FluidStack inputStack = CraftTweakerUtil.getLiquidStack((IIngredient)input);
        final FluidStack outputStack = CraftTweakerUtil.getLiquidStack((IIngredient)output);
        ItemStack yeastStack = ExtraTreeItems.YEAST.get(1);
        if (yeast != null) {
            yeastStack = CraftTweakerUtil.getItemStack((IIngredient)yeast);
        }
        GenericRecipeHandler.addRecipe(new BreweryRecipe(inputStack, outputStack, yeastStack), ExtraTreesRecipeManager.breweryManager);
    }
    
    @ZenMethod
    public static void addGrainRecipe(final IOreDictEntry grainOreName, final ILiquidStack output, @Optional final IOreDictEntry ingredientOreName, @Optional final IItemStack yeast) {
        final FluidStack outputStack = CraftTweakerUtil.getLiquidStack((IIngredient)output);
        ItemStack yeastStack = ExtraTreeItems.YEAST.get(1);
        if (yeast != null) {
            yeastStack = CraftTweakerUtil.getItemStack((IIngredient)yeast);
        }
        GenericRecipeHandler.addRecipe(new BrewedGrainRecipe(outputStack, grainOreName.getName(), ingredientOreName.getName(), yeastStack), ExtraTreesRecipeManager.breweryManager);
    }
    
    @ZenMethod
    public static void remove(final IIngredient ingredient) {
        if (ingredient instanceof IItemStack) {
            GenericRecipeHandler.removeRecipe(CraftTweakerUtil.getItemStack(ingredient), ExtraTreesRecipeManager.breweryManager);
        }
        else if (ingredient instanceof ILiquidStack) {
            GenericRecipeHandler.removeRecipe(CraftTweakerUtil.getLiquidStack(ingredient), ExtraTreesRecipeManager.breweryManager);
        }
    }
    
    @ZenMethod
    public static void removeInput(final IIngredient ingredient) {
        if (ingredient instanceof IItemStack) {
            GenericRecipeHandler.removeRecipeInput(CraftTweakerUtil.getItemStack(ingredient), ExtraTreesRecipeManager.breweryManager);
        }
        else if (ingredient instanceof ILiquidStack) {
            GenericRecipeHandler.removeRecipeInput(CraftTweakerUtil.getLiquidStack(ingredient), ExtraTreesRecipeManager.breweryManager);
        }
    }
}
