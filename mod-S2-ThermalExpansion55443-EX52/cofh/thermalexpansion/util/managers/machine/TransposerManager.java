// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalexpansion.util.managers.machine;

import net.minecraftforge.oredict.OreDictionary;
import net.minecraft.potion.PotionUtils;
import it.unimi.dsi.fastutil.objects.ObjectOpenHashSet;
import it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap;
import java.util.Iterator;
import net.minecraft.init.PotionTypes;
import net.minecraft.potion.PotionType;
import cofh.thermalfoundation.item.ItemFertilizer;
import cofh.thermalexpansion.item.ItemFrame;
import cofh.thermalexpansion.block.storage.BlockCell;
import cofh.core.util.helpers.ItemHelper;
import cofh.thermalfoundation.item.ItemMaterial;
import cofh.thermalfoundation.init.TFFluids;
import net.minecraft.block.Block;
import net.minecraftforge.fluids.FluidRegistry;
import net.minecraft.init.Blocks;
import net.minecraft.item.Item;
import net.minecraftforge.common.ForgeModContainer;
import net.minecraft.init.Items;
import java.util.Arrays;
import cofh.core.util.helpers.FluidHelper;
import net.minecraftforge.fluids.FluidStack;
import net.minecraft.item.ItemStack;
import cofh.core.inventory.OreValidator;
import java.util.Set;
import cofh.core.util.ItemWrapper;
import cofh.core.inventory.ComparableItemStackValidatedNBT;
import java.util.List;
import java.util.Map;

public class TransposerManager
{
    private static Map<List<Integer>, TransposerRecipe> recipeMapFill;
    private static Map<ComparableItemStackValidatedNBT, TransposerRecipe> recipeMapExtract;
    private static Map<ItemWrapper, ContainerOverride> containerOverrides;
    private static Set<ComparableItemStackValidatedNBT> validationSet;
    private static OreValidator oreValidator;
    public static final int DEFAULT_ENERGY = 400;
    
    public static TransposerRecipe getFillRecipe(final ItemStack input, final FluidStack fluid) {
        return (input.func_190926_b() || fluid == null) ? null : TransposerManager.recipeMapFill.get(Arrays.asList(convertInput(input).hashCode(), FluidHelper.getFluidHash(fluid)));
    }
    
    public static TransposerRecipe getExtractRecipe(final ItemStack input) {
        return input.func_190926_b() ? null : TransposerManager.recipeMapExtract.get(convertInput(input));
    }
    
    public static ContainerOverride getContainerOverride(final ItemStack input) {
        return input.func_190926_b() ? null : TransposerManager.containerOverrides.get(new ItemWrapper(input));
    }
    
    public static boolean fillRecipeExists(final ItemStack input, final FluidStack fluid) {
        return getFillRecipe(input, fluid) != null;
    }
    
    public static boolean extractRecipeExists(final ItemStack input) {
        return getExtractRecipe(input) != null;
    }
    
    public static boolean containerOverrideExists(final ItemStack input) {
        return getContainerOverride(input) != null;
    }
    
    public static TransposerRecipe[] getFillRecipeList() {
        return TransposerManager.recipeMapFill.values().toArray(new TransposerRecipe[TransposerManager.recipeMapFill.size()]);
    }
    
    public static TransposerRecipe[] getExtractRecipeList() {
        return TransposerManager.recipeMapExtract.values().toArray(new TransposerRecipe[TransposerManager.recipeMapExtract.size()]);
    }
    
    public static boolean isItemValid(final ItemStack input) {
        return !input.func_190926_b() && TransposerManager.validationSet.contains(convertInput(input));
    }
    
    public static void preInit() {
        addContainerOverride(new ItemStack(Items.field_151131_as), new ItemStack(Items.field_151133_ar), 100);
        addContainerOverride(new ItemStack(Items.field_151129_at), new ItemStack(Items.field_151133_ar), 100);
        addContainerOverride(new ItemStack(Items.field_151117_aB), new ItemStack(Items.field_151133_ar), 100);
        addContainerOverride(new ItemStack((Item)ForgeModContainer.getInstance().universalBucket), new ItemStack(Items.field_151133_ar), 100);
    }
    
