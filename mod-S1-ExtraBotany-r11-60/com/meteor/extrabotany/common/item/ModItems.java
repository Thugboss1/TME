// 
// Decompiled by Procyon v0.6.0
// 

package com.meteor.extrabotany.common.item;

import com.meteor.extrabotany.common.item.relic.ItemFirstFractal;
import com.meteor.extrabotany.common.item.bonus.ItemRewardBagSpecial;
import com.meteor.extrabotany.common.item.equipment.tool.ItemPhotonShotgun;
import com.meteor.extrabotany.common.item.equipment.bauble.ItemCosmetic;
import com.meteor.extrabotany.common.item.equipment.tool.ItemBottledPixie;
import com.meteor.extrabotany.common.item.equipment.tool.ItemBottledStar;
import com.meteor.extrabotany.common.item.equipment.bauble.ItemBottledFlame;
import com.meteor.extrabotany.common.item.lens.ItemLens;
import com.meteor.extrabotany.common.item.relic.ItemSpearSubspace;
import com.meteor.extrabotany.common.item.equipment.tool.ItemMasterHandbag;
import com.meteor.extrabotany.common.item.equipment.armor.goblinslayer.ItemGoblinSlayerBoots;
import com.meteor.extrabotany.common.item.equipment.armor.goblinslayer.ItemGoblinSlayerLegs;
import com.meteor.extrabotany.common.item.equipment.armor.goblinslayer.ItemGoblinSlayerChest;
import com.meteor.extrabotany.common.item.equipment.armor.goblinslayer.ItemGoblinSlayerHelm;
import com.meteor.extrabotany.common.item.equipment.tool.ItemShadowKatana;
import com.meteor.extrabotany.common.item.equipment.armor.shadowwarrior.ItemShadowWarriorBoots;
import com.meteor.extrabotany.common.item.equipment.armor.shadowwarrior.ItemShadowWarriorLegs;
import com.meteor.extrabotany.common.item.equipment.armor.shadowwarrior.ItemShadowWarriorChest;
import com.meteor.extrabotany.common.item.equipment.armor.shadowwarrior.ItemShadowWarriorHelm;
import com.meteor.extrabotany.common.item.equipment.armor.cosmeticmaid.ItemCosmeticMaidHelmRevealing;
import com.meteor.extrabotany.common.item.equipment.armor.cosmeticmaid.ItemCosmeticMaidBoots;
import com.meteor.extrabotany.common.item.equipment.armor.cosmeticmaid.ItemCosmeticMaidLegs;
import com.meteor.extrabotany.common.item.equipment.armor.cosmeticmaid.ItemCosmeticMaidChest;
import com.meteor.extrabotany.common.item.equipment.armor.cosmeticmaid.ItemCosmeticMaidHelm;
import com.meteor.extrabotany.common.item.equipment.armor.combatmaid.ItemCombatMaidChestDarkened;
import com.meteor.extrabotany.common.item.equipment.armor.combatmaid.ItemCombatMaidHelmRevealing;
import com.meteor.extrabotany.common.item.equipment.armor.combatmaid.ItemCombatMaidBoots;
import com.meteor.extrabotany.common.item.equipment.armor.combatmaid.ItemCombatMaidLegs;
import com.meteor.extrabotany.common.item.equipment.armor.combatmaid.ItemCombatMaidChest;
import com.meteor.extrabotany.common.item.equipment.armor.combatmaid.ItemCombatMaidHelm;
import com.meteor.extrabotany.common.item.equipment.tool.ItemMagicFinger;
import com.meteor.extrabotany.common.item.equipment.tool.ItemWalkingCane;
import com.meteor.extrabotany.common.item.relic.ItemBuddhistRelics;
import com.meteor.extrabotany.common.item.relic.ItemAchilleshield;
import com.meteor.extrabotany.common.item.equipment.shield.ItemElementiumShield;
import com.meteor.extrabotany.common.item.equipment.shield.ItemTerrasteelShield;
import com.meteor.extrabotany.common.item.equipment.shield.ItemManasteelShield;
import com.meteor.extrabotany.common.item.record.ItemRecordB;
import com.meteor.extrabotany.common.item.record.ItemRecordA;
import com.meteor.extrabotany.common.item.relic.ItemTreasure;
import com.meteor.extrabotany.common.item.brew.ItemBrewInfiniteWine;
import com.meteor.extrabotany.common.item.brew.ItemBrewCocktail;
import com.meteor.extrabotany.common.item.brew.ItemBrewSplashGrenade;
import com.meteor.extrabotany.common.item.equipment.bauble.ItemSilentEternity;
import com.meteor.extrabotany.common.item.relic.ItemJudahOath;
import com.meteor.extrabotany.common.item.relic.ItemExcaliber;
import com.meteor.extrabotany.common.item.relic.ItemFailnaught;
import com.meteor.extrabotany.common.item.equipment.tool.ItemNatureOrb;
import com.meteor.extrabotany.common.item.relic.ItemCamera;
import com.meteor.extrabotany.common.item.equipment.tool.ItemKingGarden;
import com.meteor.extrabotany.common.item.equipment.tool.ItemHammerUltimate;
import com.meteor.extrabotany.common.item.equipment.tool.ItemHammer;
import com.meteor.extrabotany.api.ExtraBotanyAPI;
import com.meteor.extrabotany.common.item.equipment.bauble.ItemManaDriverRing;
import com.meteor.extrabotany.common.item.equipment.bauble.ItemJingweiFeather;
import com.meteor.extrabotany.common.item.equipment.bauble.ItemFoxEar;
import com.meteor.extrabotany.common.item.equipment.bauble.ItemElvenKingRing;
import com.meteor.extrabotany.common.item.equipment.bauble.ItemAFORing;
import com.meteor.extrabotany.common.item.equipment.bauble.ItemParkourRing;
import com.meteor.extrabotany.common.item.equipment.bauble.ItemWallJumpingRing;
import com.meteor.extrabotany.common.item.equipment.bauble.ItemWallRunningRing;
import com.meteor.extrabotany.common.item.equipment.bauble.ItemCoreGod;
import com.meteor.extrabotany.common.item.equipment.bauble.ItemRedScarf;
import com.meteor.extrabotany.common.item.equipment.bauble.ItemSuperCrown;
import com.meteor.extrabotany.common.item.equipment.bauble.ItemPureDaisyPendant;
import com.meteor.extrabotany.common.item.relic.ItemMasterManaRing;
import com.meteor.extrabotany.common.item.equipment.bauble.ItemDeathRing;
import com.meteor.extrabotany.common.item.equipment.bauble.ItemFrostStar;
import com.meteor.extrabotany.common.item.equipment.tool.ItemBinder;
import com.meteor.extrabotany.common.item.equipment.tool.ItemManaReader;
import net.minecraftforge.oredict.OreDictionary;
import net.minecraft.item.ItemStack;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.registries.IForgeRegistry;
import com.meteor.extrabotany.common.item.bonus.ItemCandyBag;
import com.meteor.extrabotany.common.item.bonus.ItemRewardBag943;
import com.meteor.extrabotany.common.item.bonus.ItemRewardBag;
import com.meteor.extrabotany.common.core.config.ConfigHandler;
import net.minecraftforge.registries.IForgeRegistryEntry;
import net.minecraftforge.event.RegistryEvent;
import net.minecraft.item.Item;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = "extrabotany")
public class ModItems
{
    public static final Item manaReader;
    public static final Item spiritFuel;
    public static final Item nightmareFuel;
    public static final Item material;
    public static final Item friedchicken;
    public static final Item gildedmashedpotato;
    public static final Item manadrink;
    public static final Item binder;
    public static final Item froststar;
    public static final Item deathring;
    public static final Item mastermanaring;
    public static final Item puredaisypendant;
    public static final Item supercrown;
    public static final Item redscarf;
    public static final Item godcore;
    public static final Item wallrunning;
    public static final Item walljumping;
    public static final Item parkour;
    public static final Item allforone;
    public static final Item elvenking;
    public static final Item foxear;
    public static final Item jingweifeather;
    public static final Item manadriverring;
    public static final Item hammermanasteel;
    public static final Item hammerelementium;
    public static final Item hammerterrasteel;
    public static final Item hammerultimate;
    public static final Item kinggarden;
    public static final Item camera;
    public static final Item orb;
    public static final Item failnaught;
    public static final Item excaliber;
    public static final Item judahoath;
    public static final Item silenteternity;
    public static final Item splashgrenade;
    public static final Item cocktail;
    public static final Item infinitewine;
    public static final Item treasure;
    public static final Item gaiarecord;
    public static final Item herrscherrecord;
    public static final Item manasteelshield;
    public static final Item terrasteelshield;
    public static final Item elementiumshield;
    public static final Item relicshield;
    public static final Item relics;
    public static final Item walkingcane;
    public static final Item magicfinger;
    public static final Item cmhelm;
    public static final Item cmchest;
    public static final Item cmleg;
    public static final Item cmboot;
    public static final Item cmhelmrevealing;
    public static final Item cmchestdarkened;
    public static final Item cosmhelm;
    public static final Item cosmchest;
    public static final Item cosmleg;
    public static final Item cosmboot;
    public static final Item coshelmrevealing;
    public static final Item swhelm;
    public static final Item swchest;
    public static final Item swleg;
    public static final Item swboot;
    public static final Item shadowkatana;
    public static final Item gshelm;
    public static final Item gschest;
    public static final Item gsleg;
    public static final Item gsboot;
    public static final Item flyingboat;
    public static final Item masterhandbag;
    public static final Item spearsubspace;
    public static final Item candy;
    public static final Item rewardbag;
    public static final Item candybag;
    public static final Item rewardbag943;
    public static final Item lens;
    public static final Item bottledflame;
    public static final Item bottledstar;
    public static final Item bottledpixie;
    public static final Item mask;
    public static final Item shotgun;
    public static final Item rewardbags;
    public static final Item firstfractal;
    
