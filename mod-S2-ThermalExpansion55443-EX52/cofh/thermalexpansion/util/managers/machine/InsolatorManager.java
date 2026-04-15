// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalexpansion.util.managers.machine;

import cofh.core.util.helpers.StringHelper;
import it.unimi.dsi.fastutil.objects.ObjectOpenHashSet;
import it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap;
import net.minecraftforge.oredict.OreDictionary;
import java.util.Iterator;
import cofh.core.util.helpers.ItemHelper;
import java.util.ArrayList;
import net.minecraft.block.Block;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import cofh.thermalfoundation.item.ItemFertilizer;
import java.util.Arrays;
import net.minecraft.item.ItemStack;
import cofh.core.inventory.OreValidator;
import java.util.Set;
import cofh.core.inventory.ComparableItemStackValidated;
import java.util.List;
import java.util.Map;

public class InsolatorManager
{
    private static Map<List<ComparableItemStackValidated>, InsolatorRecipe> recipeMap;
    private static Set<ComparableItemStackValidated> validationSet;
    private static Set<ComparableItemStackValidated> lockSet;
    private static OreValidator oreValidator;
    public static final int CROP_MULTIPLIER_RICH = 2;
    public static final int CROP_MULTIPLIER_FLUX = 3;
    public static final int FLUID_FACTOR = 4;
    public static final int DEFAULT_ENERGY = 4800;
    public static final int DEFAULT_FLUID = 1200;
    
    public static boolean isRecipeReversed(final ItemStack primaryInput, final ItemStack secondaryInput) {
        if (primaryInput.func_190926_b() || secondaryInput.func_190926_b()) {
            return false;
        }
        final ComparableItemStackValidated query = convertInput(primaryInput);
        final ComparableItemStackValidated querySecondary = convertInput(secondaryInput);
        final InsolatorRecipe recipe = InsolatorManager.recipeMap.get(Arrays.asList(query, querySecondary));
        return recipe == null && InsolatorManager.recipeMap.get(Arrays.asList(querySecondary, query)) != null;
    }
    
    public static InsolatorRecipe getRecipe(final ItemStack primaryInput, final ItemStack secondaryInput) {
        if (primaryInput.func_190926_b() || secondaryInput.func_190926_b()) {
            return null;
        }
        final ComparableItemStackValidated query = convertInput(primaryInput);
        final ComparableItemStackValidated querySecondary = convertInput(secondaryInput);
        InsolatorRecipe recipe = InsolatorManager.recipeMap.get(Arrays.asList(query, querySecondary));
        if (recipe == null) {
            recipe = InsolatorManager.recipeMap.get(Arrays.asList(querySecondary, query));
        }
        return recipe;
    }
    
    public static boolean recipeExists(final ItemStack primaryInput, final ItemStack secondaryInput) {
        return getRecipe(primaryInput, secondaryInput) != null;
    }
    
    public static InsolatorRecipe[] getRecipeList() {
        return InsolatorManager.recipeMap.values().toArray(new InsolatorRecipe[0]);
    }
    
    public static boolean isItemValid(final ItemStack input) {
        return !input.func_190926_b() && InsolatorManager.validationSet.contains(convertInput(input));
    }
    
    public static boolean isItemFertilizer(final ItemStack input) {
        return !input.func_190926_b() && InsolatorManager.lockSet.contains(convertInput(input));
    }
    
    public static void preInit() {
        addFertilizer(ItemFertilizer.fertilizerBasic);
        addFertilizer(ItemFertilizer.fertilizerRich);
        addFertilizer(ItemFertilizer.fertilizerFlux);
    }
    
