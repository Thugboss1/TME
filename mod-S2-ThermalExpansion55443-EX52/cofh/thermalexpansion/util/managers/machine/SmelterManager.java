// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalexpansion.util.managers.machine;

import net.minecraft.block.Block;
import net.minecraft.init.Blocks;
import cofh.core.util.helpers.StringHelper;
import java.util.Iterator;
import it.unimi.dsi.fastutil.objects.ObjectOpenHashSet;
import it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap;
import net.minecraftforge.oredict.OreDictionary;
import cofh.core.util.helpers.ItemHelper;
import cofh.thermalfoundation.init.TFEquipment;
import net.minecraft.item.Item;
import net.minecraft.init.Items;
import cofh.thermalfoundation.item.ItemMaterial;
import java.util.Arrays;
import net.minecraft.item.ItemStack;
import cofh.core.inventory.OreValidator;
import java.util.Set;
import cofh.core.inventory.ComparableItemStackValidated;
import java.util.List;
import java.util.Map;

public class SmelterManager
{
    private static Map<List<ComparableItemStackValidated>, SmelterRecipe> recipeMap;
    private static Set<ComparableItemStackValidated> validationSet;
    private static Set<ComparableItemStackValidated> lockSet;
    private static OreValidator oreValidator;
    static final ItemStack BLOCK_SAND;
    static final ItemStack BLOCK_SOUL_SAND;
    static final int ORE_MULTIPLIER = 2;
    static final int ORE_MULTIPLIER_SPECIAL = 3;
    public static final int DEFAULT_ENERGY = 4000;
    
    private static SmelterRecipe getRecipeFwd(final ItemStack primaryInput, final ItemStack secondaryInput) {
        final ComparableItemStackValidated query = convertInput(primaryInput);
        final ComparableItemStackValidated querySecondary = convertInput(secondaryInput);
        SmelterRecipe recipe = SmelterManager.recipeMap.get(Arrays.asList(query, querySecondary));
        if (recipe == null) {
            if (isItemFlux(primaryInput)) {
                querySecondary.metadata = 32767;
            }
            else {
                query.metadata = 32767;
            }
            recipe = SmelterManager.recipeMap.get(Arrays.asList(query, querySecondary));
        }
        return recipe;
    }
    
    public static boolean isRecipeReversed(final ItemStack primaryInput, final ItemStack secondaryInput) {
        return !primaryInput.func_190926_b() && !secondaryInput.func_190926_b() && getRecipeFwd(primaryInput, secondaryInput) == null;
    }
    
    public static SmelterRecipe getRecipe(final ItemStack primaryInput, final ItemStack secondaryInput) {
        if (primaryInput.func_190926_b() || secondaryInput.func_190926_b()) {
            return null;
        }
        final ComparableItemStackValidated query = convertInput(primaryInput);
        final ComparableItemStackValidated querySecondary = convertInput(secondaryInput);
        SmelterRecipe recipe = SmelterManager.recipeMap.get(Arrays.asList(query, querySecondary));
        if (recipe == null) {
            recipe = SmelterManager.recipeMap.get(Arrays.asList(querySecondary, query));
        }
        if (recipe == null) {
            if (isItemFlux(primaryInput)) {
                querySecondary.metadata = 32767;
            }
            else {
                query.metadata = 32767;
            }
            recipe = SmelterManager.recipeMap.get(Arrays.asList(query, querySecondary));
            if (recipe == null) {
                recipe = SmelterManager.recipeMap.get(Arrays.asList(querySecondary, query));
            }
        }
        return recipe;
    }
    
    public static boolean recipeExists(final ItemStack primaryInput, final ItemStack secondaryInput) {
        return getRecipe(primaryInput, secondaryInput) != null;
    }
    
    public static SmelterRecipe[] getRecipeList() {
        return SmelterManager.recipeMap.values().toArray(new SmelterRecipe[0]);
    }
    
    public static boolean isItemValid(final ItemStack input) {
        if (input.func_190926_b()) {
            return false;
        }
        final ComparableItemStackValidated query = convertInput(input);
        if (SmelterManager.validationSet.contains(query)) {
            return true;
        }
        query.metadata = 32767;
        return SmelterManager.validationSet.contains(query);
    }
    
