// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalexpansion.util.managers.device;

import it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap;
import java.util.Iterator;
import net.minecraft.item.crafting.ShapelessRecipes;
import net.minecraft.item.crafting.Ingredient;
import net.minecraft.item.crafting.ShapedRecipes;
import net.minecraft.item.crafting.IRecipe;
import net.minecraft.item.crafting.CraftingManager;
import cofh.core.util.helpers.ItemHelper;
import net.minecraftforge.oredict.OreDictionary;
import cofh.thermalfoundation.block.BlockStorageAlloy;
import cofh.thermalfoundation.block.BlockStorage;
import cofh.thermalfoundation.item.ItemMaterial;
import net.minecraft.init.Items;
import net.minecraft.block.Block;
import net.minecraft.init.Blocks;
import net.minecraft.item.ItemStack;
import cofh.core.inventory.ComparableItemStackValidated;
import java.util.Map;

public class FactorizerManager
{
    private static Map<ComparableItemStackValidated, FactorizerRecipe> recipeMap;
    private static Map<ComparableItemStackValidated, FactorizerRecipe> recipeMapReverse;
    
    public static FactorizerRecipe getRecipe(final ItemStack input, final boolean reverse) {
        if (input.func_190926_b()) {
            return null;
        }
        final ComparableItemStackValidated query = new ComparableItemStackValidated(input);
        FactorizerRecipe recipe;
        if (reverse) {
            recipe = FactorizerManager.recipeMapReverse.get(query);
            if (recipe == null) {
                query.metadata = 32767;
                recipe = FactorizerManager.recipeMapReverse.get(query);
            }
        }
        else {
            recipe = FactorizerManager.recipeMap.get(query);
            if (recipe == null) {
                query.metadata = 32767;
                recipe = FactorizerManager.recipeMap.get(query);
            }
        }
        return recipe;
    }
    
    public static boolean recipeExists(final ItemStack input, final boolean reverse) {
        return getRecipe(input, reverse) != null;
    }
    
    public static FactorizerRecipe[] getRecipeList(final boolean reverse) {
        if (reverse) {
            return FactorizerManager.recipeMapReverse.values().toArray(new FactorizerRecipe[0]);
        }
        return FactorizerManager.recipeMap.values().toArray(new FactorizerRecipe[0]);
    }
    