    public static void initialize() {
        addFillRecipe(4000, new ItemStack(Blocks.field_150347_e), new ItemStack(Blocks.field_150341_Y), new FluidStack(FluidRegistry.WATER, 250), false);
        addFillRecipe(4000, new ItemStack(Blocks.field_150417_aV), new ItemStack(Blocks.field_150417_aV, 1, 1), new FluidStack(FluidRegistry.WATER, 250), false);
        addExtractRecipe(2400, new ItemStack((Block)Blocks.field_150434_aF), ItemStack.field_190927_a, new FluidStack(FluidRegistry.WATER, 500), 0, false);
        addExtractRecipe(2400, new ItemStack((Block)Blocks.field_150436_aH), new ItemStack(Items.field_151102_aT, 2), new FluidStack(FluidRegistry.WATER, 250), 0, false);
        final FluidStack water = new FluidStack(FluidRegistry.WATER, 1000);
        for (int i = 0; i < 16; ++i) {
            addFillRecipe(400, new ItemStack(Blocks.field_192444_dS, 1, i), new ItemStack(Blocks.field_192443_dR, 1, i), water, false);
        }
        int energy = 2000;
        final FluidStack cryoFluid = new FluidStack(TFFluids.fluidCryotheum, 200);
        addFillRecipe(energy, ItemMaterial.crystalRedstone, new ItemStack(Items.field_151137_ax, 2), cryoFluid, false);
        addFillRecipe(energy, ItemMaterial.crystalGlowstone, new ItemStack(Items.field_151114_aO), cryoFluid, false);
        addFillRecipe(energy, ItemMaterial.crystalEnder, new ItemStack(Items.field_151079_bi), cryoFluid, false);
        energy = 400;
        addFillRecipe(energy, new ItemStack(Blocks.field_150432_aD), new ItemStack(Blocks.field_150403_cj), cryoFluid, false);
        addFillRecipe(energy, ItemMaterial.dustCryotheum, new ItemStack(Blocks.field_150432_aD), new FluidStack(FluidRegistry.WATER, 1000), false);
        addFillRecipe(energy, ItemMaterial.dustCryotheum, new ItemStack(Items.field_151137_ax, 10), new FluidStack(TFFluids.fluidRedstone, 1000), false);
        addFillRecipe(energy, ItemMaterial.dustCryotheum, new ItemStack(Items.field_151114_aO, 4), new FluidStack(TFFluids.fluidGlowstone, 1000), false);
        addFillRecipe(energy, ItemMaterial.dustCryotheum, new ItemStack(Items.field_151079_bi, 4), new FluidStack(TFFluids.fluidEnder, 1000), false);
        FluidStack expFluid = new FluidStack(TFFluids.fluidExperience, 200);
        addFillRecipe(16000, ItemHelper.cloneStack(ItemMaterial.dustSulfur, 2), new ItemStack(Items.field_151065_br), expFluid, false);
        addFillRecipe(16000, ItemHelper.cloneStack(Items.field_151126_ay, 2), ItemMaterial.dustBlizz, expFluid, false);
        addFillRecipe(16000, ItemHelper.cloneStack(ItemMaterial.dustNiter, 2), ItemMaterial.dustBlitz, expFluid, false);
        addFillRecipe(16000, ItemHelper.cloneStack(ItemMaterial.dustObsidian, 2), ItemMaterial.dustBasalz, expFluid, false);
        if (FluidRegistry.isFluidRegistered("essence")) {
            expFluid = FluidRegistry.getFluidStack("essence", 200);
            addFillRecipe(16000, ItemHelper.cloneStack(ItemMaterial.dustSulfur, 2), new ItemStack(Items.field_151065_br), expFluid, false);
            addFillRecipe(16000, ItemHelper.cloneStack(Items.field_151126_ay, 2), ItemMaterial.dustBlizz, expFluid, false);
            addFillRecipe(16000, ItemHelper.cloneStack(ItemMaterial.dustNiter, 2), ItemMaterial.dustBlitz, expFluid, false);
            addFillRecipe(16000, ItemHelper.cloneStack(ItemMaterial.dustObsidian, 2), ItemMaterial.dustBasalz, expFluid, false);
        }
        if (FluidRegistry.isFluidRegistered("xpjuice")) {
            expFluid = FluidRegistry.getFluidStack("xpjuice", 200);
            addFillRecipe(16000, ItemHelper.cloneStack(ItemMaterial.dustSulfur, 2), new ItemStack(Items.field_151065_br), expFluid, false);
            addFillRecipe(16000, ItemHelper.cloneStack(Items.field_151126_ay, 2), ItemMaterial.dustBlizz, expFluid, false);
            addFillRecipe(16000, ItemHelper.cloneStack(ItemMaterial.dustNiter, 2), ItemMaterial.dustBlitz, expFluid, false);
            addFillRecipe(16000, ItemHelper.cloneStack(ItemMaterial.dustObsidian, 2), ItemMaterial.dustBasalz, expFluid, false);
        }
        final FluidStack redstoneFluid = new FluidStack(TFFluids.fluidRedstone, 4000);
        if (BlockCell.enableClassicRecipes) {
            addFillRecipe(16000, ItemFrame.frameCell2, ItemFrame.frameCell2Filled, redstoneFluid, false);
            addFillRecipe(16000, ItemFrame.frameCell3, ItemFrame.frameCell3Filled, redstoneFluid, false);
            addFillRecipe(16000, ItemFrame.frameCell4, ItemFrame.frameCell4Filled, redstoneFluid, false);
        }
        addFillRecipe(400, new ItemStack(Blocks.field_150360_v, 1, 0), new ItemStack(Blocks.field_150360_v, 1, 1), new FluidStack(FluidRegistry.WATER, 1000), true);
        addFillRecipe(400, new ItemStack(Items.field_151054_z), new ItemStack(Items.field_151009_A), new FluidStack(TFFluids.fluidMushroomStew, 250), true);
        addFillRecipe(400, new ItemStack(Items.field_151069_bo), new ItemStack(Items.field_151062_by), new FluidStack(TFFluids.fluidExperience, 250), false);
        addFillRecipe(1600, ItemFertilizer.fertilizerBasic, ItemFertilizer.fertilizerRich, new FluidStack(TFFluids.fluidSap, 200), false);
        addFillRecipe(800, ItemMaterial.dustBiomass, ItemMaterial.dustBiomassRich, new FluidStack(TFFluids.fluidSeedOil, 100), false);
        addFillRecipe(800, ItemMaterial.dustBioblend, ItemMaterial.dustBioblendRich, new FluidStack(TFFluids.fluidSeedOil, 100), false);
        loadPotions();
        loadRecipes();
    }
    
