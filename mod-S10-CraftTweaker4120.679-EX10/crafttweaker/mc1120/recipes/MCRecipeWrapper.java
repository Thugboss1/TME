// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.mc1120.recipes;

import crafttweaker.api.player.IPlayer;
import javax.annotation.Nullable;
import net.minecraft.util.ResourceLocation;
import java.util.List;
import java.util.Iterator;
import crafttweaker.api.item.IIngredient;
import crafttweaker.api.item.IItemStack;
import net.minecraft.item.ItemStack;
import net.minecraft.world.World;
import net.minecraft.inventory.InventoryCrafting;
import net.minecraftforge.common.crafting.IShapedRecipe;
import crafttweaker.api.recipes.IRecipeAction;
import crafttweaker.api.recipes.IRecipeFunction;
import net.minecraft.item.crafting.Ingredient;
import net.minecraft.util.NonNullList;
import crafttweaker.api.minecraft.CraftTweakerMC;
import net.minecraft.item.crafting.IRecipe;

public class MCRecipeWrapper extends MCRecipeBase
{
    private final IRecipe recipe;
    private final boolean isShaped;
    
    MCRecipeWrapper(final IRecipe recipe) {
        super(CraftTweakerMC.getIItemStack(recipe.func_77571_b()), (NonNullList<Ingredient>)recipe.func_192400_c(), null, null, recipe.func_192399_d());
        this.recipe = recipe;
        this.isShaped = (recipe instanceof IShapedRecipe);
    }
    
    public boolean func_77569_a(final InventoryCrafting inv, final World worldIn) {
        return this.recipe.func_77569_a(inv, worldIn);
    }
    
    public ItemStack func_77572_b(final InventoryCrafting inv) {
        return this.recipe.func_77572_b(inv);
    }
    
    public boolean func_194133_a(final int width, final int height) {
        return this.recipe.func_194133_a(width, height);
    }
    
    public NonNullList<ItemStack> func_179532_b(final InventoryCrafting inv) {
        return (NonNullList<ItemStack>)this.recipe.func_179532_b(inv);
    }
    
    public String toCommandString() {
        final StringBuilder commandString = new StringBuilder("recipes.addShape");
        if (this.isShaped) {
            final IShapedRecipe shapedRecipe = (IShapedRecipe)this.recipe;
            final int width = shapedRecipe.getRecipeWidth();
            final int height = shapedRecipe.getRecipeHeight();
            commandString.append("d(\"").append(this.getRegistryName()).append("\", ");
            final IItemStack output = this.getOutput();
            commandString.append((output == null) ? "null" : output.toCommandString()).append(", [");
            if (height > 0 && width > 0) {
                for (int row = 0; row < height; ++row) {
                    commandString.append("[");
                    for (int column = 0; column < width; ++column) {
                        final IIngredient ingredient = CraftTweakerMC.getIIngredient(shapedRecipe.func_192400_c().get(row * width + column));
                        commandString.append((ingredient == null) ? "null" : ingredient.toCommandString()).append(", ");
                    }
                    commandString.deleteCharAt(commandString.length() - 1);
                    commandString.deleteCharAt(commandString.length() - 1);
                    commandString.append("], ");
                }
                commandString.deleteCharAt(commandString.length() - 1);
                commandString.deleteCharAt(commandString.length() - 1);
            }
        }
        else {
            commandString.append("less(\"").append(this.getRegistryName()).append("\", ");
            final IItemStack output2 = this.getOutput();
            commandString.append((output2 == null) ? "null" : output2.toCommandString()).append(", [");
            if (!this.recipe.func_192400_c().isEmpty()) {
                for (final Ingredient ingredient2 : this.recipe.func_192400_c()) {
                    final IIngredient iIngredient = CraftTweakerMC.getIIngredient(ingredient2);
                    commandString.append((iIngredient == null) ? "null" : iIngredient.toCommandString()).append(", ");
                }
                commandString.deleteCharAt(commandString.length() - 1);
                commandString.deleteCharAt(commandString.length() - 1);
            }
        }
        return commandString.append("]);").toString();
    }
    
    public boolean hasTransformers() {
        return false;
    }
    
    public IIngredient[] getIngredients1D() {
        return CraftTweakerMC.getIIngredients((List<Ingredient>)this.ingredientList);
    }
    
    public IIngredient[][] getIngredients2D() {
        final IIngredient[] ingredients = this.getIngredients1D();
        if (ingredients.length == 0) {
            return new IIngredient[0][0];
        }
        if (!this.isShaped) {
            return new IIngredient[][] { ingredients };
        }
        final IShapedRecipe shapedRecipe = (IShapedRecipe)this.recipe;
        final int heigth = shapedRecipe.getRecipeHeight();
        final int width = shapedRecipe.getRecipeWidth();
        final IIngredient[][] out = new IIngredient[heigth][width];
        for (int row = 0; row < heigth; ++row) {
            for (int column = 0; column < width; ++column) {
                out[row][column] = ingredients[row * width + column];
            }
        }
        return out;
    }
    
    public boolean isShaped() {
        return this.isShaped;
    }
    
    @Nullable
    @Override
    public ResourceLocation getRegistryName() {
        return this.recipe.getRegistryName();
    }
    
    @Override
    public void applyTransformers(final InventoryCrafting inventory, final IPlayer byPlayer) {
    }
    
    @Override
    public MCRecipeBase update() {
        return this;
    }
}
