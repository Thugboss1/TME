// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.mc1120.brewing;

import net.minecraft.item.ItemStack;
import crafttweaker.api.minecraft.CraftTweakerMC;
import net.minecraftforge.common.brewing.IBrewingRecipe;
import java.util.List;
import crafttweaker.api.item.IIngredient;

public class ActionRemoveBrewingRecipe implements IBrewingAction
{
    private final IIngredient input;
    private final IIngredient ingredient;
    private final List<IBrewingRecipe> allBrewingRecipes;
    
    public ActionRemoveBrewingRecipe(final IIngredient input, final IIngredient ingredient, final List<IBrewingRecipe> allBrewingRecipes) {
        this.input = input;
        this.ingredient = ingredient;
        this.allBrewingRecipes = allBrewingRecipes;
    }
    
    @Override
    public void apply() {
        final ItemStack _input = CraftTweakerMC.getItemStack(this.input);
        final ItemStack _ingredient = CraftTweakerMC.getItemStack(this.ingredient);
        this.allBrewingRecipes.removeIf(it -> it.getClass() != VanillaBrewingPlus.class && !it.getOutput(_input, _ingredient).func_190926_b());
    }
    
    @Override
    public String describe() {
        return "Removing Brewing Recipes for input: " + this.input.toCommandString() + ", ingredient: " + this.ingredient.toCommandString();
    }
}