    public static void initialize() {
        addDefaultRecipe(new ItemStack(Items.field_151014_N), new ItemStack(Items.field_151015_O, 2), new ItemStack(Items.field_151014_N), 110);
        addDefaultRecipe(new ItemStack(Items.field_185163_cU), new ItemStack(Items.field_185164_cV, 2), new ItemStack(Items.field_185163_cU), 110);
        addDefaultRecipe(new ItemStack(Items.field_151174_bG), new ItemStack(Items.field_151174_bG, 3), new ItemStack(Items.field_151170_bI), 5);
        addDefaultRecipe(new ItemStack(Items.field_151172_bF), new ItemStack(Items.field_151172_bF, 3), ItemStack.field_190927_a, 0);
        addDefaultRecipe(new ItemStack(Items.field_151100_aR, 1, 3), new ItemStack(Items.field_151100_aR, 3, 3), ItemStack.field_190927_a, 0);
        addDefaultRecipe(new ItemStack(Items.field_151120_aE), new ItemStack(Items.field_151120_aE, 2), ItemStack.field_190927_a, 0);
        addDefaultRecipe(new ItemStack((Block)Blocks.field_150434_aF), new ItemStack((Block)Blocks.field_150434_aF, 2), ItemStack.field_190927_a, 0);
        addDefaultRecipe(new ItemStack(Blocks.field_150395_bd), new ItemStack(Blocks.field_150395_bd, 2), ItemStack.field_190927_a, 0);
        addDefaultRecipe(new ItemStack(Blocks.field_150392_bi), new ItemStack(Blocks.field_150392_bi, 2), ItemStack.field_190927_a, 0);
        addDefaultRecipe(new ItemStack(Items.field_151080_bb), new ItemStack(Blocks.field_150423_aK), new ItemStack(Items.field_151080_bb), 100);
        addDefaultRecipe(new ItemStack(Items.field_151081_bc), new ItemStack(Blocks.field_150440_ba), new ItemStack(Items.field_151081_bc), 100);
        addDefaultRecipe(new ItemStack((Block)Blocks.field_150327_N, 1, 0), new ItemStack((Block)Blocks.field_150327_N, 3, 0), ItemStack.field_190927_a, 0);
        addDefaultRecipe(new ItemStack((Block)Blocks.field_150328_O, 1, 0), new ItemStack((Block)Blocks.field_150328_O, 3, 0), ItemStack.field_190927_a, 0);
        addDefaultRecipe(new ItemStack((Block)Blocks.field_150328_O, 1, 1), new ItemStack((Block)Blocks.field_150328_O, 3, 1), ItemStack.field_190927_a, 0);
        addDefaultRecipe(new ItemStack((Block)Blocks.field_150328_O, 1, 2), new ItemStack((Block)Blocks.field_150328_O, 3, 2), ItemStack.field_190927_a, 0);
        addDefaultRecipe(new ItemStack((Block)Blocks.field_150328_O, 1, 3), new ItemStack((Block)Blocks.field_150328_O, 3, 3), ItemStack.field_190927_a, 0);
        addDefaultRecipe(new ItemStack((Block)Blocks.field_150328_O, 1, 4), new ItemStack((Block)Blocks.field_150328_O, 3, 4), ItemStack.field_190927_a, 0);
        addDefaultRecipe(new ItemStack((Block)Blocks.field_150328_O, 1, 5), new ItemStack((Block)Blocks.field_150328_O, 3, 5), ItemStack.field_190927_a, 0);
        addDefaultRecipe(new ItemStack((Block)Blocks.field_150328_O, 1, 6), new ItemStack((Block)Blocks.field_150328_O, 3, 6), ItemStack.field_190927_a, 0);
        addDefaultRecipe(new ItemStack((Block)Blocks.field_150328_O, 1, 7), new ItemStack((Block)Blocks.field_150328_O, 3, 7), ItemStack.field_190927_a, 0);
        addDefaultRecipe(new ItemStack((Block)Blocks.field_150328_O, 1, 8), new ItemStack((Block)Blocks.field_150328_O, 3, 8), ItemStack.field_190927_a, 0);
        addDefaultRecipe(new ItemStack((Block)Blocks.field_150398_cm, 1, 0), new ItemStack((Block)Blocks.field_150398_cm, 2, 0), ItemStack.field_190927_a, 0);
        addDefaultRecipe(new ItemStack((Block)Blocks.field_150398_cm, 1, 1), new ItemStack((Block)Blocks.field_150398_cm, 2, 1), ItemStack.field_190927_a, 0);
        addDefaultRecipe(new ItemStack((Block)Blocks.field_150398_cm, 1, 4), new ItemStack((Block)Blocks.field_150398_cm, 2, 4), ItemStack.field_190927_a, 0);
        addDefaultRecipe(new ItemStack((Block)Blocks.field_150398_cm, 1, 5), new ItemStack((Block)Blocks.field_150398_cm, 2, 5), ItemStack.field_190927_a, 0);
        ArrayList<ItemStack> crops = new ArrayList<ItemStack>();
        crops.add(new ItemStack((Block)Blocks.field_150338_P));
        crops.add(new ItemStack((Block)Blocks.field_150337_Q));
        for (final ItemStack input : crops) {
            addDefaultRecipe(input, ItemHelper.cloneStack(input, 2), ItemStack.field_190927_a, 0);
        }
        crops = new ArrayList<ItemStack>();
        crops.add(new ItemStack(Items.field_151075_bm));
        for (final ItemStack input : crops) {
            addDefaultRecipe(input, ItemHelper.cloneStack(input, 2), ItemStack.field_190927_a, 0);
        }
        final ItemStack input2 = new ItemStack(Blocks.field_185766_cS);
        final ItemStack output = new ItemStack(Items.field_185161_cS);
        addDefaultRecipe(input2, ItemHelper.cloneStack(output, 2), input2, 100);
        addDefaultTreeRecipe(new ItemStack(Blocks.field_150345_g, 1, 0), new ItemStack(Blocks.field_150364_r, 6, 0), new ItemStack(Blocks.field_150345_g, 1, 0));
        addDefaultTreeRecipe(new ItemStack(Blocks.field_150345_g, 1, 1), new ItemStack(Blocks.field_150364_r, 6, 1), new ItemStack(Blocks.field_150345_g, 1, 1));
        addDefaultTreeRecipe(new ItemStack(Blocks.field_150345_g, 1, 2), new ItemStack(Blocks.field_150364_r, 6, 2), new ItemStack(Blocks.field_150345_g, 1, 2));
        addDefaultTreeRecipe(new ItemStack(Blocks.field_150345_g, 1, 3), new ItemStack(Blocks.field_150364_r, 6, 3), new ItemStack(Blocks.field_150345_g, 1, 3));
        addDefaultTreeRecipe(new ItemStack(Blocks.field_150345_g, 1, 4), new ItemStack(Blocks.field_150363_s, 6, 0), new ItemStack(Blocks.field_150345_g, 1, 4));
        addDefaultTreeRecipe(new ItemStack(Blocks.field_150345_g, 1, 5), new ItemStack(Blocks.field_150363_s, 6, 1), new ItemStack(Blocks.field_150345_g, 1, 5));
        loadRecipes();
    }
    