    public static boolean isItemFlux(final ItemStack input) {
        return !input.func_190926_b() && SmelterManager.lockSet.contains(convertInput(input));
    }
    
    public static void preInit() {
        addFlux(SmelterManager.BLOCK_SAND);
        addFlux(SmelterManager.BLOCK_SOUL_SAND);
        addFlux(ItemMaterial.crystalSlagRich);
        addFlux(ItemMaterial.crystalCinnabar);
    }
    
    public static void initialize() {
        addDefaultRecipes("Iron", ItemMaterial.ingotIron, ItemMaterial.ingotNickel);
        addDefaultRecipes("Gold", ItemMaterial.ingotGold, ItemStack.field_190927_a, 20);
        addDefaultRecipes("Copper", ItemMaterial.ingotCopper, ItemMaterial.ingotGold);
        addDefaultRecipes("Tin", ItemMaterial.ingotTin, ItemMaterial.ingotIron);
        addDefaultRecipes("Silver", ItemMaterial.ingotSilver, ItemMaterial.ingotLead);
        addDefaultRecipes("Aluminum", ItemMaterial.ingotAluminum, ItemMaterial.ingotIron);
        addDefaultRecipes("Lead", ItemMaterial.ingotLead, ItemMaterial.ingotSilver);
        addDefaultRecipes("Nickel", ItemMaterial.ingotNickel, ItemMaterial.ingotPlatinum, 15);
        addDefaultRecipes("Platinum", ItemMaterial.ingotPlatinum, ItemMaterial.ingotIridium);
        addDefaultRecipes("Iridium", ItemMaterial.ingotIridium, ItemMaterial.ingotPlatinum);
        addDefaultRecipes("Mithril", ItemMaterial.ingotMithril, ItemMaterial.ingotGold);
        addDefaultRecipes("Steel", ItemMaterial.ingotSteel);
        addDefaultRecipes("Electrum", ItemMaterial.ingotElectrum);
        addDefaultRecipes("Invar", ItemMaterial.ingotInvar);
        addDefaultRecipes("Bronze", ItemMaterial.ingotBronze);
        addDefaultRecipes("Constantan", ItemMaterial.ingotConstantan);
        addDefaultRecipes("Signalum", ItemMaterial.ingotSignalum);
        addDefaultRecipes("Lumium", ItemMaterial.ingotLumium);
        addDefaultRecipes("Enderium", ItemMaterial.ingotEnderium);
        final int energy = 6000;
        ItemStack ingot = new ItemStack(Items.field_151042_j);
        addRecycleRecipe(energy, new ItemStack(Items.field_151040_l), ingot, 1);
        addRecycleRecipe(energy, new ItemStack(Items.field_151035_b), ingot, 1);
        addRecycleRecipe(energy, new ItemStack(Items.field_151036_c), ingot, 1);
        addRecycleRecipe(energy, new ItemStack(Items.field_151037_a), ingot, 1);
        addRecycleRecipe(energy, new ItemStack(Items.field_151019_K), ingot, 1);
        addRecycleRecipe(energy, new ItemStack((Item)Items.field_151028_Y), ingot, 2);
        addRecycleRecipe(energy, new ItemStack((Item)Items.field_151030_Z), ingot, 4);
        addRecycleRecipe(energy, new ItemStack((Item)Items.field_151165_aa), ingot, 3);
        addRecycleRecipe(energy, new ItemStack((Item)Items.field_151167_ab), ingot, 2);
        addRecycleRecipe(energy, new ItemStack(Items.field_151138_bX), ingot, 2, false);
        ingot = new ItemStack(Items.field_151043_k);
        addRecycleRecipe(energy, new ItemStack(Items.field_151010_B), ingot, 1);
        addRecycleRecipe(energy, new ItemStack(Items.field_151005_D), ingot, 1);
        addRecycleRecipe(energy, new ItemStack(Items.field_151006_E), ingot, 1);
        addRecycleRecipe(energy, new ItemStack(Items.field_151011_C), ingot, 1);
        addRecycleRecipe(energy, new ItemStack(Items.field_151013_M), ingot, 1);
        addRecycleRecipe(energy, new ItemStack((Item)Items.field_151169_ag), ingot, 2);
        addRecycleRecipe(energy, new ItemStack((Item)Items.field_151171_ah), ingot, 4);
        addRecycleRecipe(energy, new ItemStack((Item)Items.field_151149_ai), ingot, 3);
        addRecycleRecipe(energy, new ItemStack((Item)Items.field_151151_aj), ingot, 2);
        addRecycleRecipe(energy, new ItemStack(Items.field_151136_bY), ingot, 2, false);
        for (final TFEquipment.ToolSetVanilla tool : new TFEquipment.ToolSetVanilla[] { TFEquipment.ToolSetVanilla.IRON, TFEquipment.ToolSetVanilla.GOLD }) {
            ingot = ItemHelper.getOre(tool.ingot);
            if (tool.enable[0]) {
                addRecycleRecipe(energy, tool.toolBow, ingot, 1);
            }
            if (tool.enable[1]) {
                addRecycleRecipe(energy, tool.toolFishingRod, ingot, 1);
            }
            if (tool.enable[2]) {
                addRecycleRecipe(energy, tool.toolShears, ingot, 1);
            }
            if (tool.enable[3]) {
                addRecycleRecipe(energy, tool.toolSickle, ingot, 1);
            }
            if (tool.enable[4]) {
                addRecycleRecipe(energy, tool.toolHammer, ingot, 2);
            }
            if (tool.enable[5]) {
                addRecycleRecipe(energy, tool.toolExcavator, ingot, 1);
            }
            if (tool.enable[6]) {
                addRecycleRecipe(energy, tool.toolShield, ingot, 3);
            }
        }
        for (final TFEquipment.ToolSet tool2 : TFEquipment.ToolSet.values()) {
            ingot = ItemHelper.getOre(tool2.ingot);
            if (tool2.enable[0]) {
                addRecycleRecipe(energy, tool2.toolSword, ingot, 1);
            }
            if (tool2.enable[1]) {
                addRecycleRecipe(energy, tool2.toolPickaxe, ingot, 1);
            }
            if (tool2.enable[2]) {
                addRecycleRecipe(energy, tool2.toolAxe, ingot, 1);
            }
            if (tool2.enable[3]) {
                addRecycleRecipe(energy, tool2.toolShovel, ingot, 1);
            }
            if (tool2.enable[4]) {
                addRecycleRecipe(energy, tool2.toolHoe, ingot, 1);
            }
            if (tool2.enable[5]) {
                addRecycleRecipe(energy, tool2.toolBow, ingot, 1);
            }
            if (tool2.enable[6]) {
                addRecycleRecipe(energy, tool2.toolFishingRod, ingot, 1);
            }
            if (tool2.enable[7]) {
                addRecycleRecipe(energy, tool2.toolShears, ingot, 1);
            }
            if (tool2.enable[8]) {
                addRecycleRecipe(energy, tool2.toolSickle, ingot, 1);
            }
            if (tool2.enable[9]) {
                addRecycleRecipe(energy, tool2.toolHammer, ingot, 2);
            }
            if (tool2.enable[10]) {
                addRecycleRecipe(energy, tool2.toolExcavator, ingot, 1);
            }
            if (tool2.enable[11]) {
                addRecycleRecipe(energy, tool2.toolShield, ingot, 3);
            }
        }
        for (final TFEquipment.ArmorSet armor : TFEquipment.ArmorSet.values()) {
            ingot = ItemHelper.getOre(armor.ingot);
            if (armor.enable[0]) {
                addRecycleRecipe(energy, armor.armorHelmet, ingot, 2);
            }
            if (armor.enable[1]) {
                addRecycleRecipe(energy, armor.armorChestplate, ingot, 4);
            }
            if (armor.enable[2]) {
                addRecycleRecipe(energy, armor.armorLegs, ingot, 3);
            }
            if (armor.enable[3]) {
                addRecycleRecipe(energy, armor.armorBoots, ingot, 2);
            }
        }
        for (final TFEquipment.HorseArmor armor2 : TFEquipment.HorseArmor.values()) {
            ingot = ItemHelper.getOre(armor2.ingot);
            addRecycleRecipe(energy, armor2.armor, ingot, 2, false);
        }
        final String[] oreNames2;
        final String[] oreNames = oreNames2 = OreDictionary.getOreNames();
        for (final String oreName : oreNames2) {
            if (oreName.startsWith("ore")) {
                if (isStandardOre(oreName)) {
                    final String oreType = oreName.substring(3);
                    addDefaultRecipes(oreType, "");
                }
            }
            else if (oreName.startsWith("dust") && isStandardOre(oreName)) {
                final String oreType = oreName.substring(4);
                addDefaultRecipes(oreType, "");
            }
        }
    }
    
