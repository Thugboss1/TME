// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalexpansion.util.managers.machine;

import javax.annotation.Nullable;
import java.util.Collection;
import java.util.ArrayList;
import java.util.List;
import java.util.Iterator;
import it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap;
import net.minecraft.item.EnumDyeColor;
import net.minecraft.item.Item;
import cofh.thermalfoundation.init.TFItems;
import cofh.core.util.helpers.ColorHelper;
import net.minecraft.block.Block;
import net.minecraft.init.Blocks;
import cofh.thermalfoundation.init.TFFluids;
import cofh.core.util.helpers.ItemHelper;
import cofh.thermalfoundation.item.ItemMaterial;
import net.minecraftforge.fluids.FluidRegistry;
import java.util.Collections;
import net.minecraftforge.fluids.FluidStack;
import java.util.Arrays;
import net.minecraft.init.Items;
import cofh.thermalexpansion.item.ItemMorb;
import cofh.thermalexpansion.init.TEItems;
import net.minecraft.item.ItemStack;
import cofh.core.inventory.OreValidator;
import cofh.core.inventory.ComparableItemStackValidatedNBT;
import java.util.Map;

public class CentrifugeManager
{
    private static Map<ComparableItemStackValidatedNBT, CentrifugeRecipe> recipeMap;
    private static Map<ComparableItemStackValidatedNBT, CentrifugeRecipe> recipeMapMobs;
    private static OreValidator oreValidator;
    public static final int DEFAULT_ENERGY = 2000;
    
    public static CentrifugeRecipe getRecipe(final ItemStack input) {
        if (input.func_190926_b()) {
            return null;
        }
        final ComparableItemStackValidatedNBT query = convertInput(input);
        CentrifugeRecipe recipe = CentrifugeManager.recipeMap.get(query);
        if (recipe == null) {
            query.metadata = 32767;
            recipe = CentrifugeManager.recipeMap.get(query);
        }
        return recipe;
    }
    
    public static CentrifugeRecipe getRecipeMob(final ItemStack input) {
        if (input.func_190926_b() || !input.func_77973_b().equals(TEItems.itemMorb)) {
            return null;
        }
        final ComparableItemStackValidatedNBT query = convertInput(ItemMorb.getGenericMorb(input));
        return CentrifugeManager.recipeMapMobs.get(query);
    }
    
    public static boolean recipeExists(final ItemStack input) {
        return getRecipe(input) != null;
    }
    
    public static boolean recipeExistsMob(final ItemStack input) {
        return getRecipeMob(input) != null;
    }
    
    public static CentrifugeRecipe[] getRecipeList() {
        return CentrifugeManager.recipeMap.values().toArray(new CentrifugeRecipe[0]);
    }
    
    public static CentrifugeRecipe[] getRecipeListMobs() {
        return CentrifugeManager.recipeMapMobs.values().toArray(new CentrifugeRecipe[0]);
    }
    
