// 
// Decompiled by Procyon v0.6.0
// 

package c4.conarm.lib.utils;

import com.google.common.collect.Maps;
import net.minecraft.item.Item;
import net.minecraft.block.Block;
import java.util.Comparator;
import java.util.Iterator;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import java.util.Optional;
import slimeknights.mantle.util.RecipeMatch;
import java.util.PriorityQueue;
import slimeknights.tconstruct.library.modifiers.IModifier;
import java.util.Map;

public class RecipeMatchHolder
{
    private static final Map<IModifier, PriorityQueue<RecipeMatch>> recipes;
    
    public static Optional<PriorityQueue<RecipeMatch>> getRecipes(final IModifier modifier) {
        return Optional.ofNullable(RecipeMatchHolder.recipes.get(modifier));
    }
    
    public static Optional<RecipeMatch.Match> matches(final IModifier modifier, final NonNullList<ItemStack> stacks) {
        if (RecipeMatchHolder.recipes.get(modifier) != null) {
            final PriorityQueue<RecipeMatch> matchHolder = RecipeMatchHolder.recipes.get(modifier);
            for (final RecipeMatch recipe : matchHolder) {
                final Optional<RecipeMatch.Match> match = recipe.matches((NonNullList)stacks);
                if (match.isPresent()) {
                    return match;
                }
            }
        }
        return Optional.empty();
    }
    
    public static void addRecipeMatch(final IModifier modifier, final RecipeMatch recipe) {
        RecipeMatchHolder.recipes.putIfAbsent(modifier, new PriorityQueue<RecipeMatch>(1, RecipeComparator.INSTANCE));
        final PriorityQueue<RecipeMatch> recipeMatches = RecipeMatchHolder.recipes.get(modifier);
        if (recipeMatches != null) {
            recipeMatches.add(recipe);
        }
    }
    
    public static void addItem(final IModifier modifier, final String oredictItem, final int amountNeeded, final int amountMatched) {
        addRecipeMatch(modifier, (RecipeMatch)new RecipeMatch.Oredict(oredictItem, amountNeeded, amountMatched));
    }
    
    public static void addItem(final IModifier modifier, final String oredictItem) {
        addItem(modifier, oredictItem, 1, 1);
    }
    
    public static void addItem(final IModifier modifier, final Block block, final int amountMatched) {
        addRecipeMatch(modifier, (RecipeMatch)new RecipeMatch.Item(new ItemStack(block), 1, amountMatched));
    }
    
    public static void addItem(final IModifier modifier, final Item item, final int amountNeeded, final int amountMatched) {
        addRecipeMatch(modifier, (RecipeMatch)new RecipeMatch.Item(new ItemStack(item), amountNeeded, amountMatched));
    }
    
    public static void addItem(final IModifier modifier, final ItemStack item, final int amountNeeded, final int amountMatched) {
        addRecipeMatch(modifier, (RecipeMatch)new RecipeMatch.Item(item, amountNeeded, amountMatched));
    }
    
    public static void addItem(final IModifier modifier, final Item item) {
        addItem(modifier, item, 1, 1);
    }
    
    static {
        recipes = Maps.newHashMap();
    }
    
    private static class RecipeComparator implements Comparator<RecipeMatch>
    {
        public static RecipeComparator INSTANCE;
        
        @Override
        public int compare(final RecipeMatch o1, final RecipeMatch o2) {
            return o2.amountMatched - o1.amountMatched;
        }
        
        static {
            RecipeComparator.INSTANCE = new RecipeComparator();
        }
    }
}
