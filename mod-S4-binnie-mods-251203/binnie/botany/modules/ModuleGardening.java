// 
// Decompiled by Procyon v0.6.0
// 

package binnie.botany.modules;

import net.minecraftforge.fml.common.eventhandler.Event;
import net.minecraftforge.event.entity.player.BonemealEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import binnie.core.util.OreDictionaryUtil;
import binnie.botany.api.gardening.IBlockSoil;
import net.minecraftforge.event.entity.player.PlayerInteractEvent;
import java.util.Locale;
import java.util.Map;
import binnie.botany.api.gardening.EnumMoisture;
import binnie.botany.api.gardening.EnumAcidity;
import java.util.Iterator;
import binnie.botany.api.gardening.IGardeningManager;
import binnie.botany.api.gardening.EnumFertiliserType;
import binnie.core.Mods;
import net.minecraft.item.ItemStack;
import net.minecraft.init.Items;
import net.minecraft.init.Blocks;
import binnie.botany.core.BotanyCore;
import binnie.core.util.RecipeUtil;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.oredict.OreDictionary;
import binnie.botany.tile.TileCeramicBrick;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.ResourceLocation;
import binnie.botany.tile.TileCeramic;
import binnie.core.BinnieCore;
import binnie.botany.items.ItemSoil;
import net.minecraft.item.ItemBlock;
import net.minecraft.block.Block;
import binnie.botany.items.ItemWeed;
import binnie.botany.Botany;
import binnie.core.item.IItemMiscProvider;
import binnie.botany.items.BotanyItems;
import binnie.botany.CreativeTabBotany;
import net.minecraft.item.Item;
import binnie.botany.api.gardening.EnumSoilType;
import binnie.core.item.ItemMisc;
import binnie.botany.items.ItemSoilMeter;
import binnie.botany.blocks.BlockSoil;
import binnie.botany.items.ItemTrowel;
import binnie.botany.blocks.BlockPlant;
import forestry.api.modules.ForestryModule;
import binnie.core.modules.BlankModule;

@ForestryModule(moduleID = "botany.gardening", containerID = "botany", name = "Gardening", unlocalizedDescription = "botany.module.gardening")
public class ModuleGardening extends BlankModule
{
    public static BlockPlant plant;
    public static ItemTrowel trowelWood;
    public static ItemTrowel trowelStone;
    public static ItemTrowel trowelIron;
    public static ItemTrowel trowelDiamond;
    public static ItemTrowel trowelGold;
    public static BlockSoil soil;
    public static BlockSoil loam;
    public static BlockSoil flowerbed;
    public static BlockSoil soilNoWeed;
    public static BlockSoil loamNoWeed;
    public static BlockSoil flowerbedNoWeed;
    public static ItemSoilMeter soilMeter;
    public static ItemMisc misc;
    
    public ModuleGardening() {
        super("botany", "botany.core");
    }
    