    public static void loadRecipes() {
        final String[] oreNames;
        final String[] oreNameList = oreNames = OreDictionary.getOreNames();
        for (final String name : oreNames) {
            if (name.startsWith("seed")) {
                final String oreName = name.substring(4);
                addDefaultOreDictionaryRecipe(oreName);
            }
        }
    }
    
    public static void refresh() {
        final Map<List<ComparableItemStackValidated>, InsolatorRecipe> tempMap = (Map<List<ComparableItemStackValidated>, InsolatorRecipe>)new Object2ObjectOpenHashMap(InsolatorManager.recipeMap.size());
        final Set<ComparableItemStackValidated> tempSet = (Set<ComparableItemStackValidated>)new ObjectOpenHashSet();
        for (final Map.Entry<List<ComparableItemStackValidated>, InsolatorRecipe> entry : InsolatorManager.recipeMap.entrySet()) {
            final InsolatorRecipe tempRecipe = entry.getValue();
            final ComparableItemStackValidated primary = convertInput(tempRecipe.primaryInput);
            final ComparableItemStackValidated secondary = convertInput(tempRecipe.secondaryInput);
            tempMap.put(Arrays.asList(primary, secondary), tempRecipe);
            tempSet.add(primary);
            tempSet.add(secondary);
        }
        InsolatorManager.recipeMap.clear();
        InsolatorManager.recipeMap = tempMap;
        InsolatorManager.validationSet.clear();
        InsolatorManager.validationSet = tempSet;
        final Set<ComparableItemStackValidated> tempSet2 = (Set<ComparableItemStackValidated>)new ObjectOpenHashSet();
        for (final ComparableItemStackValidated entry2 : InsolatorManager.lockSet) {
            final ComparableItemStackValidated lock = convertInput(new ItemStack(entry2.item, entry2.stackSize, entry2.metadata));
            tempSet2.add(lock);
        }
        InsolatorManager.lockSet.clear();
        InsolatorManager.lockSet = tempSet2;
    }
    