    public static void initialize() {
        final int energy = 2000;
        addRecipe(energy, new ItemStack(Items.field_151064_bs), Arrays.asList(new ItemStack(Items.field_151123_aH), new ItemStack(Items.field_151065_br)), null);
        addRecipe(energy, new ItemStack(Items.field_151120_aE), Collections.singletonList(new ItemStack(Items.field_151102_aT, 2)), new FluidStack(FluidRegistry.WATER, 250));
        addRecipe(energy * 2, ItemHelper.cloneStack(ItemMaterial.dustElectrum, 2), Arrays.asList(ItemHelper.cloneStack(ItemMaterial.dustGold), ItemHelper.cloneStack(ItemMaterial.dustSilver)), null);
        addRecipe(energy * 3, ItemHelper.cloneStack(ItemMaterial.dustInvar, 3), Arrays.asList(ItemHelper.cloneStack(ItemMaterial.dustIron, 2), ItemHelper.cloneStack(ItemMaterial.dustNickel)), null);
        addRecipe(energy * 4, ItemHelper.cloneStack(ItemMaterial.dustBronze, 4), Arrays.asList(ItemHelper.cloneStack(ItemMaterial.dustCopper, 3), ItemHelper.cloneStack(ItemMaterial.dustTin)), null);
        addRecipe(energy * 2, ItemHelper.cloneStack(ItemMaterial.dustConstantan, 2), Arrays.asList(ItemHelper.cloneStack(ItemMaterial.dustCopper), ItemHelper.cloneStack(ItemMaterial.dustNickel)), null);
        addRecipe(energy * 4, ItemHelper.cloneStack(ItemMaterial.dustSignalum, 4), Arrays.asList(ItemHelper.cloneStack(ItemMaterial.dustCopper, 3), ItemHelper.cloneStack(ItemMaterial.dustSilver)), new FluidStack(TFFluids.fluidRedstone, 1000));
        addRecipe(energy * 4, ItemHelper.cloneStack(ItemMaterial.dustLumium, 4), Arrays.asList(ItemHelper.cloneStack(ItemMaterial.dustTin, 3), ItemHelper.cloneStack(ItemMaterial.dustSilver)), new FluidStack(TFFluids.fluidGlowstone, 1000));
        addRecipe(energy * 4, ItemHelper.cloneStack(ItemMaterial.dustEnderium, 4), Arrays.asList(ItemHelper.cloneStack(ItemMaterial.dustLead, 3), ItemHelper.cloneStack(ItemMaterial.dustPlatinum)), new FluidStack(TFFluids.fluidEnder, 1000));
        addRecipe(energy * 2, ItemHelper.cloneStack(ItemMaterial.dustPyrotheum, 2), Arrays.asList(ItemHelper.cloneStack(Items.field_151065_br, 2), ItemHelper.cloneStack(ItemMaterial.dustSulfur), new ItemStack(Items.field_151137_ax)), null);
        addRecipe(energy * 2, ItemHelper.cloneStack(ItemMaterial.dustCryotheum, 2), Arrays.asList(ItemHelper.cloneStack(ItemMaterial.dustBlizz, 2), ItemHelper.cloneStack(Items.field_151126_ay), new ItemStack(Items.field_151137_ax)), null);
        addRecipe(energy * 2, ItemHelper.cloneStack(ItemMaterial.dustAerotheum, 2), Arrays.asList(ItemHelper.cloneStack(ItemMaterial.dustBlitz, 2), ItemHelper.cloneStack(ItemMaterial.dustNiter), new ItemStack(Items.field_151137_ax)), null);
        addRecipe(energy * 2, ItemHelper.cloneStack(ItemMaterial.dustPetrotheum, 2), Arrays.asList(ItemHelper.cloneStack(ItemMaterial.dustBasalz, 2), ItemHelper.cloneStack(ItemMaterial.dustObsidian), new ItemStack(Items.field_151137_ax)), null);
        final ItemStack gravel = new ItemStack(Blocks.field_150351_n);
        final ItemStack sand = new ItemStack((Block)Blocks.field_150354_m);
        for (int i = 0; i < ColorHelper.WOOL_COLOR_CONFIG.length; ++i) {
            addRecipe(energy, new ItemStack(Blocks.field_192444_dS, 2, i), Arrays.asList(gravel, sand, new ItemStack((Item)TFItems.itemDye, 1, 15 - i)), Arrays.asList(100, 100, 10), null);
        }
        addRecipe(energy * 4, ItemHelper.getOre("dustBrass", 4), Arrays.asList(ItemHelper.cloneStack(ItemMaterial.dustCopper, 3), ItemHelper.getOre("dustZinc")), null);
        addRecipe(energy * 4, ItemHelper.getOre("dustCupronickel", 4), Arrays.asList(ItemHelper.cloneStack(ItemMaterial.dustCopper, 3), ItemMaterial.dustNickel), null);
        loadMobs();
    }
    
