// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalexpansion.util.managers.machine;

import java.util.ArrayList;
import java.util.Iterator;
import it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap;
import net.minecraft.block.Block;
import net.minecraftforge.fluids.FluidStack;
import net.minecraftforge.fluids.FluidRegistry;
import net.minecraft.init.Blocks;
import cofh.core.util.helpers.ItemHelper;
import net.minecraft.item.ItemStack;
import java.util.List;
import cofh.core.util.ItemWrapper;
import java.util.Map;

public class ExtruderManager
{
    private static Map<ItemWrapper, ExtruderRecipe> recipeMapIgneous;
    private static Map<ItemWrapper, ExtruderRecipe> recipeMapSedimentary;
    private static List<ItemStack> outputListIgneous;
    private static List<ItemStack> outputListSedimentary;
    public static final int DEFAULT_ENERGY = 800;
    
    public static ExtruderRecipe getRecipe(final ItemStack input, final boolean sedimentary) {
        if (input.func_190926_b()) {
            return null;
        }
        return sedimentary ? ExtruderManager.recipeMapSedimentary.get(new ItemWrapper(input)) : ExtruderManager.recipeMapIgneous.get(new ItemWrapper(input));
    }
    
    public static boolean recipeExists(final ItemStack input, final boolean sedimentary) {
        return getRecipe(input, sedimentary) != null;
    }
    
    public static ItemStack getOutput(final int index, final boolean sedimentary) {
        return sedimentary ? ExtruderManager.outputListSedimentary.get(index) : ExtruderManager.outputListIgneous.get(index);
    }
    
    public static int getOutputListSize(final boolean sedimentary) {
        return sedimentary ? ExtruderManager.outputListSedimentary.size() : ExtruderManager.outputListIgneous.size();
    }
    
    public static int getIndex(final ItemStack output, final boolean sedimentary) {
        if (sedimentary) {
            for (int i = 0; i < ExtruderManager.outputListSedimentary.size(); ++i) {
                if (ItemHelper.itemsIdentical(output, (ItemStack)ExtruderManager.outputListSedimentary.get(i))) {
                    return i;
                }
            }
        }
        else {
            for (int i = 0; i < ExtruderManager.outputListIgneous.size(); ++i) {
                if (ItemHelper.itemsIdentical(output, (ItemStack)ExtruderManager.outputListIgneous.get(i))) {
                    return i;
                }
            }
        }
        return 0;
    }
    
    public static ExtruderRecipe[] getRecipeList(final boolean sedimentary) {
        if (sedimentary) {
            return ExtruderManager.recipeMapSedimentary.values().toArray(new ExtruderRecipe[ExtruderManager.recipeMapSedimentary.size()]);
        }
        return ExtruderManager.recipeMapIgneous.values().toArray(new ExtruderRecipe[ExtruderManager.recipeMapIgneous.size()]);
    }
    
    public static void initialize() {
        addRecipeIgneous(400, new ItemStack(Blocks.field_150347_e), new FluidStack(FluidRegistry.LAVA, 0), new FluidStack(FluidRegistry.WATER, 0));
        addRecipeIgneous(800, new ItemStack(Blocks.field_150348_b), new FluidStack(FluidRegistry.LAVA, 0), new FluidStack(FluidRegistry.WATER, 1000));
        addRecipeIgneous(1600, new ItemStack(Blocks.field_150343_Z), new FluidStack(FluidRegistry.LAVA, 1000), new FluidStack(FluidRegistry.WATER, 1000));
        addRecipeIgneous(800, new ItemStack(Blocks.field_150348_b, 1, 1), new FluidStack(FluidRegistry.LAVA, 0), new FluidStack(FluidRegistry.WATER, 1000));
        addRecipeIgneous(800, new ItemStack(Blocks.field_150348_b, 1, 3), new FluidStack(FluidRegistry.LAVA, 0), new FluidStack(FluidRegistry.WATER, 1000));
        addRecipeIgneous(800, new ItemStack(Blocks.field_150348_b, 1, 5), new FluidStack(FluidRegistry.LAVA, 0), new FluidStack(FluidRegistry.WATER, 1000));
        addRecipeSedimentary(2400, new ItemStack(Blocks.field_150351_n, 1), new FluidStack(FluidRegistry.LAVA, 0), new FluidStack(FluidRegistry.WATER, 1500));
        addRecipeSedimentary(3200, new ItemStack((Block)Blocks.field_150354_m, 1), new FluidStack(FluidRegistry.LAVA, 0), new FluidStack(FluidRegistry.WATER, 1500));
        addRecipeSedimentary(3200, new ItemStack((Block)Blocks.field_150354_m, 1, 1), new FluidStack(FluidRegistry.LAVA, 0), new FluidStack(FluidRegistry.WATER, 1500));
        addRecipeSedimentary(6400, new ItemStack(Blocks.field_150322_A, 1), new FluidStack(FluidRegistry.LAVA, 0), new FluidStack(FluidRegistry.WATER, 2000));
        addRecipeSedimentary(6400, new ItemStack(Blocks.field_180395_cM, 1), new FluidStack(FluidRegistry.LAVA, 0), new FluidStack(FluidRegistry.WATER, 2000));
        loadRecipes();
    }
    
