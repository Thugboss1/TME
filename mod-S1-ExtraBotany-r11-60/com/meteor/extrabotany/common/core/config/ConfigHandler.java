// 
// Decompiled by Procyon v0.6.0
// 

package com.meteor.extrabotany.common.core.config;

import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.client.event.ConfigChangedEvent;
import net.minecraftforge.common.config.Property;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import net.minecraftforge.common.config.Configuration;

public class ConfigHandler
{
    public static final ConfigHandler INSTANCE;
    public static Configuration CONFIG;
    public static int CRAFTING_STRIKES;
    public static int EFF_OMNIVIOLET;
    public static int BOOK_BURNTIME;
    public static int WRITTENBOOK_BURNTIME;
    public static int EFF_BELLFLOWER;
    public static int BASEY;
    public static int EFF_BLOODYENCHANTRESS;
    public static int BLOOD_BURNTIME;
    public static int EFF_MOONBLESS;
    public static int EFF_SUNBLESS;
    public static int EFF_TINKLE;
    public static int EFF_STONESIA;
    public static double EFF_GEMINIORCHID;
    public static double EFF_ELDELWEISS;
    public static int ANNOYINGFLOWER_COST;
    public static int TICKS;
    public static int TIMES;
    public static int BASECOST;
    public static int PERCOST;
    public static int CONSUMESPEED;
    public static int SPEED;
    public static boolean LP_STONESIA;
    public static boolean LP_BELLFLOWER;
    public static boolean LP_OMNIVIOLET;
    public static boolean LP_TINKLE;
    public static int RL_BASEGEN;
    public static int RL_BURNTIME;
    public static int RL_EFF;
    public static int RL_COOLDOWN;
    public static int RL_CD;
    public static int RL_BASEY;
    public static int EO_RANGE;
    public static int EO_COST;
    public static int EO_SPEED;
    public static int MB_SPEED;
    public static boolean GAIA_ENABLE;
    public static boolean GAIA_DISARM;
    public static boolean GAIA_SMASH;
    public static boolean GAIA_DIVINEJUDGE;
    public static boolean ENABLE_AF;
    public static boolean ENABLE_EO;
    public static boolean ENABLE_ML;
    public static boolean ENABLE_SL;
    public static boolean ENABLE_BF;
    public static boolean ENABLE_BE;
    public static boolean ENABLE_MB;
    public static boolean ENABLE_OV;
    public static boolean ENABLE_RL;
    public static boolean ENABLE_SS;
    public static boolean ENABLE_SB;
    public static boolean ENABLE_TK;
    public static boolean ENABLE_EW;
    public static boolean ENABLE_MT;
    public static boolean ENABLE_GO;
    public static boolean ENABLE_NF;
    public static boolean ENABLE_TOOLTIP;
    public static boolean ENABLE_SHIELD;
    public static int MG_MAXENERGY;
    public static int MG_CONVERT;
    public static int MG_TRANSFERSPEED;
    public static boolean DISABLE_MANAGENERATOR;
    public static boolean DISABLE_MANALIQUEFICATION;
    public static boolean ENABLE_WAILAPOOL;
    public static boolean ENABLE_WAILAMANAGEN;
    public static boolean ENABLE_WAILAMANABUFFER;
    public static boolean ENABLE_WAILAMANALIQUE;
    public static boolean ENABLE_CASUPPORT;
    public static boolean ENABLE_TOP;
    public static boolean ENABLE_FEATURES;
    public static boolean ENABLE_HERRSCHER;
    public static boolean ENABLE_ADS;
    public static boolean ENABLE_CANDYBAGDROP;
    public static boolean DISABLE_ADVANCEMENTREQUIREMENT;
    public static double CANDYBAG_DROPCHANCE;
    public static double PARTICLE;
    public static String[] WHITELIST;
    public static String[] REWARDBAG1;
    public static String[] REWARDBAG2;
    public static String[] REWARDBAG3;
    public static String[] REWARDBAG4;
    public static String[] REWARDBAG5;
    public static String[] REWARDBAG6;
    public static boolean ENABLE_TRUEDAMAGE;
    public static boolean ENABLE_ILLEGALACTION;
    
    public void loadConfig(final FMLPreInitializationEvent event) {
        (ConfigHandler.CONFIG = new Configuration(event.getSuggestedConfigurationFile())).load();
        this.syncConfigs();
    }
    
