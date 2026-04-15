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

public class AlloyRecipe
{
    public final IngredientStack input0;
    public final IngredientStack input1;
    public final ItemStack output;
    public final int time;
    public static ArrayList<AlloyRecipe> recipeList;
    
    public AlloyRecipe(final ItemStack output, final Object input0, final Object input1, final int time) {
        this.output = output;
        this.input0 = ApiUtils.createIngredientStack(input0);
        this.input1 = ApiUtils.createIngredientStack(input1);
        this.time = time;
    }
    
    public static void addRecipe(final ItemStack output, final Object input0, final Object input1, final int time) {
        final AlloyRecipe recipe = new AlloyRecipe(output, input0, input1, time);
        if (recipe.input0 != null && recipe.input1 != null) {
            AlloyRecipe.recipeList.add(recipe);
        }
    }
    
    public static AlloyRecipe findRecipe(final ItemStack input0, final ItemStack input1) {
        for (final AlloyRecipe recipe : AlloyRecipe.recipeList) {
            if ((recipe.input0.matchesItemStack(input0) && recipe.input1.matchesItemStack(input1)) || (recipe.input0.matchesItemStack(input1) && recipe.input1.matchesItemStack(input0))) {
                return recipe;
            }
        }
        return null;
    }
    
    public static List<AlloyRecipe> removeRecipes(final ItemStack stack) {
        final List<AlloyRecipe> list = new ArrayList<AlloyRecipe>();
        final Iterator<AlloyRecipe> it = AlloyRecipe.recipeList.iterator();
        while (it.hasNext()) {
            final AlloyRecipe ir = it.next();
            if (OreDictionary.itemMatches(ir.output, stack, true)) {
                list.add(ir);
                it.remove();
            }
        }
        return list;
    }
    
    static {
        AlloyRecipe.recipeList = new ArrayList<AlloyRecipe>();
    }
}
