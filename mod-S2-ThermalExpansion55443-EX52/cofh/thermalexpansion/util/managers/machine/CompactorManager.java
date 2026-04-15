// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalexpansion.util.managers.machine;

import cofh.core.util.helpers.ItemHelper;
import cofh.core.util.helpers.StringHelper;
import java.util.Iterator;
import it.unimi.dsi.fastutil.objects.ObjectOpenHashSet;
import it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap;
import net.minecraftforge.oredict.OreDictionary;
import net.minecraft.item.ItemStack;
import java.util.Set;
import cofh.core.inventory.ComparableItemStackValidated;
import java.util.Map;

public class CompactorManager
{
    private static Map<ComparableItemStackValidated, CompactorRecipe> recipeMapAll;
    private static Map<ComparableItemStackValidated, CompactorRecipe> recipeMapPlate;
    private static Map<ComparableItemStackValidated, CompactorRecipe> recipeMapCoin;
    private static Map<ComparableItemStackValidated, CompactorRecipe> recipeMapGear;
    private static Set<ComparableItemStackValidated> validationSet;
    public static final int DEFAULT_ENERGY = 4000;
    
    public static CompactorRecipe getRecipe(final ItemStack input, final Mode mode) {
        if (input.func_190926_b()) {
            return null;
        }
        final ComparableItemStackValidated query = new ComparableItemStackValidated(input);
        CompactorRecipe recipe = null;
        switch (mode) {
            case PLATE: {
                recipe = CompactorManager.recipeMapPlate.get(query);
                if (recipe == null) {
                    query.metadata = 32767;
                    recipe = CompactorManager.recipeMapPlate.get(query);
                    break;
                }
                break;
            }
            case COIN: {
                recipe = CompactorManager.recipeMapCoin.get(query);
                if (recipe == null) {
                    query.metadata = 32767;
                    recipe = CompactorManager.recipeMapCoin.get(query);
                    break;
                }
                break;
            }
            case GEAR: {
                recipe = CompactorManager.recipeMapGear.get(query);
                if (recipe == null) {
                    query.metadata = 32767;
                    recipe = CompactorManager.recipeMapGear.get(query);
                    break;
                }
                break;
            }
        }
        if (recipe == null) {
            return CompactorManager.recipeMapAll.get(query);
        }
        return recipe;
    }
    
    public static boolean recipeExists(final ItemStack input, final Mode mode) {
        return getRecipe(input, mode) != null;
    }
    
    public static CompactorRecipe[] getRecipeList(final Mode mode) {
        switch (mode) {
            case PLATE: {
                return CompactorManager.recipeMapPlate.values().toArray(new CompactorRecipe[0]);
            }
            case COIN: {
                return CompactorManager.recipeMapCoin.values().toArray(new CompactorRecipe[0]);
            }
            case GEAR: {
                return CompactorManager.recipeMapGear.values().toArray(new CompactorRecipe[0]);
            }
            default: {
                return CompactorManager.recipeMapAll.values().toArray(new CompactorRecipe[0]);
            }
        }
    }
    
    public static boolean isItemValid(final ItemStack input) {
        return !input.func_190926_b() && CompactorManager.validationSet.contains(new ComparableItemStackValidated(input));
    }
    
    public static void initialize() {
        final String[] oreNames2;
        final String[] oreNames = oreNames2 = OreDictionary.getOreNames();
        for (final String oreName : oreNames2) {
            if (oreName.startsWith("plate")) {
                final String oreType = oreName.substring(5);
                addDefaultPlateRecipe(oreType);
            }
            else if (oreName.startsWith("gear")) {
                final String oreType = oreName.substring(4);
                addDefaultGearRecipe(oreType);
            }
            else if (oreName.startsWith("coin")) {
                final String oreType = oreName.substring(4);
                addDefaultCoinRecipe(oreType);
            }
        }
    }
    
