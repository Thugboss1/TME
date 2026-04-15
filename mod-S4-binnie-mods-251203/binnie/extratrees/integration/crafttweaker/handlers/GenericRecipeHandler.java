// 
// Decompiled by Procyon v0.6.0
// 

package binnie.extratrees.integration.crafttweaker.handlers;

import net.minecraftforge.fluids.FluidStack;
import java.util.Iterator;
import java.util.Collection;
import crafttweaker.IAction;
import crafttweaker.CraftTweakerAPI;
import java.util.List;
import binnie.core.util.ItemStackUtil;
import java.util.LinkedList;
import binnie.core.api.ICraftingManager;
import binnie.core.api.IBinnieRecipe;
import net.minecraft.item.ItemStack;

public class GenericRecipeHandler
{
    public static <R extends IBinnieRecipe, M extends ICraftingManager<R>> void removeRecipe(final ItemStack output, final M manager) {
        final Collection<R> recipes = manager.recipes();
        final List<R> recipeToRemove = new LinkedList<R>();
        for (final R recipe : recipes) {
            for (final Object o : recipe.getOutputs()) {
                if (o instanceof ItemStack) {
                    final ItemStack itemStack = (ItemStack)o;
                    if (ItemStackUtil.isItemEqual(itemStack, output, true, false)) {
                        recipeToRemove.add(recipe);
                        break;
                    }
                    continue;
                }
            }
        }
        CraftTweakerAPI.apply((IAction)new Remove((List<IBinnieRecipe>)recipeToRemove, manager));
    }
    
    public static <R extends IBinnieRecipe, M extends ICraftingManager<R>> void removeRecipeInput(final ItemStack input, final M manager) {
        final Collection<R> recipes = manager.recipes();
        final List<R> recipeToRemove = new LinkedList<R>();
        for (final R recipe : recipes) {
            for (final Object o : recipe.getInputs()) {
                if (o instanceof ItemStack) {
                    final ItemStack itemStack = (ItemStack)o;
                    if (ItemStackUtil.isItemEqual(itemStack, input, true, false)) {
                        recipeToRemove.add(recipe);
                        break;
                    }
                    continue;
                }
            }
        }
        CraftTweakerAPI.apply((IAction)new Remove((List<IBinnieRecipe>)recipeToRemove, manager));
    }
    
    public static <R extends IBinnieRecipe, M extends ICraftingManager<R>> void removeRecipe(final FluidStack output, final M manager) {
        final Collection<R> recipes = manager.recipes();
        final List<R> recipeToRemove = new LinkedList<R>();
        for (final R recipe : recipes) {
            for (final Object o : recipe.getOutputs()) {
                if (o instanceof FluidStack) {
                    final FluidStack fluidStack = (FluidStack)o;
                    if (fluidStack.isFluidEqual(output)) {
                        recipeToRemove.add(recipe);
                        break;
                    }
                    continue;
                }
            }
        }
        CraftTweakerAPI.apply((IAction)new Remove((List<IBinnieRecipe>)recipeToRemove, manager));
    }
    
    public static <R extends IBinnieRecipe, M extends ICraftingManager<R>> void removeRecipeInput(final FluidStack input, final M manager) {
        final Collection<R> recipes = manager.recipes();
        final List<R> recipeToRemove = new LinkedList<R>();
        for (final R recipe : recipes) {
            for (final Object o : recipe.getInputs()) {
                if (o instanceof FluidStack) {
                    final FluidStack fluidStack = (FluidStack)o;
                    if (fluidStack.isFluidEqual(input)) {
                        recipeToRemove.add(recipe);
                        break;
                    }
                    continue;
                }
            }
        }
        CraftTweakerAPI.apply((IAction)new Remove((List<IBinnieRecipe>)recipeToRemove, manager));
    }
    
    public static <R extends IBinnieRecipe, M extends ICraftingManager<R>> void addRecipe(final R recipe, final M manager) {
        CraftTweakerAPI.apply((IAction)new Add(recipe, manager));
    }
    
    private static class Add<R extends IBinnieRecipe, M extends ICraftingManager<R>> implements IAction
    {
        private final R recipe;
        private final M manager;
        
        public Add(final R recipe, final M manager) {
            this.recipe = recipe;
            this.manager = manager;
        }
        
        public void apply() {
            this.manager.addRecipe(this.recipe);
        }
        
        public String describe() {
            return "Adding " + this.manager.toString() + " recipe for " + this.recipe.toString();
        }
    }
    
    private static class Remove<R extends IBinnieRecipe, M extends ICraftingManager<R>> implements IAction
    {
        private final List<R> recipes;
        private final M manager;
        
        public Remove(final List<R> recipes, final M manager) {
            this.recipes = recipes;
            this.manager = manager;
        }
        
        public void apply() {
            this.recipes.removeIf(recipe -> !this.manager.removeRecipe((R)recipe));
        }
        
        public String describe() {
            return "Removing " + this.manager.toString() + " recipe for " + this.recipes.toString();
        }
    }
}