    public static void refresh() {
        final Map<List<ComparableItemStackValidated>, SmelterRecipe> tempMap = (Map<List<ComparableItemStackValidated>, SmelterRecipe>)new Object2ObjectOpenHashMap(SmelterManager.recipeMap.size());
        final Set<ComparableItemStackValidated> tempSet = (Set<ComparableItemStackValidated>)new ObjectOpenHashSet();
        for (final Map.Entry<List<ComparableItemStackValidated>, SmelterRecipe> entry : SmelterManager.recipeMap.entrySet()) {
            final SmelterRecipe tempRecipe = entry.getValue();
            final ComparableItemStackValidated primary = convertInput(tempRecipe.primaryInput);
            final ComparableItemStackValidated secondary = convertInput(tempRecipe.secondaryInput);
            tempMap.put(Arrays.asList(primary, secondary), tempRecipe);
            tempSet.add(primary);
            tempSet.add(secondary);
        }
        SmelterManager.recipeMap.clear();
        SmelterManager.recipeMap = tempMap;
        SmelterManager.validationSet.clear();
        SmelterManager.validationSet = tempSet;
        final Set<ComparableItemStackValidated> tempSet2 = (Set<ComparableItemStackValidated>)new ObjectOpenHashSet();
        for (final ComparableItemStackValidated entry2 : SmelterManager.lockSet) {
            final ComparableItemStackValidated lock = convertInput(new ItemStack(entry2.item, entry2.stackSize, entry2.metadata));
            tempSet2.add(lock);
        }
        SmelterManager.lockSet.clear();
        SmelterManager.lockSet = tempSet2;
    }
    