    public static InsolatorRecipe addRecipe(final int energy, final int water, final ItemStack primaryInput, final ItemStack secondaryInput, final ItemStack primaryOutput, final ItemStack secondaryOutput, final int secondaryChance, final Type type) {
        if (primaryInput.func_190926_b() || secondaryInput.func_190926_b() || primaryOutput.func_190926_b() || energy <= 0 || water <= 0 || recipeExists(primaryInput, secondaryInput)) {
            return null;
        }
        final InsolatorRecipe recipe = new InsolatorRecipe(primaryInput, secondaryInput, primaryOutput, secondaryOutput, secondaryOutput.func_190926_b() ? 0 : secondaryChance, energy, water, type);
        InsolatorManager.recipeMap.put(Arrays.asList(convertInput(primaryInput), convertInput(secondaryInput)), recipe);
        InsolatorManager.validationSet.add(convertInput(primaryInput));
        InsolatorManager.validationSet.add(convertInput(secondaryInput));
        return recipe;
    }
    
    public static InsolatorRecipe addRecipe(final int energy, final int water, final ItemStack primaryInput, final ItemStack secondaryInput, final ItemStack primaryOutput, final ItemStack secondaryOutput, final int secondaryChance) {
        return addRecipe(energy, water, primaryInput, secondaryInput, primaryOutput, secondaryOutput, secondaryChance, Type.STANDARD);
    }
    
    public static InsolatorRecipe addRecipe(final int energy, final int water, final ItemStack primaryInput, final ItemStack secondaryInput, final ItemStack primaryOutput, final ItemStack secondaryOutput) {
        return addRecipe(energy, water, primaryInput, secondaryInput, primaryOutput, secondaryOutput, 100, Type.STANDARD);
    }
    
    public static InsolatorRecipe addRecipe(final int energy, final int water, final ItemStack primaryInput, final ItemStack secondaryInput, final ItemStack primaryOutput) {
        return addRecipe(energy, water, primaryInput, secondaryInput, primaryOutput, ItemStack.field_190927_a, 0, Type.STANDARD);
    }
    
    public static InsolatorRecipe addRecipe(final int energy, final ItemStack primaryInput, final ItemStack secondaryInput, final ItemStack primaryOutput, final ItemStack secondaryOutput, final int secondaryChance, final Type type) {
        return addRecipe(energy, energy / 4, primaryInput, secondaryInput, primaryOutput, secondaryOutput, secondaryChance, type);
    }
    
    public static InsolatorRecipe addRecipe(final int energy, final ItemStack primaryInput, final ItemStack secondaryInput, final ItemStack primaryOutput, final ItemStack secondaryOutput, final int secondaryChance) {
        return addRecipe(energy, energy / 4, primaryInput, secondaryInput, primaryOutput, secondaryOutput, secondaryChance, Type.STANDARD);
    }
    
    public static InsolatorRecipe addRecipe(final int energy, final ItemStack primaryInput, final ItemStack secondaryInput, final ItemStack primaryOutput, final ItemStack secondaryOutput) {
        return addRecipe(energy, energy / 4, primaryInput, secondaryInput, primaryOutput, secondaryOutput, 100, Type.STANDARD);
    }
    
    public static InsolatorRecipe addRecipe(final int energy, final ItemStack primaryInput, final ItemStack secondaryInput, final ItemStack primaryOutput) {
        return addRecipe(energy, energy / 4, primaryInput, secondaryInput, primaryOutput, ItemStack.field_190927_a, 0, Type.STANDARD);
    }
    
    public static InsolatorRecipe removeRecipe(final ItemStack primaryInput, final ItemStack secondaryInput) {
        final InsolatorRecipe recipe = InsolatorManager.recipeMap.remove(Arrays.asList(convertInput(primaryInput), convertInput(secondaryInput)));
        return (recipe != null) ? recipe : InsolatorManager.recipeMap.remove(Arrays.asList(convertInput(secondaryInput), convertInput(primaryInput)));
    }
    
    public static ComparableItemStackValidated convertInput(final ItemStack stack) {
        return new ComparableItemStackValidated(stack, InsolatorManager.oreValidator);
    }
    
    private static void addFertilizer(final ItemStack fertilizer) {
        InsolatorManager.lockSet.add(convertInput(fertilizer));
    }
    
