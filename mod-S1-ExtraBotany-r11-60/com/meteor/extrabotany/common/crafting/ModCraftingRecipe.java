// 
// Decompiled by Procyon v0.6.0
// 

package com.meteor.extrabotany.common.crafting;

import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.registries.IForgeRegistry;
import com.meteor.extrabotany.common.crafting.recipe.EmptyBoundRecipe;
import com.meteor.extrabotany.common.crafting.recipe.brew.SplashGrenadeRecipe;
import com.meteor.extrabotany.common.crafting.recipe.brew.InfiniteWineRemakeRecipe;
import com.meteor.extrabotany.common.crafting.recipe.brew.InfiniteWineRecipe;
import com.meteor.extrabotany.common.crafting.recipe.brew.PotionLensRecipe;
import com.meteor.extrabotany.common.crafting.recipe.brew.CocktailRecipe;
import com.meteor.extrabotany.common.core.config.ConfigHandler;
import net.minecraftforge.registries.IForgeRegistryEntry;
import com.meteor.extrabotany.common.crafting.recipe.brew.HelmRevealingRecipe;
import com.meteor.extrabotany.ExtraBotany;
import net.minecraftforge.event.RegistryEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraft.util.ResourceLocation;
import net.minecraft.block.Block;
import vazkii.botania.common.item.block.ItemBlockSpecialFlower;
import vazkii.botania.common.lib.LibOreDict;
import vazkii.botania.common.block.ModFluffBlocks;
import net.minecraft.init.Blocks;
import net.minecraftforge.oredict.ShapelessOreRecipe;
import com.meteor.extrabotany.common.item.ModItems;
import net.minecraftforge.oredict.ShapedOreRecipe;
import net.minecraft.init.Items;
import net.minecraft.item.ItemStack;
import com.meteor.extrabotany.common.block.ModBlocks;
import net.minecraft.item.crafting.IRecipe;

public class ModCraftingRecipe
{
    public static IRecipe PEDESTAL;
    public static IRecipe TERRASTEEL_HAMMER;
    public static IRecipe MANASTEEL_HAMMER;
    public static IRecipe ELEMENTIUM_HAMMER;
    public static IRecipe MANAREADER;
    public static IRecipe BINDER;
    public static IRecipe KINGGARDEN;
    public static IRecipe KINGGARDEN2;
    public static IRecipe MANABARREL;
    public static IRecipe FAILNAUGHT;
    public static IRecipe CAMERA;
    public static IRecipe NATUREORB;
    public static IRecipe RELICSHIELD;
    public static IRecipe MASTERMANARING;
    public static IRecipe SHIELDMANASTEEL;
    public static IRecipe SHIELDTERRASTEEL;
    public static IRecipe SHIELDELEMENTIUM;
    public static IRecipe HEROMEDAL;
    public static IRecipe COCOONDESIRE;
    public static IRecipe MANAGENERATOR;
    public static IRecipe MANALIQUEFACTION;
    public static IRecipe EMPTYBOTTLE;
    public static IRecipe FLYINGBOATMANASTEEL;
    public static IRecipe FLYINGBOATELEMENTIUM;
    public static IRecipe FLYINGBOATTERRASTEEL;
    public static IRecipe CMHELM;
    public static IRecipe CMCHEST;
    public static IRecipe CMLEGS;
    public static IRecipe CMBOOTS;
    public static IRecipe COSMHELM;
    public static IRecipe COSMCHEST;
    public static IRecipe COSMLEGS;
    public static IRecipe COSMBOOTS;
    public static IRecipe SWHELM;
    public static IRecipe SWCHEST;
    public static IRecipe SWLEGS;
    public static IRecipe SWBOOTS;
    public static IRecipe GSHELM;
    public static IRecipe GSCHEST;
    public static IRecipe GSLEGS;
    public static IRecipe GSBOOTS;
    public static IRecipe SKATANA;
    public static IRecipe ELFJAR;
    public static IRecipe EXCALIBER;
    public static IRecipe SUPERCROWN;
    public static IRecipe PUREDAISYPENDANT;
    public static IRecipe REDSCARF;
    public static IRecipe SPEARSUBSPACE;
    public static IRecipe QUANTUMMANABUFFER;
    public static IRecipe ORICHALCOSBLOCK;
    public static IRecipe ORICHALCOS;
    public static IRecipe COREGOD;
    public static IRecipe CANDYA;
    public static IRecipe CANDYB;
    public static IRecipe CANDYC;
    public static IRecipe MINIHANDBAG;
    public static IRecipe COREGODRESET;
    public static IRecipe COREGODA;
    public static IRecipe JUDAHOATH;
    public static IRecipe JUDAHOATHKIRA;
    public static IRecipe GODWEAVE;
    public static IRecipe WALKINGCANE;
    public static IRecipe PARKOUR;
    public static IRecipe TICKET;
    public static IRecipe REWARDBAG943;
    public static IRecipe FOXEAR;
    public static IRecipe LENSPUSH;
    public static IRecipe LENSSMELT;
    public static IRecipe LENSMANA;
    public static IRecipe LENSPOTION;
    public static IRecipe LENSCLOUD;
    public static IRecipe LENSTRACK;
    public static IRecipe BOTTLEDFLAME;
    public static IRecipe BOTTLEDSTAR;
    public static IRecipe BOTTLEDPIXIE;
    public static IRecipe DIMENSIONCATALYST;
    public static IRecipe BLOCKSHADOWIUM;
    public static IRecipe SHADOWIUM;
    public static IRecipe BLOCKPHOTONIUM;
    public static IRecipe PHOTONIUM;
    public static IRecipe MASK;
    public static IRecipe PYLON;
    public static IRecipe GOGGLE1;
    public static IRecipe GOGGLE2;
    public static IRecipe GOGGLE3;
    public static IRecipe GOGGLE4;
    public static IRecipe BLACKGLASSES;
    public static IRecipe QUESTIONMARK;
    public static IRecipe VOIDCALLER;
    public static IRecipe JINGWEIFEATHER;
    public static IRecipe MANADRIVERRING;
    public static IRecipe MAGICFINGER;
    public static IRecipe CHARGEPAD;
    public static IRecipe COREGODSTEAMPUNK;
    public static IRecipe COREGODJIM;
    public static IRecipe SAKURAOATH;
    public static IRecipe TRIBLOODSTONE;
    
