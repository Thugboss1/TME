// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalexpansion.util.managers.machine;

import java.util.ArrayList;
import java.util.Iterator;
import it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap;
import net.minecraft.init.Blocks;
import net.minecraftforge.fluids.FluidStack;
import net.minecraftforge.fluids.FluidRegistry;
import net.minecraft.init.Items;
import cofh.core.util.helpers.ItemHelper;
import net.minecraft.item.ItemStack;
import java.util.List;
import cofh.core.util.ItemWrapper;
import java.util.Map;

public class PrecipitatorManager
{
    private static Map<ItemWrapper, PrecipitatorRecipe> recipeMap;
    private static List<ItemStack> outputList;
    public static final int DEFAULT_ENERGY = 800;
    
    public static PrecipitatorRecipe getRecipe(final ItemStack input) {
        return input.func_190926_b() ? null : PrecipitatorManager.recipeMap.get(new ItemWrapper(input));
    }
    
    public static boolean recipeExists(final ItemStack input) {
        return getRecipe(input) != null;
    }
    
    public static ItemStack getOutput(final int index) {
        return PrecipitatorManager.outputList.get(index);
    }
    
    public static int getOutputListSize() {
        return PrecipitatorManager.outputList.size();
    }
    
    public static int getIndex(final ItemStack output) {
        for (int i = 0; i < PrecipitatorManager.outputList.size(); ++i) {
            if (ItemHelper.itemsIdentical(output, (ItemStack)PrecipitatorManager.outputList.get(i))) {
                return i;
            }
        }
        return 0;
    }
    
    public static PrecipitatorRecipe[] getRecipeList() {
        return PrecipitatorManager.recipeMap.values().toArray(new PrecipitatorRecipe[0]);
    }
    
    public static void initialize() {
        addRecipe(800, new ItemStack(Items.field_151126_ay, 4, 0), new FluidStack(FluidRegistry.WATER, 500));
        addRecipe(800, new ItemStack(Blocks.field_150433_aE), new FluidStack(FluidRegistry.WATER, 500));
        addRecipe(1600, new ItemStack(Blocks.field_150432_aD), new FluidStack(FluidRegistry.WATER, 1000));
        addRecipe(800, new ItemStack(Blocks.field_150431_aC, 2), new FluidStack(FluidRegistry.WATER, 500));
        addRecipe(1600, new ItemStack(Blocks.field_150403_cj), new FluidStack(FluidRegistry.WATER, 2000));
        loadRecipes();
    }
    
    public static void loadRecipes() {
    }
    
    public static void refresh() {
        final Map<ItemWrapper, PrecipitatorRecipe> tempMap = (Map<ItemWrapper, PrecipitatorRecipe>)new Object2ObjectOpenHashMap(PrecipitatorManager.recipeMap.size());
        for (final Map.Entry<ItemWrapper, PrecipitatorRecipe> entry : PrecipitatorManager.recipeMap.entrySet()) {
            final PrecipitatorRecipe tempRecipe = entry.getValue();
            final ItemWrapper output = new ItemWrapper(tempRecipe.output);
            tempMap.put(output, tempRecipe);
        }
        PrecipitatorManager.recipeMap.clear();
        PrecipitatorManager.recipeMap = tempMap;
    }
    
    public static PrecipitatorRecipe addRecipe(final int energy, final ItemStack output, final FluidStack input) {
        if (output.func_190926_b() || input == null || energy <= 0 || recipeExists(output)) {
            return null;
        }
        final PrecipitatorRecipe recipe = new PrecipitatorRecipe(output, input, energy);
        PrecipitatorManager.recipeMap.put(new ItemWrapper(output), recipe);
        PrecipitatorManager.outputList.add(output);
        return recipe;
    }
    
    static {
        PrecipitatorManager.recipeMap = (Map<ItemWrapper, PrecipitatorRecipe>)new Object2ObjectOpenHashMap();
        PrecipitatorManager.outputList = new ArrayList<ItemStack>();
    }
    
    public static class PrecipitatorRecipe
    {
        final ItemStack output;
        final FluidStack input;
        final int energy;
        
        PrecipitatorRecipe(final ItemStack output, final FluidStack input, final int energy) {
            this.output = output;
            this.input = input;
            this.energy = energy;
        }
        
        public ItemStack getOutput() {
            return this.output;
        }
        
        public FluidStack getInput() {
            return this.input;
        }
        
        public int getEnergy() {
            return this.energy;
        }
    }
}
