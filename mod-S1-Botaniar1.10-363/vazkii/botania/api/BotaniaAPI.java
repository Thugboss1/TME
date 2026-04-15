// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.api;

import vazkii.botania.api.internal.DummyMethodHandler;
import net.minecraft.block.BlockCarpet;
import net.minecraft.block.BlockColored;
import net.minecraft.block.BlockStainedGlassPane;
import net.minecraft.block.BlockStainedGlass;
import net.minecraft.init.Blocks;
import vazkii.botania.api.wiki.SimpleWikiProvider;
import vazkii.botania.api.internal.DummySubTile;
import net.minecraft.potion.PotionEffect;
import net.minecraftforge.common.util.EnumHelper;
import net.minecraft.init.SoundEvents;
import java.util.HashSet;
import java.util.LinkedHashSet;
import com.google.common.collect.HashBiMap;
import java.util.LinkedHashMap;
import java.util.HashMap;
import java.util.ArrayList;
import vazkii.botania.api.wiki.WikiHooks;
import vazkii.botania.api.wiki.IWikiProvider;
import net.minecraftforge.oredict.OreDictionary;
import vazkii.botania.api.subtile.signature.BasicSignature;
import vazkii.botania.api.recipe.RecipeMiniFlower;
import net.minecraftforge.fml.common.Loader;
import com.google.common.base.Preconditions;
import net.minecraft.block.state.IBlockState;
import net.minecraft.item.ItemStack;
import net.minecraft.util.text.TextFormatting;
import vazkii.botania.api.internal.IInternalMethodHandler;
import net.minecraft.item.EnumRarity;
import net.minecraft.item.ItemArmor;
import net.minecraft.entity.Entity;
import net.minecraft.item.EnumDyeColor;
import net.minecraft.block.properties.PropertyEnum;
import net.minecraft.block.Block;
import net.minecraft.item.Item;
import java.util.Set;
import vazkii.botania.api.subtile.signature.SubTileSignature;
import vazkii.botania.api.subtile.SubTileEntity;
import com.google.common.collect.BiMap;
import vazkii.botania.api.recipe.RecipeBrew;
import vazkii.botania.api.recipe.RecipeElvenTrade;
import vazkii.botania.api.recipe.RecipeRuneAltar;
import vazkii.botania.api.recipe.RecipeManaInfusion;
import vazkii.botania.api.recipe.RecipePureDaisy;
import vazkii.botania.api.recipe.RecipePetals;
import vazkii.botania.api.brew.Brew;
import vazkii.botania.api.lexicon.KnowledgeType;
import java.util.Map;
import vazkii.botania.api.lexicon.LexiconEntry;
import vazkii.botania.api.lexicon.LexiconCategory;
import java.util.List;

public final class BotaniaAPI
{
    private static final List<LexiconCategory> categories;
    private static final List<LexiconEntry> allEntries;
    public static final Map<String, KnowledgeType> knowledgeTypes;
    public static final Map<String, Brew> brewMap;
    public static final List<String> disposableBlocks;
    public static final List<String> semiDisposableBlocks;
    public static final List<RecipePetals> petalRecipes;
    public static final List<RecipePureDaisy> pureDaisyRecipes;
    public static final List<RecipeManaInfusion> manaInfusionRecipes;
    public static final List<RecipeRuneAltar> runeAltarRecipes;
    public static final List<RecipeElvenTrade> elvenTradeRecipes;
    public static final List<RecipeBrew> brewRecipes;
    public static final List<RecipeManaInfusion> miniFlowerRecipes;
    private static final BiMap<String, Class<? extends SubTileEntity>> subTiles;
    private static final Map<Class<? extends SubTileEntity>, SubTileSignature> subTileSignatures;
    public static final Set<String> subtilesForCreativeMenu;
    public static final Map<String, String> subTileMods;
    public static final BiMap<String, String> miniFlowers;
    public static final Map<String, Integer> oreWeights;
    public static final Map<String, Integer> oreWeightsNether;
    public static final Set<Item> looniumBlacklist;
    public static final Map<Block, PropertyEnum<EnumDyeColor>> paintableBlocks;
    public static final Set<String> magnetBlacklist;
    public static final Set<Class<? extends Entity>> gravityRodBlacklist;
    public static final Set<Block> gaiaBreakBlacklist;
    public static final ItemArmor.ArmorMaterial manasteelArmorMaterial;
    public static final Item.ToolMaterial manasteelToolMaterial;
    public static final ItemArmor.ArmorMaterial elementiumArmorMaterial;
    public static final Item.ToolMaterial elementiumToolMaterial;
    public static final ItemArmor.ArmorMaterial terrasteelArmorMaterial;
    public static final Item.ToolMaterial terrasteelToolMaterial;
    public static final ItemArmor.ArmorMaterial manaweaveArmorMaterial;
    public static final EnumRarity rarityRelic;
    public static final KnowledgeType basicKnowledge;
    public static final KnowledgeType elvenKnowledge;
    public static final KnowledgeType relicKnowledge;
    public static LexiconCategory categoryBasics;
    public static LexiconCategory categoryMana;
    public static LexiconCategory categoryFunctionalFlowers;
    public static LexiconCategory categoryGenerationFlowers;
    public static LexiconCategory categoryDevices;
    public static LexiconCategory categoryTools;
    public static LexiconCategory categoryBaubles;
    public static LexiconCategory categoryEnder;
    public static LexiconCategory categoryAlfhomancy;
    public static LexiconCategory categoryMisc;
    public static final Brew fallbackBrew;
    public static IInternalMethodHandler internalHandler;
    
