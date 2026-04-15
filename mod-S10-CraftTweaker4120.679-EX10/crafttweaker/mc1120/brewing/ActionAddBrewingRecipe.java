// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.mc1120.brewing;

import net.minecraftforge.common.brewing.IBrewingRecipe;
import net.minecraftforge.common.brewing.BrewingRecipeRegistry;
import crafttweaker.CraftTweakerAPI;
import crafttweaker.api.item.IItemStack;
import crafttweaker.api.item.IIngredient;

public class ActionAddBrewingRecipe implements IBrewingAction
{
    private final MultiBrewingRecipe recipe;
    private final String outName;
    private final boolean valid;
    
    public ActionAddBrewingRecipe(final IIngredient input, final IIngredient[] ingredients, final IItemStack output, final boolean hidden) {
        this.outName = output.toString();
        this.recipe = new MultiBrewingRecipe(input, ingredients, output, !hidden);
        this.valid = this.recipe.isValid();
    }
    
    @Override
    public void apply() {
        if (!this.valid) {
            CraftTweakerAPI.logError(String.format("Brewing recipe for %s is invalid", this.outName));
            return;
        }
        BrewingRecipeRegistry.addRecipe((IBrewingRecipe)this.recipe);
    }
    
    @Override
    public String describe() {
        return "Adding brewing recipe for " + this.outName + ", Registry size now: " + BrewingRecipeRegistry.getRecipes().size();
    }
}