    public static SmelterRecipe addRecipe(final int energy, final ItemStack primaryInput, final ItemStack secondaryInput, final ItemStack primaryOutput, final ItemStack secondaryOutput, final int secondaryChance) {
        if (primaryInput.func_190926_b() || secondaryInput.func_190926_b() || primaryOutput.func_190926_b() || energy <= 0 || recipeExists(primaryInput, secondaryInput)) {
            return null;
        }
        final SmelterRecipe recipe = new SmelterRecipe(primaryInput, secondaryInput, primaryOutput, secondaryOutput, secondaryOutput.func_190926_b() ? 0 : secondaryChance, energy);
        SmelterManager.recipeMap.put(Arrays.asList(convertInput(primaryInput), convertInput(secondaryInput)), recipe);
        SmelterManager.validationSet.add(convertInput(primaryInput));
        SmelterManager.validationSet.add(convertInput(secondaryInput));
        return recipe;
    }
    
    public static SmelterRecipe addRecipe(final int energy, final ItemStack primaryInput, final ItemStack secondaryInput, final ItemStack primaryOutput, final ItemStack secondaryOutput) {
        return addRecipe(energy, primaryInput, secondaryInput, primaryOutput, secondaryOutput, 100);
    }
    
    public static SmelterRecipe addRecipe(final int energy, final ItemStack primaryInput, final ItemStack secondaryInput, final ItemStack primaryOutput) {
        return addRecipe(energy, primaryInput, secondaryInput, primaryOutput, ItemStack.field_190927_a, 0);
    }
    