    public static void loadPotions() {
        for (final PotionType type : PotionType.field_185176_a) {
            if (type != PotionTypes.field_185229_a) {
                addDefaultPotionRecipes(type);
            }
        }
    }
    
    public static void loadRecipes() {
        final FluidStack cryoStack = new FluidStack(TFFluids.fluidCryotheum, 200);
        addFillRecipe(2000, ItemHelper.getOre("oreCinnabar"), ItemHelper.cloneStack(ItemMaterial.crystalCinnabar, 4), cryoStack, false);
        if (FluidRegistry.isFluidRegistered("essence")) {
            addFillRecipe(400, new ItemStack(Items.field_151069_bo), new ItemStack(Items.field_151062_by), new FluidStack(FluidRegistry.getFluid("essence"), 250), false);
        }
        if (FluidRegistry.isFluidRegistered("xpjuice")) {
            addFillRecipe(400, new ItemStack(Items.field_151069_bo), new ItemStack(Items.field_151062_by), new FluidStack(FluidRegistry.getFluid("xpjuice"), 250), false);
        }
        addDefaultSeedOilRecipes();
    }
    
    public static void refresh() {
        final Map<List<Integer>, TransposerRecipe> tempFill = (Map<List<Integer>, TransposerRecipe>)new Object2ObjectOpenHashMap(TransposerManager.recipeMapFill.size());
        final Map<ComparableItemStackValidatedNBT, TransposerRecipe> tempExtract = (Map<ComparableItemStackValidatedNBT, TransposerRecipe>)new Object2ObjectOpenHashMap(TransposerManager.recipeMapExtract.size());
        final Map<ItemWrapper, ContainerOverride> tempOverrides = (Map<ItemWrapper, ContainerOverride>)new Object2ObjectOpenHashMap(TransposerManager.containerOverrides.size());
        final Set<ComparableItemStackValidatedNBT> tempSet = (Set<ComparableItemStackValidatedNBT>)new ObjectOpenHashSet();
        for (final Map.Entry<List<Integer>, TransposerRecipe> entry : TransposerManager.recipeMapFill.entrySet()) {
            final TransposerRecipe tempRecipe = entry.getValue();
            final ComparableItemStackValidatedNBT input = convertInput(tempRecipe.input);
            tempFill.put(Arrays.asList(input.hashCode(), FluidHelper.getFluidHash(tempRecipe.fluid)), tempRecipe);
            tempSet.add(input);
        }
        for (final Map.Entry<ComparableItemStackValidatedNBT, TransposerRecipe> entry2 : TransposerManager.recipeMapExtract.entrySet()) {
            final TransposerRecipe tempRecipe = entry2.getValue();
            final ComparableItemStackValidatedNBT input = convertInput(tempRecipe.input);
            tempExtract.put(input, tempRecipe);
            tempSet.add(input);
        }
        for (final Map.Entry<ItemWrapper, ContainerOverride> entry3 : TransposerManager.containerOverrides.entrySet()) {
            final ContainerOverride tempOverride = entry3.getValue();
            final ItemWrapper input2 = new ItemWrapper(tempOverride.input);
            tempOverrides.put(input2, tempOverride);
        }
        TransposerManager.recipeMapFill.clear();
        TransposerManager.recipeMapExtract.clear();
        TransposerManager.recipeMapFill = tempFill;
        TransposerManager.recipeMapExtract = tempExtract;
        TransposerManager.validationSet.clear();
        TransposerManager.validationSet = tempSet;
        TransposerManager.containerOverrides.clear();
        TransposerManager.containerOverrides = tempOverrides;
    }
    
