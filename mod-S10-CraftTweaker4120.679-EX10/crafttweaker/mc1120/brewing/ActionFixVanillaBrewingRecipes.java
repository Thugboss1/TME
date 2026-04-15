// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.mc1120.brewing;

import java.util.function.Predicate;
import net.minecraftforge.common.brewing.VanillaBrewingRecipe;
import net.minecraftforge.common.brewing.IBrewingRecipe;
import crafttweaker.api.item.IIngredient;
import net.minecraft.util.Tuple;
import java.util.List;

public class ActionFixVanillaBrewingRecipes implements IBrewingAction
{
    private final List<Tuple<IIngredient, IIngredient>> toRemoveRecipes;
    private final List<IBrewingRecipe> allBrewingRecipes;
    
    public ActionFixVanillaBrewingRecipes(final List<Tuple<IIngredient, IIngredient>> toRemoveRecipes, final List<IBrewingRecipe> allBrewingRecipes) {
        this.toRemoveRecipes = toRemoveRecipes;
        this.allBrewingRecipes = allBrewingRecipes;
    }
    
    @Override
    public void apply() {
        this.allBrewingRecipes.removeIf(VanillaBrewingRecipe.class::isInstance);
        this.allBrewingRecipes.add((IBrewingRecipe)new VanillaBrewingPlus(this.toRemoveRecipes));
    }
    
    @Override
    public String describe() {
        return "Fixing Vanilla Brewing Recipes";
    }
}
