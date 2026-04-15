// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalexpansion.util.managers.machine;

import cofh.core.util.helpers.ItemHelper;
import cofh.core.util.helpers.StringHelper;
import java.util.Iterator;
import it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap;
import net.minecraftforge.oredict.OreDictionary;
import net.minecraft.item.Item;
import cofh.thermalfoundation.init.TFEquipment;
import net.minecraft.init.Items;
import cofh.thermalfoundation.item.ItemMaterial;
import cofh.thermalexpansion.ThermalExpansion;
import net.minecraft.item.ItemStack;
import cofh.core.inventory.OreValidator;
import cofh.core.inventory.ComparableItemStackValidated;
import java.util.Map;

public class PulverizerManager
{
    private static Map<ComparableItemStackValidated, PulverizerRecipe> recipeMap;
    private static OreValidator oreValidator;
    static int oreMultiplier;
    public static final int DEFAULT_ENERGY = 4000;
    
    public static PulverizerRecipe getRecipe(final ItemStack input) {
        if (input.func_190926_b()) {
            return null;
        }
        final ComparableItemStackValidated query = convertInput(input);
        PulverizerRecipe recipe = PulverizerManager.recipeMap.get(query);
        if (recipe == null) {
            query.metadata = 32767;
            recipe = PulverizerManager.recipeMap.get(query);
        }
        return recipe;
    }
    
    public static boolean recipeExists(final ItemStack input) {
        return getRecipe(input) != null;
    }
    
    public static PulverizerRecipe[] getRecipeList() {
        return PulverizerManager.recipeMap.values().toArray(new PulverizerRecipe[0]);
    }
    
    public static void preInit() {
        final String category = "Machine.Pulverizer";
        final String comment = "Adjust this value to change the default Ore -> Dust Multiplier for this machine.";
        PulverizerManager.oreMultiplier = ThermalExpansion.CONFIG.getConfiguration().getInt("Ore -> Dust Multiplier", category, PulverizerManager.oreMultiplier, 1, 8, comment);
    }
    
    public static void initialize() {
        int energy = 3000;
        ItemStack output = ItemMaterial.dustWood;
        addRecycleRecipe(energy, new ItemStack(Items.field_151041_m), output, 2);
        addRecycleRecipe(energy, new ItemStack(Items.field_151039_o), output, 2);
        addRecycleRecipe(energy, new ItemStack(Items.field_151053_p), output, 2);
        addRecycleRecipe(energy, new ItemStack(Items.field_151038_n), output, 2);
        addRecycleRecipe(energy, new ItemStack(Items.field_151017_I), output, 2);
        addRecycleRecipe(energy, TFEquipment.ToolSetVanilla.WOOD.toolBow, output, 2);
        addRecycleRecipe(energy, TFEquipment.ToolSetVanilla.WOOD.toolFishingRod, output, 2);
        addRecycleRecipe(energy, TFEquipment.ToolSetVanilla.WOOD.toolShears, output, 2);
        addRecycleRecipe(energy, TFEquipment.ToolSetVanilla.WOOD.toolSickle, output, 2);
        addRecycleRecipe(energy, TFEquipment.ToolSetVanilla.WOOD.toolHammer, output, 4);
        addRecycleRecipe(energy, TFEquipment.ToolSetVanilla.WOOD.toolExcavator, output, 2);
        addRecycleRecipe(energy, TFEquipment.ToolSetVanilla.WOOD.toolShield, output, 6);
        energy = 6000;
        output = new ItemStack(Items.field_151045_i);
        addRecycleRecipe(energy, new ItemStack(Items.field_151048_u), output, 1);
        addRecycleRecipe(energy, new ItemStack(Items.field_151046_w), output, 1);
        addRecycleRecipe(energy, new ItemStack(Items.field_151056_x), output, 1);
        addRecycleRecipe(energy, new ItemStack(Items.field_151047_v), output, 1);
        addRecycleRecipe(energy, new ItemStack(Items.field_151012_L), output, 1);
        addRecycleRecipe(energy, new ItemStack((Item)Items.field_151161_ac), output, 2);
        addRecycleRecipe(energy, new ItemStack((Item)Items.field_151163_ad), output, 4);
        addRecycleRecipe(energy, new ItemStack((Item)Items.field_151173_ae), output, 3);
        addRecycleRecipe(energy, new ItemStack((Item)Items.field_151175_af), output, 2);
        addRecycleRecipe(energy, new ItemStack(Items.field_151125_bZ), output, 2);
        addRecycleRecipe(energy, TFEquipment.ToolSetVanilla.DIAMOND.toolBow, output, 1);
        addRecycleRecipe(energy, TFEquipment.ToolSetVanilla.DIAMOND.toolFishingRod, output, 1);
        addRecycleRecipe(energy, TFEquipment.ToolSetVanilla.DIAMOND.toolShears, output, 1);
        addRecycleRecipe(energy, TFEquipment.ToolSetVanilla.DIAMOND.toolSickle, output, 1);
        addRecycleRecipe(energy, TFEquipment.ToolSetVanilla.DIAMOND.toolHammer, output, 2);
        addRecycleRecipe(energy, TFEquipment.ToolSetVanilla.DIAMOND.toolExcavator, output, 1);
        addRecycleRecipe(energy, TFEquipment.ToolSetVanilla.DIAMOND.toolShield, output, 3);
        for (final String oreName : OreDictionary.getOreNames()) {
            if (oreName.startsWith("ore") || oreName.startsWith("gem")) {
                final String oreType = oreName.substring(3);
                addDefaultRecipes(oreType, "");
            }
            else if (oreName.startsWith("dust")) {
                final String oreType = oreName.substring(4);
                addDefaultRecipes(oreType, "");
            }
        }
    }
    