    public static void initialize() {
        addRecipe(new ItemStack((Block)Blocks.field_150354_m, 4, 0), new ItemStack(Blocks.field_150322_A), false);
        addRecipe(new ItemStack((Block)Blocks.field_150354_m, 4, 1), new ItemStack(Blocks.field_180395_cM), false);
        addRecipe(new ItemStack(Items.field_151114_aO, 4, 0), new ItemStack(Blocks.field_150426_aN), false);
        addDefaultRecipe(new ItemStack(Items.field_151128_bU), new ItemStack(Blocks.field_150371_ca), 4);
        addDefaultRecipe(new ItemStack(Items.field_151137_ax), new ItemStack(Blocks.field_150451_bX));
        addDefaultRecipe(ItemMaterial.ingotIron, new ItemStack(Blocks.field_150339_S));
        addDefaultRecipe(ItemMaterial.ingotGold, new ItemStack(Blocks.field_150340_R));
        addDefaultRecipe(ItemMaterial.gemDiamond, new ItemStack(Blocks.field_150484_ah));
        addDefaultRecipe(ItemMaterial.gemEmerald, new ItemStack(Blocks.field_150475_bE));
        addDefaultRecipe(ItemMaterial.ingotCopper, BlockStorage.blockCopper);
        addDefaultRecipe(ItemMaterial.ingotTin, BlockStorage.blockTin);
        addDefaultRecipe(ItemMaterial.ingotSilver, BlockStorage.blockSilver);
        addDefaultRecipe(ItemMaterial.ingotLead, BlockStorage.blockLead);
        addDefaultRecipe(ItemMaterial.ingotAluminum, BlockStorage.blockAluminum);
        addDefaultRecipe(ItemMaterial.ingotNickel, BlockStorage.blockNickel);
        addDefaultRecipe(ItemMaterial.ingotPlatinum, BlockStorage.blockPlatinum);
        addDefaultRecipe(ItemMaterial.ingotIridium, BlockStorage.blockIridium);
        addDefaultRecipe(ItemMaterial.ingotMithril, BlockStorage.blockMithril);
        addDefaultRecipe(ItemMaterial.ingotSteel, BlockStorageAlloy.blockSteel);
        addDefaultRecipe(ItemMaterial.ingotElectrum, BlockStorageAlloy.blockElectrum);
        addDefaultRecipe(ItemMaterial.ingotInvar, BlockStorageAlloy.blockInvar);
        addDefaultRecipe(ItemMaterial.ingotBronze, BlockStorageAlloy.blockBronze);
        addDefaultRecipe(ItemMaterial.ingotConstantan, BlockStorageAlloy.blockConstantan);
        addDefaultRecipe(ItemMaterial.ingotSignalum, BlockStorageAlloy.blockSignalum);
        addDefaultRecipe(ItemMaterial.ingotLumium, BlockStorageAlloy.blockLumium);
        addDefaultRecipe(ItemMaterial.ingotEnderium, BlockStorageAlloy.blockEnderium);
        addDefaultRecipe(ItemMaterial.nuggetIron, ItemMaterial.ingotIron);
        addDefaultRecipe(ItemMaterial.nuggetGold, ItemMaterial.ingotGold);
        addDefaultRecipe(ItemMaterial.nuggetDiamond, ItemMaterial.gemDiamond);
        addDefaultRecipe(ItemMaterial.nuggetEmerald, ItemMaterial.gemEmerald);
        addDefaultRecipe(ItemMaterial.nuggetCopper, ItemMaterial.ingotCopper);
        addDefaultRecipe(ItemMaterial.nuggetTin, ItemMaterial.ingotTin);
        addDefaultRecipe(ItemMaterial.nuggetSilver, ItemMaterial.ingotSilver);
        addDefaultRecipe(ItemMaterial.nuggetLead, ItemMaterial.ingotLead);
        addDefaultRecipe(ItemMaterial.nuggetAluminum, ItemMaterial.ingotAluminum);
        addDefaultRecipe(ItemMaterial.nuggetNickel, ItemMaterial.ingotNickel);
        addDefaultRecipe(ItemMaterial.nuggetPlatinum, ItemMaterial.ingotPlatinum);
        addDefaultRecipe(ItemMaterial.nuggetIridium, ItemMaterial.ingotIridium);
        addDefaultRecipe(ItemMaterial.nuggetMithril, ItemMaterial.ingotMithril);
        addDefaultRecipe(ItemMaterial.nuggetSteel, ItemMaterial.ingotSteel);
        addDefaultRecipe(ItemMaterial.nuggetElectrum, ItemMaterial.ingotElectrum);
        addDefaultRecipe(ItemMaterial.nuggetInvar, ItemMaterial.ingotInvar);
        addDefaultRecipe(ItemMaterial.nuggetBronze, ItemMaterial.ingotBronze);
        addDefaultRecipe(ItemMaterial.nuggetConstantan, ItemMaterial.ingotConstantan);
        addDefaultRecipe(ItemMaterial.nuggetSignalum, ItemMaterial.ingotSignalum);
        addDefaultRecipe(ItemMaterial.nuggetLumium, ItemMaterial.ingotLumium);
        addDefaultRecipe(ItemMaterial.nuggetEnderium, ItemMaterial.ingotEnderium);
        loadRecipes();
    }
    
    public static void loadRecipes() {
        for (final String oreName : OreDictionary.getOreNames()) {
            if (oreName.startsWith("ingot")) {
                final String oreType = oreName.substring(5);
                addDefaultRecipe(ItemHelper.getOre("ingot" + oreType), ItemHelper.getOre("block" + oreType));
                addDefaultRecipe(ItemHelper.getOre("nugget" + oreType), ItemHelper.getOre("ingot" + oreType));
            }
        }
        for (final IRecipe recipe : CraftingManager.field_193380_a) {
            if (recipe instanceof ShapedRecipes) {
                final ShapedRecipes target = (ShapedRecipes)recipe;
                if (target.field_77574_d.size() != 9 || ((Ingredient)target.field_77574_d.get(0)).func_193365_a().length <= 0) {
                    continue;
                }
                boolean match = true;
                for (int i = 1; i < target.field_77574_d.size(); ++i) {
                    match &= (((Ingredient)target.field_77574_d.get(i)).func_193365_a().length > 0 && ItemHelper.itemsIdentical(((Ingredient)target.field_77574_d.get(0)).func_193365_a()[0], ((Ingredient)target.field_77574_d.get(i)).func_193365_a()[0]));
                }
                if (!match) {
                    continue;
                }
                addDefaultRecipe(((Ingredient)target.field_77574_d.get(0)).func_193365_a()[0], target.func_77571_b(), target.field_77574_d.size());
            }
            else {
                if (!(recipe instanceof ShapelessRecipes)) {
                    continue;
                }
                final ShapelessRecipes target2 = (ShapelessRecipes)recipe;
                if (target2.field_77579_b.size() != 9 || ((Ingredient)target2.field_77579_b.get(0)).func_193365_a().length <= 0) {
                    continue;
                }
                boolean match = true;
                for (int i = 1; i < target2.field_77579_b.size(); ++i) {
                    match &= (((Ingredient)target2.field_77579_b.get(i)).func_193365_a().length > 0 && ItemHelper.itemsIdentical(((Ingredient)target2.field_77579_b.get(0)).func_193365_a()[0], ((Ingredient)target2.field_77579_b.get(i)).func_193365_a()[0]));
                }
                if (!match) {
                    continue;
                }
                addDefaultRecipe(((Ingredient)target2.field_77579_b.get(0)).func_193365_a()[0], target2.func_77571_b(), target2.field_77579_b.size());
            }
        }
    }
    
