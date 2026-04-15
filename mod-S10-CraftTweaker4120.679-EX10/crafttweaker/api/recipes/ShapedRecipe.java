// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.api.recipes;

import java.util.Map;
import crafttweaker.api.world.IWorld;
import java.util.HashMap;
import crafttweaker.api.player.IPlayer;
import crafttweaker.api.item.IIngredient;
import crafttweaker.api.item.IItemStack;

@Deprecated
public class ShapedRecipe implements ICraftingRecipe
{
    private final int width;
    private final int height;
    private final byte[] posx;
    private final byte[] posy;
    private final boolean mirrored;
    private final IRecipeFunction function;
    private final IRecipeAction action;
    private final IItemStack output;
    private final IIngredient[] ingredients;
    private final String name;
    
    public ShapedRecipe(final IItemStack output, final IIngredient[][] ingredients, final IRecipeFunction function, final IRecipeAction action, final boolean mirrored) {
        this("", output, ingredients, function, action, mirrored);
    }
    
    public ShapedRecipe(final String name, final IItemStack output, final IIngredient[][] ingredients, final IRecipeFunction function, final IRecipeAction action, final boolean mirrored) {
        int numIngredients = 0;
        for (final IIngredient[] array : ingredients) {
            final IIngredient[] ingredient = array;
            for (final IIngredient anIngredient : array) {
                if (anIngredient != null) {
                    ++numIngredients;
                }
            }
        }
        this.posx = new byte[numIngredients];
        this.posy = new byte[numIngredients];
        this.output = output;
        this.ingredients = new IIngredient[numIngredients];
        this.function = function;
        this.action = action;
        this.name = name;
        int width1 = 0;
        final int height1 = ingredients.length;
        int ix = 0;
        for (int j = 0; j < ingredients.length; ++j) {
            final IIngredient[] row = ingredients[j];
            width1 = Math.max(width1, row.length);
            for (int i = 0; i < row.length; ++i) {
                if (row[i] != null) {
                    this.posx[ix] = (byte)i;
                    this.posy[ix] = (byte)j;
                    this.ingredients[ix] = row[i];
                    ++ix;
                }
            }
        }
        this.width = width1;
        this.height = height1;
        this.mirrored = mirrored;
    }
    
    public int getWidth() {
        return this.width;
    }
    
    public int getHeight() {
        return this.height;
    }
    
    public boolean isMirrored() {
        return this.mirrored;
    }
    
    public IIngredient[] getIngredients() {
        return this.ingredients;
    }
    
    public byte[] getIngredientsX() {
        return this.posx;
    }
    
    public byte[] getIngredientsY() {
        return this.posy;
    }
    