    public static void loadMobs() {
        addDefaultMobRecipe("minecraft:bat", Collections.singletonList(new ItemStack(Items.field_151116_aA)), Collections.singletonList(5), 0);
        addDefaultMobRecipe("minecraft:chicken", Arrays.asList(new ItemStack(Items.field_151008_G, 2), new ItemStack(Items.field_151076_bf)), Arrays.asList(50, 100), 2);
        addDefaultMobRecipe("minecraft:cow", Arrays.asList(new ItemStack(Items.field_151116_aA, 2), new ItemStack(Items.field_151082_bd, 3)), Arrays.asList(50, 70), 2);
        addDefaultMobRecipe("minecraft:donkey", Collections.singletonList(new ItemStack(Items.field_151116_aA, 2)), Collections.singletonList(50), 2);
        addDefaultMobRecipe("minecraft:horse", Collections.singletonList(new ItemStack(Items.field_151116_aA, 2)), Collections.singletonList(50), 2);
        addDefaultMobRecipe("minecraft:llama", Collections.singletonList(new ItemStack(Items.field_151116_aA, 2)), Collections.singletonList(50), 2);
        addDefaultMobRecipe("minecraft:mooshroom", Arrays.asList(new ItemStack(Items.field_151116_aA, 2), new ItemStack(Items.field_151082_bd, 3)), Arrays.asList(50, 70), 2);
        addDefaultMobRecipe("minecraft:ocelot", Collections.emptyList(), Collections.emptyList(), 2);
        addDefaultMobRecipe("minecraft:parrot", Collections.singletonList(new ItemStack(Items.field_151008_G, 2)), Collections.singletonList(80), 2);
        addDefaultMobRecipe("minecraft:pig", Collections.singletonList(new ItemStack(Items.field_151147_al, 3)), Collections.singletonList(70), 2);
        addDefaultMobRecipe("minecraft:polar_bear", Arrays.asList(new ItemStack(Items.field_151115_aP, 2), new ItemStack(Items.field_151115_aP, 2, 1)), Arrays.asList(80, 50), 2);
        addDefaultMobRecipe("minecraft:rabbit", Arrays.asList(new ItemStack(Items.field_179555_bs), new ItemStack(Items.field_179558_bo), new ItemStack(Items.field_179556_br)), Arrays.asList(50, 50, 10), 2);
        addDefaultMobRecipe("minecraft:sheep", Collections.singletonList(new ItemStack(Items.field_179561_bm, 2)), Collections.singletonList(80), 2);
        addDefaultMobRecipe("minecraft:skeleton_horse", Collections.singletonList(new ItemStack(Items.field_151100_aR, 1, EnumDyeColor.WHITE.func_176767_b())), Collections.singletonList(50), 2);
        addDefaultMobRecipe("minecraft:squid", Collections.singletonList(new ItemStack(Items.field_151100_aR, 3, EnumDyeColor.BLACK.func_176767_b())), Collections.singletonList(70), 2);
        addDefaultMobRecipe("minecraft:wolf", Collections.emptyList(), Collections.emptyList(), 2);
        addDefaultMobRecipe("minecraft:zombie_horse", Collections.singletonList(new ItemStack(Items.field_151078_bh, 2)), Collections.singletonList(50), 2);
        addDefaultMobRecipe("minecraft:blaze", Arrays.asList(new ItemStack(Items.field_151072_bj), ItemHelper.cloneStack(ItemMaterial.dustSulfur)), Arrays.asList(50, 25), 10);
        addDefaultMobRecipe("minecraft:cave_spider", Arrays.asList(new ItemStack(Items.field_151007_F, 2), new ItemStack(Items.field_151070_bp)), Arrays.asList(50, 25), 5);
        addDefaultMobRecipe("minecraft:creeper", Collections.singletonList(new ItemStack(Items.field_151016_H, 2)), Collections.singletonList(50), 5);
        addDefaultMobRecipe("minecraft:elder_guardian", Arrays.asList(new ItemStack(Items.field_179562_cC, 2), new ItemStack(Items.field_179563_cD)), Arrays.asList(50, 50), 10);
        addDefaultMobRecipe("minecraft:enderman", Collections.singletonList(new ItemStack(Items.field_151079_bi)), Collections.singletonList(50), 5);
        addDefaultMobRecipe("minecraft:endermite", Collections.emptyList(), Collections.emptyList(), 5);
        addDefaultMobRecipe("minecraft:evocation_illager", Arrays.asList(new ItemStack(Items.field_190929_cY), new ItemStack(Items.field_151166_bC)), Arrays.asList(100, 50), 10);
        addDefaultMobRecipe("minecraft:ghast", Arrays.asList(new ItemStack(Items.field_151073_bk), new ItemStack(Items.field_151016_H)), Arrays.asList(50, 50), 5);
        addDefaultMobRecipe("minecraft:guardian", Arrays.asList(new ItemStack(Items.field_179562_cC, 2), new ItemStack(Items.field_179563_cD)), Arrays.asList(50, 50), 10);
        addDefaultMobRecipe("minecraft:husk", Arrays.asList(new ItemStack(Items.field_151078_bh, 2), new ItemStack(Items.field_151042_j), new ItemStack(Items.field_151174_bG)), Arrays.asList(50, 2, 2), 5);
        addDefaultMobRecipe("minecraft:magma_cube", Arrays.asList(new ItemStack(Items.field_151064_bs), ItemHelper.cloneStack(ItemMaterial.dustSulfur)), Arrays.asList(50, 25), 2);
        addDefaultMobRecipe("minecraft:shulker", Collections.singletonList(new ItemStack(Items.field_190930_cZ)), Collections.singletonList(50), 5);
        addDefaultMobRecipe("minecraft:silverfish", Collections.emptyList(), Collections.emptyList(), 5);
        addDefaultMobRecipe("minecraft:skeleton", Arrays.asList(new ItemStack(Items.field_151032_g, 2), new ItemStack(Items.field_151103_aS, 2)), Arrays.asList(50, 50), 5);
        addDefaultMobRecipe("minecraft:slime", Collections.singletonList(new ItemStack(Items.field_151123_aH, 2)), Collections.singletonList(50), 2);
        addDefaultMobRecipe("minecraft:spider", Arrays.asList(new ItemStack(Items.field_151007_F, 2), new ItemStack(Items.field_151070_bp)), Arrays.asList(50, 25), 5);
        addDefaultMobRecipe("minecraft:stray", Arrays.asList(new ItemStack(Items.field_151032_g, 2), new ItemStack(Items.field_151103_aS, 2)), Arrays.asList(50, 50), 5);
        addDefaultMobRecipe("minecraft:vex", Collections.emptyList(), Collections.emptyList(), 3);
        addDefaultMobRecipe("minecraft:villager", Collections.singletonList(new ItemStack(Items.field_151166_bC)), Collections.singletonList(2), 0);
        addDefaultMobRecipe("minecraft:vindication_illager", Collections.singletonList(new ItemStack(Items.field_151166_bC)), Collections.singletonList(50), 5);
        addDefaultMobRecipe("minecraft:witch", Arrays.asList(new ItemStack(Items.field_151114_aO, 2), new ItemStack(Items.field_151016_H, 2), new ItemStack(Items.field_151137_ax, 2)), Arrays.asList(40, 40, 40), 5);
        addDefaultMobRecipe("minecraft:wither_skeleton", Arrays.asList(new ItemStack(Items.field_151044_h, 1), new ItemStack(Items.field_151103_aS, 2), new ItemStack(Items.field_151144_bL, 1, 1)), Arrays.asList(25, 50, 2), 5);
        addDefaultMobRecipe("minecraft:zombie", Arrays.asList(new ItemStack(Items.field_151078_bh, 2), new ItemStack(Items.field_151042_j), new ItemStack(Items.field_151174_bG)), Arrays.asList(50, 2, 2), 5);
        addDefaultMobRecipe("minecraft:zombie_pigman", Arrays.asList(new ItemStack(Items.field_151078_bh), new ItemStack(Items.field_151074_bl), new ItemStack(Items.field_151043_k)), Arrays.asList(50, 50, 2), 5);
        addDefaultMobRecipe("minecraft:zombie_villager", Arrays.asList(new ItemStack(Items.field_151078_bh, 2), new ItemStack(Items.field_151042_j), new ItemStack(Items.field_151174_bG)), Arrays.asList(50, 2, 2), 5);
        addDefaultMobRecipe("thermalfoundation:blizz", Arrays.asList(ItemHelper.cloneStack(ItemMaterial.rodBlizz), new ItemStack(Items.field_151126_ay, 4)), Arrays.asList(50, 25), 10);
        addDefaultMobRecipe("thermalfoundation:blitz", Arrays.asList(ItemHelper.cloneStack(ItemMaterial.rodBlitz), ItemHelper.cloneStack(ItemMaterial.dustNiter, 2)), Arrays.asList(50, 25), 10);
        addDefaultMobRecipe("thermalfoundation:basalz", Arrays.asList(ItemHelper.cloneStack(ItemMaterial.rodBasalz), ItemHelper.cloneStack(ItemMaterial.dustObsidian, 2)), Arrays.asList(50, 25), 10);
    }
    
