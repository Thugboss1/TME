// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.mc1120.brewing;

import crafttweaker.mc1120.util.CraftTweakerHacks;
import net.minecraftforge.common.brewing.BrewingRecipeRegistry;
import java.util.ArrayList;
import crafttweaker.api.item.IngredientAny;
import crafttweaker.api.item.IItemStack;
import net.minecraftforge.common.brewing.IBrewingRecipe;
import crafttweaker.api.item.IIngredient;
import net.minecraft.util.Tuple;
import java.util.List;
import crafttweaker.api.recipes.IBrewingManager;

public class MCBrewing implements IBrewingManager
{
    private static final List<Tuple<IIngredient, IIngredient>> toRemoveVanillaRecipes;
    private static final List<IBrewingRecipe> allBrewingRecipes;
    public static final List<IBrewingAction> brewingActions;
    
    @Override
    public void addBrew(final IIngredient input, final IIngredient ingredient, final IItemStack output, final boolean hidden) {
        MCBrewing.brewingActions.add(new ActionAddBrewingRecipe(input, new IIngredient[] { ingredient }, output, hidden));
    }
    
    @Override
    public void addBrew(final IIngredient input, final IIngredient[] ingredients, final IItemStack output, final boolean hidden) {
        MCBrewing.brewingActions.add(new ActionAddBrewingRecipe(input, ingredients, output, hidden));
    }
    
    @Override
    public void removeRecipe(final IItemStack input, final IItemStack ingredient) {
        addFixVanillaRecipesAction();
        MCBrewing.toRemoveVanillaRecipes.add((Tuple<IIngredient, IIngredient>)new Tuple((Object)input, (Object)ingredient));
        MCBrewing.brewingActions.add(new ActionRemoveBrewingRecipe(input, ingredient, MCBrewing.allBrewingRecipes));
    }
    
    @Override
    public void removeRecipe(final IItemStack ingredient) {
        addFixVanillaRecipesAction();
        MCBrewing.toRemoveVanillaRecipes.add((Tuple<IIngredient, IIngredient>)new Tuple((Object)IngredientAny.INSTANCE, (Object)ingredient));
        MCBrewing.brewingActions.add(new ActionRemoveBrewingRecipeForIngredient(ingredient, MCBrewing.allBrewingRecipes));
    }
    
    private static void addFixVanillaRecipesAction() {
        if (MCBrewing.toRemoveVanillaRecipes.isEmpty()) {
            MCBrewing.brewingActions.add(new ActionFixVanillaBrewingRecipes(MCBrewing.toRemoveVanillaRecipes, MCBrewing.allBrewingRecipes));
        }
    }
    
    static {
        toRemoveVanillaRecipes = new ArrayList<Tuple<IIngredient, IIngredient>>();
        allBrewingRecipes = CraftTweakerHacks.getPrivateStaticObject(BrewingRecipeRegistry.class, "recipes");
        brewingActions = new ArrayList<IBrewingAction>();
    }
}