    public void registerItemsAndBlocks() {
        ModuleGardening.plant = new BlockPlant();
        ModuleGardening.soil = new BlockSoil(EnumSoilType.SOIL, "soil", false);
        ModuleGardening.loam = new BlockSoil(EnumSoilType.LOAM, "loam", false);
        ModuleGardening.flowerbed = new BlockSoil(EnumSoilType.FLOWERBED, "flowerbed", false);
        ModuleGardening.soilNoWeed = new BlockSoil(EnumSoilType.SOIL, "soil_no_weed", true);
        ModuleGardening.loamNoWeed = new BlockSoil(EnumSoilType.LOAM, "loam_no_weed", true);
        ModuleGardening.flowerbedNoWeed = new BlockSoil(EnumSoilType.FLOWERBED, "flowerbed_no_weed", true);
        ModuleGardening.soilMeter = new ItemSoilMeter();
        ModuleGardening.trowelWood = new ItemTrowel(Item.ToolMaterial.WOOD, "wood");
        ModuleGardening.trowelStone = new ItemTrowel(Item.ToolMaterial.STONE, "stone");
        ModuleGardening.trowelIron = new ItemTrowel(Item.ToolMaterial.IRON, "iron");
        ModuleGardening.trowelDiamond = new ItemTrowel(Item.ToolMaterial.DIAMOND, "diamond");
        ModuleGardening.trowelGold = new ItemTrowel(Item.ToolMaterial.GOLD, "gold");
        ModuleGardening.misc = new ItemMisc(CreativeTabBotany.INSTANCE, BotanyItems.values());
        Botany.proxy.registerBlock(ModuleGardening.plant, new ItemWeed((Block)ModuleGardening.plant));
        Botany.proxy.registerBlock(ModuleGardening.soil, new ItemSoil(ModuleGardening.soil));
        Botany.proxy.registerBlock(ModuleGardening.loam, new ItemSoil(ModuleGardening.loam));
        Botany.proxy.registerBlock(ModuleGardening.flowerbed, new ItemSoil(ModuleGardening.flowerbed));
        Botany.proxy.registerBlock(ModuleGardening.soilNoWeed, new ItemSoil(ModuleGardening.soilNoWeed));
        Botany.proxy.registerBlock(ModuleGardening.loamNoWeed, new ItemSoil(ModuleGardening.loamNoWeed));
        Botany.proxy.registerBlock(ModuleGardening.flowerbedNoWeed, new ItemSoil(ModuleGardening.flowerbedNoWeed));
        Botany.proxy.registerItem(ModuleGardening.soilMeter);
        Botany.proxy.registerItem(ModuleGardening.trowelWood);
        Botany.proxy.registerItem(ModuleGardening.trowelStone);
        Botany.proxy.registerItem(ModuleGardening.trowelIron);
        Botany.proxy.registerItem(ModuleGardening.trowelDiamond);
        Botany.proxy.registerItem(ModuleGardening.trowelGold);
        Botany.proxy.registerItem(ModuleGardening.misc);
        BinnieCore.getBinnieProxy().registerTileEntity(TileCeramic.class, new ResourceLocation("botany:tile.ceramic"));
        BinnieCore.getBinnieProxy().registerTileEntity(TileCeramicBrick.class, new ResourceLocation("botany:tile.ceramicBrick"));
        OreDictionary.registerOre("weedkiller", BotanyItems.WEEDKILLER.get(1));
        OreDictionary.registerOre("toolTrowel", (Item)ModuleGardening.trowelWood);
        OreDictionary.registerOre("toolTrowel", (Item)ModuleGardening.trowelStone);
        OreDictionary.registerOre("toolTrowel", (Item)ModuleGardening.trowelIron);
        OreDictionary.registerOre("toolTrowel", (Item)ModuleGardening.trowelGold);
        OreDictionary.registerOre("toolTrowel", (Item)ModuleGardening.trowelDiamond);
    }
    
    public void preInit() {
        MinecraftForge.EVENT_BUS.register((Object)this);
    }
    
