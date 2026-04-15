// 
// Decompiled by Procyon v0.6.0
// 

package com.meteor.extrabotany.common.lib;

import net.minecraft.util.ResourceLocation;

public class LibAdvancements
{
    public static final String PREFIX = "main/";
    @Deprecated
    public static final String RELICSHIELD_CRAFT = "achilleshieldCraft";
    @Deprecated
    public static final String ALLSTATS = "allStats";
    @Deprecated
    public static final String ANNOYINGDOG_SUMMON = "annoyingdogSummon";
    @Deprecated
    public static final String ARMORSET_COMBAT = "armorsetCombat";
    @Deprecated
    public static final String ARMORSET_COS = "armorsetCos";
    @Deprecated
    public static final String ARMORSET_GS = "armorsetGS";
    @Deprecated
    public static final String ARMORSET_SW = "armorsetSW";
    @Deprecated
    public static final String BLOODYENCHANTRESS_USE = "bloodyenchantressUse";
    @Deprecated
    public static final String BOTTLESET = "bottleSet";
    @Deprecated
    public static final String BUDDHISTRELICS = "buddhistRelics";
    @Deprecated
    public static final String CAMERA_CRAFT = "cameraCraft";
    @Deprecated
    public static final String COREGOD = "coregodCraft";
    @Deprecated
    public static final String ENDGAME_GOAL = "endgameGoal";
    @Deprecated
    public static final String EXCALIBER = "excaliberCraft";
    @Deprecated
    public static final String FAILNAUGHT_CRAFT = "failnaughtCraft";
    @Deprecated
    public static final String FRAGMENT_FORGE = "fragmentForge";
    @Deprecated
    public static final String GAIA_DEFEAT = "gaiaDefeat";
    @Deprecated
    public static final String HERRSCHER_DEFEAT = "herrscherDefeat";
    @Deprecated
    public static final String INFINITEWINE = "infinitewineCraft";
    @Deprecated
    public static final String JINGWEIFEATHER = "jingweifeatherGet";
    @Deprecated
    public static final String KINGGARDEN_USE = "kinggardenCraft";
    @Deprecated
    public static final String LANDMINE_ACTIVE = "landmineActive";
    @Deprecated
    public static final String LUCKYDRAW = "luckyDraw";
    @Deprecated
    public static final String MAGICFINGERGET = "magicfingerGet";
    @Deprecated
    public static final String MANABUFFER_CRAFT = "manabufferCraft";
    @Deprecated
    public static final String MANADRIVERRING = "manadriverGet";
    @Deprecated
    public static final String MANALINKIUM_USE = "manalinkiumUse";
    @Deprecated
    public static final String MANAREADER_CRAFT = "manareaderCraft";
    @Deprecated
    public static final String MASTERMANARING_CRAFT = "mastermanaringCraft";
    @Deprecated
    public static final String MASTERMANARING_FILL = "mastermanaringFill";
    @Deprecated
    public static final String MUSIC_ALL = "musicAll";
    @Deprecated
    public static final String NATUREORB_CRAFT = "natureorbCraft";
    @Deprecated
    public static final String NEWKNOWLEDGE_UNLOCK = "newknowledgeUnlock";
    @Deprecated
    public static final String NIGHTMAREFUEL_EATING = "nightmarefuelEating";
    @Deprecated
    public static final String ONEPUCHMAN = "onepunchMan";
    @Deprecated
    public static final String PEDESTAL_CRAFT = "pedestalCraft";
    @Deprecated
    public static final String POSBINDER_CRAFT = "posbinderCraft";
    @Deprecated
    public static final String RINGSET = "ringSet";
    @Deprecated
    public static final String SPEARSUBSPACE = "spearsubspaceCraft";
    @Deprecated
    public static final String STARDUSTLOTUS_TELEPORT = "stardustlotusTeleport";
    @Deprecated
    public static final String TINKLE_USE = "tinkleUse";
    @Deprecated
    public static final String ULTIMATEHAMMER_CRAFT = "ultimatehammerCraft";
    @Deprecated
    public static final String ULTIMATEHAMMER_UPGRADE = "ultimatehammerUpgrade";
    @Deprecated
    public static final String FIRSTFRACTAL_CRAFT = "firstfractalCraft";
    @Deprecated
    public static final String JUDAHOATH = "judahoathCraft";
    public static final ResourceLocation RELICSHIELD_CRAFT_ID;
    public static final ResourceLocation ALL_STATS_ID;
    public static final ResourceLocation ANNOYING_DOG_SUMMON_ID;
    public static final ResourceLocation ARMORSET_COMBAT_ID;
    public static final ResourceLocation ARMORSET_COS_ID;
    public static final ResourceLocation ARMORSET_GS_ID;
    public static final ResourceLocation ARMORSET_SW_ID;
    public static final ResourceLocation BLOODY_ENCHANTRESS_USE_ID;
    public static final ResourceLocation BOTTLE_SET_ID;
    public static final ResourceLocation BUDDHIST_RELICS_ID;
    public static final ResourceLocation CAMERA_CRAFT_ID;
    public static final ResourceLocation CORE_GOD_ID;
    public static final ResourceLocation ENDGAME_GOAL_ID;
    public static final ResourceLocation EXCALIBUR_ID;
    public static final ResourceLocation FAIL_NAUGHT_CRAFT_ID;
    public static final ResourceLocation FRAGMENT_FORGE_ID;
    public static final ResourceLocation GAIA_DEFEAT_ID;
    public static final ResourceLocation HERRSCHER_DEFEAT_ID;
    public static final ResourceLocation INFINITE_WINE_ID;
    public static final ResourceLocation JINGWEI_FEATHER_ID;
    public static final ResourceLocation KING_GARDEN_USE_ID;
    public static final ResourceLocation LANDMINE_ACTIVE_ID;
    public static final ResourceLocation LUCKY_DRAW_ID;
    public static final ResourceLocation MAGIC_FINGER_GET_ID;
    public static final ResourceLocation MANA_BUFFER_CRAFT_ID;
    public static final ResourceLocation MANA_DRIVER_RING_ID;
    public static final ResourceLocation MANA_LINKIUM_USE_ID;
    public static final ResourceLocation MANA_READER_CRAFT_ID;
    public static final ResourceLocation MASTER_MANA_RING_CRAFT_ID;
    public static final ResourceLocation MASTER_MANA_RING_FILL_ID;
    public static final ResourceLocation MUSIC_ALL_ID;
    public static final ResourceLocation NATURE_ORB_CRAFT_ID;
    public static final ResourceLocation NEW_KNOWLEDGE_UNLOCK_ID;
    public static final ResourceLocation NIGHTMARE_FUEL_EATING_ID;
    public static final ResourceLocation ONE_PUNCHMAN_ID;
    public static final ResourceLocation PEDESTAL_CRAFT_ID;
    public static final ResourceLocation POS_BINDER_CRAFT_ID;
    public static final ResourceLocation RING_SET_ID;
    public static final ResourceLocation SPEAR_SUBSPACE_ID;
    public static final ResourceLocation STARDUST_LOTUS_TELEPORT_ID;
    public static final ResourceLocation TINKLE_USE_ID;
    public static final ResourceLocation ULTIMATE_HAMMER_CRAFT_ID;
    public static final ResourceLocation ULTIMATE_HAMMER_UPGRADE_ID;
    public static final ResourceLocation FIRST_FRACTAL_ID;
    public static final ResourceLocation JUDAHOATH_CRAFT_ID;
    