    public static void refresh() {
        final Map<ComparableItemStackValidatedNBT, CentrifugeRecipe> tempMap = (Map<ComparableItemStackValidatedNBT, CentrifugeRecipe>)new Object2ObjectOpenHashMap(CentrifugeManager.recipeMap.size());
        final Map<ComparableItemStackValidatedNBT, CentrifugeRecipe> tempMapMobs = (Map<ComparableItemStackValidatedNBT, CentrifugeRecipe>)new Object2ObjectOpenHashMap(CentrifugeManager.recipeMapMobs.size());
        for (final Map.Entry<ComparableItemStackValidatedNBT, CentrifugeRecipe> entry : CentrifugeManager.recipeMap.entrySet()) {
            final CentrifugeRecipe tempRecipe = entry.getValue();
            tempMap.put(convertInput(tempRecipe.input), tempRecipe);
        }
        for (final Map.Entry<ComparableItemStackValidatedNBT, CentrifugeRecipe> entry : CentrifugeManager.recipeMapMobs.entrySet()) {
            final CentrifugeRecipe tempRecipe = entry.getValue();
            tempMapMobs.put(convertInput(tempRecipe.input), tempRecipe);
        }
        CentrifugeManager.recipeMap.clear();
        CentrifugeManager.recipeMap = tempMap;
        CentrifugeManager.recipeMapMobs.clear();
        CentrifugeManager.recipeMapMobs = tempMapMobs;
    }
    
