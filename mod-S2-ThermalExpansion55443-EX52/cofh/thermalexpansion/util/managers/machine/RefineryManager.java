// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalexpansion.util.managers.machine;

import it.unimi.dsi.fastutil.objects.ObjectOpenHashSet;
import net.minecraft.potion.PotionType;
import cofh.thermalfoundation.init.TFFluids;
import net.minecraft.init.PotionTypes;
import net.minecraftforge.fluids.FluidRegistry;
import net.minecraftforge.fluids.Fluid;
import net.minecraft.item.ItemStack;
import cofh.core.util.helpers.FluidHelper;
import net.minecraftforge.fluids.FluidStack;
import java.util.Set;
import it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap;

public class RefineryManager
{
    private static Int2ObjectOpenHashMap<RefineryRecipe> recipeMap;
    private static Int2ObjectOpenHashMap<RefineryRecipe> recipeMapPotion;
    private static Set<String> bioFluids;
    private static Set<String> fossilFluids;
    public static final int DEFAULT_ENERGY = 5000;
    
    public static RefineryRecipe getRecipe(final FluidStack input) {
        return (input == null) ? null : ((RefineryRecipe)RefineryManager.recipeMap.get(FluidHelper.getFluidHash(input)));
    }
    
    public static RefineryRecipe getRecipePotion(final FluidStack input) {
        return (input == null) ? null : ((RefineryRecipe)RefineryManager.recipeMapPotion.get(FluidHelper.getFluidHash(input)));
    }
    
    public static boolean recipeExists(final FluidStack input) {
        return getRecipe(input) != null;
    }
    
    public static boolean recipeExistsPotion(final FluidStack input) {
        return getRecipePotion(input) != null;
    }
    
    public static RefineryRecipe[] getRecipeList() {
        return (RefineryRecipe[])RefineryManager.recipeMap.values().toArray((Object[])new RefineryRecipe[0]);
    }
    
    public static RefineryRecipe[] getRecipeListPotion() {
        return (RefineryRecipe[])RefineryManager.recipeMapPotion.values().toArray((Object[])new RefineryRecipe[0]);
    }
    
    public static boolean isFossilFuel(final FluidStack fluid) {
        return fluid != null && RefineryManager.fossilFluids.contains(fluid.getFluid().getName());
    }
    
    public static boolean isBioFuel(final FluidStack fluid) {
        return fluid != null && RefineryManager.bioFluids.contains(fluid.getFluid().getName());
    }
    
    public static void initialize() {
        int min = 2;
        int max = 4;
        addStrongPotionRecipes("leaping", min, max);
        addStrongPotionRecipes("swiftness", min, max);
        addStrongPotionRecipes("healing", min, max);
        addStrongPotionRecipes("harming", min, max);
        addStrongPotionRecipes("poison", min, max);
        addStrongPotionRecipes("regeneration", min, max);
        addStrongPotionRecipes("strength", min, max);
        addStrongPotionRecipes("haste", min, max);
        addStrongPotionRecipes("resistance", min, max);
        addStrongPotionRecipes("absorption", min, max);
        addStrongPotionRecipes("luck", min, max);
        addStrongPotionRecipes("unluck", min, max);
        addStrongPotionRecipes("wither", min, max);
        min = 1;
        max = 3;
        addStrongPotionRecipes("leaping", min, max, "+");
        addStrongPotionRecipes("swiftness", min, max, "+");
        addStrongPotionRecipes("poison", min, max, "+");
        addStrongPotionRecipes("regeneration", min, max, "+");
        addStrongPotionRecipes("strength", min, max, "+");
        addStrongPotionRecipes("haste", min, max, "+");
        addStrongPotionRecipes("resistance", min, max, "+");
        addStrongPotionRecipes("absorption", min, max, "+");
        addStrongPotionRecipes("luck", min, max, "+");
        addStrongPotionRecipes("unluck", min, max, "+");
        addStrongPotionRecipes("wither", min, max, "+");
    }
    
    public static void refresh() {
    }
    
    public static RefineryRecipe addRecipe(final int energy, final FluidStack input, final FluidStack outputFluid, final ItemStack outputItem, int chance) {
        if (input == null || outputFluid == null || energy <= 0 || recipeExists(input)) {
            return null;
        }
        if (outputItem.func_190926_b()) {
            chance = 0;
        }
        final RefineryRecipe recipe = new RefineryRecipe(input, outputFluid, outputItem, energy, chance);
        RefineryManager.recipeMap.put(FluidHelper.getFluidHash(input), (Object)recipe);
        return recipe;
    }
    
    public static RefineryRecipe addRecipe(final int energy, final FluidStack input, final FluidStack outputFluid, final ItemStack outputItem) {
        return addRecipe(energy, input, outputFluid, outputItem, 100);
    }
    
    public static RefineryRecipe addRecipe(final int energy, final FluidStack input, final FluidStack outputFluid) {
        return addRecipe(energy, input, outputFluid, ItemStack.field_190927_a, 0);
    }
    