    @SubscribeEvent
    public static void registerItems(final RegistryEvent.Register<Item> evt) {
        final IForgeRegistry<Item> r = (IForgeRegistry<Item>)evt.getRegistry();
        r.register((IForgeRegistryEntry)ModItems.manaReader);
        r.register((IForgeRegistryEntry)ModItems.spiritFuel);
        r.register((IForgeRegistryEntry)ModItems.nightmareFuel);
        r.register((IForgeRegistryEntry)ModItems.material);
        r.register((IForgeRegistryEntry)ModItems.friedchicken);
        r.register((IForgeRegistryEntry)ModItems.froststar);
        r.register((IForgeRegistryEntry)ModItems.deathring);
        r.register((IForgeRegistryEntry)ModItems.hammermanasteel);
        r.register((IForgeRegistryEntry)ModItems.hammerelementium);
        r.register((IForgeRegistryEntry)ModItems.hammerterrasteel);
        r.register((IForgeRegistryEntry)ModItems.gildedmashedpotato);
        r.register((IForgeRegistryEntry)ModItems.hammerultimate);
        r.register((IForgeRegistryEntry)ModItems.binder);
        r.register((IForgeRegistryEntry)ModItems.kinggarden);
        r.register((IForgeRegistryEntry)ModItems.camera);
        r.register((IForgeRegistryEntry)ModItems.orb);
        r.register((IForgeRegistryEntry)ModItems.failnaught);
        r.register((IForgeRegistryEntry)ModItems.relics);
        r.register((IForgeRegistryEntry)ModItems.treasure);
        r.register((IForgeRegistryEntry)ModItems.gaiarecord);
        if (ConfigHandler.ENABLE_SHIELD) {
            r.register((IForgeRegistryEntry)ModItems.manasteelshield);
            r.register((IForgeRegistryEntry)ModItems.terrasteelshield);
            r.register((IForgeRegistryEntry)ModItems.elementiumshield);
        }
        r.register((IForgeRegistryEntry)ModItems.relicshield);
        r.register((IForgeRegistryEntry)ModItems.mastermanaring);
        r.register((IForgeRegistryEntry)ModItems.cmboot);
        r.register((IForgeRegistryEntry)ModItems.cmchest);
        r.register((IForgeRegistryEntry)ModItems.cmhelm);
        r.register((IForgeRegistryEntry)ModItems.cmleg);
        r.register((IForgeRegistryEntry)ModItems.cosmhelm);
        r.register((IForgeRegistryEntry)ModItems.cosmchest);
        r.register((IForgeRegistryEntry)ModItems.cosmleg);
        r.register((IForgeRegistryEntry)ModItems.cosmboot);
        r.register((IForgeRegistryEntry)ModItems.manadrink);
        r.register((IForgeRegistryEntry)ModItems.splashgrenade);
        r.register((IForgeRegistryEntry)ModItems.cocktail);
        r.register((IForgeRegistryEntry)ModItems.infinitewine);
        r.register((IForgeRegistryEntry)ModItems.flyingboat);
        r.register((IForgeRegistryEntry)ModItems.coshelmrevealing);
        r.register((IForgeRegistryEntry)ModItems.cmhelmrevealing);
        r.register((IForgeRegistryEntry)ModItems.swboot);
        r.register((IForgeRegistryEntry)ModItems.swchest);
        r.register((IForgeRegistryEntry)ModItems.swhelm);
        r.register((IForgeRegistryEntry)ModItems.swleg);
        r.register((IForgeRegistryEntry)ModItems.cmchestdarkened);
        r.register((IForgeRegistryEntry)ModItems.shadowkatana);
        r.register((IForgeRegistryEntry)ModItems.excaliber);
        r.register((IForgeRegistryEntry)ModItems.puredaisypendant);
        r.register((IForgeRegistryEntry)ModItems.supercrown);
        r.register((IForgeRegistryEntry)ModItems.redscarf);
        r.register((IForgeRegistryEntry)ModItems.masterhandbag);
        r.register((IForgeRegistryEntry)ModItems.spearsubspace);
        r.register((IForgeRegistryEntry)ModItems.godcore);
        r.register((IForgeRegistryEntry)ModItems.candy);
        r.register((IForgeRegistryEntry)ModItems.rewardbag);
        r.register((IForgeRegistryEntry)ModItems.candybag);
        r.register((IForgeRegistryEntry)ModItems.judahoath);
        r.register((IForgeRegistryEntry)ModItems.wallrunning);
        r.register((IForgeRegistryEntry)ModItems.walljumping);
        r.register((IForgeRegistryEntry)ModItems.parkour);
        r.register((IForgeRegistryEntry)ModItems.walkingcane);
        r.register((IForgeRegistryEntry)ModItems.allforone);
        r.register((IForgeRegistryEntry)ModItems.elvenking);
        r.register((IForgeRegistryEntry)ModItems.rewardbag943);
        r.register((IForgeRegistryEntry)ModItems.gshelm);
        r.register((IForgeRegistryEntry)ModItems.gschest);
        r.register((IForgeRegistryEntry)ModItems.gsleg);
        r.register((IForgeRegistryEntry)ModItems.gsboot);
        r.register((IForgeRegistryEntry)ModItems.foxear);
        r.register((IForgeRegistryEntry)ModItems.lens);
        r.register((IForgeRegistryEntry)ModItems.bottledflame);
        r.register((IForgeRegistryEntry)ModItems.bottledstar);
        r.register((IForgeRegistryEntry)ModItems.bottledpixie);
        r.register((IForgeRegistryEntry)ModItems.mask);
        r.register((IForgeRegistryEntry)ModItems.herrscherrecord);
        r.register((IForgeRegistryEntry)ModItems.jingweifeather);
        r.register((IForgeRegistryEntry)ModItems.manadriverring);
        r.register((IForgeRegistryEntry)ModItems.magicfinger);
        r.register((IForgeRegistryEntry)ModItems.silenteternity);
        r.register((IForgeRegistryEntry)ModItems.rewardbags);
        r.register((IForgeRegistryEntry)ModItems.firstfractal);
        registerOreDictionary();
        if (ConfigHandler.REWARDBAG1.length > 0) {
            for (int i = 0; i < ConfigHandler.REWARDBAG1.length; ++i) {
                ItemRewardBag.parseItems(ConfigHandler.REWARDBAG1[i], ItemRewardBag.categoryA);
            }
        }
        if (ConfigHandler.REWARDBAG2.length > 0) {
            for (int i = 0; i < ConfigHandler.REWARDBAG2.length; ++i) {
                ItemRewardBag.parseItems(ConfigHandler.REWARDBAG2[i], ItemRewardBag.categoryB);
            }
        }
        if (ConfigHandler.REWARDBAG3.length > 0) {
            for (int i = 0; i < ConfigHandler.REWARDBAG3.length; ++i) {
                ItemRewardBag.parseItems(ConfigHandler.REWARDBAG3[i], ItemRewardBag.categoryC);
            }
        }
        if (ConfigHandler.REWARDBAG4.length > 0) {
            for (int i = 0; i < ConfigHandler.REWARDBAG4.length; ++i) {
                ItemRewardBag.parseItems(ConfigHandler.REWARDBAG4[i], ItemRewardBag.categoryD);
            }
        }
        if (ConfigHandler.REWARDBAG5.length > 0) {
            for (int i = 0; i < ConfigHandler.REWARDBAG5.length; ++i) {
                ItemRewardBag.parseItems(ConfigHandler.REWARDBAG5[i], ItemRewardBag943.categorysE);
            }
        }
        if (ConfigHandler.REWARDBAG6.length > 0) {
            for (int i = 0; i < ConfigHandler.REWARDBAG6.length; ++i) {
                ItemRewardBag.parseItems(ConfigHandler.REWARDBAG6[i], ItemCandyBag.category);
            }
        }
    }
    