    public static SmelterRecipe removeRecipe(final ItemStack primaryInput, final ItemStack secondaryInput) {
        final SmelterRecipe recipe = SmelterManager.recipeMap.remove(Arrays.asList(convertInput(primaryInput), convertInput(secondaryInput)));
        return (recipe != null) ? recipe : SmelterManager.recipeMap.remove(Arrays.asList(convertInput(secondaryInput), convertInput(primaryInput)));
    }
    
    public static ComparableItemStackValidated convertInput(final ItemStack stack) {
        return new ComparableItemStackValidated(stack, SmelterManager.oreValidator);
    }
    
    private static void addFlux(final ItemStack flux) {
        SmelterManager.lockSet.add(convertInput(flux));
    }
    
    private static void addDefaultRecipes(final ItemStack ore, final ItemStack dust, final ItemStack plate, final ItemStack gear, final ItemStack ingot, final ItemStack related, final int richSlagChance) {
        if (ingot.func_190926_b()) {
            return;
        }
        addOreRecipe(4000, ore, ingot, related, richSlagChance, 75);
        addBasicRecipe(1000, dust, ingot, 25);
        addBasicRecipe(2000, plate, ingot, 10);
        addBasicRecipe(3000, gear, ItemHelper.cloneStack(ingot, 4), 20);
    }
    
    private static void addDefaultRecipes(final String oreType, final String relatedOre) {
        if (oreType == null || oreType.isEmpty()) {
            return;
        }
        final String oreName = "ore" + StringHelper.titleCase(oreType);
        final String dustName = "dust" + StringHelper.titleCase(oreType);
        final String plateName = "plate" + StringHelper.titleCase(oreType);
        final String gearName = "gear" + StringHelper.titleCase(oreType);
        final String ingotName = "ingot" + StringHelper.titleCase(oreType);
        final ItemStack ore = ItemHelper.getOre(oreName);
        final ItemStack dust = ItemHelper.getOre(dustName);
        final ItemStack plate = ItemHelper.getOre(plateName);
        final ItemStack gear = ItemHelper.getOre(gearName);
        final ItemStack ingot = ItemHelper.getOre(ingotName);
        final ItemStack related = relatedOre.isEmpty() ? ItemStack.field_190927_a : ItemHelper.getOre(relatedOre);
        addDefaultRecipes(ore, dust, plate, gear, ingot, related, 5);
    }
    
    private static void addDefaultRecipes(final String oreType, final ItemStack primary, final ItemStack secondary, final int chance) {
        final String oreName = "ore" + StringHelper.titleCase(oreType);
        final String dustName = "dust" + StringHelper.titleCase(oreType);
        final String plateName = "plate" + StringHelper.titleCase(oreType);
        final String gearName = "gear" + StringHelper.titleCase(oreType);
        final ItemStack ore = ItemHelper.getOre(oreName);
        final ItemStack dust = ItemHelper.getOre(dustName);
        final ItemStack plate = ItemHelper.getOre(plateName);
        final ItemStack gear = ItemHelper.getOre(gearName);
        addDefaultRecipes(ore, dust, plate, gear, primary, secondary, chance);
    }
    
    private static void addDefaultRecipes(final String oreType, final ItemStack primary, final ItemStack secondary) {
        addDefaultRecipes(oreType, primary, secondary, 5);
    }
    
    private static void addDefaultRecipes(final String oreType, final ItemStack primary) {
        addDefaultRecipes(oreType, primary, ItemStack.field_190927_a, 0);
    }
    
    private static void addOreRecipe(final int energy, final ItemStack input, final ItemStack output, final ItemStack secondary, final int richSlagChance, final int slagChance) {
        addOreRecipe(energy, input, output, secondary, richSlagChance, slagChance, 2, 3);
    }
    