    public static void addDefaultOreDictionaryRecipe(final String oreType) {
        if (oreType.length() <= 0) {
            return;
        }
        final String seedName = "seed" + StringHelper.titleCase(oreType);
        final String cropName = "crop" + StringHelper.titleCase(oreType);
        final List<ItemStack> registeredSeeds = (List<ItemStack>)OreDictionary.getOres(seedName, false);
        final List<ItemStack> registeredCrops = (List<ItemStack>)OreDictionary.getOres(cropName, false);
        if (registeredSeeds.isEmpty() || registeredCrops.isEmpty()) {
            return;
        }
        boolean isTuber = false;
        boolean isBlock = false;
        for (final ItemStack seed : registeredSeeds) {
            for (final ItemStack crop : registeredCrops) {
                if (ItemHelper.itemsEqualWithMetadata(seed, crop)) {
                    isTuber = true;
                }
            }
        }
        if (ItemHelper.isBlock((ItemStack)registeredCrops.get(0))) {
            isBlock = true;
        }
        final ItemStack seed2 = ItemHelper.cloneStack((ItemStack)registeredSeeds.get(0), 1);
        final ItemStack crop2 = ItemHelper.cloneStack((ItemStack)registeredCrops.get(0), isTuber ? 3 : 1);
        if (isBlock || isTuber) {
            addDefaultRecipe(seed2, crop2, ItemStack.field_190927_a, 0);
        }
        else {
            addDefaultRecipe(seed2, crop2, seed2, 110);
        }
    }
    
    public static void addDefaultRecipe(final ItemStack primaryInput, final ItemStack primaryOutput, final ItemStack secondaryOutput, final int secondaryChance) {
        addDefaultRecipe(4800, primaryInput, primaryOutput, secondaryOutput, secondaryChance, Type.STANDARD);
    }
    
    public static void addDefaultRecipe(final int energy, final ItemStack primaryInput, final ItemStack primaryOutput, final ItemStack secondaryOutput, final int secondaryChance, final Type type) {
        addDefaultRecipe(energy, energy / 4, primaryInput, primaryOutput, secondaryOutput, secondaryChance, Math.min(secondaryChance * 2, 125), Math.min(secondaryChance * 3, 150), type);
    }
    
    public static void addDefaultRecipe(final int energy, final int water, final ItemStack primaryInput, final ItemStack primaryOutput, final ItemStack secondaryOutput, final int secondaryChance, final int secondaryChanceRich, final int secondaryChanceFlux, final Type type) {
        if (!secondaryOutput.func_190926_b()) {
            addRecipe(energy, water, primaryInput, ItemFertilizer.fertilizerBasic, primaryOutput, secondaryOutput, secondaryChance, type);
            addRecipe(energy * 3 / 2, water * 3 / 2, primaryInput, ItemFertilizer.fertilizerRich, ItemHelper.cloneStack(primaryOutput, primaryOutput.func_190916_E() * 2), secondaryOutput, secondaryChanceRich, type);
            addRecipe(energy * 2, water * 2, primaryInput, ItemFertilizer.fertilizerFlux, ItemHelper.cloneStack(primaryOutput, primaryOutput.func_190916_E() * 3), secondaryOutput, secondaryChanceFlux, type);
        }
        else {
            addRecipe(energy, water, primaryInput, ItemFertilizer.fertilizerBasic, primaryOutput, ItemStack.field_190927_a, 0, type);
            addRecipe(energy * 3 / 2, water * 3 / 2, primaryInput, ItemFertilizer.fertilizerRich, ItemHelper.cloneStack(primaryOutput, primaryOutput.func_190916_E() * 2), ItemStack.field_190927_a, 0, type);
            addRecipe(energy * 2, water * 2, primaryInput, ItemFertilizer.fertilizerFlux, ItemHelper.cloneStack(primaryOutput, primaryOutput.func_190916_E() * 3), ItemStack.field_190927_a, 0, type);
        }
    }
    
    public static void addDefaultTreeRecipe(final ItemStack primaryInput, final ItemStack primaryOutput, final ItemStack secondaryOutput) {
        addDefaultTreeRecipe(4800, primaryInput, primaryOutput, secondaryOutput, 100);
    }
    