    public static void loadRecipes() {
    }
    
    public static void refresh() {
        final Map<ItemWrapper, ExtruderRecipe> tempMapIgneous = (Map<ItemWrapper, ExtruderRecipe>)new Object2ObjectOpenHashMap(ExtruderManager.recipeMapIgneous.size());
        final Map<ItemWrapper, ExtruderRecipe> tempMapSedimentary = (Map<ItemWrapper, ExtruderRecipe>)new Object2ObjectOpenHashMap(ExtruderManager.recipeMapSedimentary.size());
        for (final Map.Entry<ItemWrapper, ExtruderRecipe> entry : ExtruderManager.recipeMapIgneous.entrySet()) {
            final ExtruderRecipe tempRecipe = entry.getValue();
            final ItemWrapper output = new ItemWrapper(tempRecipe.output);
            tempMapIgneous.put(output, tempRecipe);
        }
        for (final Map.Entry<ItemWrapper, ExtruderRecipe> entry : ExtruderManager.recipeMapSedimentary.entrySet()) {
            final ExtruderRecipe tempRecipe = entry.getValue();
            final ItemWrapper output = new ItemWrapper(tempRecipe.output);
            tempMapSedimentary.put(output, tempRecipe);
        }
        ExtruderManager.recipeMapIgneous.clear();
        ExtruderManager.recipeMapSedimentary.clear();
        ExtruderManager.recipeMapIgneous = tempMapIgneous;
        ExtruderManager.recipeMapSedimentary = tempMapSedimentary;
    }
    
    public static ExtruderRecipe addRecipeIgneous(final int energy, final ItemStack output, final FluidStack inputHot, final FluidStack inputCold) {
        if (output.func_190926_b() || inputHot == null || inputCold == null || energy <= 0 || recipeExists(output, false)) {
            return null;
        }
        final ExtruderRecipe recipe = new ExtruderRecipe(output, inputHot, inputCold, energy);
        ExtruderManager.recipeMapIgneous.put(new ItemWrapper(output), recipe);
        ExtruderManager.outputListIgneous.add(output);
        return recipe;
    }
    
    public static ExtruderRecipe addRecipeSedimentary(final int energy, final ItemStack output, final FluidStack inputHot, final FluidStack inputCold) {
        if (output.func_190926_b() || inputHot == null || inputCold == null || energy <= 0 || recipeExists(output, true)) {
            return null;
        }
        final ExtruderRecipe recipe = new ExtruderRecipe(output, inputHot, inputCold, energy);
        ExtruderManager.recipeMapSedimentary.put(new ItemWrapper(output), recipe);
        ExtruderManager.outputListSedimentary.add(output);
        return recipe;
    }
    
    static {
        ExtruderManager.recipeMapIgneous = (Map<ItemWrapper, ExtruderRecipe>)new Object2ObjectOpenHashMap();
        ExtruderManager.recipeMapSedimentary = (Map<ItemWrapper, ExtruderRecipe>)new Object2ObjectOpenHashMap();
        ExtruderManager.outputListIgneous = new ArrayList<ItemStack>();
        ExtruderManager.outputListSedimentary = new ArrayList<ItemStack>();
    }
    
    public static class ExtruderRecipe
    {
        final ItemStack output;
        final FluidStack inputHot;
        final FluidStack inputCold;
        final int energy;
        
        ExtruderRecipe(final ItemStack output, final FluidStack inputHot, final FluidStack inputCold, final int energy) {
            this.inputHot = inputHot;
            this.inputCold = inputCold;
            this.output = output;
            this.energy = energy;
        }
        
        public ItemStack getOutput() {
            return this.output;
        }
        
        public FluidStack getInputHot() {
            return this.inputHot;
        }
        
        public FluidStack getInputCold() {
            return this.inputCold;
        }
        
        public int getEnergy() {
            return this.energy;
        }
    }
}
