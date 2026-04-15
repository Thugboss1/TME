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
import WayofTime.bloodmagic.recipe.alchemyTable.AlchemyTableRecipe;
import java.util.List;

public class AlchemyTableRecipeRegistry
{
    private static List<AlchemyTableRecipe> recipeList;
    
    public static void registerRecipe(final AlchemyTableRecipe recipe) {
        AlchemyTableRecipeRegistry.recipeList.add(recipe);
    }
    
    public static void registerRecipe(final ItemStack outputStack, final int lpDrained, final int ticksRequired, final int tierRequired, final Object... objects) {
        registerRecipe(new AlchemyTableRecipe(outputStack, lpDrained, ticksRequired, tierRequired, objects));
    }
    
    public static void removeRecipe(final AlchemyTableRecipe recipe) {
        AlchemyTableRecipeRegistry.recipeList.remove(recipe);
    }
    
    public static AlchemyTableRecipe getMatchingRecipe(final List<ItemStack> itemList, final World world, final BlockPos pos) {
        for (final AlchemyTableRecipe recipe : AlchemyTableRecipeRegistry.recipeList) {
            if (recipe.matches(itemList, world, pos)) {
                return recipe;
            }
        }
        return null;
    }
    
    public static List<AlchemyTableRecipe> getRecipeList() {
        return new ArrayList<AlchemyTableRecipe>(AlchemyTableRecipeRegistry.recipeList);
    }
    
    static {
        AlchemyTableRecipeRegistry.recipeList = new ArrayList<AlchemyTableRecipe>();
    }
}
