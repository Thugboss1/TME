// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.api.crafting;

import net.minecraftforge.oredict.OreDictionary;
import java.util.List;
import java.util.Iterator;
import blusunrize.immersiveengineering.api.ApiUtils;
import java.util.ArrayList;
import javax.annotation.Nonnull;
import net.minecraft.item.ItemStack;

public class BlastFurnaceRecipe
{
    public final Object input;
    public final ItemStack output;
    @Nonnull
    public final ItemStack slag;
    public final int time;
    public static ArrayList<BlastFurnaceRecipe> recipeList;
    public static ArrayList<BlastFurnaceFuel> blastFuels;
    
    public BlastFurnaceRecipe(final ItemStack output, final Object input, final int time, @Nonnull final ItemStack slag) {
        this.output = output;
        this.input = ApiUtils.convertToValidRecipeInput(input);
        this.time = time;
        this.slag = slag;
    }
    
    public static void addRecipe(final ItemStack output, final Object input, final int time, @Nonnull final ItemStack slag) {
        final BlastFurnaceRecipe recipe = new BlastFurnaceRecipe(output, input, time, slag);
        if (recipe.input != null) {
            BlastFurnaceRecipe.recipeList.add(recipe);
        }
    }
    
    public static BlastFurnaceRecipe findRecipe(final ItemStack input) {
        for (final BlastFurnaceRecipe recipe : BlastFurnaceRecipe.recipeList) {
            if (ApiUtils.stackMatchesObject(input, recipe.input)) {
                return recipe;
            }
        }
        return null;
    }
    
    public static List<BlastFurnaceRecipe> removeRecipes(final ItemStack stack) {
        final List<BlastFurnaceRecipe> list = new ArrayList<BlastFurnaceRecipe>();
        final Iterator<BlastFurnaceRecipe> it = BlastFurnaceRecipe.recipeList.iterator();
        while (it.hasNext()) {
            final BlastFurnaceRecipe ir = it.next();
            if (OreDictionary.itemMatches(ir.output, stack, true)) {
                list.add(ir);
                it.remove();
            }
        }
        return list;
    }
    
    public static BlastFurnaceFuel addBlastFuel(final Object fuel, final int burnTime) {
        final BlastFurnaceFuel entry = new BlastFurnaceFuel(ApiUtils.createIngredientStack(fuel), burnTime);
        BlastFurnaceRecipe.blastFuels.add(entry);
        return entry;
    }
    
    public static int getBlastFuelTime(final ItemStack stack) {
        for (final BlastFurnaceFuel e : BlastFurnaceRecipe.blastFuels) {
            if (e.input.matchesItemStack(stack)) {
                return e.burnTime;
            }
        }
        return 0;
    }
    
    public static boolean isValidBlastFuel(final ItemStack stack) {
        return getBlastFuelTime(stack) > 0;
    }
    
    static {
        BlastFurnaceRecipe.recipeList = new ArrayList<BlastFurnaceRecipe>();
        BlastFurnaceRecipe.blastFuels = new ArrayList<BlastFurnaceFuel>();
    }
    
    public static class BlastFurnaceFuel
    {
        public final IngredientStack input;
        public final int burnTime;
        
        public BlastFurnaceFuel(final IngredientStack input, final int burnTime) {
            this.input = input;
            this.burnTime = burnTime;
        }
    }
}
