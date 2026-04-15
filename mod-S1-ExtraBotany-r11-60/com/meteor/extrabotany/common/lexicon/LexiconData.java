// 
// Decompiled by Procyon v0.6.0
// 

package com.meteor.extrabotany.common.lexicon;

import vazkii.botania.api.lexicon.LexiconCategory;
import net.minecraft.util.ResourceLocation;
import vazkii.botania.api.lexicon.LexiconRecipeMappings;
import com.meteor.extrabotany.common.lexicon.page.PagePedestalRecipe;
import com.meteor.extrabotany.common.crafting.ModPedestalRecipe;
import com.meteor.extrabotany.common.block.subtile.functional.SubTileStardustLotus;
import com.meteor.extrabotany.common.block.subtile.functional.SubTileManalinkium;
import com.meteor.extrabotany.common.crafting.ModManaInfusionRecipe;
import vazkii.botania.common.lexicon.page.PagePetalRecipe;
import com.meteor.extrabotany.common.crafting.ModPetalRecipe;
import com.meteor.extrabotany.common.block.tile.TilePedestal;
import vazkii.botania.common.lexicon.page.PageImage;
import com.meteor.extrabotany.common.core.config.ConfigHandler;
import vazkii.botania.common.lexicon.page.PageMultiblock;
import vazkii.botania.common.entity.EntityDoppleganger;
import com.meteor.extrabotany.ExtraBotany;
import vazkii.botania.common.lexicon.page.PageBrew;
import com.meteor.extrabotany.common.crafting.ModBrewRecipe;
import vazkii.botania.common.lexicon.page.PageManaInfusionRecipe;
import com.meteor.extrabotany.common.crafting.ModManaDimensionRecipe;
import vazkii.botania.common.lexicon.AlfheimLexiconEntry;
import vazkii.botania.common.lexicon.page.PageRuneRecipe;
import com.meteor.extrabotany.common.crafting.ModRuneRecipe;
import vazkii.botania.common.block.ModBlocks;
import vazkii.botania.common.lexicon.BasicLexiconEntry;
import net.minecraft.item.ItemStack;
import com.meteor.extrabotany.common.item.ModItems;
import vazkii.botania.common.lexicon.page.PageCraftingRecipe;
import vazkii.botania.common.lexicon.page.PageText;
import vazkii.botania.api.lexicon.LexiconPage;
import vazkii.botania.api.BotaniaAPI;
import com.meteor.extrabotany.api.ExtraBotanyAPI;
import vazkii.botania.common.lexicon.BLexiconCategory;
import vazkii.botania.api.lexicon.LexiconEntry;

public class LexiconData
{
    public static LexiconEntry bloodyenchantress;
    public static LexiconEntry sunbless;
    public static LexiconEntry moonbless;
    public static LexiconEntry omniviolet;
    public static LexiconEntry stonesia;
    public static LexiconEntry tinkle;
    public static LexiconEntry bellflower;
    public static LexiconEntry reikarlily;
    public static LexiconEntry edelweiss;
    public static LexiconEntry geminiorchid;
    public static LexiconEntry annoyingflower;
    public static LexiconEntry stardustlotus;
    public static LexiconEntry manalinkium;
    public static LexiconEntry enchantedorchid;
    public static LexiconEntry mirrortunia;
    public static LexiconEntry pedestal;
    public static LexiconEntry nightmarefuel;
    public static LexiconEntry spiritfuel;
    public static LexiconEntry manareader;
    public static LexiconEntry binder;
    public static LexiconEntry hammer;
    public static LexiconEntry goldpotato;
    public static LexiconEntry kinggarden;
    public static LexiconEntry manabarrel;
    public static LexiconEntry elfjar;
    public static LexiconEntry froststar;
    public static LexiconEntry deathring;
    public static LexiconEntry puredaisypendant;
    public static LexiconEntry supercrown;
    public static LexiconEntry redscarf;
    public static LexiconEntry gaia3;
    public static LexiconEntry natureorb;
    public static LexiconEntry failnaught;
    public static LexiconEntry camera;
    public static LexiconEntry relicshield;
    public static LexiconEntry mastermanaring;
    public static LexiconEntry cocoondesire;
    public static LexiconEntry managenerator;
    public static LexiconEntry manadrink;
    public static LexiconEntry manaliquefication;
    public static LexiconEntry splashgrenade;
    public static LexiconEntry cocktail;
    public static LexiconEntry infinitewine;
    public static LexiconEntry relics;
    public static LexiconEntry spearsubspace;
    public static LexiconEntry godcore;
    public static LexiconEntry parkour;
    public static LexiconEntry elvenking;
    public static LexiconEntry afo;
    public static LexiconEntry walkingcane;
    public static LexiconEntry godweave;
    public static LexiconEntry ticket;
    public static LexiconEntry cm;
    public static LexiconEntry cosm;
    public static LexiconEntry sw;
    public static LexiconEntry gs;
    public static LexiconEntry judahoath;
    public static LexiconEntry lens;
    public static LexiconEntry bottledpixie;
    public static LexiconEntry bottledstar;
    public static LexiconEntry bottledflame;
    public static LexiconEntry dimensioncatalyst;
    public static LexiconEntry start;
    public static LexiconEntry herrscher;
    public static LexiconEntry cosmetic;
    public static LexiconEntry jingweifeather;
    public static LexiconEntry manadriverring;
    public static LexiconEntry magicfinger;
    public static LexiconEntry chargepad;
    public static LexiconEntry necrofleur;
    public static LexiconEntry supplybag;
    