    public static KnowledgeType registerKnowledgeType(final String id, final TextFormatting color, final boolean autoUnlock) {
        final KnowledgeType type = new KnowledgeType(id, color, autoUnlock);
        BotaniaAPI.knowledgeTypes.put(id, type);
        return type;
    }
    
    public static Brew registerBrew(final Brew brew) {
        BotaniaAPI.brewMap.put(brew.getKey(), brew);
        return brew;
    }
    
    public static Brew getBrewFromKey(final String key) {
        if (BotaniaAPI.brewMap.containsKey(key)) {
            return BotaniaAPI.brewMap.get(key);
        }
        return BotaniaAPI.fallbackBrew;
    }
    
    public static void registerDisposableBlock(final String oreDictName) {
        BotaniaAPI.disposableBlocks.add(oreDictName);
    }
    
    public static void registerSemiDisposableBlock(final String oreDictName) {
        BotaniaAPI.semiDisposableBlocks.add(oreDictName);
    }
    
    public static Block registerPaintableBlock(final Block paintable, final PropertyEnum<EnumDyeColor> colorProp) {
        BotaniaAPI.paintableBlocks.put(paintable, colorProp);
        return paintable;
    }
    
    public static void blacklistEntityFromGravityRod(final Class<? extends Entity> entity) {
        BotaniaAPI.gravityRodBlacklist.add(entity);
    }
    
    public static boolean isEntityBlacklistedFromGravityRod(final Class entity) {
        return BotaniaAPI.gravityRodBlacklist.contains(entity);
    }
    
    public static void blacklistItemFromMagnet(final ItemStack stack) {
        final String key = getMagnetKey(stack);
        BotaniaAPI.magnetBlacklist.add(key);
    }
    
    public static void blacklistBlockFromMagnet(final Block block, final int meta) {
        final String key = getMagnetKey(block, meta);
        BotaniaAPI.magnetBlacklist.add(key);
    }
    
    public static boolean isItemBlacklistedFromMagnet(final ItemStack stack) {
        return isItemBlacklistedFromMagnet(stack, 0);
    }
    
    public static boolean isItemBlacklistedFromMagnet(final ItemStack stack, final int recursion) {
        if (recursion > 5) {
            return false;
        }
        if (stack.func_77952_i() != 32767) {
            final ItemStack copy = new ItemStack(stack.func_77973_b(), 1, 32767);
            final boolean general = isItemBlacklistedFromMagnet(copy, recursion + 1);
            if (general) {
                return true;
            }
        }
        final String key = getMagnetKey(stack);
        return BotaniaAPI.magnetBlacklist.contains(key);
    }
    
    public static boolean isBlockBlacklistedFromMagnet(final IBlockState state) {
        return isBlockBlacklistedFromMagnet(state.func_177230_c(), state.func_177230_c().func_176201_c(state));
    }
    
    public static boolean isBlockBlacklistedFromMagnet(final Block block, final int meta) {
        return isBlockBlacklistedFromMagnet(block, meta, 0);
    }
    