    public static TransposerRecipe addFillRecipe(final int energy, final ItemStack input, final ItemStack output, final FluidStack fluid, final boolean reversible) {
        if (input.func_190926_b() || output.func_190926_b() || fluid == null || fluid.amount <= 0 || energy <= 0) {
            return null;
        }
        if (fillRecipeExists(input, fluid)) {
            return null;
        }
        final TransposerRecipe recipeFill = new TransposerRecipe(input, output, fluid, energy, 100);
        TransposerManager.recipeMapFill.put(Arrays.asList(convertInput(input).hashCode(), FluidHelper.getFluidHash(fluid)), recipeFill);
        TransposerManager.validationSet.add(convertInput(input));
        if (reversible) {
            addExtractRecipe(energy, output, input, fluid, 100, false);
        }
        return recipeFill;
    }
    
    public static TransposerRecipe addExtractRecipe(final int energy, final ItemStack input, final ItemStack output, final FluidStack fluid, final int chance, final boolean reversible) {
        if (input.func_190926_b() || fluid == null || fluid.amount <= 0 || energy <= 0) {
            return null;
        }
        if (extractRecipeExists(input)) {
            return null;
        }
        if ((output.func_190926_b() && reversible) || (output.func_190926_b() && chance != 0)) {
            return null;
        }
        final TransposerRecipe recipeExtraction = new TransposerRecipe(input, output, fluid, energy, chance);
        TransposerManager.recipeMapExtract.put(convertInput(input), recipeExtraction);
        TransposerManager.validationSet.add(convertInput(input));
        if (reversible) {
            addFillRecipe(energy, output, input, fluid, false);
        }
        return recipeExtraction;
    }
    
    public static TransposerRecipe removeFillRecipe(final ItemStack input, final FluidStack fluid) {
        return TransposerManager.recipeMapFill.remove(Arrays.asList(convertInput(input).hashCode(), FluidHelper.getFluidHash(fluid)));
    }
    
    public static TransposerRecipe removeExtractRecipe(final ItemStack input) {
        return TransposerManager.recipeMapExtract.remove(convertInput(input));
    }
    
    public static ComparableItemStackValidatedNBT convertInput(final ItemStack stack) {
        return new ComparableItemStackValidatedNBT(stack, TransposerManager.oreValidator);
    }
    
