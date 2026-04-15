// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalexpansion.util.managers.machine;

import it.unimi.dsi.fastutil.objects.ObjectOpenHashSet;
import it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap;
import java.util.Iterator;
import net.minecraft.item.ItemFood;
import cofh.thermalexpansion.util.parsers.BaseParser;
import cofh.core.util.helpers.ItemHelper;
import net.minecraft.item.crafting.FurnaceRecipes;
import net.minecraft.item.ItemStack;
import cofh.core.inventory.OreValidator;
import java.util.Set;
import cofh.core.inventory.ComparableItemStackValidated;
import java.util.Map;

public class FurnaceManager
{
    private static Map<ComparableItemStackValidated, FurnaceRecipe> recipeMap;
    private static Map<ComparableItemStackValidated, FurnaceRecipe> recipeMapPyrolysis;
    private static Set<ComparableItemStackValidated> foodSet;
    private static OreValidator oreValidator;
    public static final int DEFAULT_ENERGY = 2000;
    
    public static FurnaceRecipe getRecipe(final ItemStack input, final boolean pyrolysis) {
        if (input.func_190926_b()) {
            return null;
        }
        final ComparableItemStackValidated query = convertInput(input);
        if (pyrolysis) {
            FurnaceRecipe recipe = FurnaceManager.recipeMapPyrolysis.get(query);
            if (recipe == null) {
                query.metadata = 32767;
                recipe = FurnaceManager.recipeMapPyrolysis.get(query);
            }
            return recipe;
        }
        FurnaceRecipe recipe = FurnaceManager.recipeMap.get(query);
        if (recipe == null) {
            query.metadata = 32767;
            recipe = FurnaceManager.recipeMap.get(query);
        }
        return recipe;
    }
    
    public static boolean recipeExists(final ItemStack input, final boolean pyrolysis) {
        return getRecipe(input, pyrolysis) != null;
    }
    
    public static FurnaceRecipe[] getRecipeList(final boolean pyrolysis) {
        if (pyrolysis) {
            return FurnaceManager.recipeMapPyrolysis.values().toArray(new FurnaceRecipe[0]);
        }
        return FurnaceManager.recipeMap.values().toArray(new FurnaceRecipe[0]);
    }
    
    public static void initialize() {
        final Map<ItemStack, ItemStack> smeltingList = FurnaceRecipes.func_77602_a().func_77599_b();
        for (final ItemStack key : smeltingList.keySet()) {
            if (!key.func_190926_b()) {
                if (recipeExists(key, false)) {
                    continue;
                }
                ItemStack output = smeltingList.get(key);
                if (BaseParser.hasOre(ItemHelper.getOreName(output))) {
                    output = ItemHelper.cloneStack(BaseParser.getOre(ItemHelper.getOreName(output)), output.func_190916_E());
                }
                int energy = 2000;
                if (output.func_77973_b() instanceof ItemFood) {
                    FurnaceManager.foodSet.add(convertInput(key));
                    energy /= 2;
                }
                if (ItemHelper.isDust(key) && ItemHelper.isIngot(output)) {
                    addRecipe(energy * 3 / 4, key, output);
                }
                else {
                    if (ItemHelper.getItemDamage(key) == 32767) {
                        final ItemStack testKey = ItemHelper.cloneStack(key);
                        testKey.func_77964_b(0);
                        if (ItemHelper.hasOreName(testKey) && FurnaceManager.oreValidator.validate(ItemHelper.getOreName(testKey))) {
                            addRecipe(energy, testKey, output);
                            continue;
                        }
                    }
                    addRecipe(energy, key, output);
                }
            }
        }
    }
    