    public static RefineryRecipe addRecipePotion(final int energy, final FluidStack input, final FluidStack outputFluid) {
        if (input == null || outputFluid == null || energy <= 0 || recipeExistsPotion(input)) {
            return null;
        }
        final RefineryRecipe recipe = new RefineryRecipe(input, outputFluid, ItemStack.field_190927_a, energy, 0);
        RefineryManager.recipeMapPotion.put(FluidHelper.getFluidHash(input), (Object)recipe);
        return recipe;
    }
    
    public static RefineryRecipe removeRecipe(final FluidStack input) {
        if (input == null) {
            return null;
        }
        return (RefineryRecipe)RefineryManager.recipeMap.remove(FluidHelper.getFluidHash(input));
    }
    
    public static RefineryRecipe removeRecipePotion(final FluidStack input) {
        if (input == null) {
            return null;
        }
        return (RefineryRecipe)RefineryManager.recipeMapPotion.remove(FluidHelper.getFluidHash(input));
    }
    
    public static void addBioFuel(final Fluid fluid) {
        if (!FluidRegistry.isFluidRegistered(fluid)) {
            return;
        }
        RefineryManager.bioFluids.add(fluid.getName());
    }
    
    public static void addFossilFuel(final Fluid fluid) {
        if (!FluidRegistry.isFluidRegistered(fluid)) {
            return;
        }
        RefineryManager.fossilFluids.add(fluid.getName());
    }
    
    public static void addStrongPotionRecipes(final String baseName, final int minRank, final int maxRank) {
        addStrongPotionRecipes(baseName, minRank, maxRank, "");
    }
    
    public static void addStrongPotionRecipes(final String baseName, final int minRank, final int maxRank, final String postfix) {
        final int baseAmount = 50;
        for (int i = maxRank; i > minRank; --i) {
            final int outputAmount = baseAmount * (5 + minRank - i);
            final int inputAmount = outputAmount + baseAmount;
            final PotionType inputType = getPotionType(baseName, i - 1, postfix);
            final PotionType outputType = getPotionType(baseName, i, postfix);
            if (inputType != PotionTypes.field_185229_a) {
                if (outputType != PotionTypes.field_185229_a) {
                    FluidStack inputPotion = TFFluids.addPotionToFluidStack(new FluidStack(TFFluids.fluidPotion, inputAmount), inputType);
                    FluidStack outputPotion = TFFluids.addPotionToFluidStack(new FluidStack(TFFluids.fluidPotion, outputAmount), outputType);
                    addRecipePotion(2500, inputPotion, outputPotion);
                    inputPotion = TFFluids.addPotionToFluidStack(new FluidStack(TFFluids.fluidPotionSplash, inputAmount), inputType);
                    outputPotion = TFFluids.addPotionToFluidStack(new FluidStack(TFFluids.fluidPotionSplash, outputAmount), outputType);
                    addRecipePotion(2500, inputPotion, outputPotion);
                    inputPotion = TFFluids.addPotionToFluidStack(new FluidStack(TFFluids.fluidPotionLingering, inputAmount), inputType);
                    outputPotion = TFFluids.addPotionToFluidStack(new FluidStack(TFFluids.fluidPotionLingering, outputAmount), outputType);
                    addRecipePotion(2500, inputPotion, outputPotion);
                }
            }
        }
    }
    
    public static PotionType getPotionType(final String baseName, final int rank, final String postfix) {
        PotionType ret = null;
        switch (rank) {
            case 1: {
                ret = PotionType.func_185168_a("cofhcore:" + baseName + postfix);
                if (ret == PotionTypes.field_185229_a) {
                    ret = PotionType.func_185168_a("long_" + baseName);
                    break;
                }
                break;
            }
            case 2: {
                ret = PotionType.func_185168_a("cofhcore:" + baseName + 2 + postfix);
                if (ret == PotionTypes.field_185229_a) {
                    ret = PotionType.func_185168_a("strong_" + baseName);
                    break;
                }
                break;
            }
            default: {
                ret = PotionType.func_185168_a("cofhcore:" + baseName + rank + postfix);
                break;
            }
        }
        return ret;
    }
    
    static {
        RefineryManager.recipeMap = (Int2ObjectOpenHashMap<RefineryRecipe>)new Int2ObjectOpenHashMap();
        RefineryManager.recipeMapPotion = (Int2ObjectOpenHashMap<RefineryRecipe>)new Int2ObjectOpenHashMap();
        RefineryManager.bioFluids = (Set<String>)new ObjectOpenHashSet();
        RefineryManager.fossilFluids = (Set<String>)new ObjectOpenHashSet();
    }
    
    public static class RefineryRecipe
    {
        final FluidStack input;
        final FluidStack outputFluid;
        final ItemStack outputItem;
        final int energy;
        final int chance;
        
        RefineryRecipe(final FluidStack input, final FluidStack outputFluid, final ItemStack outputItem, final int energy, final int chance) {
            this.input = input;
            this.outputFluid = outputFluid;
            this.outputItem = outputItem;
            this.energy = energy;
            this.chance = chance;
        }
        
        public FluidStack getInput() {
            return this.input;
        }
        
        public FluidStack getOutputFluid() {
            return this.outputFluid;
        }
        
        public ItemStack getOutputItem() {
            return this.outputItem;
        }
        
        public int getEnergy() {
            return this.energy;
        }
        
        public int getChance() {
            return this.chance;
        }
    }
}