    public static void addDefaultTreeRecipe(final int energy, final ItemStack primaryInput, final ItemStack primaryOutput, final ItemStack secondaryOutput, final int secondaryChance) {
        if (!secondaryOutput.func_190926_b()) {
            addRecipe(energy * 2, primaryInput, ItemFertilizer.fertilizerBasic, primaryOutput, secondaryOutput, secondaryChance, Type.TREE);
            addRecipe(energy * 2 * 3 / 2, primaryInput, ItemFertilizer.fertilizerRich, ItemHelper.cloneStack(primaryOutput, primaryOutput.func_190916_E() * 2), secondaryOutput, Math.min(secondaryChance * 2, 125), Type.TREE);
            addRecipe(energy * 2 * 2, primaryInput, ItemFertilizer.fertilizerFlux, ItemHelper.cloneStack(primaryOutput, primaryOutput.func_190916_E() * 3), secondaryOutput, Math.min(secondaryChance * 3, 150), Type.TREE);
        }
        else {
            addRecipe(energy * 2, primaryInput, ItemFertilizer.fertilizerBasic, primaryOutput, ItemStack.field_190927_a, 0, Type.TREE);
            addRecipe(energy * 2 * 3 / 2, primaryInput, ItemFertilizer.fertilizerRich, ItemHelper.cloneStack(primaryOutput, primaryOutput.func_190916_E() * 2), ItemStack.field_190927_a, 0, Type.TREE);
            addRecipe(energy * 2 * 2, primaryInput, ItemFertilizer.fertilizerFlux, ItemHelper.cloneStack(primaryOutput, primaryOutput.func_190916_E() * 3), ItemStack.field_190927_a, 0, Type.TREE);
        }
    }
    
    static {
        InsolatorManager.recipeMap = (Map<List<ComparableItemStackValidated>, InsolatorRecipe>)new Object2ObjectOpenHashMap();
        InsolatorManager.validationSet = (Set<ComparableItemStackValidated>)new ObjectOpenHashSet();
        InsolatorManager.lockSet = (Set<ComparableItemStackValidated>)new ObjectOpenHashSet();
        (InsolatorManager.oreValidator = new OreValidator()).addPrefix("seed");
        InsolatorManager.oreValidator.addPrefix("crop");
    }
    
    public static class InsolatorRecipe
    {
        final ItemStack primaryInput;
        final ItemStack secondaryInput;
        final ItemStack primaryOutput;
        final ItemStack secondaryOutput;
        final int secondaryChance;
        final int energy;
        final int water;
        final boolean hasFertilizer;
        final Type type;
        
        InsolatorRecipe(final ItemStack secondaryInput, final ItemStack primaryInput, final ItemStack primaryOutput, final ItemStack secondaryOutput, final int secondaryChance, final int energy, final int water, final Type type) {
            if (InsolatorManager.isItemFertilizer(primaryInput) && !InsolatorManager.isItemFertilizer(secondaryInput)) {
                this.primaryInput = secondaryInput;
                this.secondaryInput = primaryInput;
            }
            else {
                this.primaryInput = primaryInput;
                this.secondaryInput = secondaryInput;
            }
            this.primaryOutput = primaryOutput;
            this.secondaryOutput = secondaryOutput;
            this.secondaryChance = secondaryChance;
            this.energy = energy;
            this.water = water;
            this.type = type;
            this.hasFertilizer = (InsolatorManager.isItemFertilizer(secondaryInput) || InsolatorManager.isItemFertilizer(primaryInput));
        }
        
        public ItemStack getPrimaryInput() {
            return this.primaryInput;
        }
        
        public ItemStack getSecondaryInput() {
            return this.secondaryInput;
        }
        
        public ItemStack getPrimaryOutput() {
            return this.primaryOutput;
        }
        
        public ItemStack getSecondaryOutput() {
            return this.secondaryOutput;
        }
        
        public int getSecondaryOutputChance() {
            return this.secondaryChance;
        }
        
        public int getEnergy() {
            return this.energy;
        }
        
        public int getWater() {
            return this.water;
        }
        
        public Type getType() {
            return this.type;
        }
        
        public boolean hasFertilizer() {
            return this.hasFertilizer;
        }
    }
    
    public enum Type
    {
        STANDARD, 
        TREE;
    }
}
