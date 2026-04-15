// 
// Decompiled by Procyon v0.6.0
// 

package biomesoplenty.common.init;

import net.minecraftforge.registries.IForgeRegistryEntry;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import net.minecraft.util.ResourceLocation;
import biomesoplenty.common.block.BlockBOPFenceGate;
import biomesoplenty.common.block.BlockBOPFence;
import net.minecraft.block.Block;
import biomesoplenty.common.block.BlockBOPWoodStairs;
import biomesoplenty.common.block.BlockBOPHalfWoodSlab;
import biomesoplenty.common.block.BlockBOPPlanks;
import biomesoplenty.common.block.BlockBOPSapling;
import biomesoplenty.common.block.BlockBOPLeaves;
import biomesoplenty.api.enums.BOPTrees;
import biomesoplenty.common.block.BlockBOPDoublePlant;
import biomesoplenty.common.block.BlockBOPFlower;
import biomesoplenty.api.enums.BOPFlowers;
import com.google.common.base.CaseFormat;
import net.minecraftforge.oredict.OreDictionary;
import net.minecraftforge.fml.common.IFuelHandler;
import biomesoplenty.common.handler.FurnaceFuelHandler;
import biomesoplenty.api.enums.BOPGems;
import biomesoplenty.common.block.BlockBOPLog;
import biomesoplenty.api.enums.BOPWoods;
import biomesoplenty.api.item.BOPItems;
import net.minecraft.item.EnumDyeColor;
import net.minecraft.init.Items;
import biomesoplenty.api.enums.BOPPlants;
import biomesoplenty.common.block.BlockBOPPlant;
import net.minecraftforge.fml.common.registry.GameRegistry;
import net.minecraft.init.Blocks;
import net.minecraft.item.ItemStack;
import biomesoplenty.api.block.BOPBlocks;
import net.minecraft.item.crafting.IRecipe;
import biomesoplenty.common.crafting.BiomeEssenceRecipe;

public class ModCrafting
{
    public static void init() {
        addOreRegistration();
        addCraftingRecipes();
        addSmeltingRecipes();
    }
    
    private static void addCraftingRecipes() {
        registerCustomRecipe((IRecipe)new BiomeEssenceRecipe(), "biome_essence");
    }
    
    private static void addSmeltingRecipes() {
        GameRegistry.addSmelting(new ItemStack(BOPBlocks.mud), new ItemStack(Blocks.field_150346_d), 0.1f);
        GameRegistry.addSmelting(new ItemStack(BOPBlocks.white_sand), new ItemStack(Blocks.field_150359_w), 0.1f);
        GameRegistry.addSmelting(BlockBOPPlant.paging.getVariantItem(BOPPlants.TINYCACTUS), new ItemStack(Items.field_151100_aR, 1, EnumDyeColor.GREEN.func_176767_b()), 0.2f);
        GameRegistry.addSmelting(BOPItems.mudball, new ItemStack(BOPItems.mud_brick), 0.1f);
        for (final BOPWoods wood : BOPWoods.values()) {
            if (wood.canMakeCharcoal()) {
                GameRegistry.addSmelting(BlockBOPLog.paging.getVariantItem(wood), new ItemStack(Items.field_151044_h, 1, 1), 0.15f);
            }
        }
        for (final BOPGems gem : BOPGems.values()) {
            GameRegistry.addSmelting(new ItemStack(BOPBlocks.gem_ore, 1, gem.ordinal()), new ItemStack(BOPItems.gem, 1, gem.ordinal()), 1.0f);
        }
        final FurnaceFuelHandler bopFuel = new FurnaceFuelHandler();
        GameRegistry.registerFuelHandler((IFuelHandler)bopFuel);
        bopFuel.addFuel(BOPBlocks.sapling_0, 100);
        bopFuel.addFuel(BOPBlocks.sapling_1, 100);
        bopFuel.addFuel(BOPBlocks.sapling_2, 100);
        bopFuel.addFuel(BOPBlocks.wood_slab_0, 150);
        bopFuel.addFuel(BOPBlocks.wood_slab_1, 150);
        bopFuel.addFuel(BOPItems.boat_sacred_oak, 400);
        bopFuel.addFuel(BOPItems.boat_cherry, 400);
        bopFuel.addFuel(BOPItems.boat_umbran, 400);
        bopFuel.addFuel(BOPItems.boat_fir, 400);
        bopFuel.addFuel(BOPItems.boat_ethereal, 400);
        bopFuel.addFuel(BOPItems.boat_magic, 400);
        bopFuel.addFuel(BOPItems.boat_mangrove, 400);
        bopFuel.addFuel(BOPItems.boat_palm, 400);
        bopFuel.addFuel(BOPItems.boat_redwood, 400);
        bopFuel.addFuel(BOPItems.boat_willow, 400);
        bopFuel.addFuel(BOPItems.boat_pine, 400);
        bopFuel.addFuel(BOPItems.boat_hellbark, 400);
        bopFuel.addFuel(BOPItems.boat_jacaranda, 400);
        bopFuel.addFuel(BOPItems.boat_mahogany, 400);
        bopFuel.addFuel(BOPItems.boat_ebony, 400);
        bopFuel.addFuel(BOPItems.boat_eucalyptus, 400);
        bopFuel.addFuel(BOPItems.ash, 400);
    }
    
