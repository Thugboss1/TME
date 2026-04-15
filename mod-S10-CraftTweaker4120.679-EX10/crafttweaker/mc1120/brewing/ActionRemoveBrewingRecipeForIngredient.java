// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.mc1120.brewing;

import net.minecraft.item.ItemStack;
import crafttweaker.api.minecraft.CraftTweakerMC;
import net.minecraftforge.common.brewing.IBrewingRecipe;
import java.util.List;
import crafttweaker.api.item.IItemStack;

public class ActionRemoveBrewingRecipeForIngredient implements IBrewingAction
{
    private final IItemStack ingredient;
    private final List<IBrewingRecipe> allBrewingRecipes;
    
    public ActionRemoveBrewingRecipeForIngredient(final IItemStack ingredient, final List<IBrewingRecipe> allBrewingRecipes) {
        this.ingredient = ingredient;
        this.allBrewingRecipes = allBrewingRecipes;
    }
    
    @Override
    public void apply() {
        final ItemStack _ingredient = CraftTweakerMC.getItemStack(this.ingredient);
        this.allBrewingRecipes.removeIf(it -> it.getClass() != VanillaBrewingPlus.class && it.isIngredient(_ingredient));
    }
    
    @Override
    public String describe() {
        return "Removing brewing recipes for ingredient: " + this.ingredient.toCommandString();
    }
}
