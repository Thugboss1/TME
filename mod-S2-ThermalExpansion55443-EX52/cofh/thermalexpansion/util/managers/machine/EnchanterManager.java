// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalexpansion.util.managers.machine;

import net.minecraft.enchantment.EnchantmentHelper;
import cofh.thermalfoundation.item.ItemMaterial;
import net.minecraft.block.Block;
import net.minecraft.init.Blocks;
import java.util.Iterator;
import net.minecraft.item.ItemEnchantedBook;
import net.minecraft.enchantment.EnchantmentData;
import net.minecraft.enchantment.Enchantment;
import it.unimi.dsi.fastutil.objects.ObjectOpenHashSet;
import it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap;
import net.minecraft.init.Items;
import java.util.Arrays;
import net.minecraft.item.ItemStack;
import cofh.core.inventory.OreValidator;
import java.util.Set;
import cofh.core.inventory.ComparableItemStackValidatedNBT;
import java.util.List;
import java.util.Map;

public class EnchanterManager
{
    private static Map<List<ComparableItemStackValidatedNBT>, EnchanterRecipe> recipeMap;
    private static Set<ComparableItemStackValidatedNBT> validationSet;
    private static Set<ComparableItemStackValidatedNBT> lockSet;
    private static OreValidator oreValidator;
    public static final ItemStack ITEM_BOOK;
    public static final int[] DEFAULT_ENERGY;
    public static final int[] DEFAULT_EXPERIENCE;
    
    public static boolean isRecipeReversed(final ItemStack primaryInput, final ItemStack secondaryInput) {
        if (primaryInput.func_190926_b() || secondaryInput.func_190926_b()) {
            return false;
        }
        final ComparableItemStackValidatedNBT query = convertInput(primaryInput);
        final ComparableItemStackValidatedNBT querySecondary = convertInput(secondaryInput);
        final EnchanterRecipe recipe = EnchanterManager.recipeMap.get(Arrays.asList(query, querySecondary));
        return recipe == null && EnchanterManager.recipeMap.get(Arrays.asList(querySecondary, query)) != null;
    }
    
    public static EnchanterRecipe getRecipe(final ItemStack primaryInput, final ItemStack secondaryInput) {
        if (primaryInput.func_190926_b() || secondaryInput.func_190926_b()) {
            return null;
        }
        final ComparableItemStackValidatedNBT query = convertInput(primaryInput);
        final ComparableItemStackValidatedNBT querySecondary = convertInput(secondaryInput);
        EnchanterRecipe recipe = EnchanterManager.recipeMap.get(Arrays.asList(query, querySecondary));
        if (recipe == null) {
            recipe = EnchanterManager.recipeMap.get(Arrays.asList(querySecondary, query));
        }
        return recipe;
    }
    
    public static boolean recipeExists(final ItemStack primaryInput, final ItemStack secondaryInput) {
        return getRecipe(primaryInput, secondaryInput) != null;
    }
    
    public static EnchanterRecipe[] getRecipeList() {
        return EnchanterManager.recipeMap.values().toArray(new EnchanterRecipe[0]);
    }
    
    public static boolean isItemValid(final ItemStack input) {
        return !input.func_190926_b() && EnchanterManager.validationSet.contains(convertInput(input));
    }
    
    public static boolean isItemArcana(final ItemStack input) {
        return !input.func_190926_b() && EnchanterManager.lockSet.contains(convertInput(input));
    }
    
    public static void preInit() {
        addArcana(new ItemStack(Items.field_151122_aG));
    }
    
    public static void initialize() {
        addEnchantmentBooks();
    }
    
    public static void refresh() {
        final Map<List<ComparableItemStackValidatedNBT>, EnchanterRecipe> tempMap = (Map<List<ComparableItemStackValidatedNBT>, EnchanterRecipe>)new Object2ObjectOpenHashMap(EnchanterManager.recipeMap.size());
        final Set<ComparableItemStackValidatedNBT> tempSet = (Set<ComparableItemStackValidatedNBT>)new ObjectOpenHashSet();
        for (final Map.Entry<List<ComparableItemStackValidatedNBT>, EnchanterRecipe> entry : EnchanterManager.recipeMap.entrySet()) {
            EnchanterRecipe tempRecipe = entry.getValue();
            final ComparableItemStackValidatedNBT primary = convertInput(tempRecipe.primaryInput);
            final ComparableItemStackValidatedNBT secondary = convertInput(tempRecipe.secondaryInput);
            if (!tempRecipe.enchantName.isEmpty() && tempRecipe.output.func_77973_b() == Items.field_151134_bR) {
                final Enchantment enchant = Enchantment.func_180305_b(tempRecipe.enchantName);
                if (enchant != null) {
                    tempRecipe = new EnchanterRecipe(tempRecipe.primaryInput, tempRecipe.secondaryInput, ItemEnchantedBook.func_92111_a(new EnchantmentData(enchant, 1)), tempRecipe.experience, tempRecipe.energy, tempRecipe.type);
                }
            }
            tempMap.put(Arrays.asList(primary, secondary), tempRecipe);
            tempSet.add(primary);
            tempSet.add(secondary);
        }
        EnchanterManager.recipeMap.clear();
        EnchanterManager.recipeMap = tempMap;
        EnchanterManager.validationSet.clear();
        EnchanterManager.validationSet = tempSet;
        final Set<ComparableItemStackValidatedNBT> tempSet2 = (Set<ComparableItemStackValidatedNBT>)new ObjectOpenHashSet();
        for (final ComparableItemStackValidatedNBT entry2 : EnchanterManager.lockSet) {
            final ComparableItemStackValidatedNBT lock = convertInput(new ItemStack(entry2.item, entry2.stackSize, entry2.metadata));
            tempSet2.add(lock);
        }
        EnchanterManager.lockSet.clear();
        EnchanterManager.lockSet = tempSet2;
    }
    
