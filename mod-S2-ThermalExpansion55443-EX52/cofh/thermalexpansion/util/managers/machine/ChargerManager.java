// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalexpansion.util.managers.machine;

import java.util.Iterator;
import it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap;
import net.minecraft.item.ItemStack;
import cofh.core.inventory.ComparableItemStackValidated;
import java.util.Map;

public class ChargerManager
{
    private static Map<ComparableItemStackValidated, ChargerRecipe> recipeMap;
    public static final int DEFAULT_ENERGY = 8000;
    
    public static ChargerRecipe getRecipe(final ItemStack input) {
        if (input.func_190926_b()) {
            return null;
        }
        final ComparableItemStackValidated query = new ComparableItemStackValidated(input);
        ChargerRecipe recipe = ChargerManager.recipeMap.get(query);
        if (recipe == null) {
            query.metadata = 32767;
            recipe = ChargerManager.recipeMap.get(query);
        }
        return recipe;
    }
    
    public static boolean recipeExists(final ItemStack input) {
        return getRecipe(input) != null;
    }
    
    public static ChargerRecipe[] getRecipeList() {
        return ChargerManager.recipeMap.values().toArray(new ChargerRecipe[0]);
    }
    
    public static void initialize() {
    }
    
    public static void refresh() {
        final Map<ComparableItemStackValidated, ChargerRecipe> tempMap = (Map<ComparableItemStackValidated, ChargerRecipe>)new Object2ObjectOpenHashMap(ChargerManager.recipeMap.size());
        for (final Map.Entry<ComparableItemStackValidated, ChargerRecipe> entry : ChargerManager.recipeMap.entrySet()) {
            final ChargerRecipe tempRecipe = entry.getValue();
            tempMap.put(new ComparableItemStackValidated(tempRecipe.input), tempRecipe);
        }
        ChargerManager.recipeMap.clear();
        ChargerManager.recipeMap = tempMap;
    }
    
    public static ChargerRecipe addRecipe(final int energy, final ItemStack input, final ItemStack output) {
        if (input.func_190926_b() || output.func_190926_b() || energy <= 0 || recipeExists(input)) {
            return null;
        }
        final ChargerRecipe recipe = new ChargerRecipe(input, output, energy);
        ChargerManager.recipeMap.put(new ComparableItemStackValidated(input), recipe);
        return recipe;
    }
    
    public static ChargerRecipe removeRecipe(final ItemStack input) {
        return ChargerManager.recipeMap.remove(new ComparableItemStackValidated(input));
    }
    
    static {
        ChargerManager.recipeMap = (Map<ComparableItemStackValidated, ChargerRecipe>)new Object2ObjectOpenHashMap();
    }
    
    public static class ChargerRecipe
    {
        final ItemStack input;
        final ItemStack output;
        final int energy;
        
        public ChargerRecipe(final ItemStack input, final ItemStack output, final int energy) {
            this.input = input;
            this.output = output;
            this.energy = energy;
        }
        
        public ItemStack getInput() {
            return this.input;
        }
        
        public ItemStack getOutput() {
            return this.output;
        }
        
        public int getEnergy() {
            return this.energy;
        }
    }
}