    public static boolean isBlockBlacklistedFromMagnet(final Block block, final int meta, final int recursion) {
        if (recursion >= 5) {
            return false;
        }
        if (meta != 32767) {
            final boolean general = isBlockBlacklistedFromMagnet(block, 32767, recursion + 1);
            if (general) {
                return true;
            }
        }
        final String key = getMagnetKey(block, meta);
        return BotaniaAPI.magnetBlacklist.contains(key);
    }
    
    public static RecipePetals registerPetalRecipe(final ItemStack output, final Object... inputs) {
        Preconditions.checkArgument(inputs.length <= 16);
        final RecipePetals recipe = new RecipePetals(output, inputs);
        BotaniaAPI.petalRecipes.add(recipe);
        return recipe;
    }
    
    public static RecipePureDaisy registerPureDaisyRecipe(final Object input, final IBlockState outputState) {
        return registerPureDaisyRecipe(input, outputState, 150);
    }
    
    public static RecipePureDaisy registerPureDaisyRecipe(final Object input, final IBlockState outputState, final int time) {
        final RecipePureDaisy recipe = new RecipePureDaisy(input, outputState, time);
        BotaniaAPI.pureDaisyRecipes.add(recipe);
        return recipe;
    }
    
    public static RecipeRuneAltar registerRuneAltarRecipe(final ItemStack output, final int mana, final Object... inputs) {
        Preconditions.checkArgument(inputs.length <= 16);
        final RecipeRuneAltar recipe = new RecipeRuneAltar(output, mana, inputs);
        BotaniaAPI.runeAltarRecipes.add(recipe);
        return recipe;
    }
    
    public static RecipeManaInfusion registerManaInfusionRecipe(final ItemStack output, final Object input, final int mana) {
        Preconditions.checkArgument(mana <= 1000000);
        final RecipeManaInfusion recipe = new RecipeManaInfusion(output, input, mana);
        BotaniaAPI.manaInfusionRecipes.add(recipe);
        return recipe;
    }
    
    public static RecipeManaInfusion registerManaAlchemyRecipe(final ItemStack output, final Object input, final int mana) {
        final RecipeManaInfusion recipe = registerManaInfusionRecipe(output, input, mana);
        recipe.setCatalyst(RecipeManaInfusion.alchemyState);
        return recipe;
    }
    
    public static RecipeManaInfusion registerManaConjurationRecipe(final ItemStack output, final Object input, final int mana) {
        final RecipeManaInfusion recipe = registerManaInfusionRecipe(output, input, mana);
        recipe.setCatalyst(RecipeManaInfusion.conjurationState);
        return recipe;
    }
    
    public static RecipeElvenTrade registerElvenTradeRecipe(final ItemStack[] outputs, final Object... inputs) {
        final RecipeElvenTrade recipe = new RecipeElvenTrade(outputs, inputs);
        BotaniaAPI.elvenTradeRecipes.add(recipe);
        return recipe;
    }
    
    public static RecipeElvenTrade registerElvenTradeRecipe(final ItemStack output, final Object... inputs) {
        return registerElvenTradeRecipe(new ItemStack[] { output }, inputs);
    }
    
    public static RecipeBrew registerBrewRecipe(final Brew brew, final Object... inputs) {
        Preconditions.checkArgument(inputs.length <= 6);
        final RecipeBrew recipe = new RecipeBrew(brew, inputs);
        BotaniaAPI.brewRecipes.add(recipe);
        return recipe;
    }
    
    public static void registerSubTile(final String key, final Class<? extends SubTileEntity> subtileClass) {
        BotaniaAPI.subTiles.put((Object)key, (Object)subtileClass);
        BotaniaAPI.subTileMods.put(key, Loader.instance().activeModContainer().getModId());
    }
    
    public static RecipeManaInfusion registerMiniSubTile(final String key, final Class<? extends SubTileEntity> subtileClass, final String original) {
        registerSubTile(key, subtileClass);
        BotaniaAPI.miniFlowers.put((Object)original, (Object)key);
        final RecipeMiniFlower recipe = new RecipeMiniFlower(key, original, 2500);
        BotaniaAPI.manaInfusionRecipes.add(recipe);
        BotaniaAPI.miniFlowerRecipes.add(recipe);
        return recipe;
    }
    
    public static void registerSubTileSignature(final Class<? extends SubTileEntity> subtileClass, final SubTileSignature signature) {
        BotaniaAPI.subTileSignatures.put(subtileClass, signature);
    }
    