    public static void refresh() {
        final Map<ComparableItemStackValidated, PulverizerRecipe> tempMap = (Map<ComparableItemStackValidated, PulverizerRecipe>)new Object2ObjectOpenHashMap(PulverizerManager.recipeMap.size());
        for (final Map.Entry<ComparableItemStackValidated, PulverizerRecipe> entry : PulverizerManager.recipeMap.entrySet()) {
            final PulverizerRecipe tempRecipe = entry.getValue();
            tempMap.put(convertInput(tempRecipe.input), tempRecipe);
        }
        PulverizerManager.recipeMap.clear();
        PulverizerManager.recipeMap = tempMap;
    }
    
    public static PulverizerRecipe addRecipe(final int energy, final ItemStack input, final ItemStack primaryOutput, final ItemStack secondaryOutput, final int secondaryChance) {
        if (input.func_190926_b() || primaryOutput.func_190926_b() || energy <= 0 || recipeExists(input)) {
            return null;
        }
        final PulverizerRecipe recipe = new PulverizerRecipe(input, primaryOutput, secondaryOutput, secondaryOutput.func_190926_b() ? 0 : secondaryChance, energy);
        PulverizerManager.recipeMap.put(convertInput(input), recipe);
        return recipe;
    }
    
    public static PulverizerRecipe addRecipe(final int energy, final ItemStack input, final ItemStack primaryOutput, final ItemStack secondaryOutput) {
        return addRecipe(energy, input, primaryOutput, secondaryOutput, 100);
    }
    
    public static PulverizerRecipe addRecipe(final int energy, final ItemStack input, final ItemStack primaryOutput) {
        return addRecipe(energy, input, primaryOutput, ItemStack.field_190927_a, 0);
    }
    
    public static PulverizerRecipe removeRecipe(final ItemStack input) {
        return PulverizerManager.recipeMap.remove(convertInput(input));
    }
    
    public static ComparableItemStackValidated convertInput(final ItemStack stack) {
        return new ComparableItemStackValidated(stack, PulverizerManager.oreValidator);
    }
    