    public static void init() {
        (ModCraftingRecipe.PEDESTAL = (IRecipe)new ShapedOreRecipe(getResource("recipe_pedestal"), new ItemStack(ModBlocks.pedestal, 1), new Object[] { "X#X", " X ", "XXX", '#', new ItemStack(Items.field_151074_bl), 'X', "livingrock" })).setRegistryName(getResource("recipe_pedestal"));
        (ModCraftingRecipe.TERRASTEEL_HAMMER = (IRecipe)new ShapedOreRecipe(getResource("recipe_terrasteelhammer"), new ItemStack(ModItems.hammerterrasteel, 1), new Object[] { "XXX", "XXX", " Y ", 'X', "ingotTerrasteel", 'Y', "livingwoodTwig" })).setRegistryName(getResource("recipe_terrasteelhammer"));
        (ModCraftingRecipe.ELEMENTIUM_HAMMER = (IRecipe)new ShapedOreRecipe(getResource("recipe_elementiumhammer"), new ItemStack(ModItems.hammerelementium, 1), new Object[] { "XXX", "XXX", " Y ", 'X', "ingotElvenElementium", 'Y', "livingwoodTwig" })).setRegistryName(getResource("recipe_elementiumhammer"));
        (ModCraftingRecipe.MANASTEEL_HAMMER = (IRecipe)new ShapedOreRecipe(getResource("recipe_manasteelhammer"), new ItemStack(ModItems.hammermanasteel, 1), new Object[] { "XXX", "XXX", " Y ", 'X', "ingotManasteel", 'Y', "livingwoodTwig" })).setRegistryName(getResource("recipe_manasteelhammer"));
        (ModCraftingRecipe.MANAREADER = (IRecipe)new ShapedOreRecipe(getResource("recipe_manareader"), new ItemStack(ModItems.manaReader, 1), new Object[] { " XY", " ZX", "Z  ", 'X', "powderMana", 'Y', "manaDiamond", 'Z', "livingwoodTwig" })).setRegistryName(getResource("recipe_manareader"));
        (ModCraftingRecipe.BINDER = (IRecipe)new ShapedOreRecipe(getResource("recipe_binder"), new ItemStack(ModItems.binder, 1), new Object[] { " XY", " ZX", "Z  ", 'X', "powderMana", 'Y', "elvenDragonstone", 'Z', "livingwoodTwig" })).setRegistryName(getResource("recipe_binder"));
        (ModCraftingRecipe.KINGGARDEN = (IRecipe)new ShapelessOreRecipe(getResource("recipe_kinggarden"), new ItemStack(ModItems.kinggarden, 1), new Object[] { new ItemStack(ModItems.kinggarden) })).setRegistryName(getResource("recipe_kinggarden"));
        (ModCraftingRecipe.KINGGARDEN2 = (IRecipe)new ShapedOreRecipe(getResource("recipe_kinggarden2"), new ItemStack(ModItems.kinggarden, 1), new Object[] { "XYX", "XZX", "XAX", 'X', new ItemStack(ModItems.material), 'Y', "ingotTerrasteel", 'Z', Blocks.field_150486_ae, 'A', Blocks.field_150325_L })).setRegistryName(getResource("recipe_kinggarden2"));
        (ModCraftingRecipe.MANABARREL = (IRecipe)new ShapedOreRecipe(getResource("recipe_manabarrel"), new ItemStack(ModBlocks.batterybox), new Object[] { "XYX", "XZX", "XYX", 'X', new ItemStack(vazkii.botania.common.block.ModBlocks.pool, 1, 3), 'Y', new ItemStack(vazkii.botania.common.item.ModItems.lens), 'Z', "gaiaIngot" })).setRegistryName(getResource("recipe_manabarrel"));
        (ModCraftingRecipe.FAILNAUGHT = (IRecipe)new ShapedOreRecipe(getResource("recipe_failnaught"), new ItemStack(ModItems.failnaught), new Object[] { " #X", "#AX", " #X", '#', "ingotTerrasteel", 'X', "manaString", 'A', "ingotOrichalcos" })).setRegistryName(getResource("recipe_failnaught"));
        (ModCraftingRecipe.CAMERA = (IRecipe)new ShapedOreRecipe(getResource("recipe_camera"), new ItemStack(ModItems.camera), new Object[] { "###", "#A#", "XXX", '#', new ItemStack(ModFluffBlocks.darkQuartz), 'X', "ingotTerrasteel", 'A', new ItemStack(ModItems.material, 1, 3) })).setRegistryName(getResource("recipe_camera"));
        (ModCraftingRecipe.NATUREORB = (IRecipe)new ShapedOreRecipe(getResource("recipe_natureorb"), new ItemStack(ModItems.orb), new Object[] { "#B#", "BAB", "#B#", '#', "ingotTerrasteel", 'B', "elvenDragonstone", 'A', "manaPearl" })).setRegistryName(getResource("recipe_natureorb"));
        (ModCraftingRecipe.SHIELDMANASTEEL = (IRecipe)new ShapedOreRecipe(getResource("recipe_manasteelshield"), new ItemStack(ModItems.manasteelshield), new Object[] { "A A", "ABA", "A A", 'B', new ItemStack(Items.field_185159_cQ), 'A', "ingotManasteel" })).setRegistryName(getResource("recipe_manasteelshield"));
        (ModCraftingRecipe.SHIELDTERRASTEEL = (IRecipe)new ShapedOreRecipe(getResource("recipe_terrasteelshield"), new ItemStack(ModItems.terrasteelshield), new Object[] { "A A", "ABA", "A A", 'B', new ItemStack(Items.field_185159_cQ), 'A', "ingotTerrasteel" })).setRegistryName(getResource("recipe_terrasteelshield"));
        (ModCraftingRecipe.SHIELDELEMENTIUM = (IRecipe)new ShapedOreRecipe(getResource("recipe_elementiumshield"), new ItemStack(ModItems.elementiumshield), new Object[] { "A A", "ABA", "A A", 'B', new ItemStack(Items.field_185159_cQ), 'A', "ingotElvenElementium" })).setRegistryName(getResource("recipe_elementiumshield"));
        (ModCraftingRecipe.RELICSHIELD = (IRecipe)new ShapedOreRecipe(getResource("recipe_relicshield"), new ItemStack(ModItems.relicshield), new Object[] { "ACA", "ABA", "ABA", 'B', new ItemStack(Items.field_185159_cQ), 'A', "ingotTerrasteel", 'C', "ingotOrichalcos" })).setRegistryName(getResource("recipe_relicshield"));
        (ModCraftingRecipe.COCOONDESIRE = (IRecipe)new ShapedOreRecipe(getResource("recipe_cocoondesire"), new ItemStack(ModBlocks.cocoondesire), new Object[] { "ABA", "BCB", "ABA", 'B', new ItemStack(ModItems.material, 1, 2), 'A', "ingotTerrasteel", 'C', new ItemStack(ModItems.material, 1, 3) })).setRegistryName(getResource("recipe_cocoondesire"));
        (ModCraftingRecipe.MANAGENERATOR = (IRecipe)new ShapedOreRecipe(getResource("recipe_managenerator"), new ItemStack(ModBlocks.managenerator), new Object[] { "ABA", "BCB", "ABA", 'B', new ItemStack(Blocks.field_150368_y), 'A', "livingrock", 'C', new ItemStack(ModItems.material, 1, 3) })).setRegistryName(getResource("recipe_managenerator"));
        (ModCraftingRecipe.MASTERMANARING = (IRecipe)new ShapedOreRecipe(getResource("recipe_mastermanaring"), new ItemStack(ModItems.mastermanaring), new Object[] { "ACA", "BDB", "ABA", 'B', new ItemStack(vazkii.botania.common.item.ModItems.manaTablet), 'A', "ingotTerrasteel", 'C', new ItemStack(ModItems.material, 1, 3), 'D', new ItemStack(vazkii.botania.common.item.ModItems.manaRingGreater) })).setRegistryName(getResource("recipe_mastermanaring"));
        (ModCraftingRecipe.HEROMEDAL = (IRecipe)new ShapelessOreRecipe(getResource("recipe_heromedal"), new ItemStack(ModItems.rewardbag, 8, 2), new Object[] { new ItemStack(ModItems.material, 1, 3) })).setRegistryName(getResource("recipe_heromedal"));
        (ModCraftingRecipe.CMHELM = (IRecipe)new ShapedOreRecipe(getResource("recipe_cmhelm"), new ItemStack(ModItems.cmhelm), new Object[] { "AAA", "BCB", 'A', "gaiaIngot", 'B', "goldweave", 'C', new ItemStack(vazkii.botania.common.item.ModItems.terrasteelHelm) })).setRegistryName(getResource("recipe_cmhelm"));
        (ModCraftingRecipe.CMCHEST = (IRecipe)new ShapedOreRecipe(getResource("recipe_cmchest"), new ItemStack(ModItems.cmchest), new Object[] { "B B", "BCB", "AAA", 'A', "gaiaIngot", 'B', "goldweave", 'C', new ItemStack(vazkii.botania.common.item.ModItems.terrasteelChest) })).setRegistryName(getResource("recipe_cmchest"));
        (ModCraftingRecipe.CMLEGS = (IRecipe)new ShapedOreRecipe(getResource("recipe_cmlegs"), new ItemStack(ModItems.cmleg), new Object[] { "AAA", "BCB", "B B", 'A', "gaiaIngot", 'B', "goldweave", 'C', new ItemStack(vazkii.botania.common.item.ModItems.terrasteelLegs) })).setRegistryName(getResource("recipe_cmlegs"));
        (ModCraftingRecipe.CMBOOTS = (IRecipe)new ShapedOreRecipe(getResource("recipe_cmboots"), new ItemStack(ModItems.cmboot), new Object[] { "BCB", "AAA", 'A', "gaiaIngot", 'B', "goldweave", 'C', new ItemStack(vazkii.botania.common.item.ModItems.terrasteelBoots) })).setRegistryName(getResource("recipe_cmboots"));
        (ModCraftingRecipe.COSMHELM = (IRecipe)new ShapedOreRecipe(getResource("recipe_cosmhelm"), new ItemStack(ModItems.cosmhelm), new Object[] { "AAA", "ACA", "AAA", 'A', "clothManaweave", 'C', new ItemStack(vazkii.botania.common.item.ModItems.manasteelHelm) })).setRegistryName(getResource("recipe_cosmhelm"));
        (ModCraftingRecipe.COSMCHEST = (IRecipe)new ShapedOreRecipe(getResource("recipe_cosmchest"), new ItemStack(ModItems.cosmchest), new Object[] { "AAA", "ACA", "AAA", 'A', "clothManaweave", 'C', new ItemStack(vazkii.botania.common.item.ModItems.manasteelChest) })).setRegistryName(getResource("recipe_cosmchest"));
        (ModCraftingRecipe.COSMLEGS = (IRecipe)new ShapedOreRecipe(getResource("recipe_cosmlegs"), new ItemStack(ModItems.cosmleg), new Object[] { "AAA", "ACA", "AAA", 'A', "clothManaweave", 'C', new ItemStack(vazkii.botania.common.item.ModItems.manasteelLegs) })).setRegistryName(getResource("recipe_cosmlegs"));
        (ModCraftingRecipe.COSMBOOTS = (IRecipe)new ShapedOreRecipe(getResource("recipe_cosmboots"), new ItemStack(ModItems.cosmboot), new Object[] { "AAA", "ACA", "AAA", 'A', "clothManaweave", 'C', new ItemStack(vazkii.botania.common.item.ModItems.manasteelBoots) })).setRegistryName(getResource("recipe_cosmboots"));
        (ModCraftingRecipe.EMPTYBOTTLE = (IRecipe)new ShapedOreRecipe(getResource("recipe_emptybottle"), new ItemStack(ModItems.material, 3, 4), new Object[] { "A A", "A A", " A ", 'A', new ItemStack(vazkii.botania.common.block.ModBlocks.manaGlass) })).setRegistryName(getResource("recipe_emptybottle"));
        (ModCraftingRecipe.MANALIQUEFACTION = (IRecipe)new ShapedOreRecipe(getResource("recipe_manaliquefaction"), new ItemStack(ModBlocks.manaliquefying), new Object[] { "ABA", "BCB", "ABA", 'B', new ItemStack(Blocks.field_150368_y), 'A', "livingrock", 'C', new ItemStack(vazkii.botania.common.block.ModBlocks.pool) })).setRegistryName(getResource("recipe_manaliquefaction"));
        (ModCraftingRecipe.FLYINGBOATMANASTEEL = (IRecipe)new ShapedOreRecipe(getResource("recipe_flyingboatmanasteel"), new ItemStack(ModItems.flyingboat), new Object[] { "C C", "ABA", "AAA", 'A', "ingotManasteel", 'B', new ItemStack(vazkii.botania.common.item.ModItems.manaTablet), 'C', new ItemStack(Items.field_185157_bK) })).setRegistryName(getResource("recipe_flyingboatmanasteel"));
        (ModCraftingRecipe.FLYINGBOATELEMENTIUM = (IRecipe)new ShapedOreRecipe(getResource("recipe_flyingboatelementium"), new ItemStack(ModItems.flyingboat, 1, 1), new Object[] { "ABA", "AAA", 'A', "ingotElvenElementium", 'B', new ItemStack(ModItems.flyingboat) })).setRegistryName(getResource("recipe_flyingboatelementium"));
        (ModCraftingRecipe.FLYINGBOATTERRASTEEL = (IRecipe)new ShapedOreRecipe(getResource("recipe_flyingboatterrasteel"), new ItemStack(ModItems.flyingboat, 1, 2), new Object[] { "ABA", "AAA", 'A', "ingotTerrasteel", 'B', new ItemStack(ModItems.flyingboat, 1, 1) })).setRegistryName(getResource("recipe_flyingboatterrasteel"));
        (ModCraftingRecipe.SWHELM = (IRecipe)new ShapedOreRecipe(getResource("recipe_swhelm"), new ItemStack(ModItems.swhelm), new Object[] { "AAA", "A A", 'A', "ingotShadowium" })).setRegistryName(getResource("recipe_swhelm"));
        (ModCraftingRecipe.SWCHEST = (IRecipe)new ShapedOreRecipe(getResource("recipe_swchest"), new ItemStack(ModItems.swchest), new Object[] { "A A", "AAA", "AAA", 'A', "ingotShadowium" })).setRegistryName(getResource("recipe_swchest"));
        (ModCraftingRecipe.SWLEGS = (IRecipe)new ShapedOreRecipe(getResource("recipe_swlegs"), new ItemStack(ModItems.swleg), new Object[] { "AAA", "A A", "A A", 'A', "ingotShadowium" })).setRegistryName(getResource("recipe_swlegs"));
        (ModCraftingRecipe.SWBOOTS = (IRecipe)new ShapedOreRecipe(getResource("recipe_swboots"), new ItemStack(ModItems.swboot), new Object[] { "A A", "A A", 'A', "ingotShadowium" })).setRegistryName(getResource("recipe_swboots"));
        (ModCraftingRecipe.SKATANA = (IRecipe)new ShapedOreRecipe(getResource("recipe_shadowkatana"), new ItemStack(ModItems.shadowkatana), new Object[] { "A", "A", "B", 'A', "ingotShadowium", 'B', "livingwoodTwig" })).setRegistryName(getResource("recipe_shadowkatana"));
        (ModCraftingRecipe.ELFJAR = (IRecipe)new ShapedOreRecipe(getResource("recipe_elfjar"), new ItemStack(ModBlocks.elfjar), new Object[] { "A A", "A A", "AAA", 'A', "livingrock" })).setRegistryName(getResource("recipe_elfjar"));
        (ModCraftingRecipe.EXCALIBER = (IRecipe)new ShapedOreRecipe(getResource("recipe_excaliber"), new ItemStack(ModItems.excaliber), new Object[] { "A", "B", "C", 'B', new ItemStack(vazkii.botania.common.item.ModItems.terraSword), 'A', new ItemStack(ModItems.material, 1, 3), 'C', "dreamwoodTwig" })).setRegistryName(getResource("recipe_excaliber"));
        (ModCraftingRecipe.SUPERCROWN = (IRecipe)new ShapedOreRecipe(getResource("recipe_supercrown"), new ItemStack(ModItems.supercrown), new Object[] { "ABA", "ACA", "DED", 'B', new ItemStack(vazkii.botania.common.item.ModItems.cosmetic, 1, 8), 'A', "ingotGold", 'C', LibOreDict.RUNE[15], 'D', new ItemStack(vazkii.botania.common.item.ModItems.manaResource, 1, 5), 'E', new ItemStack(Items.field_151153_ao) })).setRegistryName(getResource("recipe_supercrown"));
        (ModCraftingRecipe.PUREDAISYPENDANT = (IRecipe)new ShapedOreRecipe(getResource("recipe_puredaisypendant"), new ItemStack(ModItems.puredaisypendant), new Object[] { "ABA", " A ", 'B', "nuggetElvenElementium", 'A', ItemBlockSpecialFlower.ofType("puredaisy") })).setRegistryName(getResource("recipe_puredaisypendant"));
        (ModCraftingRecipe.REDSCARF = (IRecipe)new ShapedOreRecipe(getResource("recipe_redscarf"), new ItemStack(ModItems.redscarf), new Object[] { "AAA", "ABA", "AAA", 'B', new ItemStack(ModItems.material), 'A', LibOreDict.PETAL[14] })).setRegistryName(getResource("recipe_redscarf"));
        (ModCraftingRecipe.SPEARSUBSPACE = (IRecipe)new ShapedOreRecipe(getResource("recipe_spearsubspace"), new ItemStack(ModItems.spearsubspace), new Object[] { "  A", " B ", "A  ", 'B', new ItemStack(ModItems.shadowkatana), 'A', "ingotOrichalcos" })).setRegistryName(getResource("recipe_spearsubspace"));
        (ModCraftingRecipe.QUANTUMMANABUFFER = (IRecipe)new ShapedOreRecipe(getResource("recipe_quantummanabuffer"), new ItemStack(ModBlocks.quantummanabuffer), new Object[] { "AAA", "ABA", "AAA", 'B', "ingotOrichalcos", 'A', new ItemStack(ModBlocks.batterybox) })).setRegistryName(getResource("recipe_quantummanabuffer"));
        (ModCraftingRecipe.ORICHALCOSBLOCK = (IRecipe)new ShapedOreRecipe(getResource("recipe_orichalcosblock"), new ItemStack(ModBlocks.orichalcosblock), new Object[] { "AAA", "AAA", "AAA", 'A', "ingotOrichalcos" })).setRegistryName(getResource("recipe_orichalcosblock"));
        (ModCraftingRecipe.ORICHALCOS = (IRecipe)new ShapelessOreRecipe(getResource("recipe_orichalcos"), new ItemStack(ModItems.material, 9, 1), new Object[] { new ItemStack(ModBlocks.orichalcosblock) })).setRegistryName(getResource("recipe_orichalcos"));
        (ModCraftingRecipe.COREGOD = (IRecipe)new ShapedOreRecipe(getResource("recipe_coregod"), new ItemStack(ModItems.godcore), new Object[] { "ABA", "ACA", "AAA", 'A', LibOreDict.QUARTZ[6], 'B', "ingotOrichalcos", 'C', new ItemStack(vazkii.botania.common.item.ModItems.flightTiara) })).setRegistryName(getResource("recipe_coregod"));
        (ModCraftingRecipe.CANDYA = (IRecipe)new ShapelessOreRecipe(getResource("recipe_candya"), new ItemStack(ModItems.candy, 3, 0), new Object[] { new ItemStack(Items.field_151121_aF), new ItemStack(Items.field_151102_aT), new ItemStack(Items.field_151102_aT), new ItemStack(Items.field_151102_aT), new ItemStack(Blocks.field_150423_aK), new ItemStack(Items.field_151114_aO) })).setRegistryName(getResource("recipe_candya"));
        (ModCraftingRecipe.CANDYB = (IRecipe)new ShapelessOreRecipe(getResource("recipe_candyb"), new ItemStack(ModItems.candy, 3, 1), new Object[] { new ItemStack(Items.field_151121_aF), new ItemStack(Items.field_151102_aT), new ItemStack(Items.field_151102_aT), new ItemStack(Items.field_151102_aT), new ItemStack(Blocks.field_150423_aK), new ItemStack(Items.field_151100_aR, 1, 2) })).setRegistryName(getResource("recipe_candyb"));
        (ModCraftingRecipe.CANDYC = (IRecipe)new ShapelessOreRecipe(getResource("recipe_candyc"), new ItemStack(ModItems.candy, 3, 2), new Object[] { new ItemStack(Items.field_151121_aF), new ItemStack(Items.field_151102_aT), new ItemStack(Items.field_151102_aT), new ItemStack(Items.field_151102_aT), new ItemStack(Blocks.field_150423_aK), new ItemStack(Items.field_151137_ax) })).setRegistryName(getResource("recipe_candyc"));
        (ModCraftingRecipe.MINIHANDBAG = (IRecipe)new ShapedOreRecipe(getResource("recipe_minihandbag"), new ItemStack(ModItems.masterhandbag), new Object[] { "ABA", "ACA", "AAA", 'B', new ItemStack(ModItems.material), 'A', "leather", 'C', new ItemStack((Block)Blocks.field_150486_ae) })).setRegistryName(getResource("recipe_minihandbag"));
        (ModCraftingRecipe.COREGODRESET = (IRecipe)new ShapelessOreRecipe(getResource("recipe_coregodreset"), new ItemStack(ModItems.godcore), new Object[] { "coreGod" })).setRegistryName(getResource("recipe_coregodreset"));
        (ModCraftingRecipe.COREGODA = (IRecipe)new ShapelessOreRecipe(getResource("recipe_coregoda"), new ItemStack(ModItems.godcore, 1, 1), new Object[] { "coreGod", new ItemStack(ModItems.candybag) })).setRegistryName(getResource("recipe_coregoda"));
        (ModCraftingRecipe.JUDAHOATH = (IRecipe)new ShapedOreRecipe(getResource("recipe_judahoath"), new ItemStack(ModItems.judahoath), new Object[] { "ABA", "ACA", "AAA", 'B', "ingotOrichalcos", 'A', new ItemStack(vazkii.botania.common.item.ModItems.manaResource, 1, 14), 'C', new ItemStack(ModItems.spiritFuel) })).setRegistryName(getResource("recipe_judahoath"));
        (ModCraftingRecipe.JUDAHOATHKIRA = (IRecipe)new ShapelessOreRecipe(getResource("recipe_judahoathkira"), new ItemStack(ModItems.judahoath, 1, 1), new Object[] { new ItemStack(ModItems.judahoath), new ItemStack(ModItems.manadrink) })).setRegistryName(getResource("recipe_judahoathkira"));
        (ModCraftingRecipe.SAKURAOATH = (IRecipe)new ShapelessOreRecipe(getResource("recipe_judahoathsakura"), new ItemStack(ModItems.judahoath, 1, 2), new Object[] { new ItemStack(ModItems.judahoath), new ItemStack(ModItems.material, 1, 10) })).setRegistryName(getResource("recipe_judahoathsakura"));
        (ModCraftingRecipe.TRIBLOODSTONE = (IRecipe)new ShapedOreRecipe(getResource("recipe_tribloodstone"), new ItemStack(ModItems.material, 1, 10), new Object[] { " A ", " B ", "A A", 'B', new ItemStack(vazkii.botania.common.block.ModBlocks.storage, 1, 4), 'A', "elvenDragonstone" })).setRegistryName(getResource("recipe_tribloodstone"));
        (ModCraftingRecipe.GODWEAVE = (IRecipe)new ShapedOreRecipe(getResource("recipe_godweave"), new ItemStack(ModItems.material, 4, 7), new Object[] { "ABA", "BCB", "ABA", 'B', "clothManaweave", 'A', "eternalLifeEssence", 'C', "ingotGold" })).setRegistryName(getResource("recipe_godweave"));
        (ModCraftingRecipe.WALKINGCANE = (IRecipe)new ShapedOreRecipe(getResource("recipe_walkingcane"), new ItemStack(ModItems.walkingcane), new Object[] { " AB", " CA", "C  ", 'B', "ingotGold", 'A', "livingrock", 'C', "livingwoodTwig" })).setRegistryName(getResource("recipe_walkingcane"));
        (ModCraftingRecipe.PARKOUR = (IRecipe)new ShapelessOreRecipe(getResource("recipe_parkour"), new ItemStack(ModItems.parkour), new Object[] { new ItemStack(ModItems.walljumping), new ItemStack(ModItems.wallrunning) })).setRegistryName(getResource("recipe_parkour"));
        (ModCraftingRecipe.GSHELM = (IRecipe)new ShapedOreRecipe(getResource("recipe_gshelm"), new ItemStack(ModItems.gshelm), new Object[] { "AAA", "A A", 'A', "ingotPhotonium" })).setRegistryName(getResource("recipe_gshelm"));
        (ModCraftingRecipe.GSCHEST = (IRecipe)new ShapedOreRecipe(getResource("recipe_gschest"), new ItemStack(ModItems.gschest), new Object[] { "A A", "AAA", "AAA", 'A', "ingotPhotonium" })).setRegistryName(getResource("recipe_gschest"));
        (ModCraftingRecipe.GSLEGS = (IRecipe)new ShapedOreRecipe(getResource("recipe_gslegs"), new ItemStack(ModItems.gsleg), new Object[] { "AAA", "A A", "A A", 'A', "ingotPhotonium" })).setRegistryName(getResource("recipe_gslegs"));
        (ModCraftingRecipe.GSBOOTS = (IRecipe)new ShapedOreRecipe(getResource("recipe_gsboots"), new ItemStack(ModItems.gsboot), new Object[] { "A A", "A A", 'A', "ingotPhotonium" })).setRegistryName(getResource("recipe_gsboots"));
        (ModCraftingRecipe.TICKET = (IRecipe)new ShapedOreRecipe(getResource("recipe_ticket"), new ItemStack(ModItems.material, 1, 6), new Object[] { "DBD", "ACA", "DBD", 'A', "ingotPhotonium", 'B', "ingotShadowium", 'C', "gaiaIngot", 'D', "eternalLifeEssence" })).setRegistryName(getResource("recipe_ticket"));
        (ModCraftingRecipe.REWARDBAG943 = (IRecipe)new ShapelessOreRecipe(getResource("recipe_rewardbag943"), new ItemStack(ModItems.rewardbag943, 3), new Object[] { new ItemStack(vazkii.botania.common.item.ModItems.dice) })).setRegistryName(getResource("recipe_rewardbag943"));
        (ModCraftingRecipe.FOXEAR = (IRecipe)new ShapedOreRecipe(getResource("recipe_foxear"), new ItemStack(ModItems.foxear), new Object[] { "AAA", "ABA", "AAA", 'B', new ItemStack(ModItems.material), 'A', LibOreDict.PETAL[6] })).setRegistryName(getResource("recipe_foxear"));
        (ModCraftingRecipe.LENSPUSH = (IRecipe)new ShapelessOreRecipe(getResource("recipe_lenspush"), new ItemStack(ModItems.lens), new Object[] { new ItemStack(vazkii.botania.common.item.ModItems.lens), LibOreDict.RUNE[2], "powderMana" })).setRegistryName(getResource("recipe_lenspush"));
        (ModCraftingRecipe.LENSSMELT = (IRecipe)new ShapelessOreRecipe(getResource("recipe_lenssmelt"), new ItemStack(ModItems.lens, 1, 1), new Object[] { new ItemStack(vazkii.botania.common.item.ModItems.lens), LibOreDict.RUNE[1], "powderMana" })).setRegistryName(getResource("recipe_lenssmelt"));
        (ModCraftingRecipe.LENSMANA = (IRecipe)new ShapelessOreRecipe(getResource("recipe_lensmana"), new ItemStack(ModItems.lens, 1, 2), new Object[] { new ItemStack(vazkii.botania.common.item.ModItems.lens), LibOreDict.RUNE[8], "powderMana" })).setRegistryName(getResource("recipe_lensmana"));
        (ModCraftingRecipe.LENSPOTION = (IRecipe)new ShapelessOreRecipe(getResource("recipe_lenspotion"), new ItemStack(ModItems.lens, 1, 3), new Object[] { new ItemStack(vazkii.botania.common.item.ModItems.lens), LibOreDict.RUNE[4], "powderMana", "elvenDragonstone", "bEnderAirBottle" })).setRegistryName(getResource("recipe_lenspotion"));
        (ModCraftingRecipe.LENSCLOUD = (IRecipe)new ShapelessOreRecipe(getResource("recipe_lenscloud"), new ItemStack(ModItems.lens, 1, 4), new Object[] { new ItemStack(vazkii.botania.common.item.ModItems.lens), LibOreDict.RUNE[6], "powderMana", "elvenDragonstone", "bEnderAirBottle" })).setRegistryName(getResource("recipe_lenscloud"));
        (ModCraftingRecipe.LENSTRACK = (IRecipe)new ShapelessOreRecipe(getResource("recipe_lenstrack"), new ItemStack(ModItems.lens, 1, 5), new Object[] { new ItemStack(vazkii.botania.common.item.ModItems.lens), LibOreDict.RUNE[11], "powderMana" })).setRegistryName(getResource("recipe_lenstrack"));
        (ModCraftingRecipe.BOTTLEDSTAR = (IRecipe)new ShapedOreRecipe(getResource("recipe_bottledstar"), new ItemStack(ModItems.bottledstar), new Object[] { "AAA", "CBC", "CCC", 'B', new ItemStack(ModItems.material), 'A', LibOreDict.PETAL[4], 'C', new ItemStack(vazkii.botania.common.block.ModBlocks.manaGlass) })).setRegistryName(getResource("recipe_bottledstar"));
        (ModCraftingRecipe.BOTTLEDFLAME = (IRecipe)new ShapedOreRecipe(getResource("recipe_bottledflame"), new ItemStack(ModItems.bottledflame), new Object[] { "AAA", "CBC", "CCC", 'B', new ItemStack(Blocks.field_150478_aa), 'A', LibOreDict.PETAL[14], 'C', new ItemStack(vazkii.botania.common.block.ModBlocks.manaGlass) })).setRegistryName(getResource("recipe_bottledflame"));
        (ModCraftingRecipe.BOTTLEDPIXIE = (IRecipe)new ShapedOreRecipe(getResource("recipe_bottledpixie"), new ItemStack(ModItems.bottledpixie), new Object[] { "AAA", "CBC", "CCC", 'B', "elvenPixieDust", 'A', LibOreDict.PETAL[5], 'C', new ItemStack(vazkii.botania.common.block.ModBlocks.manaGlass) })).setRegistryName(getResource("recipe_bottledpixie"));
        (ModCraftingRecipe.DIMENSIONCATALYST = (IRecipe)new ShapedOreRecipe(getResource("recipe_dimensioncatalyst"), new ItemStack(ModBlocks.dimensioncatalyst), new Object[] { "ABA", "CDC", "ACA", 'B', new ItemStack(Items.field_151061_bv), 'A', "livingrock", 'C', new ItemStack(ModItems.nightmareFuel), 'D', new ItemStack(vazkii.botania.common.block.ModBlocks.alchemyCatalyst) })).setRegistryName(getResource("recipe_dimensioncatalyst"));
        (ModCraftingRecipe.BLOCKSHADOWIUM = (IRecipe)new ShapedOreRecipe(getResource("recipe_shadowiumblock"), new ItemStack(ModBlocks.shadowium), new Object[] { "AAA", "AAA", "AAA", 'A', "ingotShadowium" })).setRegistryName(getResource("recipe_shadowiumblock"));
        (ModCraftingRecipe.SHADOWIUM = (IRecipe)new ShapelessOreRecipe(getResource("recipe_shadowium"), new ItemStack(ModItems.material, 9, 5), new Object[] { new ItemStack(ModBlocks.shadowium) })).setRegistryName(getResource("recipe_shadowium"));
        (ModCraftingRecipe.BLOCKPHOTONIUM = (IRecipe)new ShapedOreRecipe(getResource("recipe_photoniumblock"), new ItemStack(ModBlocks.photonium), new Object[] { "AAA", "AAA", "AAA", 'A', "ingotPhotonium" })).setRegistryName(getResource("recipe_photoniumblock"));
        (ModCraftingRecipe.PHOTONIUM = (IRecipe)new ShapelessOreRecipe(getResource("recipe_photonium"), new ItemStack(ModItems.material, 9, 8), new Object[] { new ItemStack(ModBlocks.photonium) })).setRegistryName(getResource("recipe_photonium"));
        (ModCraftingRecipe.MASK = (IRecipe)new ShapedOreRecipe(getResource("recipe_mask"), new ItemStack(ModItems.mask), new Object[] { "AAA", "ABA", "AAA", 'B', new ItemStack(ModItems.material), 'A', LibOreDict.PETAL[7] })).setRegistryName(getResource("recipe_mask"));
        (ModCraftingRecipe.PYLON = (IRecipe)new ShapedOreRecipe(getResource("recipe_pylon"), new ItemStack(ModItems.mask, 1, 1), new Object[] { "AAA", "ABA", "AAA", 'B', new ItemStack(ModItems.material), 'A', LibOreDict.PETAL[13] })).setRegistryName(getResource("recipe_pylon"));
        (ModCraftingRecipe.GOGGLE1 = (IRecipe)new ShapedOreRecipe(getResource("recipe_goggle1"), new ItemStack(ModItems.mask, 1, 2), new Object[] { "AAA", "ABA", "AAA", 'B', new ItemStack(ModItems.material), 'A', LibOreDict.PETAL[5] })).setRegistryName(getResource("recipe_goggle1"));
        (ModCraftingRecipe.GOGGLE2 = (IRecipe)new ShapedOreRecipe(getResource("recipe_goggle2"), new ItemStack(ModItems.mask, 1, 3), new Object[] { "AAA", "ABA", "AAA", 'B', new ItemStack(ModItems.material), 'A', LibOreDict.PETAL[9] })).setRegistryName(getResource("recipe_goggle2"));
        (ModCraftingRecipe.GOGGLE3 = (IRecipe)new ShapedOreRecipe(getResource("recipe_goggle3"), new ItemStack(ModItems.mask, 1, 4), new Object[] { "AAA", "ABA", "AAA", 'B', new ItemStack(ModItems.material), 'A', LibOreDict.PETAL[0] })).setRegistryName(getResource("recipe_goggle3"));
        (ModCraftingRecipe.GOGGLE4 = (IRecipe)new ShapedOreRecipe(getResource("recipe_goggle4"), new ItemStack(ModItems.mask, 1, 5), new Object[] { "AAA", "ABA", "AAA", 'B', new ItemStack(ModItems.material), 'A', LibOreDict.PETAL[8] })).setRegistryName(getResource("recipe_goggle4"));
        (ModCraftingRecipe.BLACKGLASSES = (IRecipe)new ShapedOreRecipe(getResource("recipe_blackglasses"), new ItemStack(ModItems.mask, 1, 6), new Object[] { "AAA", "ABA", "AAA", 'B', new ItemStack(ModItems.material), 'A', LibOreDict.PETAL[15] })).setRegistryName(getResource("recipe_blackglasses"));
        (ModCraftingRecipe.QUESTIONMARK = (IRecipe)new ShapedOreRecipe(getResource("recipe_questionmark"), new ItemStack(ModItems.mask, 1, 7), new Object[] { "AAA", "ABA", "AAA", 'B', new ItemStack(ModItems.material), 'A', LibOreDict.PETAL[12] })).setRegistryName(getResource("recipe_questionmark"));
        (ModCraftingRecipe.VOIDCALLER = (IRecipe)new ShapedOreRecipe(getResource("recipe_voidcaller"), new ItemStack(ModItems.material, 3, 9), new Object[] { "AAA", "CBD", "AAA", 'B', new ItemStack(ModItems.material, 1, 3), 'A', "eternalLifeEssence", 'C', "ingotPhotonium", 'D', "ingotShadowium" })).setRegistryName(getResource("recipe_voidcaller"));
        (ModCraftingRecipe.JINGWEIFEATHER = (IRecipe)new ShapelessOreRecipe(getResource("recipe_jingweifeather"), new ItemStack(ModItems.jingweifeather), new Object[] { new ItemStack(Items.field_151008_G), new ItemStack(ModItems.material, 1, 3), new ItemStack(Items.field_151129_at) })).setRegistryName(getResource("recipe_jingweifeather"));
        (ModCraftingRecipe.MANADRIVERRING = (IRecipe)new ShapelessOreRecipe(getResource("recipe_manadriverring"), new ItemStack(ModItems.manadriverring), new Object[] { new ItemStack(vazkii.botania.common.item.ModItems.manaRing), new ItemStack(ModItems.material, 1, 3), "elvenPixieDust" })).setRegistryName(getResource("recipe_manadriverring"));
        (ModCraftingRecipe.MAGICFINGER = (IRecipe)new ShapelessOreRecipe(getResource("recipe_magicfinger"), new ItemStack(ModItems.magicfinger), new Object[] { new ItemStack(Items.field_151172_bF), new ItemStack(ModItems.material, 1, 3), "powderMana" })).setRegistryName(getResource("recipe_magicfinger"));
        (ModCraftingRecipe.CHARGEPAD = (IRecipe)new ShapedOreRecipe(getResource("recipe_chargepad"), new ItemStack(ModBlocks.chargepad), new Object[] { "AAA", "CBC", "AAA", 'B', "livingrock", 'A', "ingotManasteel", 'C', "elvenPixieDust" })).setRegistryName(getResource("recipe_chargepad"));
        (ModCraftingRecipe.COREGODSTEAMPUNK = (IRecipe)new ShapelessOreRecipe(getResource("recipe_coregodc"), new ItemStack(ModItems.godcore, 1, 3), new Object[] { "coreGod", new ItemStack(ModItems.material, 1, 2) })).setRegistryName(getResource("recipe_coregodc"));
        (ModCraftingRecipe.COREGODJIM = (IRecipe)new ShapelessOreRecipe(getResource("recipe_coregodd"), new ItemStack(ModItems.godcore, 1, 4), new Object[] { "coreGod", new ItemStack(ModItems.cocktail) })).setRegistryName(getResource("recipe_coregodd"));
    }
    
