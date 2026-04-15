// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalexpansion.util.managers.machine;

import it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap;
import java.util.Iterator;
import cofh.thermalfoundation.item.ItemMaterial;
import net.minecraft.world.World;
import net.minecraft.inventory.InventoryCrafting;
import net.minecraft.util.NonNullList;
import cofh.core.util.helpers.ItemHelper;
import net.minecraft.block.Block;
import net.minecraftforge.oredict.OreDictionary;
import cofh.core.inventory.InventoryCraftingFalse;
import net.minecraft.item.Item;
import net.minecraft.init.Items;
import cofh.thermalexpansion.ThermalExpansion;
import net.minecraft.item.ItemStack;
import cofh.core.inventory.OreValidator;
import cofh.core.inventory.ComparableItemStackValidated;
import java.util.Map;

public class SawmillManager
{
    private static Map<ComparableItemStackValidated, SawmillRecipe> recipeMap;
    private static OreValidator oreValidator;
    static float logMultiplier;
    public static final int DEFAULT_ENERGY = 2000;
    
    public static SawmillRecipe getRecipe(final ItemStack input) {
        if (input.func_190926_b()) {
            return null;
        }
        final ComparableItemStackValidated query = convertInput(input);
        SawmillRecipe recipe = SawmillManager.recipeMap.get(query);
        if (recipe == null) {
            query.metadata = 32767;
            recipe = SawmillManager.recipeMap.get(query);
        }
        return recipe;
    }
    
    public static boolean recipeExists(final ItemStack input) {
        return getRecipe(input) != null;
    }
    
    public static SawmillRecipe[] getRecipeList() {
        return SawmillManager.recipeMap.values().toArray(new SawmillRecipe[0]);
    }
    
    public static void preInit() {
        final String category = "Machine.Sawmill";
        final String comment = "Adjust this value to change the default Log -> Plank Multiplier for this machine.";
        SawmillManager.logMultiplier = ThermalExpansion.CONFIG.getConfiguration().getFloat("Log -> Plank Multiplier", category, SawmillManager.logMultiplier, 1.0f, 8.0f, comment);
    }
    
    public static void initialize() {
        final int energy = 1500;
        final ItemStack output = new ItemStack(Items.field_151116_aA);
        addRecycleRecipe(energy, new ItemStack((Item)Items.field_151024_Q), output, 2);
        addRecycleRecipe(energy, new ItemStack((Item)Items.field_151027_R), output, 4);
        addRecycleRecipe(energy, new ItemStack((Item)Items.field_151026_S), output, 3);
        addRecycleRecipe(energy, new ItemStack((Item)Items.field_151021_T), output, 2);
        addRecycleRecipe(energy, new ItemStack(Items.field_151141_av), output, 3);
        final InventoryCraftingFalse tempCrafting = new InventoryCraftingFalse(3, 3);
        for (final ItemStack logWood : OreDictionary.getOres("logWood", false)) {
            final Block logBlock = Block.func_149634_a(logWood.func_77973_b());
            if (ItemHelper.getItemDamage(logWood) == 32767) {
                final NonNullList<ItemStack> logVariants = (NonNullList<ItemStack>)NonNullList.func_191196_a();
                logBlock.func_149666_a(logBlock.func_149708_J(), (NonNullList)logVariants);
                for (final ItemStack log : logVariants) {
                    tempCrafting.func_70299_a(0, log);
                    final ItemStack resultEntry = ItemHelper.getCraftingResult((InventoryCrafting)tempCrafting, (World)null);
                    if (!resultEntry.func_190926_b()) {
                        final ItemStack result = resultEntry.func_77946_l();
                        result.func_190920_e((int)(result.func_190916_E() * SawmillManager.logMultiplier));
                        addRecipe(1000, log, result, ItemMaterial.dustWood);
                    }
                }
            }
            else {
                final ItemStack log2 = ItemHelper.cloneStack(logWood, 1);
                tempCrafting.func_70299_a(0, log2);
                final ItemStack resultEntry2 = ItemHelper.getCraftingResult((InventoryCrafting)tempCrafting, (World)null);
                if (resultEntry2.func_190926_b()) {
                    continue;
                }
                final ItemStack result2 = resultEntry2.func_77946_l();
                result2.func_190920_e((int)(result2.func_190916_E() * SawmillManager.logMultiplier));
                addRecipe(1000, log2, result2, ItemMaterial.dustWood);
            }
        }
    }
    
    public static void refresh() {
        final Map<ComparableItemStackValidated, SawmillRecipe> tempMap = (Map<ComparableItemStackValidated, SawmillRecipe>)new Object2ObjectOpenHashMap(SawmillManager.recipeMap.size());
        for (final Map.Entry<ComparableItemStackValidated, SawmillRecipe> entry : SawmillManager.recipeMap.entrySet()) {
            final SawmillRecipe tempRecipe = entry.getValue();
            tempMap.put(convertInput(tempRecipe.input), tempRecipe);
        }
        SawmillManager.recipeMap.clear();
        SawmillManager.recipeMap = tempMap;
    }
    