    public static void refresh() {
        final Map<ComparableItemStackValidated, CompactorRecipe> tempAll = (Map<ComparableItemStackValidated, CompactorRecipe>)new Object2ObjectOpenHashMap(CompactorManager.recipeMapAll.size());
        final Map<ComparableItemStackValidated, CompactorRecipe> tempPlate = (Map<ComparableItemStackValidated, CompactorRecipe>)new Object2ObjectOpenHashMap(CompactorManager.recipeMapPlate.size());
        final Map<ComparableItemStackValidated, CompactorRecipe> tempMint = (Map<ComparableItemStackValidated, CompactorRecipe>)new Object2ObjectOpenHashMap(CompactorManager.recipeMapCoin.size());
        final Map<ComparableItemStackValidated, CompactorRecipe> tempGear = (Map<ComparableItemStackValidated, CompactorRecipe>)new Object2ObjectOpenHashMap(CompactorManager.recipeMapGear.size());
        final Set<ComparableItemStackValidated> tempSet = (Set<ComparableItemStackValidated>)new ObjectOpenHashSet();
        for (final Map.Entry<ComparableItemStackValidated, CompactorRecipe> entry : CompactorManager.recipeMapAll.entrySet()) {
            final CompactorRecipe tempRecipe = entry.getValue();
            final ComparableItemStackValidated input = new ComparableItemStackValidated(tempRecipe.input);
            tempPlate.put(input, tempRecipe);
            tempSet.add(input);
        }
        for (final Map.Entry<ComparableItemStackValidated, CompactorRecipe> entry : CompactorManager.recipeMapPlate.entrySet()) {
            final CompactorRecipe tempRecipe = entry.getValue();
            final ComparableItemStackValidated input = new ComparableItemStackValidated(tempRecipe.input);
            tempPlate.put(input, tempRecipe);
            tempSet.add(input);
        }
        for (final Map.Entry<ComparableItemStackValidated, CompactorRecipe> entry : CompactorManager.recipeMapCoin.entrySet()) {
            final CompactorRecipe tempRecipe = entry.getValue();
            final ComparableItemStackValidated input = new ComparableItemStackValidated(tempRecipe.input);
            tempMint.put(input, tempRecipe);
            tempSet.add(input);
        }
        for (final Map.Entry<ComparableItemStackValidated, CompactorRecipe> entry : CompactorManager.recipeMapGear.entrySet()) {
            final CompactorRecipe tempRecipe = entry.getValue();
            final ComparableItemStackValidated input = new ComparableItemStackValidated(tempRecipe.input);
            tempGear.put(input, tempRecipe);
            tempSet.add(input);
        }
        CompactorManager.recipeMapAll.clear();
        CompactorManager.recipeMapPlate.clear();
        CompactorManager.recipeMapCoin.clear();
        CompactorManager.recipeMapGear.clear();
        CompactorManager.recipeMapAll = tempAll;
        CompactorManager.recipeMapPlate = tempPlate;
        CompactorManager.recipeMapCoin = tempMint;
        CompactorManager.recipeMapGear = tempGear;
        CompactorManager.validationSet.clear();
        CompactorManager.validationSet = tempSet;
    }
    
    public static CompactorRecipe addRecipe(final int energy, final ItemStack input, final ItemStack output, final Mode mode) {
        if (input.func_190926_b() || output.func_190926_b() || energy <= 0 || recipeExists(input, mode)) {
            return null;
        }
        final CompactorRecipe recipe = new CompactorRecipe(input, output, energy);
        switch (mode) {
            case ALL: {
                CompactorManager.recipeMapAll.put(new ComparableItemStackValidated(input), recipe);
                break;
            }
            case PLATE: {
                CompactorManager.recipeMapPlate.put(new ComparableItemStackValidated(input), recipe);
                break;
            }
            case COIN: {
                CompactorManager.recipeMapCoin.put(new ComparableItemStackValidated(input), recipe);
                break;
            }
            case GEAR: {
                CompactorManager.recipeMapGear.put(new ComparableItemStackValidated(input), recipe);
                break;
            }
        }
        CompactorManager.validationSet.add(new ComparableItemStackValidated(input));
        return recipe;
    }
    
