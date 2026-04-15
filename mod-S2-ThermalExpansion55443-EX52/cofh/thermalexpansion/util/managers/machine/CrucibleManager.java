// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalexpansion.util.managers.machine;

import net.minecraftforge.fluids.FluidStack;
import java.util.Iterator;
import net.minecraftforge.fluids.FluidRegistry;
import it.unimi.dsi.fastutil.objects.ObjectOpenHashSet;
import it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap;
import net.minecraft.item.ItemStack;
import java.util.Set;
import cofh.core.inventory.ComparableItemStackValidatedNBT;
import java.util.Map;

public class CrucibleManager
{
    private static Map<ComparableItemStackValidatedNBT, CrucibleRecipe> recipeMap;
    private static Set<ComparableItemStackValidatedNBT> lavaSet;
    public static final int DEFAULT_ENERGY = 8000;
    
    public static CrucibleRecipe getRecipe(final ItemStack input) {
        return input.func_190926_b() ? null : CrucibleManager.recipeMap.get(new ComparableItemStackValidatedNBT(input));
    }
    
    public static boolean recipeExists(final ItemStack input) {
        return getRecipe(input) != null;
    }
    
    public static CrucibleRecipe[] getRecipeList() {
        return CrucibleManager.recipeMap.values().toArray(new CrucibleRecipe[0]);
    }
    
    public static boolean isLava(final ItemStack input) {
        return !input.func_190926_b() && CrucibleManager.lavaSet.contains(new ComparableItemStackValidatedNBT(input));
    }
    
    public static void initialize() {
    }
    
    public static void refresh() {
        final Map<ComparableItemStackValidatedNBT, CrucibleRecipe> tempMap = (Map<ComparableItemStackValidatedNBT, CrucibleRecipe>)new Object2ObjectOpenHashMap(CrucibleManager.recipeMap.size());
        final Set<ComparableItemStackValidatedNBT> tempSet = (Set<ComparableItemStackValidatedNBT>)new ObjectOpenHashSet();
        for (final Map.Entry<ComparableItemStackValidatedNBT, CrucibleRecipe> entry : CrucibleManager.recipeMap.entrySet()) {
            final CrucibleRecipe tempRecipe = entry.getValue();
            final ComparableItemStackValidatedNBT input = new ComparableItemStackValidatedNBT(tempRecipe.input);
            tempMap.put(input, tempRecipe);
            if (FluidRegistry.LAVA.equals(tempRecipe.getOutput().getFluid())) {
                tempSet.add(input);
            }
        }
        CrucibleManager.recipeMap.clear();
        CrucibleManager.recipeMap = tempMap;
        CrucibleManager.lavaSet.clear();
        CrucibleManager.lavaSet = tempSet;
    }
    
    public static CrucibleRecipe addRecipe(final int energy, final ItemStack input, final FluidStack output) {
        if (input.func_190926_b() || output == null || output.amount <= 0 || energy <= 0 || recipeExists(input)) {
            return null;
        }
        final ComparableItemStackValidatedNBT inputCrucible = new ComparableItemStackValidatedNBT(input);
        final CrucibleRecipe recipe = new CrucibleRecipe(input, output, energy);
        CrucibleManager.recipeMap.put(inputCrucible, recipe);
        if (FluidRegistry.LAVA.equals(output.getFluid())) {
            CrucibleManager.lavaSet.add(inputCrucible);
        }
        return recipe;
    }
    
    public static CrucibleRecipe removeRecipe(final ItemStack input) {
        final ComparableItemStackValidatedNBT inputCrucible = new ComparableItemStackValidatedNBT(input);
        CrucibleManager.lavaSet.remove(inputCrucible);
        return CrucibleManager.recipeMap.remove(inputCrucible);
    }
    
    public static ComparableItemStackValidatedNBT convertInput(final ItemStack stack) {
        return new ComparableItemStackValidatedNBT(stack);
    }
    
    static {
        CrucibleManager.recipeMap = (Map<ComparableItemStackValidatedNBT, CrucibleRecipe>)new Object2ObjectOpenHashMap();
        CrucibleManager.lavaSet = (Set<ComparableItemStackValidatedNBT>)new ObjectOpenHashSet();
    }
    
    public static class CrucibleRecipe
    {
        final ItemStack input;
        final FluidStack output;
        final int energy;
        
        CrucibleRecipe(final ItemStack input, final FluidStack output, final int energy) {
            this.input = input;
            this.output = output;
            this.energy = energy;
        }
        
        public ItemStack getInput() {
            return this.input;
        }
        
        public FluidStack getOutput() {
            return this.output;
        }
        
        public int getEnergy() {
            return this.energy;
        }
    }
}