    private static ResourceLocation getResource(final String inName) {
        return new ResourceLocation("extrabotany", inName);
    }
    
    @Mod.EventBusSubscriber(modid = "extrabotany")
    public static class RegistrationHandlerRecipes
    {
        @SubscribeEvent
        public static void registerRecipes(final RegistryEvent.Register<IRecipe> event) {
            ModCraftingRecipe.init();
            final IForgeRegistry<IRecipe> registry = (IForgeRegistry<IRecipe>)event.getRegistry();
            if (ExtraBotany.thaumcraftLoaded) {
                registry.register(new HelmRevealingRecipe(ModItems.coshelmrevealing, ModItems.cosmhelm).setRegistryName("extrabotany", "cosmeticmaidhelm_from_goggles"));
                registry.register(new HelmRevealingRecipe(ModItems.cmhelmrevealing, ModItems.cmhelm).setRegistryName("extrabotany", "combatmaidhelm_from_goggles"));
            }
            event.getRegistry().registerAll((IForgeRegistryEntry[])new IRecipe[] { ModCraftingRecipe.SHADOWIUM, ModCraftingRecipe.BLOCKSHADOWIUM, ModCraftingRecipe.PHOTONIUM, ModCraftingRecipe.BLOCKPHOTONIUM, ModCraftingRecipe.DIMENSIONCATALYST, ModCraftingRecipe.BOTTLEDPIXIE, ModCraftingRecipe.BOTTLEDFLAME, ModCraftingRecipe.BOTTLEDSTAR, ModCraftingRecipe.PEDESTAL, ModCraftingRecipe.TERRASTEEL_HAMMER, ModCraftingRecipe.ELEMENTIUM_HAMMER, ModCraftingRecipe.MANASTEEL_HAMMER, ModCraftingRecipe.MANAREADER, ModCraftingRecipe.KINGGARDEN, ModCraftingRecipe.KINGGARDEN2, ModCraftingRecipe.MANABARREL, ModCraftingRecipe.CAMERA, ModCraftingRecipe.BINDER, ModCraftingRecipe.FAILNAUGHT, ModCraftingRecipe.NATUREORB, ModCraftingRecipe.RELICSHIELD, ModCraftingRecipe.MASTERMANARING, ModCraftingRecipe.HEROMEDAL, ModCraftingRecipe.COCOONDESIRE, ModCraftingRecipe.CMHELM, ModCraftingRecipe.CMCHEST, ModCraftingRecipe.CMLEGS, ModCraftingRecipe.CMBOOTS, ModCraftingRecipe.COSMHELM, ModCraftingRecipe.COSMCHEST, ModCraftingRecipe.COSMLEGS, ModCraftingRecipe.COSMBOOTS, ModCraftingRecipe.MANAGENERATOR, ModCraftingRecipe.MANALIQUEFACTION, ModCraftingRecipe.EMPTYBOTTLE, ModCraftingRecipe.FLYINGBOATMANASTEEL, ModCraftingRecipe.FLYINGBOATTERRASTEEL, ModCraftingRecipe.FLYINGBOATELEMENTIUM, ModCraftingRecipe.SWHELM, ModCraftingRecipe.SWCHEST, ModCraftingRecipe.SWLEGS, ModCraftingRecipe.SWBOOTS, ModCraftingRecipe.ELFJAR, ModCraftingRecipe.SKATANA, ModCraftingRecipe.EXCALIBER, ModCraftingRecipe.SUPERCROWN, ModCraftingRecipe.PUREDAISYPENDANT, ModCraftingRecipe.REDSCARF, ModCraftingRecipe.SPEARSUBSPACE, ModCraftingRecipe.ORICHALCOSBLOCK, ModCraftingRecipe.QUANTUMMANABUFFER, ModCraftingRecipe.ORICHALCOS, ModCraftingRecipe.COREGOD, ModCraftingRecipe.CANDYA, ModCraftingRecipe.CANDYB, ModCraftingRecipe.CANDYC, ModCraftingRecipe.MINIHANDBAG, ModCraftingRecipe.COREGODRESET, ModCraftingRecipe.COREGODA, ModCraftingRecipe.JUDAHOATH, ModCraftingRecipe.JUDAHOATHKIRA, ModCraftingRecipe.GODWEAVE, ModCraftingRecipe.PARKOUR, ModCraftingRecipe.WALKINGCANE, ModCraftingRecipe.GSHELM, ModCraftingRecipe.GSCHEST, ModCraftingRecipe.GSLEGS, ModCraftingRecipe.GSBOOTS, ModCraftingRecipe.TICKET, ModCraftingRecipe.REWARDBAG943, ModCraftingRecipe.FOXEAR, ModCraftingRecipe.LENSPUSH, ModCraftingRecipe.LENSSMELT, ModCraftingRecipe.LENSMANA, ModCraftingRecipe.LENSPOTION, ModCraftingRecipe.LENSCLOUD, ModCraftingRecipe.LENSTRACK, ModCraftingRecipe.MASK, ModCraftingRecipe.PYLON, ModCraftingRecipe.GOGGLE1, ModCraftingRecipe.GOGGLE2, ModCraftingRecipe.GOGGLE3, ModCraftingRecipe.GOGGLE4, ModCraftingRecipe.BLACKGLASSES, ModCraftingRecipe.QUESTIONMARK, ModCraftingRecipe.VOIDCALLER, ModCraftingRecipe.JINGWEIFEATHER, ModCraftingRecipe.MAGICFINGER, ModCraftingRecipe.MANADRIVERRING, ModCraftingRecipe.CHARGEPAD, ModCraftingRecipe.COREGODSTEAMPUNK, ModCraftingRecipe.COREGODJIM, ModCraftingRecipe.SAKURAOATH, ModCraftingRecipe.TRIBLOODSTONE });
            if (ConfigHandler.ENABLE_SHIELD) {
                event.getRegistry().registerAll((IForgeRegistryEntry[])new IRecipe[] { ModCraftingRecipe.SHIELDMANASTEEL, ModCraftingRecipe.SHIELDTERRASTEEL, ModCraftingRecipe.SHIELDELEMENTIUM });
            }
            event.getRegistry().register(new CocktailRecipe().setRegistryName(new ResourceLocation("extrabotany", "recipe_cocktail")));
            event.getRegistry().register(new PotionLensRecipe().setRegistryName(new ResourceLocation("extrabotany", "recipe_potionlens")));
            event.getRegistry().register(new InfiniteWineRecipe().setRegistryName(new ResourceLocation("extrabotany", "recipe_infinitewine")));
            event.getRegistry().register(new InfiniteWineRemakeRecipe().setRegistryName(new ResourceLocation("extrabotany", "recipe_infinitewinereset")));
            event.getRegistry().register(new SplashGrenadeRecipe().setRegistryName(new ResourceLocation("extrabotany", "recipe_splashgrenade")));
            event.getRegistry().register(new EmptyBoundRecipe().setRegistryName(new ResourceLocation("extrabotany", "recipe_emptybound")));
        }
    }
}