    public void doInit() {
        final RecipeUtil recipeUtil = new RecipeUtil("botany");
        final IGardeningManager gardening = BotanyCore.getGardening();
        recipeUtil.addRecipe("trowel_wood", ModuleGardening.trowelWood, "d  ", " x ", "  s", 'd', Blocks.field_150346_d, 's', "stickWood", 'x', "plankWood");
        recipeUtil.addRecipe("trowel_stone", ModuleGardening.trowelStone, "d  ", " x ", "  s", 'd', Blocks.field_150346_d, 's', "stickWood", 'x', "cobblestone");
        recipeUtil.addRecipe("trowel_iron", ModuleGardening.trowelIron, "d  ", " x ", "  s", 'd', Blocks.field_150346_d, 's', "stickWood", 'x', "ingotIron");
        recipeUtil.addRecipe("trowel_gold", ModuleGardening.trowelGold, "d  ", " x ", "  s", 'd', Blocks.field_150346_d, 's', "stickWood", 'x', "ingotGold");
        recipeUtil.addRecipe("trowel_diamond", ModuleGardening.trowelDiamond, "d  ", " x ", "  s", 'd', Blocks.field_150346_d, 's', "stickWood", 'x', "gemDiamond");
        recipeUtil.addRecipe("soil_meter", ModuleGardening.soilMeter, " gg", " rg", "i  ", 'g', "ingotGold", 'r', "dustRedstone", 'i', "ingotIron");
        recipeUtil.addShapelessRecipe("weed_killer", BotanyItems.WEEDKILLER.get(4), new ItemStack(Items.field_151070_bp), new ItemStack(Items.field_151014_N), new ItemStack(Items.field_151014_N), new ItemStack(Items.field_151014_N));
        recipeUtil.addShapelessRecipe("powder_ash", BotanyItems.POWDER_ASH.get(4), Mods.Forestry.stack("ash"));
        recipeUtil.addShapelessRecipe("powder_mulch", BotanyItems.POWDER_MULCH.get(4), Mods.Forestry.stack("mulch"));
        recipeUtil.addShapelessRecipe("powder_compost", BotanyItems.POWDER_COMPOST.get(4), Mods.Forestry.stack("fertilizer_bio"));
        recipeUtil.addShapelessRecipe("powder_fertilizer", BotanyItems.POWDER_FERTILISER.get(4), Mods.Forestry.stack("fertilizer_compound"));
        recipeUtil.addShapelessRecipe("powder_pulp", BotanyItems.POWDER_PULP.get(4), Mods.Forestry.stack("wood_pulp"));
        recipeUtil.addShapelessRecipe("pigment_black", BotanyItems.POWDER_SULPHUR.get(4), "dustSulphur");
        gardening.registerFertiliser(EnumFertiliserType.ACID, BotanyItems.POWDER_SULPHUR.get(1), 1);
        gardening.registerFertiliser(EnumFertiliserType.ACID, BotanyItems.POWDER_MULCH.get(1), 1);
        gardening.registerFertiliser(EnumFertiliserType.ACID, Mods.Forestry.stack("mulch"), 2);
        for (final ItemStack stack : OreDictionary.getOres("dustSulfur")) {
            gardening.registerFertiliser(EnumFertiliserType.ACID, stack, 2);
        }
        gardening.registerFertiliser(EnumFertiliserType.ALKALINE, BotanyItems.POWDER_ASH.get(1), 1);
        gardening.registerFertiliser(EnumFertiliserType.ALKALINE, BotanyItems.POWDER_PULP.get(1), 1);
        gardening.registerFertiliser(EnumFertiliserType.ALKALINE, Mods.Forestry.stack("ash"), 2);
        gardening.registerFertiliser(EnumFertiliserType.ALKALINE, Mods.Forestry.stack("wood_pulp"), 2);
        gardening.registerFertiliser(EnumFertiliserType.NUTRIENT, BotanyItems.POWDER_COMPOST.get(1), 1);
        gardening.registerFertiliser(EnumFertiliserType.NUTRIENT, BotanyItems.POWDER_FERTILISER.get(1), 1);
        gardening.registerFertiliser(EnumFertiliserType.NUTRIENT, Mods.Forestry.stack("fertilizer_bio"), 2);
        gardening.registerFertiliser(EnumFertiliserType.NUTRIENT, Mods.Forestry.stack("fertilizer_compound"), 2);
        this.addFertiliserRecipes(recipeUtil);
    }
    
    private ItemStack getStack(final EnumSoilType type, final EnumAcidity pH, final EnumMoisture moisture, final boolean weedkiller) {
        final IGardeningManager gardeningManager = BotanyCore.getGardening();
        return new ItemStack(gardeningManager.getSoilBlock(type, weedkiller), 1, BlockSoil.getMeta(pH, moisture));
    }
    