    public static EnchanterRecipe addRecipe(final int energy, final ItemStack primaryInput, final ItemStack secondaryInput, final ItemStack output, final int experience, final Type type) {
        if (primaryInput.func_190926_b() || secondaryInput.func_190926_b() || energy <= 0 || recipeExists(primaryInput, secondaryInput)) {
            return null;
        }
        final EnchanterRecipe recipe = new EnchanterRecipe(primaryInput, secondaryInput, output, experience, energy, type);
        EnchanterManager.recipeMap.put(Arrays.asList(convertInput(primaryInput), convertInput(secondaryInput)), recipe);
        EnchanterManager.validationSet.add(convertInput(primaryInput));
        EnchanterManager.validationSet.add(convertInput(secondaryInput));
        return recipe;
    }
    
    public static void addDefaultEnchantmentRecipe(final ItemStack input, final String enchantName, final int tier) {
        if (tier < 0 || tier > 4) {
            return;
        }
        final Enchantment enchant = Enchantment.func_180305_b(enchantName);
        if (enchant == null) {
            return;
        }
        addRecipe(EnchanterManager.DEFAULT_ENERGY[tier], EnchanterManager.ITEM_BOOK, input, ItemEnchantedBook.func_92111_a(new EnchantmentData(enchant, 1)), EnchanterManager.DEFAULT_EXPERIENCE[tier], Type.STANDARD);
    }
    
    public static EnchanterRecipe removeRecipe(final ItemStack primaryInput, final ItemStack secondaryInput) {
        return EnchanterManager.recipeMap.remove(Arrays.asList(convertInput(primaryInput), convertInput(secondaryInput)));
    }
    
    public static ComparableItemStackValidatedNBT convertInput(final ItemStack stack) {
        return new ComparableItemStackValidatedNBT(stack, EnchanterManager.oreValidator);
    }
    
    private static void addArcana(final ItemStack arcana) {
        EnchanterManager.lockSet.add(convertInput(arcana));
    }
    