    private static void registerOreDictionary() {
        OreDictionary.registerOre("ingotPhotonium", new ItemStack(ModItems.material, 1, 8));
        OreDictionary.registerOre("ingotShadowium", new ItemStack(ModItems.material, 1, 5));
        OreDictionary.registerOre("ingotOrichalcos", new ItemStack(ModItems.material, 1, 1));
        OreDictionary.registerOre("goldweave", new ItemStack(ModItems.material, 1, 7));
        for (int i = 0; i < 5; ++i) {
            OreDictionary.registerOre("coreGod", new ItemStack(ModItems.godcore, 1, i));
        }
    }
    
    static {
        manaReader = new ItemManaReader();
        spiritFuel = (Item)new ItemSpiritFuel();
        nightmareFuel = (Item)new ItemNightmareFuel();
        material = new ItemMaterial();
        friedchicken = (Item)new ItemFriedChicken();
        gildedmashedpotato = (Item)new ItemGildedMashedPotato();
        manadrink = (Item)new ItemManaDrink();
        binder = new ItemBinder();
        froststar = new ItemFrostStar();
        deathring = new ItemDeathRing();
        mastermanaring = new ItemMasterManaRing();
        puredaisypendant = new ItemPureDaisyPendant();
        supercrown = new ItemSuperCrown();
        redscarf = new ItemRedScarf();
        godcore = new ItemCoreGod();
        wallrunning = new ItemWallRunningRing();
        walljumping = new ItemWallJumpingRing();
        parkour = new ItemParkourRing();
        allforone = new ItemAFORing();
        elvenking = new ItemElvenKingRing();
        foxear = new ItemFoxEar();
        jingweifeather = new ItemJingweiFeather();
        manadriverring = new ItemManaDriverRing();
        hammermanasteel = (Item)new ItemHammer("manasteelhammer", ExtraBotanyAPI.manasteelHammer);
        hammerelementium = (Item)new ItemHammer("elementiumhammer", ExtraBotanyAPI.elementiumHammer);
        hammerterrasteel = (Item)new ItemHammer("terrasteelhammer", ExtraBotanyAPI.terrasteelHammer);
        hammerultimate = (Item)new ItemHammerUltimate();
        kinggarden = new ItemKingGarden();
        camera = new ItemCamera();
        orb = new ItemNatureOrb();
        failnaught = (Item)new ItemFailnaught();
        excaliber = (Item)new ItemExcaliber();
        judahoath = new ItemJudahOath();
        silenteternity = new ItemSilentEternity();
        splashgrenade = new ItemBrewSplashGrenade();
        cocktail = new ItemBrewCocktail();
        infinitewine = new ItemBrewInfiniteWine();
        treasure = new ItemTreasure();
        gaiarecord = (Item)new ItemRecordA();
        herrscherrecord = (Item)new ItemRecordB();
        manasteelshield = (Item)new ItemManasteelShield();
        terrasteelshield = (Item)new ItemTerrasteelShield();
        elementiumshield = (Item)new ItemElementiumShield();
        relicshield = (Item)new ItemAchilleshield();
        relics = new ItemBuddhistRelics();
        walkingcane = new ItemWalkingCane();
        magicfinger = new ItemMagicFinger();
        cmhelm = (Item)new ItemCombatMaidHelm();
        cmchest = (Item)new ItemCombatMaidChest();
        cmleg = (Item)new ItemCombatMaidLegs();
        cmboot = (Item)new ItemCombatMaidBoots();
        cmhelmrevealing = (Item)new ItemCombatMaidHelmRevealing();
        cmchestdarkened = (Item)new ItemCombatMaidChestDarkened();
        cosmhelm = (Item)new ItemCosmeticMaidHelm();
        cosmchest = (Item)new ItemCosmeticMaidChest();
        cosmleg = (Item)new ItemCosmeticMaidLegs();
        cosmboot = (Item)new ItemCosmeticMaidBoots();
        coshelmrevealing = (Item)new ItemCosmeticMaidHelmRevealing();
        swhelm = (Item)new ItemShadowWarriorHelm();
        swchest = (Item)new ItemShadowWarriorChest();
        swleg = (Item)new ItemShadowWarriorLegs();
        swboot = (Item)new ItemShadowWarriorBoots();
        shadowkatana = (Item)new ItemShadowKatana();
        gshelm = (Item)new ItemGoblinSlayerHelm();
        gschest = (Item)new ItemGoblinSlayerChest();
        gsleg = (Item)new ItemGoblinSlayerLegs();
        gsboot = (Item)new ItemGoblinSlayerBoots();
        flyingboat = new ItemFlyingBoat();
        masterhandbag = new ItemMasterHandbag();
        spearsubspace = new ItemSpearSubspace();
        candy = (Item)new ItemHalloweenCandy();
        rewardbag = new ItemRewardBag();
        candybag = new ItemCandyBag();
        rewardbag943 = new ItemRewardBag943();
        lens = new ItemLens();
        bottledflame = new ItemBottledFlame();
        bottledstar = new ItemBottledStar();
        bottledpixie = new ItemBottledPixie();
        mask = new ItemCosmetic();
        shotgun = new ItemPhotonShotgun();
        rewardbags = new ItemRewardBagSpecial();
        firstfractal = (Item)new ItemFirstFractal();
    }
}
