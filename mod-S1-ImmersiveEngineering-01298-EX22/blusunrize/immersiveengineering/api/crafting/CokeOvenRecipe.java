// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.api.crafting;

import net.minecraftforge.oredict.OreDictionary;
import java.util.List;
import java.util.Iterator;
import blusunrize.immersiveengineering.api.ApiUtils;
import java.util.ArrayList;
import net.minecraft.item.ItemStack;

public class CokeOvenRecipe
{
    public final Object input;
    public final ItemStack output;
    public final int time;
    public final int creosoteOutput;
    public static ArrayList<CokeOvenRecipe> recipeList;
    
    public CokeOvenRecipe(final ItemStack output, final Object input, final int time, final int creosoteOutput) {
        this.output = output;
        this.input = ApiUtils.convertToValidRecipeInput(input);
        this.time = time;
        this.creosoteOutput = creosoteOutput;
    }
    
    public static void addRecipe(final ItemStack output, final Object input, final int time, final int creosoteOutput) {
        final CokeOvenRecipe recipe = new CokeOvenRecipe(output, input, time, creosoteOutput);
        if (recipe.input != null) {
            CokeOvenRecipe.recipeList.add(recipe);
        }
    }
    
    public static CokeOvenRecipe findRecipe(final ItemStack input) {
        for (final CokeOvenRecipe recipe : CokeOvenRecipe.recipeList) {
            if (ApiUtils.stackMatchesObject(input, recipe.input)) {
                return recipe;
            }
        }
        return null;
    }
    
    public static List<CokeOvenRecipe> removeRecipes(final ItemStack stack) {
        final List<CokeOvenRecipe> list = new ArrayList<CokeOvenRecipe>();
        final Iterator<CokeOvenRecipe> it = CokeOvenRecipe.recipeList.iterator();
        while (it.hasNext()) {
            final CokeOvenRecipe ir = it.next();
            if (OreDictionary.itemMatches(ir.output, stack, true)) {
                list.add(ir);
                it.remove();
            }
        }
        return list;
    }
    
    static {
        CokeOvenRecipe.recipeList = new ArrayList<CokeOvenRecipe>();
    }
}