    public static CentrifugeRecipe addRecipe(final int energy, final ItemStack input, final List<ItemStack> output, final List<Integer> chance, final FluidStack fluid) {
        if (input.func_190926_b() || (output.isEmpty() && fluid == null) || output.size() > 4 || energy <= 0 || recipeExists(input)) {
            return null;
        }
        final CentrifugeRecipe recipe = new CentrifugeRecipe(input, output, chance, fluid, energy);
        CentrifugeManager.recipeMap.put(convertInput(input), recipe);
        return recipe;
    }
    
    public static CentrifugeRecipe addRecipe(final int energy, final ItemStack input, final List<ItemStack> output, final FluidStack fluid) {
        if (input.func_190926_b() || (output.isEmpty() && fluid == null) || output.size() > 4 || energy <= 0 || recipeExists(input)) {
            return null;
        }
        final CentrifugeRecipe recipe = new CentrifugeRecipe(input, output, null, fluid, energy);
        CentrifugeManager.recipeMap.put(convertInput(input), recipe);
        return recipe;
    }
    
    public static CentrifugeRecipe addRecipeMob(final int energy, final ItemStack input, final List<ItemStack> output, final List<Integer> chance, final FluidStack fluid) {
        if (input.func_190926_b() || (output.isEmpty() && fluid == null) || output.size() > 4 || energy <= 0 || recipeExistsMob(input)) {
            return null;
        }
        final CentrifugeRecipe recipe = new CentrifugeRecipe(input, output, chance, fluid, energy);
        CentrifugeManager.recipeMapMobs.put(convertInput(input), recipe);
        return recipe;
    }
    