    public static SubTileSignature getSignatureForClass(final Class<? extends SubTileEntity> subtileClass) {
        if (!BotaniaAPI.subTileSignatures.containsKey(subtileClass)) {
            registerSubTileSignature(subtileClass, new BasicSignature((String)BotaniaAPI.subTiles.inverse().get((Object)subtileClass)));
        }
        return BotaniaAPI.subTileSignatures.get(subtileClass);
    }
    
    public static SubTileSignature getSignatureForName(final String name) {
        final Class<? extends SubTileEntity> subtileClass = (Class<? extends SubTileEntity>)BotaniaAPI.subTiles.get((Object)name);
        return getSignatureForClass(subtileClass);
    }
    
    public static void addSubTileToCreativeMenu(final String key) {
        BotaniaAPI.subtilesForCreativeMenu.add(key);
    }
    
    public static void addCategory(final LexiconCategory category) {
        BotaniaAPI.categories.add(category);
    }
    
    public static List<LexiconCategory> getAllCategories() {
        return BotaniaAPI.categories;
    }
    
    public static List<LexiconEntry> getAllEntries() {
        return BotaniaAPI.allEntries;
    }
    
    public static void addEntry(final LexiconEntry entry, final LexiconCategory category) {
        BotaniaAPI.allEntries.add(entry);
        category.entries.add(entry);
    }
    
    public static void addOreWeight(final String ore, final int weight) {
        BotaniaAPI.oreWeights.put(ore, weight);
    }
    
    public static void addOreWeightNether(final String ore, final int weight) {
        if (ore.contains("Nether") && OreDictionary.getOres(ore.replace("Nether", "")).size() == 0) {
            return;
        }
        BotaniaAPI.oreWeightsNether.put(ore, weight);
    }
    
    public static int getOreWeight(final String ore) {
        return BotaniaAPI.oreWeights.get(ore);
    }
    
    public static int getOreWeightNether(final String ore) {
        return BotaniaAPI.oreWeightsNether.get(ore);
    }
    
    public static void blackListItemFromLoonium(final Item item) {
        BotaniaAPI.looniumBlacklist.add(item);
    }
    
    public static void registerModWiki(final String mod, final IWikiProvider provider) {
        WikiHooks.registerModWiki(mod, provider);
    }
    
    public static Class<? extends SubTileEntity> getSubTileMapping(String key) {
        if (!BotaniaAPI.subTiles.containsKey((Object)key)) {
            key = "";
        }
        return (Class)BotaniaAPI.subTiles.get((Object)key);
    }
    
    public static String getSubTileStringMapping(final Class<? extends SubTileEntity> clazz) {
        return (String)BotaniaAPI.subTiles.inverse().get((Object)clazz);
    }
    
    public static Set<String> getAllSubTiles() {
        return BotaniaAPI.subTiles.keySet();
    }
    
    private static String getMagnetKey(final ItemStack stack) {
        if (stack.func_190926_b()) {
            return "";
        }
        return "i_" + stack.func_77973_b().func_77658_a() + "@" + stack.func_77952_i();
    }
    
    private static String getMagnetKey(final Block block, final int meta) {
        return "bm_" + block.func_149739_a() + "@" + meta;
    }
    
    public static void blacklistBlockFromGaiaGuardian(final Block block) {
        BotaniaAPI.gaiaBreakBlacklist.add(block);
    }
    