    private void syncConfigs() {
        String desc = "Whether to enable Waila Support for Mana Pool. Default is true. Require MC restart.";
        ConfigHandler.ENABLE_WAILAPOOL = loadPropBool("waila.pool", desc, ConfigHandler.ENABLE_WAILAPOOL);
        desc = "Whether to enable Waila Support for Flux Manafield. Default is true. Require MC restart.";
        ConfigHandler.ENABLE_WAILAMANAGEN = loadPropBool("waila.managenerator", desc, ConfigHandler.ENABLE_WAILAMANAGEN);
        desc = "Whether to enable Waila Support for Mana Buffer. Default is true. Require MC restart.";
        ConfigHandler.ENABLE_WAILAMANABUFFER = loadPropBool("waila.manabuffer", desc, ConfigHandler.ENABLE_WAILAMANABUFFER);
        desc = "Whether to enable Waila Support for Mana Liquefaction Device. Default is true. Require MC restart.";
        ConfigHandler.ENABLE_WAILAMANALIQUE = loadPropBool("waila.manaliquefaction", desc, ConfigHandler.ENABLE_WAILAMANALIQUE);
        desc = "Whether to enable The One Probe Support. Default is true. Require MC restart.";
        ConfigHandler.ENABLE_TOP = loadPropBool("enable.topsupport", desc, ConfigHandler.ENABLE_TOP);
        desc = "Whether to enable Flux Manafield. Default is true.";
        ConfigHandler.DISABLE_MANAGENERATOR = loadPropBool("enable.managenerator", desc, ConfigHandler.DISABLE_MANAGENERATOR);
        desc = "Whether to enable Mana Liquefaction Device. Default is true.";
        ConfigHandler.DISABLE_MANALIQUEFICATION = loadPropBool("enable.manaliquefaction", desc, ConfigHandler.DISABLE_MANALIQUEFICATION);
        desc = "Whether to enable the Summoning of Gaia Guardian III. Default is true.";
        ConfigHandler.GAIA_ENABLE = loadPropBool("enable.gaiaspawning", desc, ConfigHandler.GAIA_ENABLE);
        desc = "Whether Gaia Guardian III will disarm or not. Default is true.";
        ConfigHandler.GAIA_DISARM = loadPropBool("enable.gaiadisarm", desc, ConfigHandler.GAIA_DISARM);
        desc = "Whether Gaia Guardian III will destroy other mod's blocks. Default is false.";
        ConfigHandler.GAIA_SMASH = loadPropBool("enable.gaiasmash", desc, ConfigHandler.GAIA_SMASH);
        desc = "Whether Gaia Guardian III will release Divine Judge. Default is true.";
        ConfigHandler.GAIA_DIVINEJUDGE = loadPropBool("enable.divinejudge", desc, ConfigHandler.GAIA_DIVINEJUDGE);
        desc = "Amount of Particles during Gaia Guardian III fight. Default is 100%.";
        ConfigHandler.PARTICLE = loadPropDouble("gaia.particle", desc, ConfigHandler.PARTICLE);
        desc = "Whether Monster will have the chance to hold a Halloween Candy Night when spawning. Default is true.";
        ConfigHandler.ENABLE_CANDYBAGDROP = loadPropBool("enable.candybag", desc, ConfigHandler.ENABLE_CANDYBAGDROP);
        desc = "The Chance a monster will hold a Halloween Candy Night. Default is 2%.";
        ConfigHandler.CANDYBAG_DROPCHANCE = loadPropDouble("chance.candybag", desc, ConfigHandler.CANDYBAG_DROPCHANCE);
        desc = "Whether to enable Construct's Armory Compat. Default is false.";
        ConfigHandler.ENABLE_CASUPPORT = loadPropBool("enable.ca", desc, ConfigHandler.ENABLE_CASUPPORT);
        desc = "Whether to enable Herrscher of The Void. Default is true.";
        ConfigHandler.ENABLE_HERRSCHER = loadPropBool("enable.herrscher", desc, ConfigHandler.ENABLE_HERRSCHER);
        desc = "Whether to enable Advertisement Message. Default is true.";
        ConfigHandler.ENABLE_ADS = loadPropBool("enable.advertisement", desc, ConfigHandler.ENABLE_ADS);
        desc = "Whether to enable True Damage. Set false to make all true damage become normal one.Default is true.";
        ConfigHandler.ENABLE_TRUEDAMAGE = loadPropBool("enable.truedamage", desc, ConfigHandler.ENABLE_TRUEDAMAGE);
        desc = "Whether to disable advancement requirement for relics. Set true to make all relics no longer require advancements.Default is false.";
        ConfigHandler.DISABLE_ADVANCEMENTREQUIREMENT = loadPropBool("disable.advancementrequirement", desc, ConfigHandler.DISABLE_ADVANCEMENTREQUIREMENT);
        desc = "Whether to disable spam in logs. Set false to disable it.";
        ConfigHandler.ENABLE_FEATURES = loadPropBool("enable.features", desc, ConfigHandler.ENABLE_FEATURES);
        desc = "Whether to enable that there can be more people than when the boss is summoned. Set true to enable it";
        ConfigHandler.ENABLE_ILLEGALACTION = loadPropBool("enable.illegalpeople", desc, ConfigHandler.ENABLE_ILLEGALACTION);
        ConfigHandler.WHITELIST = ConfigHandler.CONFIG.getStringList("GaiaIII Disarm Whitelist", "general", new String[0], "syntax: modid:name or modid:name:meta");
        final String descReward = "syntax: modid:name:weight or modid:name:weight:meta or modid:name:weight:meta:stacksize";
        ConfigHandler.REWARDBAG1 = ConfigHandler.CONFIG.getStringList("Reward Bag A list", "general", new String[] { "botania:petal:6:0:6", "botania:petal:6:1:6", "botania:petal:6:2:6", "botania:petal:6:3:6", "botania:petal:6:4:6", "botania:petal:6:5:6", "botania:petal:6:6:6", "botania:petal:6:7:6", "botania:petal:6:8:6", "botania:petal:6:9:6", "botania:petal:6:10:6", "botania:petal:6:11:6", "botania:petal:6:12:6", "botania:petal:6:13:6", "botania:petal:6:14:6", "botania:petal:6:15:6" }, descReward);
        ConfigHandler.REWARDBAG2 = ConfigHandler.CONFIG.getStringList("Reward Bag B list", "general", new String[] { "botania:rune:8:0:2", "botania:rune:8:1:2", "botania:rune:8:2:2", "botania:rune:8:3:2", "botania:rune:5:4", "botania:rune:5:5", "botania:rune:5:6", "botania:rune:5:7", "botania:rune:3:8", "botania:rune:3:9", "botania:rune:3:10", "botania:rune:3:11", "botania:rune:3:12", "botania:rune:3:13", "botania:rune:3:14", "botania:rune:3:15" }, descReward);
        ConfigHandler.REWARDBAG3 = ConfigHandler.CONFIG.getStringList("Reward Bag C list", "general", new String[] { "botania:manaresource:15:0:4", "botania:manaresource:15:1:4", "botania:manaresource:15:2:4", "botania:manaresource:9:4", "botania:manaresource:10:23:8", "botania:manaresource:7:14", "botania:manaresource:8:5:3", "botania:manaresource:11:7:3", "botania:manaresource:11:8:3", "botania:manaresource:11:9:3", "extrabotany:material:1:3" }, descReward);
        ConfigHandler.REWARDBAG4 = ConfigHandler.CONFIG.getStringList("Reward Bag D list", "general", new String[] { "minecraft:iron_ingot:36:0:4", "minecraft:diamond:18:0:1", "minecraft:coal:40:0:6", "minecraft:gold_ingot:24:0:4", "minecraft:ender_pearl:20:0:4", "minecraft:redstone:22:0:8", "botania:blacklotus:16:0:2", "botania:overgrowthseed:12:0:1", "extrabotany:buddhistrelics:1" }, descReward);
        ConfigHandler.REWARDBAG5 = ConfigHandler.CONFIG.getStringList("Reward Bag E list", "general", new String[] { "extrabotany:rewardbag:33:0:16", "extrabotany:rewardbag:23:1:10", "extrabotany:rewardbag:13:2:6", "extrabotany:rewardbag:13:3:6", "botania:manaresource:23:14", "botania:manaresource:20:4:5", "extrabotany:material:45:6", "extrabotany:material:1:3" }, descReward);
        ConfigHandler.REWARDBAG6 = ConfigHandler.CONFIG.getStringList("Candy Bag list", "general", new String[] { "extrabotany:candy:25:0:3", "extrabotany:candy:25:1:3", "extrabotany:candy:25:2:3", "minecraft:pumpkin_pie:15", "minecraft:gold_ingot:10", "minecraft:golden_apple:1:1" }, descReward);
        ConfigHandler.ENABLE_AF = ConfigHandler.CONFIG.get("enable flowers", "annoying flower", true).getBoolean(true);
        ConfigHandler.ENABLE_EO = ConfigHandler.CONFIG.get("enable flowers", "enchanted orchid", true).getBoolean(true);
        ConfigHandler.ENABLE_ML = ConfigHandler.CONFIG.get("enable flowers", "manalinkium", true).getBoolean(true);
        ConfigHandler.ENABLE_SL = ConfigHandler.CONFIG.get("enable flowers", "stardust lotus", true).getBoolean(true);
        ConfigHandler.ENABLE_BF = ConfigHandler.CONFIG.get("enable flowers", "bell flower", true).getBoolean(true);
        ConfigHandler.ENABLE_BE = ConfigHandler.CONFIG.get("enable flowers", "bloody enchantress", true).getBoolean(true);
        ConfigHandler.ENABLE_MB = ConfigHandler.CONFIG.get("enable flowers", "moonlight lily", true).getBoolean(true);
        ConfigHandler.ENABLE_OV = ConfigHandler.CONFIG.get("enable flowers", "omniviolet", true).getBoolean(true);
        ConfigHandler.ENABLE_RL = ConfigHandler.CONFIG.get("enable flowers", "reikar lily", true).getBoolean(true);
        ConfigHandler.ENABLE_SS = ConfigHandler.CONFIG.get("enable flowers", "stonesia", true).getBoolean(true);
        ConfigHandler.ENABLE_SB = ConfigHandler.CONFIG.get("enable flowers", "sunshine lily", true).getBoolean(true);
        ConfigHandler.ENABLE_TK = ConfigHandler.CONFIG.get("enable flowers", "tinkle flower", true).getBoolean(true);
        ConfigHandler.ENABLE_EW = ConfigHandler.CONFIG.get("enable flowers", "edelweiss", true).getBoolean(true);
        ConfigHandler.ENABLE_MT = ConfigHandler.CONFIG.get("enable flowers", "mirrowtunia", true).getBoolean(true);
        ConfigHandler.ENABLE_GO = ConfigHandler.CONFIG.get("enable flowers", "geminiorchid", true).getBoolean(true);
        ConfigHandler.ENABLE_NF = ConfigHandler.CONFIG.get("enable flowers", "necrofleur", true).getBoolean(true);
        ConfigHandler.ENABLE_SHIELD = ConfigHandler.CONFIG.get("enable shields", "enable non-relic shields", true).getBoolean(true);
        ConfigHandler.MG_MAXENERGY = ConfigHandler.CONFIG.getInt("max energy stored", "flux manafield", 40000, 1, Integer.MAX_VALUE, "");
        ConfigHandler.MG_CONVERT = ConfigHandler.CONFIG.getInt("1000 FE converts to how much. Default is 99", "flux manafield", 99, 1, Integer.MAX_VALUE, "");
        ConfigHandler.MG_TRANSFERSPEED = ConfigHandler.CONFIG.getInt("the speed it transfer mana to spreader", "flux manafield", 200, 1, Integer.MAX_VALUE, "");
        ConfigHandler.CRAFTING_STRIKES = ConfigHandler.CONFIG.getInt("pedestal", "strike times", 5, 1, Integer.MAX_VALUE, "");
        ConfigHandler.EFF_OMNIVIOLET = ConfigHandler.CONFIG.getInt("mana per tick", "omniviolet", 8, 1, Integer.MAX_VALUE, "");
        ConfigHandler.BOOK_BURNTIME = ConfigHandler.CONFIG.getInt("book burn time", "omniviolet", 50, 1, Integer.MAX_VALUE, "");
        ConfigHandler.WRITTENBOOK_BURNTIME = ConfigHandler.CONFIG.getInt("written book burn time", "omniviolet", 65, 1, Integer.MAX_VALUE, "");
        ConfigHandler.LP_OMNIVIOLET = ConfigHandler.CONFIG.get("omniviolet", "enable catalysis", true).getBoolean(true);
        ConfigHandler.EFF_BELLFLOWER = ConfigHandler.CONFIG.getInt("efficiency", "bell flower", 11, 1, Integer.MAX_VALUE, "");
        ConfigHandler.BASEY = ConfigHandler.CONFIG.getInt("base Y to work", "bell flower", 100, 1, Integer.MAX_VALUE, "");
        ConfigHandler.LP_BELLFLOWER = ConfigHandler.CONFIG.get("bell flower", "enable catalysis", true).getBoolean(true);
        ConfigHandler.EFF_BLOODYENCHANTRESS = ConfigHandler.CONFIG.getInt("mana per tick", "bloodyenchantress", 22, 1, Integer.MAX_VALUE, "");
        ConfigHandler.BLOOD_BURNTIME = ConfigHandler.CONFIG.getInt("blood burn time", "bloodyenchantress", 20, 1, Integer.MAX_VALUE, "");
        ConfigHandler.EFF_MOONBLESS = ConfigHandler.CONFIG.getInt("mana per tick", "moonbless", 1, 1, Integer.MAX_VALUE, "");
        ConfigHandler.EFF_SUNBLESS = ConfigHandler.CONFIG.getInt("mana per tick", "sunbless", 1, 1, Integer.MAX_VALUE, "");
        ConfigHandler.EFF_TINKLE = ConfigHandler.CONFIG.getInt("efficiency", "tinkle flower", 30, 1, Integer.MAX_VALUE, "");
        ConfigHandler.LP_TINKLE = ConfigHandler.CONFIG.get("tinkle flower", "enable catalysis", true).getBoolean(true);
        ConfigHandler.EFF_STONESIA = ConfigHandler.CONFIG.getInt("mana per tick", "stonesia", 5, 1, Integer.MAX_VALUE, "");
        ConfigHandler.LP_STONESIA = ConfigHandler.CONFIG.get("stonesia", "enable catalysis", true).getBoolean(true);
        ConfigHandler.ANNOYINGFLOWER_COST = ConfigHandler.CONFIG.getInt("mana cost for fishing", "annoying flower", 150, 1, Integer.MAX_VALUE, "");
        ConfigHandler.TICKS = ConfigHandler.CONFIG.getInt("interval bewteen fishing", "annoying flower", 600, 1, Integer.MAX_VALUE, "");
        ConfigHandler.TIMES = ConfigHandler.CONFIG.getInt("times fried chicken leg add", "annoying flower", 3, 1, Integer.MAX_VALUE, "");
        ConfigHandler.BASECOST = ConfigHandler.CONFIG.getInt("mana cost at least", "stardust lotus", 20000, 1, Integer.MAX_VALUE, "");
        ConfigHandler.PERCOST = ConfigHandler.CONFIG.getInt("mana cost per meter", "stardust lotus", 150, 1, Integer.MAX_VALUE, "");
        ConfigHandler.CONSUMESPEED = ConfigHandler.CONFIG.getInt("mana consumed per tick", "stardust lotus", 800, 1, 100000, "");
        ConfigHandler.SPEED = ConfigHandler.CONFIG.getInt("mana transfered per tick", "manalinkium", 400, 1, Integer.MAX_VALUE, "");
        ConfigHandler.RL_BASEGEN = ConfigHandler.CONFIG.getInt("mana based generated per lightning", "reikarlily", 12000, 1, Integer.MAX_VALUE, "");
        ConfigHandler.RL_BURNTIME = ConfigHandler.CONFIG.getInt("burntime for each lightning", "reikarlily", 1500, 1, Integer.MAX_VALUE, "");
        ConfigHandler.RL_EFF = ConfigHandler.CONFIG.getInt("mana pertick", "reikarlily", 45, 1, Integer.MAX_VALUE, "");
        ConfigHandler.RL_COOLDOWN = ConfigHandler.CONFIG.getInt("cooldown after consuming lightning", "reikarlily", 3600, 1, Integer.MAX_VALUE, "");
        ConfigHandler.RL_CD = ConfigHandler.CONFIG.getInt("cooldown after a lightning summoned by itself", "reikarlily", 3600, 1, Integer.MAX_VALUE, "");
        ConfigHandler.RL_BASEY = ConfigHandler.CONFIG.getInt("the lower base y, the higher chance it will summon lightning", "reikarlily", 64, 1, Integer.MAX_VALUE, "");
        ConfigHandler.EO_COST = ConfigHandler.CONFIG.getInt("mana cost for each enchanted soil", "enchantedorchid", 200000, 1, Integer.MAX_VALUE, "");
        ConfigHandler.EO_SPEED = ConfigHandler.CONFIG.getInt("the speed of mana consuming", "enchantedorchid", 400, 1, 10000, "");
        ConfigHandler.EO_RANGE = ConfigHandler.CONFIG.getInt("transform range", "enchantedorchid", 4, 1, Integer.MAX_VALUE, "");
        ConfigHandler.MB_SPEED = ConfigHandler.CONFIG.getInt("mana transfer speed", "mana buffer", 400, 1, Integer.MAX_VALUE, "");
        ConfigHandler.ENABLE_TOOLTIP = ConfigHandler.CONFIG.get("Tooltips", "enable mana visualization", true).getBoolean(true);
        ConfigHandler.EFF_GEMINIORCHID = ConfigHandler.CONFIG.getFloat("efficiency", "geminiorchid", 1.0f, 0.0f, 2.14748365E9f, "");
        ConfigHandler.EFF_ELDELWEISS = ConfigHandler.CONFIG.getFloat("efficiency", "edelweiss", 1.0f, 0.0f, 2.14748365E9f, "");
        if (ConfigHandler.CONFIG.hasChanged()) {
            ConfigHandler.CONFIG.save();
        }
    }
    