    public static SawmillRecipe addRecipe(final int energy, final ItemStack input, final ItemStack primaryOutput, final ItemStack secondaryOutput, final int secondaryChance) {
        if (input.func_190926_b() || primaryOutput.func_190926_b() || energy <= 0 || recipeExists(input)) {
            return null;
        }
        final SawmillRecipe recipe = new SawmillRecipe(input, primaryOutput, secondaryOutput, secondaryOutput.func_190926_b() ? 0 : secondaryChance, energy);
        SawmillManager.recipeMap.put(convertInput(input), recipe);
        return recipe;
    }
    
    public static SawmillRecipe addRecipe(final int energy, final ItemStack input, final ItemStack primaryOutput, final ItemStack secondaryOutput) {
        return addRecipe(energy, input, primaryOutput, secondaryOutput, 100);
    }
    
    public static SawmillRecipe addRecipe(final int energy, final ItemStack input, final ItemStack primaryOutput) {
        return addRecipe(energy, input, primaryOutput, ItemStack.field_190927_a, 0);
    }
    
    public static SawmillRecipe removeRecipe(final ItemStack input) {
        return SawmillManager.recipeMap.remove(convertInput(input));
    }
    
    public static ComparableItemStackValidated convertInput(final ItemStack stack) {
        return new ComparableItemStackValidated(stack, SawmillManager.oreValidator);
    }
    
    public static void addRecycleRecipe(final int energy, final ItemStack input, final ItemStack output, final int outputSize) {
        addRecycleRecipe(energy, input, output, outputSize, true);
    }
    
    public static void addRecycleRecipe(final int energy, final ItemStack input, final ItemStack output, final int outputSize, final boolean wildcard) {
        final ItemStack recycleInput = wildcard ? new ItemStack(input.func_77973_b(), 1, 32767) : input.func_77946_l();
        addRecipe(energy, recycleInput, ItemHelper.cloneStack(output, outputSize));
    }
    
    public static void addBoatRecipe(final ItemStack boat, final ItemStack planks) {
        addRecipe(2000, boat, ItemHelper.cloneStack(planks, 4), ItemMaterial.dustWood, 125);
    }
    
    public static void addBookshelfRecipe(final ItemStack bookshelf, final ItemStack planks) {
        addRecipe(2000, bookshelf, ItemHelper.cloneStack(planks, 4), ItemHelper.cloneStack(Items.field_151122_aG, 2), 25);
    }
    
    public static void addButtonRecipe(final ItemStack button, final ItemStack planks) {
        addRecipe(1000, ItemHelper.cloneStack(button, 2), planks, ItemMaterial.dustWood, 25);
    }
    
    public static void addChestRecipe(final ItemStack chest, final ItemStack planks) {
        addRecipe(2000, chest, ItemHelper.cloneStack(planks, 4), ItemHelper.cloneStack(ItemMaterial.dustWood, 2));
    }
    
    public static void addDoorRecipe(final ItemStack door, final ItemStack planks) {
        addRecipe(2000, door, planks, ItemMaterial.dustWood, 50);
    }
    
    public static void addFenceRecipe(final ItemStack fence, final ItemStack planks) {
        addRecipe(2000, ItemHelper.cloneStack(fence, 2), planks, ItemMaterial.dustWood, 25);
    }
    
    public static void addFenceGateRecipe(final ItemStack fenceGate, final ItemStack planks) {
        addRecipe(2000, fenceGate, planks, ItemMaterial.dustWood, 125);
    }
    
    public static void addLogRecipe(final ItemStack log, final ItemStack planks) {
        addRecipe(2000, log, ItemHelper.cloneStack(planks, (int)(4.0f * SawmillManager.logMultiplier)), ItemHelper.cloneStack(ItemMaterial.dustWood));
    }
    
    public static void addPressurePlateRecipe(final ItemStack pressurePlate, final ItemStack planks) {
        addRecipe(2000, pressurePlate, planks, ItemMaterial.dustWood, 50);
    }
    
    public static void addStairsRecipe(final ItemStack stairs, final ItemStack planks) {
        addRecipe(2000, ItemHelper.cloneStack(stairs, 2), planks, ItemMaterial.dustWood, 50);
    }
    
    public static void addTrapdoorRecipe(final ItemStack trapdoor, final ItemStack planks) {
        addRecipe(2000, ItemHelper.cloneStack(trapdoor, 2), planks, ItemMaterial.dustWood, 75);
    }
    
    public static void addWorkbenchRecipe(final ItemStack workbench, final ItemStack planks) {
        addRecipe(2000, workbench, ItemHelper.cloneStack(planks, 3), ItemMaterial.dustWood);
    }
    
    static {
        SawmillManager.recipeMap = (Map<ComparableItemStackValidated, SawmillRecipe>)new Object2ObjectOpenHashMap();
        (SawmillManager.oreValidator = new OreValidator()).addPrefix("ore");
        SawmillManager.oreValidator.addPrefix("ingot");
        SawmillManager.oreValidator.addPrefix("nugget");
        SawmillManager.oreValidator.addPrefix("crop");
        SawmillManager.oreValidator.addExact("treeLeaves");
        SawmillManager.oreValidator.addExact("treeSapling");
        SawmillManager.logMultiplier = 1.5f;
    }
    
    public static class SawmillRecipe
    {
        final ItemStack input;
        final ItemStack primaryOutput;
        final ItemStack secondaryOutput;
        final int secondaryChance;
        final int energy;
        
        SawmillRecipe(final ItemStack input, final ItemStack primaryOutput, final ItemStack secondaryOutput, final int secondaryChance, final int energy) {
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
