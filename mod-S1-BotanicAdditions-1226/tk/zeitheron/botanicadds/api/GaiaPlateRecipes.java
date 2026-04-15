// 
// Decompiled by Procyon v0.6.0
// 

package tk.zeitheron.botanicadds.api;

import vazkii.botania.api.recipe.RecipePetals;
import java.util.ArrayList;
import com.google.common.base.Preconditions;
import net.minecraft.item.ItemStack;
import java.util.List;

public class GaiaPlateRecipes
{
    public static final List<RecipeGaiaPlate> gaiaRecipes;
    
    public static RecipeGaiaPlate registerGaiaPlateRecipe(final ItemStack output, final int mana, final Object... inputs) {
        Preconditions.checkArgument(inputs.length > 0);
        final RecipeGaiaPlate recipe = new RecipeGaiaPlate(output, mana, inputs);
        GaiaPlateRecipes.gaiaRecipes.add(recipe);
        return recipe;
    }
    
    static {
        gaiaRecipes = new ArrayList<RecipeGaiaPlate>();
    }
    
    public static class RecipeGaiaPlate extends RecipePetals
    {
        public int mana;
        
        public RecipeGaiaPlate(final ItemStack output, final int mana, final Object... inputs) {
            super(output, inputs);
            Preconditions.checkArgument(inputs.length > 0);
            this.mana = mana;
        }
        
        public int getMana() {
            return this.mana;
        }
    }
}