    public static ContainerOverride addContainerOverride(final ItemStack input, final ItemStack output, final int chance) {
        if (input.func_190926_b() || output.func_190926_b() || chance <= 0) {
            return null;
        }
        if (containerOverrideExists(input)) {
            return null;
        }
        final ContainerOverride override = new ContainerOverride(input, output, chance);
        TransposerManager.containerOverrides.put(new ItemWrapper(input), override);
        return override;
    }
    
    public static void addDefaultPotionRecipes(final PotionType type) {
        addFillRecipe(800, new ItemStack(Items.field_151069_bo), PotionUtils.func_185188_a(new ItemStack((Item)Items.field_151068_bn, 1), type), TFFluids.getPotion(250, type), true);
        addFillRecipe(800, new ItemStack(Items.field_151069_bo), PotionUtils.func_185188_a(new ItemStack((Item)Items.field_185155_bH, 1), type), TFFluids.getSplashPotion(250, type), true);
        addFillRecipe(800, new ItemStack(Items.field_151069_bo), PotionUtils.func_185188_a(new ItemStack((Item)Items.field_185156_bI, 1), type), TFFluids.getLingeringPotion(250, type), true);
        addFillRecipe(400, new ItemStack(Items.field_151032_g), PotionUtils.func_185188_a(new ItemStack(Items.field_185167_i), type), TFFluids.getLingeringPotion(25, type), false);
    }
    
    public static void addDefaultSeedOilRecipes() {
        for (final String name : OreDictionary.getOreNames()) {
            if (name.startsWith("seed") && !name.startsWith("seeds")) {
                final List<ItemStack> seed = (List<ItemStack>)OreDictionary.getOres(name, false);
                if (!seed.isEmpty()) {
                    addExtractRecipe(1600, ItemHelper.cloneStack((ItemStack)seed.get(0), 1), ItemStack.field_190927_a, new FluidStack(TFFluids.fluidSeedOil, 50), 0, false);
                }
            }
        }
    }
    
    static {
        TransposerManager.recipeMapFill = (Map<List<Integer>, TransposerRecipe>)new Object2ObjectOpenHashMap();
        TransposerManager.recipeMapExtract = (Map<ComparableItemStackValidatedNBT, TransposerRecipe>)new Object2ObjectOpenHashMap();
        TransposerManager.containerOverrides = (Map<ItemWrapper, ContainerOverride>)new Object2ObjectOpenHashMap();
        TransposerManager.validationSet = (Set<ComparableItemStackValidatedNBT>)new ObjectOpenHashSet();
        (TransposerManager.oreValidator = new OreValidator()).addPrefix("block");
        TransposerManager.oreValidator.addPrefix("ore");
        TransposerManager.oreValidator.addPrefix("dust");
        TransposerManager.oreValidator.addPrefix("ingot");
        TransposerManager.oreValidator.addPrefix("nugget");
        TransposerManager.oreValidator.addPrefix("gem");
        TransposerManager.oreValidator.addPrefix("seed");
        TransposerManager.oreValidator.addPrefix("crop");
    }
    
    public static class TransposerRecipe
    {
        final ItemStack input;
        final ItemStack output;
        final FluidStack fluid;
        final int energy;
        final int chance;
        
        public TransposerRecipe(final ItemStack input, final ItemStack output, final FluidStack fluid, final int energy, final int chance) {
            this.input = input;
            this.output = output;
            this.fluid = fluid;
            this.energy = energy;
            this.chance = chance;
        }
        
        public ItemStack getInput() {
            return this.input;
        }
        
        public ItemStack getOutput() {
            return this.output;
        }
        
        public FluidStack getFluid() {
            return this.fluid;
        }
        
        public int getEnergy() {
            return this.energy;
        }
        
        public int getChance() {
            return this.chance;
        }
    }
    
    public static class ContainerOverride
    {
        final ItemStack input;
        final ItemStack output;
        final int chance;
        
        public ContainerOverride(final ItemStack input, final ItemStack output, final int chance) {
            this.input = input;
            this.output = output;
            this.chance = chance;
        }
        
        public ItemStack getInput() {
            return this.input;
        }
        
        public ItemStack getOutput() {
            return this.output;
        }
        
        public int getChance() {
            return this.chance;
        }
    }
}