    private static void addDefaultRecipes(final String oreType, final String relatedOre) {
        if (oreType == null || oreType.isEmpty()) {
            return;
        }
        final String suffix = StringHelper.titleCase(oreType);
        final String oreName = "ore" + suffix;
        final String gemName = "gem" + suffix;
        final String dustName = "dust" + suffix;
        final String ingotName = "ingot" + suffix;
        final String oreNetherName = "oreNether" + suffix;
        final String oreEndName = "oreEnd" + suffix;
        final ItemStack ore = ItemHelper.getOre(oreName);
        final ItemStack gem = ItemHelper.getOre(gemName);
        final ItemStack dust = ItemHelper.getOre(dustName);
        final ItemStack ingot = ItemHelper.getOre(ingotName);
        final ItemStack oreNether = ItemHelper.getOre(oreNetherName);
        final ItemStack oreEnd = ItemHelper.getOre(oreEndName);
        final ItemStack related = relatedOre.isEmpty() ? ItemStack.field_190927_a : ItemHelper.getOre(relatedOre);
        final int energy = 4000;
        if (!gem.func_190926_b()) {
            addRecipe(energy, ore, ItemHelper.cloneStack(gem, PulverizerManager.oreMultiplier), related, related.func_190926_b() ? 0 : 10);
            addRecipe(energy, oreNether, ItemHelper.cloneStack(gem, PulverizerManager.oreMultiplier * 2), related, related.func_190926_b() ? 0 : 20);
            addRecipe(energy, oreEnd, ItemHelper.cloneStack(gem, PulverizerManager.oreMultiplier * 2), related, related.func_190926_b() ? 0 : 20);
            addRecipe(energy / 2, gem, ItemHelper.cloneStack(dust, 1));
        }
        else {
            addRecipe(energy, ore, ItemHelper.cloneStack(dust, PulverizerManager.oreMultiplier), related, related.func_190926_b() ? 0 : 10);
            addRecipe(energy, oreNether, ItemHelper.cloneStack(dust, PulverizerManager.oreMultiplier * 2), related, related.func_190926_b() ? 0 : 20);
            addRecipe(energy, oreEnd, ItemHelper.cloneStack(dust, PulverizerManager.oreMultiplier * 2), related, related.func_190926_b() ? 0 : 20);
            addRecipe(energy / 2, ingot, ItemHelper.cloneStack(dust, 1));
        }
    }
    
    public static void addRecycleRecipe(final int energy, final ItemStack input, final ItemStack output, final int outputSize) {
        addRecycleRecipe(energy, input, output, outputSize, true);
    }
    
    public static void addRecycleRecipe(final int energy, final ItemStack input, final ItemStack output, final int outputSize, final boolean wildcard) {
        final ItemStack recycleInput = wildcard ? new ItemStack(input.func_77973_b(), 1, 32767) : input.func_77946_l();
        addRecipe(energy, recycleInput, ItemHelper.cloneStack(output, outputSize));
    }
    
    public static boolean isOre(final ItemStack stack) {
        return ItemHelper.isOre(stack) || ItemHelper.isCluster(stack);
    }
    
    static {
        PulverizerManager.recipeMap = (Map<ComparableItemStackValidated, PulverizerRecipe>)new Object2ObjectOpenHashMap();
        (PulverizerManager.oreValidator = new OreValidator()).addPrefix("ore");
        PulverizerManager.oreValidator.addPrefix("ingot");
        PulverizerManager.oreValidator.addPrefix("nugget");
        PulverizerManager.oreValidator.addPrefix("log");
        PulverizerManager.oreValidator.addPrefix("plank");
        PulverizerManager.oreValidator.addExact("sand");
        PulverizerManager.oreValidator.addExact("treeSapling");
        PulverizerManager.oreValidator.addExact("treeLeaves");
        PulverizerManager.oreMultiplier = 2;
    }
    
    public static class PulverizerRecipe
    {
        final ItemStack input;
        final ItemStack primaryOutput;
        final ItemStack secondaryOutput;
        final int secondaryChance;
        final int energy;
        
        PulverizerRecipe(final ItemStack input, final ItemStack primaryOutput, final ItemStack secondaryOutput, final int secondaryChance, final int energy) {
            this.input = input;
            this.primaryOutput = primaryOutput;
            this.secondaryOutput = secondaryOutput;
            this.secondaryChance = secondaryChance;
            this.energy = energy;
        }
        
        public ItemStack getInput() {
            return this.input;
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
    }
}
