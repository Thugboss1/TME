// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.core.registry;

import java.util.Collection;
import java.util.ArrayList;
import java.util.Iterator;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;
import WayofTime.bloodmagic.recipe.TartaricForgeRecipe;
import java.util.List;

public class TartaricForgeRecipeRegistry
{
    private static List<TartaricForgeRecipe> recipeList;
    
    public static void registerRecipe(final TartaricForgeRecipe recipe) {
        TartaricForgeRecipeRegistry.recipeList.add(recipe);
    }
    
    public static void registerRecipe(final ItemStack outputStack, final double minimulSouls, final double drain, final Object... objects) {
        registerRecipe(new TartaricForgeRecipe(outputStack, minimulSouls, drain, objects));
    }
    
    public static void removeRecipe(final TartaricForgeRecipe recipe) {
        TartaricForgeRecipeRegistry.recipeList.remove(recipe);
    }
    
    public static TartaricForgeRecipe getMatchingRecipe(final List<ItemStack> itemList, final World world, final BlockPos pos) {
        for (final TartaricForgeRecipe recipe : TartaricForgeRecipeRegistry.recipeList) {
            if (recipe.matches(itemList, world, pos)) {
                return recipe;
            }
        }
        return null;
    }
    
    public static List<TartaricForgeRecipe> getRecipeList() {
        return new ArrayList<TartaricForgeRecipe>(TartaricForgeRecipeRegistry.recipeList);
    }
    
    static {
        TartaricForgeRecipeRegistry.recipeList = new ArrayList<TartaricForgeRecipe>();
    }
}