    private static ResourceLocation getId(final String name) {
        return new ResourceLocation("extrabotany", "main/" + name);
    }
    
    static {
        RELICSHIELD_CRAFT_ID = getId("achilleshieldCraft");
        ALL_STATS_ID = getId("allStats");
        ANNOYING_DOG_SUMMON_ID = getId("annoyingdogSummon");
        ARMORSET_COMBAT_ID = getId("armorsetCombat");
        ARMORSET_COS_ID = getId("armorsetCos");
        ARMORSET_GS_ID = getId("armorsetGS");
        ARMORSET_SW_ID = getId("armorsetSW");
        BLOODY_ENCHANTRESS_USE_ID = getId("bloodyenchantressUse");
        BOTTLE_SET_ID = getId("bottleSet");
        BUDDHIST_RELICS_ID = getId("buddhistRelics");
        CAMERA_CRAFT_ID = getId("cameraCraft");
        CORE_GOD_ID = getId("coregodCraft");
        ENDGAME_GOAL_ID = getId("endgameGoal");
        EXCALIBUR_ID = getId("excaliberCraft");
        FAIL_NAUGHT_CRAFT_ID = getId("failnaughtCraft");
        FRAGMENT_FORGE_ID = getId("fragmentForge");
        GAIA_DEFEAT_ID = getId("gaiaDefeat");
        HERRSCHER_DEFEAT_ID = getId("herrscherDefeat");
        INFINITE_WINE_ID = getId("infinitewineCraft");
        JINGWEI_FEATHER_ID = getId("jingweifeatherGet");
        KING_GARDEN_USE_ID = getId("kinggardenCraft");
        LANDMINE_ACTIVE_ID = getId("landmineActive");
        LUCKY_DRAW_ID = getId("luckyDraw");
        MAGIC_FINGER_GET_ID = getId("magicfingerGet");
        MANA_BUFFER_CRAFT_ID = getId("manabufferCraft");
        MANA_DRIVER_RING_ID = getId("manadriverGet");
        MANA_LINKIUM_USE_ID = getId("manalinkiumUse");
        MANA_READER_CRAFT_ID = getId("manareaderCraft");
        MASTER_MANA_RING_CRAFT_ID = getId("mastermanaringCraft");
        MASTER_MANA_RING_FILL_ID = getId("mastermanaringFill");
        MUSIC_ALL_ID = getId("musicAll");
        NATURE_ORB_CRAFT_ID = getId("natureorbCraft");
        NEW_KNOWLEDGE_UNLOCK_ID = getId("newknowledgeUnlock");
        NIGHTMARE_FUEL_EATING_ID = getId("nightmarefuelEating");
        ONE_PUNCHMAN_ID = getId("onepunchMan");
        PEDESTAL_CRAFT_ID = getId("pedestalCraft");
        POS_BINDER_CRAFT_ID = getId("posbinderCraft");
        RING_SET_ID = getId("ringSet");
        SPEAR_SUBSPACE_ID = getId("spearsubspaceCraft");
        STARDUST_LOTUS_TELEPORT_ID = getId("stardustlotusTeleport");
        TINKLE_USE_ID = getId("tinkleUse");
        ULTIMATE_HAMMER_CRAFT_ID = getId("ultimatehammerCraft");
        ULTIMATE_HAMMER_UPGRADE_ID = getId("ultimatehammerUpgrade");
        FIRST_FRACTAL_ID = getId("firstfractalCraft");
        JUDAHOATH_CRAFT_ID = getId("judahoathCraft");
    }
}
