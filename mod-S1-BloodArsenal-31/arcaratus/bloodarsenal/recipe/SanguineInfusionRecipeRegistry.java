// 
// Decompiled by Procyon v0.6.0
// 

package arcaratus.bloodarsenal.recipe;

import java.util.ArrayList;
import java.util.Iterator;
import org.apache.commons.lang3.tuple.Pair;
import net.minecraft.item.ItemStack;
import java.util.List;

public class SanguineInfusionRecipeRegistry
{
    private static List<RecipeSanguineInfusion> infusionRecipes;
    private static List<Class> blacklistedClasses;
    
    @SafeVarargs
    public static void registerSanguineInfusionRecipe(final ItemStack output, final int lpCost, final ItemStack infuse, final Pair<Object, Integer>... inputs) {
        final RecipeSanguineInfusion recipe = new RecipeSanguineInfusion(output, lpCost, infuse, inputs);
        SanguineInfusionRecipeRegistry.infusionRecipes.add(recipe);
    }
    
    @SafeVarargs
    public static void registerModificationRecipe(final int lpCost, final String modifierKey, final int levelMultiplier, final Pair<Object, Integer>... inputs) {
        final RecipeSanguineInfusion recipe = new RecipeSanguineInfusion(lpCost, modifierKey, inputs).setLevelMultiplier(levelMultiplier);
        SanguineInfusionRecipeRegistry.infusionRecipes.add(recipe);
    }
    
    @SafeVarargs
    public static void registerModificationRecipe(final int lpCost, final String modifierKey, final int levelMultiplier, final Class specialClass, final Pair<Object, Integer>... inputs) {
        final RecipeSanguineInfusion recipe = new RecipeSanguineInfusion(lpCost, modifierKey, inputs).setLevelMultiplier(levelMultiplier);
        SanguineInfusionRecipeRegistry.infusionRecipes.add(recipe);
        SanguineInfusionRecipeRegistry.blacklistedClasses.add(specialClass);
    }
    
    public static List<RecipeSanguineInfusion> getInfusionRecipes() {
        return SanguineInfusionRecipeRegistry.infusionRecipes;
    }
    
    public static List<Class> getBlacklistedClasses() {
        return SanguineInfusionRecipeRegistry.blacklistedClasses;
    }
    
    public static RecipeSanguineInfusion getRecipeFromInputs(final ItemStack infuseStack, final List<ItemStack> inputs) {
        for (final RecipeSanguineInfusion recipe : SanguineInfusionRecipeRegistry.infusionRecipes) {
            if (recipe.matches(infuseStack, inputs)) {
                return recipe;
            }
        }
        return null;
    }
    
    static {
        SanguineInfusionRecipeRegistry.infusionRecipes = new ArrayList<RecipeSanguineInfusion>();
        SanguineInfusionRecipeRegistry.blacklistedClasses = new ArrayList<Class>();
    }
}