    private static void addOreRegistration() {
        OreDictionary.registerOre("stickWood", new ItemStack(BOPBlocks.bamboo));
        OreDictionary.registerOre("stickWood", BlockBOPPlant.paging.getVariantItem(BOPPlants.RIVERCANE));
        OreDictionary.registerOre("ballMud", new ItemStack(BOPItems.mudball));
        OreDictionary.registerOre("blockMeatRaw", new ItemStack(BOPBlocks.flesh, 1, 0));
        OreDictionary.registerOre("grass", BOPBlocks.grass);
        OreDictionary.registerOre("dirt", BOPBlocks.dirt);
        OreDictionary.registerOre("blockMud", new ItemStack(BOPBlocks.mud));
        OreDictionary.registerOre("sand", new ItemStack(BOPBlocks.white_sand));
        OreDictionary.registerOre("sandstone", new ItemStack(BOPBlocks.white_sandstone));
        OreDictionary.registerOre("foodMushroompowder", new ItemStack(BOPItems.shroompowder));
        OreDictionary.registerOre("foodFilledhoneycomb", new ItemStack(BOPItems.filled_honeycomb));
        OreDictionary.registerOre("foodBowlofrice", new ItemStack(BOPItems.ricebowl));
        OreDictionary.registerOre("cropPeach", new ItemStack(BOPItems.peach));
        OreDictionary.registerOre("cropPersimmon", new ItemStack(BOPItems.persimmon));
        OreDictionary.registerOre("cropPear", new ItemStack(BOPItems.pear));
        OreDictionary.registerOre("listAllfruit", new ItemStack(BOPItems.peach));
        OreDictionary.registerOre("listAllfruit", new ItemStack(BOPItems.persimmon));
        OreDictionary.registerOre("listAllfruit", new ItemStack(BOPItems.pear));
        OreDictionary.registerOre("dyeBlue", new ItemStack(BOPItems.blue_dye));
        OreDictionary.registerOre("dyeBrown", new ItemStack(BOPItems.brown_dye));
        OreDictionary.registerOre("dyeGreen", new ItemStack(BOPItems.green_dye));
        OreDictionary.registerOre("dyeWhite", new ItemStack(BOPItems.white_dye));
        OreDictionary.registerOre("dyeBlack", new ItemStack(BOPItems.black_dye));
        OreDictionary.registerOre("record", new ItemStack(BOPItems.record_wanderer));
        for (final BOPGems gem : BOPGems.values()) {
            final String gemName = CaseFormat.UPPER_UNDERSCORE.to(CaseFormat.UPPER_CAMEL, gem.name());
            OreDictionary.registerOre("gem" + gemName, new ItemStack(BOPItems.gem, 1, gem.ordinal()));
            OreDictionary.registerOre("ore" + gemName, new ItemStack(BOPBlocks.gem_ore, 1, gem.ordinal()));
            OreDictionary.registerOre("block" + gemName, new ItemStack(BOPBlocks.gem_block, 1, gem.ordinal()));
        }
        for (final BOPFlowers flower : BOPFlowers.values()) {
            final String flowerName = CaseFormat.UPPER_UNDERSCORE.to(CaseFormat.UPPER_CAMEL, flower.name());
            OreDictionary.registerOre("flower" + flowerName, BlockBOPFlower.paging.getVariantItem(flower));
        }
        for (final BOPPlants plant : BOPPlants.values()) {
            final String plantName = CaseFormat.UPPER_UNDERSCORE.to(CaseFormat.UPPER_CAMEL, plant.name());
            OreDictionary.registerOre("plant" + plantName, BlockBOPPlant.paging.getVariantItem(plant));
        }
        OreDictionary.registerOre("plantFlax", ((BlockBOPDoublePlant)BOPBlocks.double_plant).getVariantItem(BlockBOPDoublePlant.DoublePlantType.FLAX));
        OreDictionary.registerOre("plantCattail", ((BlockBOPDoublePlant)BOPBlocks.double_plant).getVariantItem(BlockBOPDoublePlant.DoublePlantType.TALL_CATTAIL));
        for (final BOPTrees tree : BOPTrees.values()) {
            OreDictionary.registerOre("treeLeaves", BlockBOPLeaves.paging.getVariantItem(tree));
            if (tree.hasSapling()) {
                OreDictionary.registerOre("treeSapling", BlockBOPSapling.paging.getVariantItem(tree));
            }
        }
        for (final BOPWoods wood : BOPWoods.values()) {
            OreDictionary.registerOre("logWood", BlockBOPLog.paging.getVariantItem(wood));
            if (wood.hasPlanks()) {
                OreDictionary.registerOre("plankWood", BlockBOPPlanks.paging.getVariantItem(wood));
                OreDictionary.registerOre("slabWood", BlockBOPHalfWoodSlab.paging.getVariantItem(wood));
                OreDictionary.registerOre("stairWood", new ItemStack((Block)BlockBOPWoodStairs.getBlock(wood)));
                OreDictionary.registerOre("fenceWood", new ItemStack((Block)BlockBOPFence.getBlock(wood)));
                OreDictionary.registerOre("fenceGateWood", new ItemStack((Block)BlockBOPFenceGate.getBlock(wood)));
            }
        }
    }
    
    private static void registerCustomRecipe(final IRecipe recipe, final String name) {
        recipe.setRegistryName(new ResourceLocation("biomesoplenty", name));
        ForgeRegistries.RECIPES.register((IForgeRegistryEntry)recipe);
    }
}