    private static void addOreRecipe(final int energy, final ItemStack input, final ItemStack output, final ItemStack secondary, final int richSlagChance, final int slagChance, final int oreMultiplier, final int oreMultiplierSpecial) {
        final ItemStack ingot2 = ItemHelper.cloneStack(output, oreMultiplier);
        final ItemStack ingot3 = ItemHelper.cloneStack(output, oreMultiplierSpecial);
        addRecipe(energy, input, SmelterManager.BLOCK_SAND, ingot2, ItemMaterial.crystalSlagRich, richSlagChance);
        addRecipe(energy, input, ItemMaterial.crystalSlagRich, ingot3, ItemMaterial.crystalSlag, slagChance);
        if (!secondary.func_190926_b()) {
            addRecipe(energy, input, ItemMaterial.crystalCinnabar, ingot3, secondary, 100);
        }
        else {
            addRecipe(energy, input, ItemMaterial.crystalCinnabar, ingot3, ItemMaterial.crystalSlagRich, 75);
        }
    }
    
    private static void addBasicRecipe(final int energy, final ItemStack input, final ItemStack output, final int slagChance) {
        addRecipe(energy, input, SmelterManager.BLOCK_SAND, output, ItemMaterial.crystalSlag, slagChance);
    }
    
    public static void addRecycleRecipe(final int energy, final ItemStack input, final ItemStack output, final int outputSize) {
        addRecycleRecipe(energy, input, output, outputSize, true);
    }
    
    public static void addRecycleRecipe(final int energy, final ItemStack input, final ItemStack output, final int outputSize, final boolean wildcard) {
        final ItemStack recycleInput = wildcard ? new ItemStack(input.func_77973_b(), 1, 32767) : input.func_77946_l();
        addBasicRecipe(energy, recycleInput, ItemHelper.cloneStack(output, outputSize), Math.min(50, outputSize * 5 + 5));
    }
    
    private static boolean isStandardOre(final String oreName) {
        return ItemHelper.oreNameExists(oreName) && FurnaceManager.recipeExists((ItemStack)OreDictionary.getOres(oreName, false).get(0), false);
    }
    
    public static boolean isOre(final ItemStack stack) {
        return ItemHelper.isOre(stack);
    }
    
    static {
        SmelterManager.recipeMap = (Map<List<ComparableItemStackValidated>, SmelterRecipe>)new Object2ObjectOpenHashMap();
        SmelterManager.validationSet = (Set<ComparableItemStackValidated>)new ObjectOpenHashSet();
        SmelterManager.lockSet = (Set<ComparableItemStackValidated>)new ObjectOpenHashSet();
        (SmelterManager.oreValidator = new OreValidator()).addPrefix("block");
        SmelterManager.oreValidator.addPrefix("ore");
        SmelterManager.oreValidator.addPrefix("dust");
        SmelterManager.oreValidator.addPrefix("ingot");
        SmelterManager.oreValidator.addPrefix("nugget");
        SmelterManager.oreValidator.addPrefix("gem");
        SmelterManager.oreValidator.addPrefix("plate");
        SmelterManager.oreValidator.addExact("sand");
        SmelterManager.oreValidator.addExact("crystalSlag");
        SmelterManager.oreValidator.addExact("crystalSlagRich");
        SmelterManager.oreValidator.addExact("crystalCinnabar");
        SmelterManager.oreValidator.addExact("itemSlag");
        SmelterManager.oreValidator.addExact("itemSlagRich");
        SmelterManager.oreValidator.addExact("itemCinnabar");
        SmelterManager.oreValidator.addExact("fuelCoke");
        BLOCK_SAND = new ItemStack((Block)Blocks.field_150354_m);
        BLOCK_SOUL_SAND = new ItemStack(Blocks.field_150425_aM);
    }
    
    public static class SmelterRecipe
    {
        final ItemStack primaryInput;
        final ItemStack secondaryInput;
        final ItemStack primaryOutput;
        final ItemStack secondaryOutput;
        final int secondaryChance;
        final int energy;
        final boolean hasFlux;
        
        SmelterRecipe(final ItemStack secondaryInput, final ItemStack primaryInput, final ItemStack primaryOutput, final ItemStack secondaryOutput, final int secondaryChance, final int energy) {
            if (SmelterManager.isItemFlux(primaryInput) && !SmelterManager.isItemFlux(secondaryInput)) {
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
            this.hasFlux = (SmelterManager.isItemFlux(secondaryInput) || SmelterManager.isItemFlux(primaryInput));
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
        
        public boolean hasFlux() {
            return this.hasFlux;
        }
    }
}