    public static void refresh() {
        final Map<ComparableItemStackValidated, FactorizerRecipe> tempMap = (Map<ComparableItemStackValidated, FactorizerRecipe>)new Object2ObjectOpenHashMap(FactorizerManager.recipeMap.size());
        final Map<ComparableItemStackValidated, FactorizerRecipe> tempMapReverse = (Map<ComparableItemStackValidated, FactorizerRecipe>)new Object2ObjectOpenHashMap(FactorizerManager.recipeMapReverse.size());
        for (final Map.Entry<ComparableItemStackValidated, FactorizerRecipe> entry : FactorizerManager.recipeMap.entrySet()) {
            final FactorizerRecipe tempRecipe = entry.getValue();
            final ComparableItemStackValidated input = new ComparableItemStackValidated(tempRecipe.input);
            tempMap.put(input, tempRecipe);
        }
        for (final Map.Entry<ComparableItemStackValidated, FactorizerRecipe> entry : FactorizerManager.recipeMapReverse.entrySet()) {
            final FactorizerRecipe tempRecipe = entry.getValue();
            final ComparableItemStackValidated input = new ComparableItemStackValidated(tempRecipe.input);
            tempMapReverse.put(input, tempRecipe);
        }
        FactorizerManager.recipeMap.clear();
        FactorizerManager.recipeMapReverse.clear();
        FactorizerManager.recipeMap = tempMap;
        FactorizerManager.recipeMapReverse = tempMapReverse;
    }
    
    public static FactorizerRecipe addRecipe(final ItemStack input, final ItemStack output, final boolean reverse) {
        if (input.func_190926_b() || output.func_190926_b() || recipeExists(input, reverse)) {
            return null;
        }
        final FactorizerRecipe recipe = new FactorizerRecipe(input, output);
        if (reverse) {
            FactorizerManager.recipeMapReverse.put(new ComparableItemStackValidated(input), recipe);
        }
        else {
            FactorizerManager.recipeMap.put(new ComparableItemStackValidated(input), recipe);
        }
        return recipe;
    }
    
    public static FactorizerRecipe removeRecipe(final ItemStack input, final boolean reverse) {
        if (reverse) {
            return FactorizerManager.recipeMapReverse.remove(new ComparableItemStackValidated(input));
        }
        return FactorizerManager.recipeMap.remove(new ComparableItemStackValidated(input));
    }
    
    public static void addDefaultRecipe(final ItemStack input, final ItemStack output) {
        addDefaultRecipe(input, output, 9);
    }
    
    public static void addDefaultRecipe(final ItemStack input, final ItemStack output, final int count) {
        if (input.func_190926_b() || output.func_190926_b()) {
            return;
        }
        final ItemStack inputStack = ItemHelper.cloneStack(input, count);
        if (!recipeExists(inputStack, false)) {
            addRecipe(inputStack, output, false);
        }
        if (!recipeExists(output, true)) {
            addRecipe(output, inputStack, true);
        }
    }
    
    static {
        FactorizerManager.recipeMap = (Map<ComparableItemStackValidated, FactorizerRecipe>)new Object2ObjectOpenHashMap();
        FactorizerManager.recipeMapReverse = (Map<ComparableItemStackValidated, FactorizerRecipe>)new Object2ObjectOpenHashMap();
    }
    
    public static class FactorizerRecipe
    {
        final ItemStack input;
        final ItemStack output;
        
        FactorizerRecipe(final ItemStack input, final ItemStack output) {
            this.input = input;
            this.output = output;
        }
        
        public ItemStack getInput() {
            return this.input;
        }
        
        public ItemStack getOutput() {
            return this.output;
        }
    }
}