    @Override
    public IItemStack getOutput() {
        return this.output;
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
    
    @Override
    public boolean matches(final ICraftingInventory inventory) {
        if (inventory.getStackCount() != this.ingredients.length) {
            return false;
        }
        for (int i = 0; i <= inventory.getWidth() - this.width; ++i) {
            int j = 0;
        Label_0035:
            while (j <= inventory.getHeight() - this.height) {
                int k = 0;
                while (k < this.ingredients.length) {
                    final IItemStack item = inventory.getStack(this.posy[k] + j, this.posx[k] + i);
                    if (item != null) {
                        if (this.ingredients[k].matches(item)) {
                            ++k;
                            continue;
                        }
                    }
                    ++j;
                    continue Label_0035;
                }
                return true;
            }
        }
        if (this.mirrored) {
            for (int i = 0; i <= inventory.getWidth() - this.width; ++i) {
                int j = 0;
            Label_0163:
                while (j <= inventory.getHeight() - this.height) {
                    int k = 0;
                    while (k < this.ingredients.length) {
                        final IItemStack item = inventory.getStack(this.posy[k] + j, inventory.getWidth() - (this.posx[k] + i) - 1);
                        if (item != null) {
                            if (this.ingredients[k].matches(item)) {
                                ++k;
                                continue;
                            }
                        }
                        ++j;
                        continue Label_0163;
                    }
                    return true;
                }
            }
        }
        return false;
    }
    
    @Override
    public IItemStack getCraftingResult(final ICraftingInventory inventory) {
        final IItemStack[] stacks = new IItemStack[this.ingredients.length];
        for (int i = 0; i <= inventory.getWidth() - this.width; ++i) {
            int j = 0;
        Label_0029:
            while (j <= inventory.getHeight() - this.height) {
                int k = 0;
                while (k < this.ingredients.length) {
                    final IItemStack item = inventory.getStack(this.posy[k] + j, this.posx[k] + i);
                    if (item != null) {
                        if (this.ingredients[k].matches(item)) {
                            stacks[k] = item;
                            ++k;
                            continue;
                        }
                    }
                    ++j;
                    continue Label_0029;
                }
                return this.doRecipe(inventory, stacks, i, j, this.output, false);
            }
        }
        if (this.mirrored) {
            for (int i = 0; i <= inventory.getWidth() - this.width; ++i) {
                int j = 0;
            Label_0179:
                while (j <= inventory.getHeight() - this.height) {
                    int k = 0;
                    while (k < this.ingredients.length) {
                        final IItemStack item = inventory.getStack(this.posy[k] + j, inventory.getWidth() - (this.posx[k] + i) - 1);
                        if (item != null) {
                            if (this.ingredients[k].matches(item)) {
                                stacks[k] = item;
                                ++k;
                                continue;
                            }
                        }
                        ++j;
                        continue Label_0179;
                    }
                    return this.doRecipe(inventory, stacks, i, j, this.output, true);
                }
            }
        }
        return null;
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
    
    @Override
    public void applyTransformers(final ICraftingInventory inventory, final IPlayer byPlayer) {
        final IItemStack[] stacks = new IItemStack[this.ingredients.length];
        for (int i = 0; i <= inventory.getWidth() - this.width; ++i) {
            int j = 0;
        Label_0031:
            while (j <= inventory.getHeight() - this.height) {
                int k = 0;
                while (k < this.ingredients.length) {
                    final IItemStack item = inventory.getStack(this.posy[k] + j, this.posx[k] + i);
                    if (item != null) {
                        if (this.ingredients[k].matches(item)) {
                            stacks[k] = item;
                            ++k;
                            continue;
                        }
                    }
                    ++j;
                    continue Label_0031;
                }
                this.doRecipeTransformers(inventory, stacks, i, j, false, byPlayer);
                return;
            }
        }
        if (this.mirrored) {
            for (int i = 0; i <= inventory.getWidth() - this.width; ++i) {
                int j = 0;
            Label_0182:
                while (j <= inventory.getHeight() - this.height) {
                    int k = 0;
                    while (k < this.ingredients.length) {
                        final IItemStack item = inventory.getStack(this.posy[k] + j, inventory.getWidth() - (this.posx[k] + i) - 1);
                        if (item != null) {
                            if (this.ingredients[k].matches(item)) {
                                stacks[k] = item;
                                ++k;
                                continue;
                            }
                        }
                        ++j;
                        continue Label_0182;
                    }
                    this.doRecipeTransformers(inventory, stacks, i, j, true, byPlayer);
                    return;
                }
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
        result.append("recipes.addShaped(");
        if (this.output != null) {
            result.append(this.output);
        }
        else {
            result.append("null");
        }
        result.append(", [");
        final IIngredient[][] ingredientsArray = new IIngredient[this.height][this.width];
        for (int i = 0; i < this.ingredients.length; ++i) {
            ingredientsArray[this.posy[i]][this.posx[i]] = this.ingredients[i];
        }
        for (int i = 0; i < ingredientsArray.length; ++i) {
            if (i > 0) {
                result.append(", ");
            }
            result.append("[");
            for (int j = 0; j < ingredientsArray[i].length; ++j) {
                if (j > 0) {
                    result.append(", ");
                }
                result.append(ingredientsArray[i][j]);
            }
            result.append("]");
        }
        result.append("]);");
        return result.toString();
    }
    
    private IItemStack doRecipe(final ICraftingInventory inventory, final IItemStack[] stacks, final int offx, final int offy, IItemStack output, final boolean mirrored) {
        if (this.function != null) {
            final Map<String, IItemStack> tagged = new HashMap<String, IItemStack>();
            for (int k = 0; k < this.ingredients.length; ++k) {
                if (this.ingredients[k].getMark() != null) {
                    tagged.put(this.ingredients[k].getMark(), stacks[k]);
                }
            }
            output = this.function.process(output, tagged, new CraftingInfo(inventory, null));
            System.out.println("Ouput: " + output);
        }
        if (output == null) {
            return null;
        }
        return output;
    }
    
    private void doRecipeTransformers(final ICraftingInventory inventory, final IItemStack[] stacks, final int offx, final int offy, final boolean mirrored, final IPlayer byPlayer) {
        for (int i = 0; i < this.ingredients.length; ++i) {
            final IItemStack transformed = this.ingredients[i].applyNewTransform(stacks[i]);
            if (transformed != stacks[i]) {
                if (mirrored) {
                    inventory.setStack(offy + this.posy[i], inventory.getWidth() - (offx + this.posx[i]) - 1, transformed);
                }
                else {
                    inventory.setStack(offy + this.posy[i], offx + this.posx[i], transformed);
                }
            }
        }
    }
    
    public IRecipeAction getAction() {
        return this.action;
    }
}