    public static int loadPropInt(final String propName, final String desc, final int default_) {
        final Property prop = ConfigHandler.CONFIG.get("general", "extrabotany.config." + propName, default_);
        prop.setComment(desc);
        return prop.getInt(default_);
    }
    
    public static double loadPropDouble(final String propName, final String desc, final double default_) {
        final Property prop = ConfigHandler.CONFIG.get("general", "extrabotany.config." + propName, default_);
        prop.setComment(desc);
        return prop.getDouble(default_);
    }
    
    public static boolean loadPropBool(final String propName, final String desc, final boolean default_) {
        final Property prop = ConfigHandler.CONFIG.get("general", "extrabotany.config." + propName, default_);
        prop.setComment(desc);
        return prop.getBoolean(default_);
    }
    
    @SubscribeEvent
    public void onConfigChanged(final ConfigChangedEvent.OnConfigChangedEvent event) {
        if (event.getModID().equals("extrabotany")) {
            this.syncConfigs();
        }
    }
    
    static {
        INSTANCE = new ConfigHandler();
        ConfigHandler.GAIA_ENABLE = true;
        ConfigHandler.GAIA_DISARM = true;
        ConfigHandler.GAIA_SMASH = false;
        ConfigHandler.GAIA_DIVINEJUDGE = true;
        ConfigHandler.DISABLE_MANAGENERATOR = false;
        ConfigHandler.DISABLE_MANALIQUEFICATION = false;
        ConfigHandler.ENABLE_WAILAPOOL = false;
        ConfigHandler.ENABLE_WAILAMANAGEN = false;
        ConfigHandler.ENABLE_WAILAMANABUFFER = false;
        ConfigHandler.ENABLE_WAILAMANALIQUE = false;
        ConfigHandler.ENABLE_CASUPPORT = false;
        ConfigHandler.ENABLE_TOP = false;
        ConfigHandler.ENABLE_FEATURES = true;
        ConfigHandler.ENABLE_HERRSCHER = true;
        ConfigHandler.ENABLE_ADS = true;
        ConfigHandler.ENABLE_CANDYBAGDROP = true;
        ConfigHandler.DISABLE_ADVANCEMENTREQUIREMENT = false;
        ConfigHandler.CANDYBAG_DROPCHANCE = 0.019999999552965164;
        ConfigHandler.PARTICLE = 1.0;
        ConfigHandler.WHITELIST = new String[0];
        ConfigHandler.REWARDBAG1 = new String[0];
        ConfigHandler.REWARDBAG2 = new String[0];
        ConfigHandler.REWARDBAG3 = new String[0];
        ConfigHandler.REWARDBAG4 = new String[0];
        ConfigHandler.REWARDBAG5 = new String[0];
        ConfigHandler.REWARDBAG6 = new String[0];
        ConfigHandler.ENABLE_TRUEDAMAGE = true;
        ConfigHandler.ENABLE_ILLEGALACTION = false;
    }
}