    public static void init() {
        BotaniaAPI.addCategory(ExtraBotanyAPI.dreamCategory = (LexiconCategory)new BLexiconCategory("dream", 2));
        (LexiconData.herrscher = (LexiconEntry)new DreamAdvancementEntry("voidherrscher", ExtraBotanyAPI.dreamCategory, "gaiaDefeat")).setLexiconPages(new LexiconPage[] { (LexiconPage)new PageText("0"), (LexiconPage)new PageCraftingRecipe("1", getResource("recipe_voidcaller")), (LexiconPage)new PageText("2"), (LexiconPage)new PageText("3"), (LexiconPage)new PageText("4"), (LexiconPage)new PageText("5"), (LexiconPage)new PageText("6"), (LexiconPage)new PageText("7") });
        LexiconData.herrscher.setPriority();
        (LexiconData.supplybag = (LexiconEntry)new DreamAdvancementEntry("supplybag", ExtraBotanyAPI.dreamCategory, "herrscherDefeat")).setLexiconPages(new LexiconPage[] { (LexiconPage)new PageText("0"), (LexiconPage)new PageText("1"), (LexiconPage)new PageText("2") });
        LexiconData.supplybag.setIcon(new ItemStack(ModItems.rewardbags));
        (LexiconData.start = (LexiconEntry)new BasicLexiconEntry("guide", ExtraBotanyAPI.dreamCategory)).setLexiconPages(new LexiconPage[] { (LexiconPage)new PageText("0"), (LexiconPage)new PageText("1") });
        LexiconData.start.setPriority();
        LexiconData.start.setIcon(new ItemStack(ModBlocks.tinyPotato));
        (LexiconData.cosmetic = (LexiconEntry)new BasicLexiconEntry("cosmetic", ExtraBotanyAPI.dreamCategory)).setLexiconPages(new LexiconPage[] { (LexiconPage)new PageText("0"), (LexiconPage)new PageCraftingRecipe("1", getResource("recipe_redscarf")), (LexiconPage)new PageCraftingRecipe("2", getResource("recipe_foxear")), (LexiconPage)new PageCraftingRecipe("3", getResource("recipe_mask")), (LexiconPage)new PageCraftingRecipe("4", getResource("recipe_pylon")), (LexiconPage)new PageCraftingRecipe("5", getResource("recipe_goggle1")), (LexiconPage)new PageCraftingRecipe("6", getResource("recipe_goggle2")), (LexiconPage)new PageCraftingRecipe("7", getResource("recipe_goggle3")), (LexiconPage)new PageCraftingRecipe("8", getResource("recipe_goggle4")), (LexiconPage)new PageCraftingRecipe("9", getResource("recipe_blackglasses")), (LexiconPage)new PageCraftingRecipe("10", getResource("recipe_questionmark")) });
        (LexiconData.parkour = (LexiconEntry)new BasicLexiconEntry("parkour", BotaniaAPI.categoryBaubles)).setLexiconPages(new LexiconPage[] { (LexiconPage)new PageText("0"), (LexiconPage)new PageRuneRecipe("1", ModRuneRecipe.recipeWalljumping), (LexiconPage)new PageRuneRecipe("1", ModRuneRecipe.recipeWallruning), (LexiconPage)new PageText("3"), (LexiconPage)new PageCraftingRecipe("4", getResource("recipe_parkour")) });
        (LexiconData.elvenking = (LexiconEntry)new AlfheimLexiconEntry("elvenking", BotaniaAPI.categoryBaubles)).setLexiconPages(new LexiconPage[] { (LexiconPage)new PageText("0"), (LexiconPage)new PageRuneRecipe("1", ModRuneRecipe.recipeElvenking) });
        (LexiconData.dimensioncatalyst = (LexiconEntry)new BasicLexiconEntry("dimensioncatalyst", ExtraBotanyAPI.dreamCategory)).setLexiconPages(new LexiconPage[] { (LexiconPage)new PageText("0"), (LexiconPage)new PageCraftingRecipe("1", getResource("recipe_dimensioncatalyst")), (LexiconPage)new PageManaInfusionRecipe("2", ModManaDimensionRecipe.blazeRodRecipe), (LexiconPage)new PageManaInfusionRecipe("3", ModManaDimensionRecipe.chorusRecipe), (LexiconPage)new PageManaInfusionRecipe("4", ModManaDimensionRecipe.enderPearlRecipe), (LexiconPage)new PageManaInfusionRecipe("5", ModManaDimensionRecipe.endStoneRecipe), (LexiconPage)new PageManaInfusionRecipe("6", ModManaDimensionRecipe.netherRackRecipe), (LexiconPage)new PageManaInfusionRecipe("7", ModManaDimensionRecipe.quartzRecipe), (LexiconPage)new PageManaInfusionRecipe("8", ModManaDimensionRecipe.shulkerShellRecipe), (LexiconPage)new PageManaInfusionRecipe("9", ModManaDimensionRecipe.soulSandRecipe), (LexiconPage)new PageManaInfusionRecipe("10", ModManaDimensionRecipe.totemRecipe), (LexiconPage)new PageManaInfusionRecipe("11", ModManaDimensionRecipe.elytraRecipe) });
        (LexiconData.bottledstar = (LexiconEntry)new AlfheimLexiconEntry("bottledstar", BotaniaAPI.categoryTools)).setLexiconPages(new LexiconPage[] { (LexiconPage)new PageText("0"), (LexiconPage)new PageCraftingRecipe("1", getResource("recipe_bottledstar")) });
        (LexiconData.bottledpixie = (LexiconEntry)new AlfheimLexiconEntry("bottledpixie", BotaniaAPI.categoryTools)).setLexiconPages(new LexiconPage[] { (LexiconPage)new PageText("0"), (LexiconPage)new PageCraftingRecipe("1", getResource("recipe_bottledpixie")) });
        (LexiconData.bottledflame = (LexiconEntry)new BasicLexiconEntry("bottledflame", BotaniaAPI.categoryBaubles)).setLexiconPages(new LexiconPage[] { (LexiconPage)new PageText("0"), (LexiconPage)new PageCraftingRecipe("1", getResource("recipe_bottledflame")) });
        (LexiconData.chargepad = (LexiconEntry)new AlfheimLexiconEntry("chargepad", BotaniaAPI.categoryMana)).setLexiconPages(new LexiconPage[] { (LexiconPage)new PageText("0"), (LexiconPage)new PageCraftingRecipe("1", getResource("recipe_chargepad")) });
        (LexiconData.walkingcane = (LexiconEntry)new DreamLexiconEntry("walkingcane", ExtraBotanyAPI.dreamCategory)).setLexiconPages(new LexiconPage[] { (LexiconPage)new PageText("0"), (LexiconPage)new PageCraftingRecipe("1", getResource("recipe_walkingcane")) });
        (LexiconData.afo = (LexiconEntry)new DreamLexiconEntry("allforone", BotaniaAPI.categoryBaubles)).setLexiconPages(new LexiconPage[] { (LexiconPage)new PageText("0"), (LexiconPage)new PageRuneRecipe("1", ModRuneRecipe.recipeAllforone) });
        (LexiconData.godweave = (LexiconEntry)new DreamLexiconEntry("godweave", ExtraBotanyAPI.dreamCategory)).setLexiconPages(new LexiconPage[] { (LexiconPage)new PageText("0"), (LexiconPage)new PageCraftingRecipe("1", getResource("recipe_godweave")) });
        (LexiconData.ticket = (LexiconEntry)new DreamAdvancementEntry("ticket", ExtraBotanyAPI.dreamCategory, "nightmarefuelEating")).setLexiconPages(new LexiconPage[] { (LexiconPage)new PageText("0"), (LexiconPage)new PageCraftingRecipe("1", getResource("recipe_ticket")) });
        (LexiconData.magicfinger = (LexiconEntry)new DreamAdvancementEntry("magicfinger", ExtraBotanyAPI.dreamCategory, "magicfingerGet")).setLexiconPages(new LexiconPage[] { (LexiconPage)new PageText("0"), (LexiconPage)new PageCraftingRecipe("1", getResource("recipe_magicfinger")) });
        (LexiconData.manadriverring = (LexiconEntry)new DreamAdvancementEntry("manadriverring", ExtraBotanyAPI.dreamCategory, "manadriverGet")).setLexiconPages(new LexiconPage[] { (LexiconPage)new PageText("0"), (LexiconPage)new PageCraftingRecipe("1", getResource("recipe_manadriverring")) });
        (LexiconData.jingweifeather = (LexiconEntry)new DreamAdvancementEntry("jingweifeather", ExtraBotanyAPI.dreamCategory, "jingweifeatherGet")).setLexiconPages(new LexiconPage[] { (LexiconPage)new PageText("0"), (LexiconPage)new PageCraftingRecipe("1", getResource("recipe_jingweifeather")) });
        (LexiconData.gs = (LexiconEntry)new DreamLexiconEntry("goblinslayer", ExtraBotanyAPI.dreamCategory)).setLexiconPages(new LexiconPage[] { (LexiconPage)new PageText("0"), (LexiconPage)new PageRuneRecipe("1", ModRuneRecipe.recipePhotonium), (LexiconPage)new PageText("2"), (LexiconPage)new PageCraftingRecipe("3", getResource("recipe_gshelm")), (LexiconPage)new PageCraftingRecipe("4", getResource("recipe_gschest")), (LexiconPage)new PageCraftingRecipe("5", getResource("recipe_gslegs")), (LexiconPage)new PageCraftingRecipe("6", getResource("recipe_gsboots")) });
        LexiconData.gs.setIcon(new ItemStack(ModItems.gshelm));
        LexiconData.gs.setPriority();
        (LexiconData.cocktail = (LexiconEntry)new BasicLexiconEntry("cocktail", BotaniaAPI.categoryDevices)).setLexiconPages(new LexiconPage[] { (LexiconPage)new PageText("0"), (LexiconPage)new PageBrew(ModBrewRecipe.revolution, "1", "2"), (LexiconPage)new PageBrew(ModBrewRecipe.shell, "3", "4"), (LexiconPage)new PageBrew(ModBrewRecipe.deadpool, "5", "6"), (LexiconPage)new PageBrew(ModBrewRecipe.oneforall, "7", "8"), (LexiconPage)new PageBrew(ModBrewRecipe.floating, "9", "10") });
        LexiconData.cocktail.setIcon(new ItemStack(ModItems.cocktail));
        (LexiconData.splashgrenade = (LexiconEntry)new BasicLexiconEntry("splashgrenade", BotaniaAPI.categoryDevices)).setLexiconPages(new LexiconPage[] { (LexiconPage)new PageText("0") });
        LexiconData.splashgrenade.setIcon(new ItemStack(ModItems.splashgrenade));
        (LexiconData.infinitewine = (LexiconEntry)new DreamLexiconEntry("infinitewine", BotaniaAPI.categoryDevices)).setLexiconPages(new LexiconPage[] { (LexiconPage)new PageText("0") });
        LexiconData.infinitewine.setIcon(new ItemStack(ModItems.infinitewine));
        (LexiconData.gaia3 = (LexiconEntry)new DreamAdvancementEntry(ExtraBotany.naturalpledgeLoaded ? "gaia4" : "gaia3", ExtraBotanyAPI.dreamCategory, "nightmarefuelEating")).setLexiconPages(new LexiconPage[] { (LexiconPage)new PageText("0"), (LexiconPage)new PageText("1"), (LexiconPage)new PageMultiblock("2", EntityDoppleganger.makeMultiblockSet()) });
        LexiconData.gaia3.setIcon(new ItemStack(ModItems.material, 1, 3));
        LexiconData.gaia3.setPriority();
        (LexiconData.failnaught = (LexiconEntry)new DreamAdvancementEntry("failnaught", ExtraBotanyAPI.dreamCategory, "gaiaDefeat")).setLexiconPages(new LexiconPage[] { (LexiconPage)new PageText("0"), (LexiconPage)new PageCraftingRecipe("1", getResource("recipe_failnaught")) });
        (LexiconData.spearsubspace = (LexiconEntry)new DreamAdvancementEntry("spearsubspace", ExtraBotanyAPI.dreamCategory, "gaiaDefeat")).setLexiconPages(new LexiconPage[] { (LexiconPage)new PageText("0"), (LexiconPage)new PageCraftingRecipe("1", getResource("recipe_spearsubspace")), (LexiconPage)new PageRuneRecipe("3", ModRuneRecipe.recipeOrichalcos) });
        (LexiconData.camera = (LexiconEntry)new DreamAdvancementEntry("camera", ExtraBotanyAPI.dreamCategory, "gaiaDefeat")).setLexiconPages(new LexiconPage[] { (LexiconPage)new PageText("0"), (LexiconPage)new PageCraftingRecipe("1", getResource("recipe_camera")) });
        (LexiconData.godcore = (LexiconEntry)new DreamAdvancementEntry("godcore", ExtraBotanyAPI.dreamCategory, "gaiaDefeat")).setLexiconPages(new LexiconPage[] { (LexiconPage)new PageText("0"), (LexiconPage)new PageCraftingRecipe("1", getResource("recipe_coregod")) });
        if (ConfigHandler.DISABLE_MANAGENERATOR) {
            (LexiconData.managenerator = (LexiconEntry)new DreamLexiconEntry("managenerator", BotaniaAPI.categoryMana)).setLexiconPages(new LexiconPage[] { (LexiconPage)new PageText("0"), (LexiconPage)new PageCraftingRecipe("1", getResource("recipe_managenerator")) });
        }
        if (ConfigHandler.DISABLE_MANALIQUEFICATION) {
            (LexiconData.manaliquefication = (LexiconEntry)new BasicLexiconEntry("manaliquefaction", BotaniaAPI.categoryMana)).setLexiconPages(new LexiconPage[] { (LexiconPage)new PageText("0"), (LexiconPage)new PageCraftingRecipe("1", getResource("recipe_manaliquefaction")), (LexiconPage)new PageImage("2", "extrabotany:textures/gui/manafluid.png") });
        }
        (LexiconData.manadrink = (LexiconEntry)new BasicLexiconEntry("manadrink", BotaniaAPI.categoryTools)).setLexiconPages(new LexiconPage[] { (LexiconPage)new PageText("0"), (LexiconPage)new PageCraftingRecipe("1", getResource("recipe_emptybottle")) });
        LexiconData.manadrink.setIcon(new ItemStack(ModItems.manadrink));
        (LexiconData.supercrown = (LexiconEntry)new BasicLexiconEntry("supercrown", BotaniaAPI.categoryBaubles)).setLexiconPages(new LexiconPage[] { (LexiconPage)new PageText("0"), (LexiconPage)new PageCraftingRecipe("1", getResource("recipe_supercrown")) });
        (LexiconData.puredaisypendant = (LexiconEntry)new BasicLexiconEntry("puredaisypendant", BotaniaAPI.categoryBaubles)).setLexiconPages(new LexiconPage[] { (LexiconPage)new PageText("0"), (LexiconPage)new PageCraftingRecipe("1", getResource("recipe_puredaisypendant")) });
        (LexiconData.elfjar = (LexiconEntry)new BasicLexiconEntry("elfjar", BotaniaAPI.categoryDevices)).setLexiconPages(new LexiconPage[] { (LexiconPage)new PageText("0"), (LexiconPage)new PageCraftingRecipe("1", getResource("recipe_elfjar")) });
        (LexiconData.sw = (LexiconEntry)new DreamLexiconEntry("shadowwarrior", ExtraBotanyAPI.dreamCategory)).setLexiconPages(new LexiconPage[] { (LexiconPage)new PageText("0"), (LexiconPage)new PageRuneRecipe("1", ModRuneRecipe.recipeShadowium), (LexiconPage)new PageText("2"), (LexiconPage)new PageCraftingRecipe("3", getResource("recipe_swhelm")), (LexiconPage)new PageCraftingRecipe("4", getResource("recipe_swchest")), (LexiconPage)new PageCraftingRecipe("5", getResource("recipe_swlegs")), (LexiconPage)new PageCraftingRecipe("6", getResource("recipe_swboots")), (LexiconPage)new PageCraftingRecipe("7", getResource("recipe_shadowkatana")) });
        LexiconData.sw.setPriority();
        LexiconData.sw.setIcon(new ItemStack(ModItems.swhelm));
        (LexiconData.relicshield = (LexiconEntry)new DreamAdvancementEntry("relicshield", ExtraBotanyAPI.dreamCategory, "gaiaDefeat")).setLexiconPages(new LexiconPage[] { (LexiconPage)new PageText("0"), (LexiconPage)new PageCraftingRecipe("1", getResource("recipe_relicshield")) });
        (LexiconData.relics = (LexiconEntry)new DreamAdvancementEntry("buddhistrelics", ExtraBotanyAPI.dreamCategory, "gaiaDefeat")).setLexiconPages(new LexiconPage[] { (LexiconPage)new PageText("0") });
        LexiconData.relics.setIcon(new ItemStack(ModItems.relics));
        (LexiconData.mastermanaring = (LexiconEntry)new DreamAdvancementEntry("mastermanaring", ExtraBotanyAPI.dreamCategory, "gaiaDefeat")).setLexiconPages(new LexiconPage[] { (LexiconPage)new PageText("0"), (LexiconPage)new PageCraftingRecipe("1", getResource("recipe_mastermanaring")) });
        (LexiconData.natureorb = (LexiconEntry)new DreamLexiconEntry("natureorb", ExtraBotanyAPI.dreamCategory)).setLexiconPages(new LexiconPage[] { (LexiconPage)new PageText("0"), (LexiconPage)new PageText("5"), (LexiconPage)new PageCraftingRecipe("1", getResource("recipe_natureorb")), (LexiconPage)new PageText("4"), (LexiconPage)new PageMultiblock("2", TilePedestal.makeMultiblockSet()), (LexiconPage)new PageMultiblock("3", TilePedestal.makeMultiblockSet2()) });
        (LexiconData.cm = (LexiconEntry)new DreamLexiconEntry("combatmaid", ExtraBotanyAPI.dreamCategory)).setLexiconPages(new LexiconPage[] { (LexiconPage)new PageText("0"), (LexiconPage)new PageCraftingRecipe("1", getResource("recipe_cmhelm")), (LexiconPage)new PageCraftingRecipe("2", getResource("recipe_cmchest")), (LexiconPage)new PageCraftingRecipe("3", getResource("recipe_cmlegs")), (LexiconPage)new PageCraftingRecipe("4", getResource("recipe_cmboots")) });
        LexiconData.cm.setPriority();
        (LexiconData.cosm = (LexiconEntry)new DreamLexiconEntry("cosmeticmaid", ExtraBotanyAPI.dreamCategory)).setLexiconPages(new LexiconPage[] { (LexiconPage)new PageText("0"), (LexiconPage)new PageCraftingRecipe("1", getResource("recipe_cosmhelm")), (LexiconPage)new PageCraftingRecipe("2", getResource("recipe_cosmchest")), (LexiconPage)new PageCraftingRecipe("3", getResource("recipe_cosmlegs")), (LexiconPage)new PageCraftingRecipe("4", getResource("recipe_cosmboots")) });
        LexiconData.cosm.setPriority();
        if (ConfigHandler.ENABLE_BE) {
            (LexiconData.bloodyenchantress = (LexiconEntry)new BasicLexiconEntry("bloodyenchantress", BotaniaAPI.categoryGenerationFlowers)).setLexiconPages(new LexiconPage[] { (LexiconPage)new PageText("0"), (LexiconPage)new PageText("2"), (LexiconPage)new PagePetalRecipe("1", ModPetalRecipe.bloodyenchantressRecipe) });
        }
        if (ConfigHandler.ENABLE_SB) {
            (LexiconData.sunbless = (LexiconEntry)new BasicLexiconEntry("sunbless", BotaniaAPI.categoryGenerationFlowers)).setLexiconPages(new LexiconPage[] { (LexiconPage)new PageText("0"), (LexiconPage)new PagePetalRecipe("1", ModPetalRecipe.sunblessRecipe) });
        }
        if (ConfigHandler.ENABLE_MB) {
            (LexiconData.moonbless = (LexiconEntry)new BasicLexiconEntry("moonbless", BotaniaAPI.categoryGenerationFlowers)).setLexiconPages(new LexiconPage[] { (LexiconPage)new PageText("0"), (LexiconPage)new PagePetalRecipe("1", ModPetalRecipe.moonblessRecipe) });
        }
        if (ConfigHandler.ENABLE_OV) {
            (LexiconData.omniviolet = (LexiconEntry)new BasicLexiconEntry("omniviolet", BotaniaAPI.categoryGenerationFlowers)).setLexiconPages(new LexiconPage[] { (LexiconPage)new PageText("0"), (LexiconPage)new PagePetalRecipe("1", ModPetalRecipe.omnivioletRecipe) });
        }
        if (ConfigHandler.ENABLE_SS) {
            (LexiconData.stonesia = (LexiconEntry)new BasicLexiconEntry("stonesia", BotaniaAPI.categoryGenerationFlowers)).setLexiconPages(new LexiconPage[] { (LexiconPage)new PageText("0"), (LexiconPage)new PagePetalRecipe("1", ModPetalRecipe.stonesiaRecipe) });
        }
        if (ConfigHandler.ENABLE_TK) {
            (LexiconData.tinkle = (LexiconEntry)new DreamLexiconEntry("tinkle", BotaniaAPI.categoryGenerationFlowers)).setLexiconPages(new LexiconPage[] { (LexiconPage)new PageText("0"), (LexiconPage)new PagePetalRecipe("1", ModPetalRecipe.tinkleRecipe) });
        }
        if (ConfigHandler.ENABLE_BF) {
            (LexiconData.bellflower = (LexiconEntry)new DreamLexiconEntry("bellflower", BotaniaAPI.categoryGenerationFlowers)).setLexiconPages(new LexiconPage[] { (LexiconPage)new PageText("0"), (LexiconPage)new PagePetalRecipe("1", ModPetalRecipe.bellflowerRecipe) });
        }
        if (ConfigHandler.ENABLE_RL) {
            (LexiconData.reikarlily = (LexiconEntry)new DreamLexiconEntry("reikarlily", BotaniaAPI.categoryGenerationFlowers)).setLexiconPages(new LexiconPage[] { (LexiconPage)new PageText("0"), (LexiconPage)new PagePetalRecipe("1", ModPetalRecipe.reikarlilyRecipe) });
        }
        if (ConfigHandler.ENABLE_GO) {
            (LexiconData.geminiorchid = (LexiconEntry)new DreamLexiconEntry("geminiorchid", BotaniaAPI.categoryGenerationFlowers)).setLexiconPages(new LexiconPage[] { (LexiconPage)new PageText("0"), (LexiconPage)new PagePetalRecipe("1", ModPetalRecipe.geminiorchidRecipe), (LexiconPage)new PageImage("2", "extrabotany:textures/gui/geminiorchid.png") });
        }
        if (ConfigHandler.ENABLE_AF) {
            (LexiconData.annoyingflower = (LexiconEntry)new BasicLexiconEntry("annoyingflower", BotaniaAPI.categoryFunctionalFlowers)).setLexiconPages(new LexiconPage[] { (LexiconPage)new PageText("0"), (LexiconPage)new PagePetalRecipe("1", ModPetalRecipe.annoyingflowerRecipe), (LexiconPage)new PageText("2"), (LexiconPage)new PageManaInfusionRecipe("3", ModManaInfusionRecipe.friedchickenRecipe) });
        }
        if (ConfigHandler.ENABLE_ML) {
            (LexiconData.manalinkium = (LexiconEntry)new DreamLexiconEntry("manalinkium", BotaniaAPI.categoryFunctionalFlowers)).setLexiconPages(new LexiconPage[] { (LexiconPage)new PageText("0"), (LexiconPage)new PagePetalRecipe("1", ModPetalRecipe.manalinkiumRecipe), (LexiconPage)new PageText("2"), (LexiconPage)new PageMultiblock("3", SubTileManalinkium.makeMultiblockSet()), (LexiconPage)new PageImage("4", "extrabotany:textures/gui/manalinkium.png") });
        }
        if (ConfigHandler.ENABLE_SL) {
            (LexiconData.stardustlotus = (LexiconEntry)new DreamLexiconEntry("stardustlotus", BotaniaAPI.categoryFunctionalFlowers)).setLexiconPages(new LexiconPage[] { (LexiconPage)new PageText("0"), (LexiconPage)new PagePetalRecipe("1", ModPetalRecipe.stardustlotusRecipe), (LexiconPage)new PageText("2"), (LexiconPage)new PageMultiblock("3", SubTileStardustLotus.makeMultiblockSet()), (LexiconPage)new PageImage("4", "extrabotany:textures/gui/stardustlotus.png") });
        }
        if (ConfigHandler.ENABLE_EO) {
            (LexiconData.enchantedorchid = (LexiconEntry)new DreamLexiconEntry("enchantedorchid", BotaniaAPI.categoryFunctionalFlowers)).setLexiconPages(new LexiconPage[] { (LexiconPage)new PageText("0"), (LexiconPage)new PagePetalRecipe("1", ModPetalRecipe.enchantedorchidRecipe) });
        }
        if (ConfigHandler.ENABLE_MT) {
            (LexiconData.mirrortunia = (LexiconEntry)new DreamLexiconEntry("mirrortunia", BotaniaAPI.categoryFunctionalFlowers)).setLexiconPages(new LexiconPage[] { (LexiconPage)new PageText("0"), (LexiconPage)new PagePetalRecipe("1", ModPetalRecipe.mirrortuniaRecipe) });
        }
        if (ConfigHandler.ENABLE_EW) {
            (LexiconData.edelweiss = (LexiconEntry)new DreamLexiconEntry("edelweiss", BotaniaAPI.categoryGenerationFlowers)).setLexiconPages(new LexiconPage[] { (LexiconPage)new PageText("0"), (LexiconPage)new PagePetalRecipe("1", ModPetalRecipe.edelweissRecipe) });
        }
        if (ConfigHandler.ENABLE_NF) {
            (LexiconData.necrofleur = (LexiconEntry)new DreamLexiconEntry("necrofleur", BotaniaAPI.categoryFunctionalFlowers)).setLexiconPages(new LexiconPage[] { (LexiconPage)new PageText("0"), (LexiconPage)new PagePetalRecipe("1", ModPetalRecipe.necrofleurRecipe) });
        }
        (LexiconData.pedestal = (LexiconEntry)new BasicLexiconEntry("pedestal", ExtraBotanyAPI.dreamCategory)).setLexiconPages(new LexiconPage[] { (LexiconPage)new PageText("0"), (LexiconPage)new PageCraftingRecipe("1", getResource("recipe_pedestal")), (LexiconPage)new PagePedestalRecipe("2", ModPedestalRecipe.mashedPotato), (LexiconPage)new PagePedestalRecipe("3", ModPedestalRecipe.gravel), (LexiconPage)new PagePedestalRecipe("4", ModPedestalRecipe.flint), (LexiconPage)new PagePedestalRecipe("5", ModPedestalRecipe.gunpowder) });
        (LexiconData.hammer = (LexiconEntry)new BasicLexiconEntry("hammer", ExtraBotanyAPI.dreamCategory)).setLexiconPages(new LexiconPage[] { (LexiconPage)new PageText("0"), (LexiconPage)new PageCraftingRecipe("1", getResource("recipe_manasteelhammer")), (LexiconPage)new PageCraftingRecipe("2", getResource("recipe_elementiumhammer")), (LexiconPage)new PageCraftingRecipe("3", getResource("recipe_terrasteelhammer")), (LexiconPage)new PageText("4"), (LexiconPage)new PageRuneRecipe("5", ModRuneRecipe.recipeUltimatehammer) });
        (LexiconData.goldpotato = (LexiconEntry)new BasicLexiconEntry("goldpotato", ExtraBotanyAPI.dreamCategory)).setLexiconPages(new LexiconPage[] { (LexiconPage)new PageText("0"), (LexiconPage)new PageRuneRecipe("1", ModRuneRecipe.recipeGoldpotato) });
        (LexiconData.nightmarefuel = (LexiconEntry)new BasicLexiconEntry("nightmarefuel", ExtraBotanyAPI.dreamCategory)).setLexiconPages(new LexiconPage[] { (LexiconPage)new PageText("0"), (LexiconPage)new PageManaInfusionRecipe("1", ModManaInfusionRecipe.nightmarefuelRecipe) });
        (LexiconData.spiritfuel = (LexiconEntry)new DreamLexiconEntry("spiritfuel", ExtraBotanyAPI.dreamCategory)).setLexiconPages(new LexiconPage[] { (LexiconPage)new PageText("0"), (LexiconPage)new PagePedestalRecipe("1", ModPedestalRecipe.fragment) });
        (LexiconData.manareader = (LexiconEntry)new BasicLexiconEntry("manareader", ExtraBotanyAPI.dreamCategory)).setLexiconPages(new LexiconPage[] { (LexiconPage)new PageText("0"), (LexiconPage)new PageCraftingRecipe("1", getResource("recipe_manareader")) });
        (LexiconData.binder = (LexiconEntry)new DreamLexiconEntry("binder", ExtraBotanyAPI.dreamCategory)).setLexiconPages(new LexiconPage[] { (LexiconPage)new PageText("0"), (LexiconPage)new PageCraftingRecipe("1", getResource("recipe_binder")) });
        (LexiconData.kinggarden = (LexiconEntry)new DreamLexiconEntry("kinggarden", BotaniaAPI.categoryTools)).setLexiconPages(new LexiconPage[] { (LexiconPage)new PageText("0"), (LexiconPage)new PageText("1"), (LexiconPage)new PageCraftingRecipe("2", getResource("recipe_kinggarden2")), (LexiconPage)new PageCraftingRecipe("3", getResource("recipe_kinggarden")) });
        (LexiconData.manabarrel = (LexiconEntry)new DreamLexiconEntry("manabarrel", BotaniaAPI.categoryMana)).setLexiconPages(new LexiconPage[] { (LexiconPage)new PageText("0"), (LexiconPage)new PageCraftingRecipe("1", getResource("recipe_manabarrel")) });
        (LexiconData.froststar = (LexiconEntry)new BasicLexiconEntry("froststar", BotaniaAPI.categoryBaubles)).setLexiconPages(new LexiconPage[] { (LexiconPage)new PageText("0"), (LexiconPage)new PageRuneRecipe("1", ModRuneRecipe.recipeFroststar) });
        (LexiconData.deathring = (LexiconEntry)new DreamLexiconEntry("deathring", BotaniaAPI.categoryBaubles)).setLexiconPages(new LexiconPage[] { (LexiconPage)new PageText("0"), (LexiconPage)new PageRuneRecipe("1", ModRuneRecipe.recipeDeathring) });
        (LexiconData.cocoondesire = (LexiconEntry)new DreamLexiconEntry("cocoondesire", BotaniaAPI.categoryDevices)).setLexiconPages(new LexiconPage[] { (LexiconPage)new PageText("0"), (LexiconPage)new PageText("1"), (LexiconPage)new PageCraftingRecipe("2", getResource("recipe_cocoondesire")) });
        (LexiconData.lens = (LexiconEntry)new DreamLexiconEntry("lensextra", ExtraBotanyAPI.dreamCategory)).setLexiconPages(new LexiconPage[] { (LexiconPage)new PageText("0"), (LexiconPage)new PageCraftingRecipe("1", getResource("recipe_lenspush")), (LexiconPage)new PageText("2"), (LexiconPage)new PageCraftingRecipe("3", getResource("recipe_lenssmelt")), (LexiconPage)new PageText("4"), (LexiconPage)new PageCraftingRecipe("5", getResource("recipe_lensmana")), (LexiconPage)new PageText("6"), (LexiconPage)new PageCraftingRecipe("7", getResource("recipe_lenspotion")), (LexiconPage)new PageText("8"), (LexiconPage)new PageCraftingRecipe("1", getResource("recipe_lenscloud")), (LexiconPage)new PageText("10"), (LexiconPage)new PageCraftingRecipe("11", getResource("recipe_lenstrack")) });
        (LexiconData.judahoath = (LexiconEntry)new DreamLexiconEntry("judahoath", ExtraBotanyAPI.dreamCategory)).setLexiconPages(new LexiconPage[] { (LexiconPage)new PageText("0"), (LexiconPage)new PageCraftingRecipe("1", getResource("recipe_judahoath")), (LexiconPage)new PageCraftingRecipe("2", getResource("recipe_judahoathkira")), (LexiconPage)new PageCraftingRecipe("3", getResource("recipe_judahoathsakura")), (LexiconPage)new PageCraftingRecipe("4", getResource("recipe_tribloodstone")) });
        LexiconRecipeMappings.map(new ItemStack(ModItems.spiritFuel), LexiconData.spiritfuel, 0);
        LexiconRecipeMappings.map(new ItemStack(ModItems.cocktail), LexiconData.manadrink, 0);
        LexiconRecipeMappings.map(new ItemStack(ModItems.relics), LexiconData.relics, 0);
        LexiconRecipeMappings.map(new ItemStack(ModItems.material, 1, 3), LexiconData.gaia3, 0);
        LexiconRecipeMappings.map(new ItemStack(ModItems.rewardbag, 1, 0), LexiconData.gaia3, 0);
        LexiconRecipeMappings.map(new ItemStack(ModItems.rewardbag, 1, 1), LexiconData.gaia3, 0);
        LexiconRecipeMappings.map(new ItemStack(ModItems.rewardbag, 1, 2), LexiconData.gaia3, 0);
        LexiconRecipeMappings.map(new ItemStack(ModItems.rewardbag, 1, 3), LexiconData.gaia3, 0);
        LexiconRecipeMappings.map(new ItemStack(ModItems.godcore, 1, 1), LexiconData.godcore, 0);
        LexiconRecipeMappings.map(new ItemStack(ModItems.infinitewine), LexiconData.infinitewine, 0);
        LexiconRecipeMappings.map(new ItemStack(ModItems.splashgrenade), LexiconData.splashgrenade, 0);
        LexiconRecipeMappings.map(new ItemStack(ModItems.splashgrenade), LexiconData.splashgrenade, 0);
        LexiconRecipeMappings.map(new ItemStack(ModItems.mask, 1, 8), LexiconData.herrscher, 0);
        LexiconRecipeMappings.map(new ItemStack(ModItems.mask, 1, 9), LexiconData.herrscher, 0);
        LexiconRecipeMappings.map(new ItemStack(ModItems.lens, 1, 6), LexiconData.supplybag, 0);
        LexiconRecipeMappings.map(new ItemStack(ModItems.silenteternity), LexiconData.supplybag, 0);
        LexiconRecipeMappings.map(new ItemStack(ModItems.rewardbags), LexiconData.supplybag, 0);
    }
    
    private static ResourceLocation getResource(final String inName) {
        return new ResourceLocation("extrabotany", inName);
    }
}
