// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.mc1120.brewing;

import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.function.Function;
import java.util.List;
import crafttweaker.api.minecraft.CraftTweakerMC;
import crafttweaker.api.item.IItemStack;
import net.minecraft.item.ItemStack;
import crafttweaker.api.item.IIngredient;
import net.minecraftforge.common.brewing.IBrewingRecipe;

public class MultiBrewingRecipe implements IBrewingRecipe
{
    private final IIngredient input;
    private final IIngredient ingredient;
    private final ItemStack output;
    private final boolean visible;
    
    public MultiBrewingRecipe(final IIngredient input, final IIngredient[] ingredients, final IItemStack output, final boolean visible) {
        this.input = input;
        this.output = CraftTweakerMC.getItemStack(output);
        this.visible = visible;
        this.ingredient = this.readIngredientArray(ingredients);
    }
    
    public ItemStack getOutput(final ItemStack input, final ItemStack ingredient) {
        return (this.isInput(input) && this.isIngredient(ingredient)) ? this.getOutput() : ItemStack.field_190927_a;
    }
    
    public boolean isIngredient(final ItemStack tester) {
        return this.ingredient.matches(CraftTweakerMC.getIItemStackForMatching(tester));
    }
    
    public boolean isInput(final ItemStack tester) {
        return this.input.matches(CraftTweakerMC.getIItemStackForMatching(tester));
    }
    
    public ItemStack getOutput() {
        return this.output.func_77946_l();
    }
    
    public List<ItemStack> getInputs() {
        return this.input.getItems().stream().map((Function<? super Object, ?>)CraftTweakerMC::getItemStack).collect((Collector<? super Object, ?, List<ItemStack>>)Collectors.toList());
    }
    
    public List<ItemStack> getIngredients() {
        return this.ingredient.getItems().stream().map((Function<? super Object, ?>)CraftTweakerMC::getItemStack).collect((Collector<? super Object, ?, List<ItemStack>>)Collectors.toList());
    }
    
    public boolean isVisible() {
        return this.visible;
    }
    
    public boolean isValid() {
        return !this.input.getItems().isEmpty() && !this.ingredient.getItems().isEmpty() && this.output != ItemStack.field_190927_a;
    }
    
    public IIngredient readIngredientArray(final IIngredient[] ingredients) {
        if (ingredients.length == 0) {
            throw new IllegalArgumentException("Brewing ingredient list may not be empty");
        }
        if (ingredients.length == 1) {
            return ingredients[0];
        }
        IIngredient ing = ingredients[0];
        for (int i = 1; i < ingredients.length; ++i) {
            ing = ing.or(ingredients[i]);
        }
        return ing;
    }
}