    private static void addEnchantmentBooks() {
        addDefaultEnchantmentRecipe(new ItemStack(Blocks.field_150343_Z), "unbreaking", 1);
        addDefaultEnchantmentRecipe(new ItemStack(Items.field_151156_bN), "mending", 3);
        addDefaultEnchantmentRecipe(new ItemStack(Items.field_185162_cT), "binding_curse", 3);
        addDefaultEnchantmentRecipe(new ItemStack(Items.field_151042_j), "protection", 0);
        addDefaultEnchantmentRecipe(new ItemStack(Items.field_151064_bs), "fire_protection", 1);
        addDefaultEnchantmentRecipe(new ItemStack(Items.field_151008_G), "feather_falling", 1);
        addDefaultEnchantmentRecipe(new ItemStack(Items.field_151016_H), "blast_protection", 1);
        addDefaultEnchantmentRecipe(new ItemStack(Items.field_185159_cQ), "projectile_protection", 1);
        addDefaultEnchantmentRecipe(new ItemStack(Items.field_151115_aP, 1, 3), "respiration", 2);
        addDefaultEnchantmentRecipe(new ItemStack(Items.field_179563_cD), "aqua_affinity", 2);
        addDefaultEnchantmentRecipe(new ItemStack(Items.field_179562_cC), "depth_strider", 2);
        addDefaultEnchantmentRecipe(new ItemStack((Block)Blocks.field_150398_cm, 1, 4), "thorns", 3);
        addDefaultEnchantmentRecipe(new ItemStack(Blocks.field_150432_aD), "frost_walker", 3);
        addDefaultEnchantmentRecipe(new ItemStack(Items.field_151073_bk), "vanishing_curse", 3);
        addDefaultEnchantmentRecipe(new ItemStack(Items.field_151128_bU), "sharpness", 0);
        addDefaultEnchantmentRecipe(new ItemStack(Items.field_151078_bh), "smite", 1);
        addDefaultEnchantmentRecipe(new ItemStack(Items.field_151070_bp), "bane_of_arthropods", 1);
        addDefaultEnchantmentRecipe(new ItemStack((Block)Blocks.field_150331_J), "knockback", 1);
        addDefaultEnchantmentRecipe(new ItemStack(Items.field_151072_bj), "fire_aspect", 2);
        addDefaultEnchantmentRecipe(new ItemStack(Items.field_151043_k), "looting", 2);
        addDefaultEnchantmentRecipe(new ItemStack(Items.field_151120_aE), "sweeping", 2);
        addDefaultEnchantmentRecipe(new ItemStack(Items.field_151137_ax), "efficiency", 0);
        addDefaultEnchantmentRecipe(new ItemStack(Items.field_151166_bC), "fortune", 2);
        addDefaultEnchantmentRecipe(new ItemStack(Items.field_151114_aO), "silk_touch", 3);
        addDefaultEnchantmentRecipe(new ItemStack(Items.field_151145_ak), "power", 0);
        addDefaultEnchantmentRecipe(new ItemStack(Items.field_151007_F), "punch", 2);
        addDefaultEnchantmentRecipe(new ItemStack(Items.field_151065_br), "flame", 2);
        addDefaultEnchantmentRecipe(new ItemStack(Items.field_151061_bv), "infinity", 3);
        addDefaultEnchantmentRecipe(new ItemStack(Items.field_151115_aP, 1, 2), "luck_of_the_sea", 2);
        addDefaultEnchantmentRecipe(new ItemStack(Items.field_151146_bM), "lure", 2);
        addDefaultEnchantmentRecipe(new ItemStack((Block)Blocks.field_150486_ae), "cofhcore:holding", 0);
        addDefaultEnchantmentRecipe(new ItemStack(Items.field_151062_by), "cofhcore:insight", 1);
        addDefaultEnchantmentRecipe(new ItemStack(Items.field_151075_bm), "cofhcore:leech", 1);
        addDefaultEnchantmentRecipe(new ItemStack(Items.field_151032_g), "cofhcore:multishot", 2);
        addDefaultEnchantmentRecipe(ItemMaterial.dustPetrotheum, "cofhcore:smashing", 2);
        addDefaultEnchantmentRecipe(ItemMaterial.dustPyrotheum, "cofhcore:smelting", 2);
        addDefaultEnchantmentRecipe(new ItemStack(Blocks.field_150425_aM), "cofhcore:soulbound", 1);
        addDefaultEnchantmentRecipe(new ItemStack(Items.field_151144_bL, 1, 1), "cofhcore:vorpal", 3);
    }
    
    static {
        EnchanterManager.recipeMap = (Map<List<ComparableItemStackValidatedNBT>, EnchanterRecipe>)new Object2ObjectOpenHashMap();
        EnchanterManager.validationSet = (Set<ComparableItemStackValidatedNBT>)new ObjectOpenHashSet();
        EnchanterManager.lockSet = (Set<ComparableItemStackValidatedNBT>)new ObjectOpenHashSet();
        (EnchanterManager.oreValidator = new OreValidator()).addPrefix("ingot");
        EnchanterManager.oreValidator.addPrefix("nugget");
        EnchanterManager.oreValidator.addPrefix("dust");
        EnchanterManager.oreValidator.addPrefix("gem");
        ITEM_BOOK = new ItemStack(Items.field_151122_aG);
        DEFAULT_ENERGY = new int[] { 4000, 12000, 24000, 40000, 60000 };
        DEFAULT_EXPERIENCE = new int[] { 500, 1500, 3000, 5000, 7500 };
    }
    
    public static class EnchanterRecipe
    {
        final ItemStack primaryInput;
        final ItemStack secondaryInput;
        final ItemStack output;
        final int experience;
        final int energy;
        final String enchantName;
        final Type type;
        
        EnchanterRecipe(final ItemStack primaryInput, final ItemStack secondaryInput, final ItemStack output, final int experience, final int energy, final Type type) {
            this.primaryInput = primaryInput;
            this.secondaryInput = secondaryInput;
            this.output = output;
            this.experience = experience;
            this.energy = energy;
            this.type = type;
            final Map<Enchantment, Integer> enchants = EnchantmentHelper.func_82781_a(output);
            if (enchants.isEmpty() || enchants.size() > 1) {
                this.enchantName = "";
            }
            else {
                this.enchantName = enchants.keySet().stream().findFirst().get().getRegistryName().toString();
            }
        }
        
        public ItemStack getPrimaryInput() {
            return this.primaryInput;
        }
        
        public ItemStack getSecondaryInput() {
            return this.secondaryInput;
        }
        
        public ItemStack getOutput() {
            return this.output;
        }
        
        public int getEnergy() {
            return this.energy;
        }
        
        public int getExperience() {
            return this.experience;
        }
        
        public String getEnchantName() {
            return this.enchantName;
        }
        
        public Type getType() {
            return this.type;
        }
    }
    
    public enum Type
    {
        STANDARD, 
        EMPOWERED;
    }
}
