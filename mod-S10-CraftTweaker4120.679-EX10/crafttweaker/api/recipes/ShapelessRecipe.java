// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.api.recipes;

import crafttweaker.api.player.IPlayer;
import java.util.Map;
import crafttweaker.api.world.IWorld;
import java.util.HashMap;
import crafttweaker.api.item.IIngredient;
import crafttweaker.api.item.IItemStack;

@Deprecated
public class ShapelessRecipe implements ICraftingRecipe
{
    private final IItemStack output;
    private final IRecipeFunction function;
    private final IRecipeAction action;
    private final IIngredient[] ingredients;
    private final String name;
    
    public ShapelessRecipe(final IItemStack output, final IIngredient[] ingredients, final IRecipeFunction function, final IRecipeAction action) {
        this("shapeless_" + output.getName() + "_" + output.getDamage(), output, ingredients, function, action);
    }
    
    public ShapelessRecipe(final String name, final IItemStack output, final IIngredient[] ingredients, final IRecipeFunction function, final IRecipeAction action) {
        this.output = output;
        this.function = function;
        this.ingredients = ingredients;
        this.action = action;
        this.name = name;
    }
    
    private static RecipeMatching matchShapeless(final IIngredient[] recipe, final ICraftingInventory ingredients) {
        int numItems = 0;
        for (int i = 0; i < ingredients.getSize(); ++i) {
            if (ingredients.getStack(i) != null) {
                ++numItems;
            }
        }
        if (numItems != recipe.length) {
            return null;
        }
        final IItemStack[] matched = new IItemStack[recipe.length];
        final int[] indices = new int[recipe.length];
    Label_0143:
        for (int j = 0; j < ingredients.getSize(); ++j) {
            final IItemStack ingredient = ingredients.getStack(j);
            if (ingredient != null) {
                for (int k = 0; k < recipe.length; ++k) {
                    if (matched[k] == null) {
                        if (recipe[k].matches(ingredient)) {
                            matched[k] = ingredient;
                            indices[k] = j;
                            continue Label_0143;
                        }
                    }
                }
                return null;
            }
        }
        return new RecipeMatching(matched, indices);
    }
    
    public int getSize() {
        return this.ingredients.length;
    }
    
    public IIngredient[] getIngredients() {
        return this.ingredients;
    }
    
    @Override
    public IItemStack getOutput() {
        return this.output;
    }
    
    @Override
    public boolean matches(final ICraftingInventory inventory) {
        return matchShapeless(this.ingredients, inventory) != null;
    }
    
    @Override
    public IItemStack getCraftingResult(final ICraftingInventory inventory) {
        final RecipeMatching matching = matchShapeless(this.ingredients, inventory);
        IItemStack actualOutput = this.output;
        if (this.function != null) {
            final Map<String, IItemStack> map = new HashMap<String, IItemStack>();
            for (int i = 0; i < this.ingredients.length; ++i) {
                if (this.ingredients[i].getMark() != null) {
                    map.put(this.ingredients[i].getMark(), matching.inputs[i]);
                }
            }
            actualOutput = this.function.process(actualOutput, map, new CraftingInfo(inventory, null));
        }
        if (actualOutput == null) {
            return null;
        }
        return actualOutput;
    }
    
    @Override
    public void applyTransformers(final ICraftingInventory inventory, final IPlayer byPlayer) {
        final RecipeMatching matching = matchShapeless(this.ingredients, inventory);
        for (int i = 0; i < this.ingredients.length; ++i) {
            final IIngredient ingredient = this.ingredients[i];
            final IItemStack transformed = ingredient.applyNewTransform(matching.inputs[i]);
            if (transformed != matching.inputs[i]) {
                inventory.setStack(matching.indices[i], transformed);
            }
        }
    }
    
    @Override
    public IIngredient[] getIngredients1D() {
        return new IIngredient[0];
    }
    
    @Override
    public IIngredient[][] getIngredients2D() {
        return new IIngredient[0][];
    }
    
    @Override
    public boolean isHidden() {
        return false;
    }
    
    @Override
    public boolean isShaped() {
        return false;
    }
    
    @Override
    public String toCommandString() {
        final StringBuilder result = new StringBuilder();
        result.append("recipes.addShapeless(");
        if (this.output != null) {
            result.append(this.output);
        }
        else {
            result.append("null");
        }
        result.append(", [");
        for (int i = 0; i < this.ingredients.length; ++i) {
            if (i > 0) {
                result.append(", ");
            }
            result.append(this.ingredients[i]);
        }
        result.append("]);");
        return result.toString();
    }
    
    @Override
    public boolean hasTransformers() {
        for (final IIngredient ingredient : this.ingredients) {
            if (ingredient.hasNewTransformers()) {
                return true;
            }
        }
        return false;
    }
    
    @Override
    public boolean hasRecipeAction() {
        return false;
    }
    
    @Override
    public boolean hasRecipeFunction() {
        return false;
    }
    
    public IRecipeAction getAction() {
        return this.action;
    }
    
    @Override
    public String getName() {
        return this.name;
    }
    
    @Override
    public String getFullResourceName() {
        return null;
    }
    
    @Override
    public String getResourceDomain() {
        return null;
    }
    
    private static class RecipeMatching
    {
        public final IItemStack[] inputs;
        public final int[] indices;
        
        public RecipeMatching(final IItemStack[] inputs, final int[] indices) {
            this.inputs = inputs;
            this.indices = indices;
        }
    }
}