    public static CompactorRecipe removeRecipe(final ItemStack input, final Mode mode) {
        switch (mode) {
            case ALL: {
                return CompactorManager.recipeMapAll.remove(new ComparableItemStackValidated(input));
            }
            case PLATE: {
                return CompactorManager.recipeMapPlate.remove(new ComparableItemStackValidated(input));
            }
            case COIN: {
                return CompactorManager.recipeMapCoin.remove(new ComparableItemStackValidated(input));
            }
            default: {
                return CompactorManager.recipeMapGear.remove(new ComparableItemStackValidated(input));
            }
        }
    }
    
    public static ComparableItemStackValidated convertInput(final ItemStack stack) {
        return new ComparableItemStackValidated(stack);
    }
    
    private static void addDefaultPlateRecipe(final String oreType) {
        if (oreType == null || oreType.isEmpty()) {
            return;
        }
        final String plateName = "plate" + StringHelper.titleCase(oreType);
        if (!ItemHelper.oreNameExists(plateName)) {
            return;
        }
        addDefaultPlateRecipe(oreType, ItemHelper.getOre(plateName));
    }
    
    private static void addDefaultPlateRecipe(final String oreType, final ItemStack plate) {
        if (oreType == null || oreType.isEmpty()) {
            return;
        }
        addRecipe(4000, ItemHelper.getOre("ingot" + StringHelper.titleCase(oreType)), ItemHelper.cloneStack(plate, 1), Mode.PLATE);
        addRecipe(4000, ItemHelper.getOre("gem" + StringHelper.titleCase(oreType)), ItemHelper.cloneStack(plate, 1), Mode.PLATE);
    }
    
    private static void addDefaultGearRecipe(final String oreType) {
        if (oreType == null || oreType.isEmpty()) {
            return;
        }
        final String gearName = "gear" + StringHelper.titleCase(oreType);
        if (!ItemHelper.oreNameExists(gearName)) {
            return;
        }
        addDefaultGearRecipe(oreType, ItemHelper.getOre(gearName));
    }
    
    private static void addDefaultGearRecipe(final String oreType, final ItemStack gear) {
        if (oreType == null || oreType.isEmpty()) {
            return;
        }
        addRecipe(4000, ItemHelper.getOre("ingot" + StringHelper.titleCase(oreType), 4), ItemHelper.cloneStack(gear, 1), Mode.GEAR);
        addRecipe(4000, ItemHelper.getOre("gem" + StringHelper.titleCase(oreType), 4), ItemHelper.cloneStack(gear, 1), Mode.GEAR);
    }
    
    private static void addDefaultCoinRecipe(final String oreType) {
        if (oreType == null || oreType.isEmpty()) {
            return;
        }
        final String coinName = "coin" + StringHelper.titleCase(oreType);
        if (!ItemHelper.oreNameExists(coinName)) {
            return;
        }
        addDefaultCoinRecipe(oreType, ItemHelper.getOre(coinName));
    }
    
    private static void addDefaultCoinRecipe(final String oreType, final ItemStack coin) {
        if (oreType == null || oreType.isEmpty()) {
            return;
        }
        addRecipe(4000, ItemHelper.getOre("ingot" + StringHelper.titleCase(oreType)), ItemHelper.cloneStack(coin, 3), Mode.COIN);
    }
    
    static {
        CompactorManager.recipeMapAll = (Map<ComparableItemStackValidated, CompactorRecipe>)new Object2ObjectOpenHashMap();
        CompactorManager.recipeMapPlate = (Map<ComparableItemStackValidated, CompactorRecipe>)new Object2ObjectOpenHashMap();
        CompactorManager.recipeMapCoin = (Map<ComparableItemStackValidated, CompactorRecipe>)new Object2ObjectOpenHashMap();
        CompactorManager.recipeMapGear = (Map<ComparableItemStackValidated, CompactorRecipe>)new Object2ObjectOpenHashMap();
        CompactorManager.validationSet = (Set<ComparableItemStackValidated>)new ObjectOpenHashSet();
    }
    
    public static class CompactorRecipe
    {
        final ItemStack input;
        final ItemStack output;
        final int energy;
        
        CompactorRecipe(final ItemStack input, final ItemStack output, final int energy) {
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
    
    public enum Mode
    {
        ALL, 
        PLATE, 
        COIN, 
        GEAR;
    }
}