    public static void refresh() {
        final Map<ComparableItemStackValidated, FurnaceRecipe> tempMap = (Map<ComparableItemStackValidated, FurnaceRecipe>)new Object2ObjectOpenHashMap(FurnaceManager.recipeMap.size());
        final Map<ComparableItemStackValidated, FurnaceRecipe> tempMapPyrolysis = (Map<ComparableItemStackValidated, FurnaceRecipe>)new Object2ObjectOpenHashMap(FurnaceManager.recipeMapPyrolysis.size());
        final Set<ComparableItemStackValidated> tempFood = (Set<ComparableItemStackValidated>)new ObjectOpenHashSet();
        for (final Map.Entry<ComparableItemStackValidated, FurnaceRecipe> entry : FurnaceManager.recipeMap.entrySet()) {
            final FurnaceRecipe tempRecipe = entry.getValue();
            tempMap.put(convertInput(tempRecipe.input), tempRecipe);
        }
        for (final Map.Entry<ComparableItemStackValidated, FurnaceRecipe> entry : FurnaceManager.recipeMapPyrolysis.entrySet()) {
            final FurnaceRecipe tempRecipe = entry.getValue();
            tempMapPyrolysis.put(convertInput(tempRecipe.input), tempRecipe);
        }
        for (final ComparableItemStackValidated entry2 : FurnaceManager.foodSet) {
            final ComparableItemStackValidated food = convertInput(new ItemStack(entry2.item, entry2.stackSize, entry2.metadata));
            tempFood.add(food);
        }
        FurnaceManager.recipeMap.clear();
        FurnaceManager.recipeMap = tempMap;
        FurnaceManager.recipeMapPyrolysis.clear();
        FurnaceManager.recipeMapPyrolysis = tempMapPyrolysis;
        FurnaceManager.foodSet.clear();
        FurnaceManager.foodSet = tempFood;
    }
    
    public static FurnaceRecipe addRecipe(final int energy, final ItemStack input, final ItemStack output) {
        if (input.func_190926_b() || output.func_190926_b() || energy <= 0 || recipeExists(input, false)) {
            return null;
        }
        final FurnaceRecipe recipe = new FurnaceRecipe(input, output, energy);
        FurnaceManager.recipeMap.put(convertInput(input), recipe);
        return recipe;
    }
    
    public static FurnaceRecipe addRecipePyrolysis(final int energy, final ItemStack input, final ItemStack output, final int creosote) {
        if (input.func_190926_b() || output.func_190926_b() || energy <= 0 || recipeExists(input, true)) {
            return null;
        }
        final FurnaceRecipe recipe = new FurnaceRecipe(input, output, energy, creosote);
        FurnaceManager.recipeMapPyrolysis.put(convertInput(input), recipe);
        return recipe;
    }
    
    public static FurnaceRecipe removeRecipe(final ItemStack input) {
        return FurnaceManager.recipeMap.remove(convertInput(input));
    }
    
    public static FurnaceRecipe removeRecipePyrolysis(final ItemStack input) {
        return FurnaceManager.recipeMapPyrolysis.remove(convertInput(input));
    }
    
    public static ComparableItemStackValidated convertInput(final ItemStack stack) {
        return new ComparableItemStackValidated(stack, FurnaceManager.oreValidator);
    }
    
    public static boolean isFood(final ItemStack input) {
        if (input.func_190926_b()) {
            return false;
        }
        final ComparableItemStackValidated query = convertInput(input);
        if (FurnaceManager.foodSet.contains(query)) {
            return true;
        }
        query.metadata = 32767;
        return FurnaceManager.foodSet.contains(query);
    }
    
    public static boolean isOre(final ItemStack stack) {
        return ItemHelper.isOre(stack) || ItemHelper.isCluster(stack);
    }
    
    static {
        FurnaceManager.recipeMap = (Map<ComparableItemStackValidated, FurnaceRecipe>)new Object2ObjectOpenHashMap();
        FurnaceManager.recipeMapPyrolysis = (Map<ComparableItemStackValidated, FurnaceRecipe>)new Object2ObjectOpenHashMap();
        FurnaceManager.foodSet = (Set<ComparableItemStackValidated>)new ObjectOpenHashSet();
        (FurnaceManager.oreValidator = new OreValidator()).addPrefix("ore");
        FurnaceManager.oreValidator.addPrefix("dust");
        FurnaceManager.oreValidator.addPrefix("log");
    }
    
    public static class FurnaceRecipe
    {
        final ItemStack input;
        final ItemStack output;
        final int energy;
        final int creosote;
        
        FurnaceRecipe(final ItemStack input, final ItemStack output, final int energy) {
            this(input, output, energy, 0);
        }
        
        FurnaceRecipe(final ItemStack input, final ItemStack output, final int energy, final int creosote) {
            this.input = input;
            this.output = output;
            this.energy = energy;
            this.creosote = creosote;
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
        
        public int getCreosote() {
            return this.creosote;
        }
    }
}