    static {
        categories = new ArrayList<LexiconCategory>();
        allEntries = new ArrayList<LexiconEntry>();
        knowledgeTypes = new HashMap<String, KnowledgeType>();
        brewMap = new LinkedHashMap<String, Brew>();
        disposableBlocks = new ArrayList<String>();
        semiDisposableBlocks = new ArrayList<String>();
        petalRecipes = new ArrayList<RecipePetals>();
        pureDaisyRecipes = new ArrayList<RecipePureDaisy>();
        manaInfusionRecipes = new ArrayList<RecipeManaInfusion>();
        runeAltarRecipes = new ArrayList<RecipeRuneAltar>();
        elvenTradeRecipes = new ArrayList<RecipeElvenTrade>();
        brewRecipes = new ArrayList<RecipeBrew>();
        miniFlowerRecipes = new ArrayList<RecipeManaInfusion>();
        subTiles = (BiMap)HashBiMap.create();
        subTileSignatures = new HashMap<Class<? extends SubTileEntity>, SubTileSignature>();
        subtilesForCreativeMenu = new LinkedHashSet<String>();
        subTileMods = new HashMap<String, String>();
        miniFlowers = (BiMap)HashBiMap.create();
        oreWeights = new HashMap<String, Integer>();
        oreWeightsNether = new HashMap<String, Integer>();
        looniumBlacklist = new LinkedHashSet<Item>();
        paintableBlocks = new LinkedHashMap<Block, PropertyEnum<EnumDyeColor>>();
        magnetBlacklist = new LinkedHashSet<String>();
        gravityRodBlacklist = new LinkedHashSet<Class<? extends Entity>>();
        gaiaBreakBlacklist = new HashSet<Block>();
        manasteelArmorMaterial = EnumHelper.addArmorMaterial("MANASTEEL", "manasteel", 16, new int[] { 2, 5, 6, 2 }, 18, SoundEvents.field_187725_r, 0.0f);
        manasteelToolMaterial = EnumHelper.addToolMaterial("MANASTEEL", 3, 300, 6.2f, 2.0f, 20);
        elementiumArmorMaterial = EnumHelper.addArmorMaterial("B_ELEMENTIUM", "b_elementium", 18, new int[] { 2, 5, 6, 2 }, 18, SoundEvents.field_187725_r, 0.0f);
        elementiumToolMaterial = EnumHelper.addToolMaterial("B_ELEMENTIUM", 3, 720, 6.2f, 2.0f, 20);
        terrasteelArmorMaterial = EnumHelper.addArmorMaterial("TERRASTEEL", "terrasteel", 34, new int[] { 3, 6, 8, 3 }, 26, SoundEvents.field_187716_o, 3.0f);
        terrasteelToolMaterial = EnumHelper.addToolMaterial("TERRASTEEL", 4, 2300, 9.0f, 3.0f, 26);
        manaweaveArmorMaterial = EnumHelper.addArmorMaterial("MANAWEAVE", "manaweave", 5, new int[] { 1, 2, 2, 1 }, 18, SoundEvents.field_187728_s, 0.0f);
        rarityRelic = EnumHelper.addRarity("RELIC", TextFormatting.GOLD, "Relic");
        fallbackBrew = new Brew("fallback", "botania.brew.fallback", 0, 0, new PotionEffect[0]);
        registerSubTile("", DummySubTile.class);
        basicKnowledge = registerKnowledgeType("minecraft", TextFormatting.RESET, true);
        elvenKnowledge = registerKnowledgeType("alfheim", TextFormatting.DARK_GREEN, false);
        relicKnowledge = registerKnowledgeType("relic", TextFormatting.DARK_PURPLE, false);
        addOreWeight("oreAluminum", 3940);
        addOreWeight("oreAmber", 2075);
        addOreWeight("oreApatite", 1595);
        addOreWeight("oreBlueTopaz", 3195);
        addOreWeight("oreCertusQuartz", 3975);
        addOreWeight("oreChimerite", 3970);
        addOreWeight("oreCinnabar", 2585);
        addOreWeight("oreCoal", 46525);
        addOreWeight("oreCopper", 8325);
        addOreWeight("oreDark", 1350);
        addOreWeight("oreDarkIron", 1700);
        addOreWeight("oreFzDarkIron", 1700);
        addOreWeight("oreDiamond", 1265);
        addOreWeight("oreEmerald", 780);
        addOreWeight("oreGalena", 1000);
        addOreWeight("oreGold", 2970);
        addOreWeight("oreInfusedAir", 925);
        addOreWeight("oreInfusedEarth", 925);
        addOreWeight("oreInfusedEntropy", 925);
        addOreWeight("oreInfusedFire", 925);
        addOreWeight("oreInfusedOrder", 925);
        addOreWeight("oreInfusedWater", 925);
        addOreWeight("oreIron", 20665);
        addOreWeight("oreLapis", 1285);
        addOreWeight("oreLead", 7985);
        addOreWeight("oreMCropsEssence", 3085);
        addOreWeight("oreMithril", 8);
        addOreWeight("oreNickel", 2275);
        addOreWeight("oreOlivine", 1100);
        addOreWeight("orePlatinum", 365);
        addOreWeight("oreRedstone", 6885);
        addOreWeight("oreRuby", 1100);
        addOreWeight("oreSapphire", 1100);
        addOreWeight("oreSilver", 6300);
        addOreWeight("oreSulfur", 1105);
        addOreWeight("oreTin", 9450);
        addOreWeight("oreUranium", 1337);
        addOreWeight("oreVinteum", 5925);
        addOreWeight("oreYellorite", 3520);
        addOreWeight("oreZinc", 6485);
        addOreWeight("oreMythril", 6485);
        addOreWeight("oreAdamantium", 2275);
        addOreWeight("oreTungsten", 3520);
        addOreWeight("oreOsmium", 6915);
        addOreWeight("oreQuartzBlack", 5535);
        addOreWeightNether("oreQuartz", 19600);
        addOreWeightNether("oreCobalt", 500);
        addOreWeightNether("oreArdite", 500);
        addOreWeightNether("oreFirestone", 5);
        addOreWeightNether("oreNetherCoal", 17000);
        addOreWeightNether("oreNetherCopper", 4700);
        addOreWeightNether("oreNetherDiamond", 175);
        addOreWeightNether("oreNetherEssence", 2460);
        addOreWeightNether("oreNetherGold", 3635);
        addOreWeightNether("oreNetherIron", 5790);
        addOreWeightNether("oreNetherLapis", 3250);
        addOreWeightNether("oreNetherLead", 2790);
        addOreWeightNether("oreNetherNickel", 1790);
        addOreWeightNether("oreNetherPlatinum", 170);
        addOreWeightNether("oreNetherRedstone", 5600);
        addOreWeightNether("oreNetherSilver", 1550);
        addOreWeightNether("oreNetherSteel", 1690);
        addOreWeightNether("oreNetherTin", 3750);
        addOreWeightNether("oreFyrite", 1000);
        addOreWeightNether("oreAshstone", 1000);
        addOreWeightNether("oreDragonstone", 175);
        addOreWeightNether("oreArgonite", 1000);
        addOreWeightNether("oreOnyx", 500);
        addOreWeightNether("oreHaditeCoal", 500);
        registerModWiki("minecraft", new SimpleWikiProvider("Minecraft Wiki", "https://minecraft.gamepedia.com/%s"));
        final IWikiProvider technicWiki = new SimpleWikiProvider("Technic Wiki", "http://wiki.technicpack.net/%s");
        final IWikiProvider mekanismWiki = new SimpleWikiProvider("Mekanism Wiki", "http://wiki.aidancbrady.com/wiki/%s");
        registerModWiki("mekanism", mekanismWiki);
        registerModWiki("mekanismgenerators", mekanismWiki);
        registerModWiki("mekanismtools", mekanismWiki);
        registerModWiki("enderio", new SimpleWikiProvider("EnderIO Wiki", "http://wiki.enderio.com/%s"));
        registerModWiki("tropicraft", new SimpleWikiProvider("Tropicraft Wiki", "http://wiki.tropicraft.net/wiki/%s"));
        registerModWiki("randomthings", new SimpleWikiProvider("Random Things Wiki", "https://lumien.net/rtwiki/blocks/%s/", "-", true));
        registerModWiki("appliedenergistics2", new SimpleWikiProvider("AE2 Wiki", "http://ae-mod.info/%s"));
        registerModWiki("bigreactors", technicWiki);
        registerPaintableBlock((Block)Blocks.field_150399_cn, (PropertyEnum<EnumDyeColor>)BlockStainedGlass.field_176547_a);
        registerPaintableBlock((Block)Blocks.field_150397_co, (PropertyEnum<EnumDyeColor>)BlockStainedGlassPane.field_176245_a);
        registerPaintableBlock(Blocks.field_150406_ce, (PropertyEnum<EnumDyeColor>)BlockColored.field_176581_a);
        registerPaintableBlock(Blocks.field_150325_L, (PropertyEnum<EnumDyeColor>)BlockColored.field_176581_a);
        registerPaintableBlock(Blocks.field_150404_cg, (PropertyEnum<EnumDyeColor>)BlockCarpet.field_176330_a);
        registerDisposableBlock("dirt");
        registerDisposableBlock("sand");
        registerDisposableBlock("gravel");
        registerDisposableBlock("cobblestone");
        registerDisposableBlock("netherrack");
        registerSemiDisposableBlock("stoneAndesite");
        registerSemiDisposableBlock("stoneBasalt");
        registerSemiDisposableBlock("stoneDiorite");
        registerSemiDisposableBlock("stoneGranite");
        blacklistBlockFromGaiaGuardian((Block)Blocks.field_150461_bJ);
        BotaniaAPI.internalHandler = new DummyMethodHandler();
    }
}