    public static CentrifugeRecipe removeRecipe(final ItemStack input) {
        return CentrifugeManager.recipeMap.remove(convertInput(input));
    }
    
    public static CentrifugeRecipe removeRecipeMob(final ItemStack input) {
        return CentrifugeManager.recipeMapMobs.remove(convertInput(input));
    }
    
    public static ComparableItemStackValidatedNBT convertInput(final ItemStack stack) {
        return new ComparableItemStackValidatedNBT(stack, CentrifugeManager.oreValidator);
    }
    
    public static void addDefaultMobRecipe(final String entityId, final List<ItemStack> output, final List<Integer> chance, final int xp) {
        if (!ItemMorb.validMobs.contains(entityId)) {
            return;
        }
        final ArrayList<ItemStack> outputStandard = new ArrayList<ItemStack>(output);
        final ArrayList<ItemStack> outputReusable = new ArrayList<ItemStack>(output);
        final ArrayList<Integer> chanceStandard = new ArrayList<Integer>(chance);
        final ArrayList<Integer> chanceReusable = new ArrayList<Integer>(chance);
        outputStandard.add(ItemHelper.cloneStack(ItemMorb.morbStandard));
        outputReusable.add(ItemHelper.cloneStack(ItemMorb.morbReusable));
        chanceStandard.add(25);
        chanceReusable.add(100);
        addRecipeMob(4000, ItemMorb.setTag(ItemHelper.cloneStack(ItemMorb.morbStandard), entityId, false), outputStandard, chanceStandard, new FluidStack(TFFluids.fluidExperience, xp * 20));
        addRecipeMob(4000, ItemMorb.setTag(ItemHelper.cloneStack(ItemMorb.morbReusable), entityId, false), outputReusable, chanceReusable, new FluidStack(TFFluids.fluidExperience, xp * 20));
    }
    
    static {
        CentrifugeManager.recipeMap = (Map<ComparableItemStackValidatedNBT, CentrifugeRecipe>)new Object2ObjectOpenHashMap();
        CentrifugeManager.recipeMapMobs = (Map<ComparableItemStackValidatedNBT, CentrifugeRecipe>)new Object2ObjectOpenHashMap();
        (CentrifugeManager.oreValidator = new OreValidator()).addPrefix("dust");
    }
    
    public static class CentrifugeRecipe
    {
        protected ItemStack input;
        protected List<ItemStack> output;
        protected List<Integer> chance;
        protected FluidStack fluid;
        protected int energy;
        
        CentrifugeRecipe(final ItemStack input, @Nullable final List<ItemStack> output, @Nullable final List<Integer> chance, @Nullable final FluidStack fluid, final int energy) {
            this.input = input;
            this.output = new ArrayList<ItemStack>();
            if (output != null) {
                this.output.addAll(output);
            }
            this.chance = new ArrayList<Integer>();
            if (chance != null) {
                this.chance.addAll(chance);
            }
            else {
                for (int i = 0; i < this.output.size(); ++i) {
                    this.chance.add(100);
                }
            }
            this.fluid = fluid;
            this.energy = energy;
        }
        
        public ItemStack getInput() {
            return this.input.func_77946_l();
        }
        
        public List<ItemStack> getOutput() {
            return this.output;
        }
        
        public List<Integer> getChance() {
            return this.chance;
        }
        
        public FluidStack getFluid() {
            return this.fluid;
        }
        
        public int getEnergy() {
            return this.energy;
        }
    }
}