    private void addFertiliserRecipes(final RecipeUtil recipeUtil) {
        final IGardeningManager gardening = BotanyCore.getGardening();
        for (final EnumMoisture moisture : EnumMoisture.values()) {
            for (final EnumAcidity acidity : EnumAcidity.values()) {
                final int pH = acidity.ordinal();
                for (final EnumSoilType type : EnumSoilType.values()) {
                    final Map<EnumFertiliserType, Map<ItemStack, Integer>> fertilisers = gardening.getFertilisers();
                    for (final EnumFertiliserType fertiliserType : EnumFertiliserType.values()) {
                        for (final Map.Entry<ItemStack, Integer> entry : fertilisers.get(fertiliserType).entrySet()) {
                            final ItemStack stack = entry.getKey();
                            final int strengthMax = entry.getValue();
                            for (final boolean weedkiller : new boolean[] { false, true }) {
                                int numOfBlocks = strengthMax * strengthMax;
                                for (int strength = 1; strength < strengthMax; ++strength) {
                                    int endPh;
                                    if (fertiliserType == EnumFertiliserType.ACID) {
                                        endPh = pH - strength;
                                    }
                                    else if (fertiliserType == EnumFertiliserType.ALKALINE) {
                                        endPh = pH + strength;
                                    }
                                    else {
                                        endPh = type.ordinal() + strength;
                                    }
                                    if (endPh >= 0 && endPh <= 2) {
                                        if (pH != endPh) {
                                            final ItemStack start = this.getStack(type, acidity, moisture, weedkiller);
                                            final ItemStack end = this.getStack(type, EnumAcidity.values()[endPh], moisture, weedkiller);
                                            if (!start.func_190926_b() && !end.func_190926_b()) {
                                                end.func_190920_e(numOfBlocks);
                                                final Object[] stacks = new Object[numOfBlocks + 1];
                                                for (int i = 0; i < numOfBlocks; ++i) {
                                                    stacks[i] = start;
                                                }
                                                stacks[numOfBlocks] = stack.func_77946_l();
                                                final String recipeName = fertiliserType.name().toLowerCase(Locale.ENGLISH) + "_fertiliser_moisture" + moisture + "_ph" + pH + "_type" + type + "_strength" + strength;
                                                recipeUtil.addShapelessRecipe(recipeName, end, stacks);
                                            }
                                            numOfBlocks /= 2;
                                        }
                                    }
                                }
                            }
                        }
                    }
                    final ItemStack start2 = this.getStack(type, acidity, moisture, false);
                    final ItemStack end2 = this.getStack(type, acidity, moisture, true);
                    final String recipeName2 = "weedkiller_moisture" + moisture + "_ph" + pH + "_type" + type;
                    recipeUtil.addShapelessRecipe(recipeName2, end2, start2, start2, start2, start2, "weedkiller");
                }
            }
        }
    }
    
    @SubscribeEvent
    public void onFertiliseSoil(final PlayerInteractEvent.RightClickBlock event) {
        final World world = event.getWorld();
        if (world == null) {
            return;
        }
        BlockPos pos = event.getPos();
        final EntityPlayer player = event.getEntityPlayer();
        if (player == null) {
            return;
        }
        final ItemStack heldItem = player.func_184614_ca();
        if (heldItem.func_190926_b()) {
            return;
        }
        final IGardeningManager gardening = BotanyCore.getGardening();
        Block block = world.func_180495_p(event.getPos()).func_177230_c();
        if (!gardening.isSoil(block)) {
            pos = pos.func_177977_b();
            block = world.func_180495_p(pos).func_177230_c();
        }
        if (!gardening.isSoil(block)) {
            return;
        }
        final IBlockSoil soil = (IBlockSoil)block;
        if (gardening.onFertiliseSoil(heldItem, soil, world, pos, player)) {
            return;
        }
        if (OreDictionaryUtil.hasOreName(heldItem, "weedkiller") && gardening.addWeedKiller(world, pos) && !player.field_71075_bZ.field_75098_d) {
            heldItem.func_190918_g(1);
        }
    }
    
    @SubscribeEvent
    public void onBonemeal(final BonemealEvent event) {
        final IGardeningManager gardening = BotanyCore.getGardening();
        final BlockPos pos = event.getPos();
        final Block block = event.getBlock().func_177230_c();
        if (gardening.isSoil(block)) {
            final IBlockSoil soil = (IBlockSoil)block;
            if (soil.fertilise(event.getWorld(), pos, EnumSoilType.LOAM)) {
                event.setResult(Event.Result.ALLOW);
            }
        }
    }
}
