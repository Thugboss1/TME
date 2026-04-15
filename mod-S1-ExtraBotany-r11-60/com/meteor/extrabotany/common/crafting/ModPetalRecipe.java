// 
// Decompiled by Procyon v0.6.0
// 

package com.meteor.extrabotany.common.crafting;

import vazkii.botania.common.lib.LibOreDict;
import net.minecraft.item.ItemStack;
import com.meteor.extrabotany.common.item.ModItems;
import vazkii.botania.api.BotaniaAPI;
import vazkii.botania.common.item.block.ItemBlockSpecialFlower;
import com.meteor.extrabotany.common.core.config.ConfigHandler;
import vazkii.botania.api.recipe.RecipePetals;

public class ModPetalRecipe
{
    public static final String white;
    public static final String orange;
    public static final String magenta;
    public static final String lightBlue;
    public static final String yellow;
    public static final String lime;
    public static final String pink;
    public static final String gray;
    public static final String lightGray;
    public static final String cyan;
    public static final String purple;
    public static final String blue;
    public static final String brown;
    public static final String green;
    public static final String red;
    public static final String black;
    public static final String runeWater;
    public static final String runeFire;
    public static final String runeEarth;
    public static final String runeAir;
    public static final String runeSpring;
    public static final String runeSummer;
    public static final String runeAutumn;
    public static final String runeWinter;
    public static final String runeMana;
    public static final String runeLust;
    public static final String runeGluttony;
    public static final String runeGreed;
    public static final String runeSloth;
    public static final String runeWrath;
    public static final String runeEnvy;
    public static final String runePride;
    public static final String redstoneRoot = "redstoneRoot";
    public static final String pixieDust = "elvenPixieDust";
    public static final String gaiaSpirit = "eternalLifeEssence";
    public static final String manaPowder = "powderMana";
    public static RecipePetals bloodyenchantressRecipe;
    public static RecipePetals moonblessRecipe;
    public static RecipePetals sunblessRecipe;
    public static RecipePetals omnivioletRecipe;
    public static RecipePetals stonesiaRecipe;
    public static RecipePetals tinkleRecipe;
    public static RecipePetals bellflowerRecipe;
    public static RecipePetals reikarlilyRecipe;
    public static RecipePetals edelweissRecipe;
    public static RecipePetals geminiorchidRecipe;
    public static RecipePetals annoyingflowerRecipe;
    public static RecipePetals stardustlotusRecipe;
    public static RecipePetals manalinkiumRecipe;
    public static RecipePetals enchantedorchidRecipe;
    public static RecipePetals mirrortuniaRecipe;
    public static RecipePetals necrofleurRecipe;
    
    public static void init() {
        if (ConfigHandler.ENABLE_BE) {
            ModPetalRecipe.bloodyenchantressRecipe = BotaniaAPI.registerPetalRecipe(ItemBlockSpecialFlower.ofType("bloodyenchantress"), new Object[] { ModPetalRecipe.red, ModPetalRecipe.red, ModPetalRecipe.red, ModPetalRecipe.red, ModPetalRecipe.runeFire, ModPetalRecipe.runeSummer, ModPetalRecipe.runeWrath });
        }
        if (ConfigHandler.ENABLE_MB) {
            ModPetalRecipe.moonblessRecipe = BotaniaAPI.registerPetalRecipe(ItemBlockSpecialFlower.ofType("moonbless"), new Object[] { ModPetalRecipe.red, ModPetalRecipe.red, ModPetalRecipe.red, ModPetalRecipe.white });
        }
        if (ConfigHandler.ENABLE_SB) {
            ModPetalRecipe.sunblessRecipe = BotaniaAPI.registerPetalRecipe(ItemBlockSpecialFlower.ofType("sunbless"), new Object[] { ModPetalRecipe.yellow, ModPetalRecipe.yellow, ModPetalRecipe.yellow, ModPetalRecipe.white });
        }
        if (ConfigHandler.ENABLE_OV) {
            ModPetalRecipe.omnivioletRecipe = BotaniaAPI.registerPetalRecipe(ItemBlockSpecialFlower.ofType("omniviolet"), new Object[] { ModPetalRecipe.blue, ModPetalRecipe.blue, ModPetalRecipe.purple, ModPetalRecipe.purple, ModPetalRecipe.runeSpring, ModPetalRecipe.runeMana, ModPetalRecipe.runeLust });
        }
        if (ConfigHandler.ENABLE_SS) {
            ModPetalRecipe.stonesiaRecipe = BotaniaAPI.registerPetalRecipe(ItemBlockSpecialFlower.ofType("stonesia"), new Object[] { ModPetalRecipe.gray, ModPetalRecipe.gray, ModPetalRecipe.black, "eternalLifeEssence", ModPetalRecipe.runeAutumn, ModPetalRecipe.runeGluttony });
        }
        if (ConfigHandler.ENABLE_TK) {
            ModPetalRecipe.tinkleRecipe = BotaniaAPI.registerPetalRecipe(ItemBlockSpecialFlower.ofType("tinkle"), new Object[] { ModPetalRecipe.yellow, ModPetalRecipe.yellow, ModPetalRecipe.green, ModPetalRecipe.lime, ModPetalRecipe.runeEarth, ModPetalRecipe.runeWater, new ItemStack(ModItems.material), new ItemStack(ModItems.material), "powderMana" });
        }
        if (ConfigHandler.ENABLE_BF) {
            ModPetalRecipe.bellflowerRecipe = BotaniaAPI.registerPetalRecipe(ItemBlockSpecialFlower.ofType("bellflower"), new Object[] { ModPetalRecipe.yellow, ModPetalRecipe.yellow, ModPetalRecipe.lime, ModPetalRecipe.lime, new ItemStack(ModItems.material) });
        }
        if (ConfigHandler.ENABLE_AF) {
            ModPetalRecipe.annoyingflowerRecipe = BotaniaAPI.registerPetalRecipe(ItemBlockSpecialFlower.ofType("annoyingflower"), new Object[] { ModPetalRecipe.white, ModPetalRecipe.white, ModPetalRecipe.pink, ModPetalRecipe.pink, ModPetalRecipe.green, ModPetalRecipe.runeMana, new ItemStack(ModItems.material) });
        }
        if (ConfigHandler.ENABLE_SL) {
            ModPetalRecipe.stardustlotusRecipe = BotaniaAPI.registerPetalRecipe(ItemBlockSpecialFlower.ofType("stardustlotus"), new Object[] { ModPetalRecipe.purple, ModPetalRecipe.purple, ModPetalRecipe.purple, ModPetalRecipe.magenta, ModPetalRecipe.magenta, ModPetalRecipe.runeEnvy, ModPetalRecipe.runePride, "eternalLifeEssence" });
        }
        if (ConfigHandler.ENABLE_ML) {
            ModPetalRecipe.manalinkiumRecipe = BotaniaAPI.registerPetalRecipe(ItemBlockSpecialFlower.ofType("manalinkium"), new Object[] { ModPetalRecipe.lightBlue, ModPetalRecipe.lightBlue, ModPetalRecipe.cyan, ModPetalRecipe.cyan, ModPetalRecipe.cyan, ModPetalRecipe.runeLust, ModPetalRecipe.runeSloth, "eternalLifeEssence" });
        }
        if (ConfigHandler.ENABLE_RL) {
            ModPetalRecipe.reikarlilyRecipe = BotaniaAPI.registerPetalRecipe(ItemBlockSpecialFlower.ofType("reikarlily"), new Object[] { ModPetalRecipe.lightBlue, ModPetalRecipe.lightBlue, ModPetalRecipe.cyan, ModPetalRecipe.cyan, ModPetalRecipe.blue, ModPetalRecipe.runePride, ModPetalRecipe.runeSloth, ModPetalRecipe.runeEnvy, "eternalLifeEssence" });
        }
        if (ConfigHandler.ENABLE_EO) {
            ModPetalRecipe.enchantedorchidRecipe = BotaniaAPI.registerPetalRecipe(ItemBlockSpecialFlower.ofType("enchantedorchid"), new Object[] { ModPetalRecipe.purple, ModPetalRecipe.purple, ModPetalRecipe.magenta, ModPetalRecipe.lime, ModPetalRecipe.lime, ModPetalRecipe.runePride, ModPetalRecipe.runeGreed, ModPetalRecipe.runeGluttony, "eternalLifeEssence" });
        }
        if (ConfigHandler.ENABLE_EW) {
            ModPetalRecipe.edelweissRecipe = BotaniaAPI.registerPetalRecipe(ItemBlockSpecialFlower.ofType("edelweiss"), new Object[] { ModPetalRecipe.runeWinter, ModPetalRecipe.runeMana, ModPetalRecipe.white, ModPetalRecipe.white, ModPetalRecipe.white, ModPetalRecipe.lightBlue, ModPetalRecipe.lightBlue, "powderMana" });
        }
        if (ConfigHandler.ENABLE_MT) {
            ModPetalRecipe.mirrortuniaRecipe = BotaniaAPI.registerPetalRecipe(ItemBlockSpecialFlower.ofType("mirrowtunia"), new Object[] { ModPetalRecipe.runeAir, ModPetalRecipe.runePride, ModPetalRecipe.runeWrath, ModPetalRecipe.cyan, ModPetalRecipe.cyan, ModPetalRecipe.lightBlue, ModPetalRecipe.blue, "powderMana" });
        }
        if (ConfigHandler.ENABLE_GO) {
            ModPetalRecipe.geminiorchidRecipe = BotaniaAPI.registerPetalRecipe(ItemBlockSpecialFlower.ofType("geminiorchid"), new Object[] { ModPetalRecipe.orange, ModPetalRecipe.orange, ModPetalRecipe.yellow, ModPetalRecipe.yellow, ModPetalRecipe.orange, ModPetalRecipe.yellow, "powderMana", "powderMana" });
        }
        if (ConfigHandler.ENABLE_NF) {
            ModPetalRecipe.necrofleurRecipe = BotaniaAPI.registerPetalRecipe(ItemBlockSpecialFlower.ofType("necrofleur"), new Object[] { ModPetalRecipe.gray, ModPetalRecipe.gray, ModPetalRecipe.red, ModPetalRecipe.pink, ModPetalRecipe.pink, "powderMana", ModPetalRecipe.runeWrath });
        }
    }
    
    static {
        white = LibOreDict.PETAL[0];
        orange = LibOreDict.PETAL[1];
        magenta = LibOreDict.PETAL[2];
        lightBlue = LibOreDict.PETAL[3];
        yellow = LibOreDict.PETAL[4];
        lime = LibOreDict.PETAL[5];
        pink = LibOreDict.PETAL[6];
        gray = LibOreDict.PETAL[7];
        lightGray = LibOreDict.PETAL[8];
        cyan = LibOreDict.PETAL[9];
        purple = LibOreDict.PETAL[10];
        blue = LibOreDict.PETAL[11];
        brown = LibOreDict.PETAL[12];
        green = LibOreDict.PETAL[13];
        red = LibOreDict.PETAL[14];
        black = LibOreDict.PETAL[15];
        runeWater = LibOreDict.RUNE[0];
        runeFire = LibOreDict.RUNE[1];
        runeEarth = LibOreDict.RUNE[2];
        runeAir = LibOreDict.RUNE[3];
        runeSpring = LibOreDict.RUNE[4];
        runeSummer = LibOreDict.RUNE[5];
        runeAutumn = LibOreDict.RUNE[6];
        runeWinter = LibOreDict.RUNE[7];
        runeMana = LibOreDict.RUNE[8];
        runeLust = LibOreDict.RUNE[9];
        runeGluttony = LibOreDict.RUNE[10];
        runeGreed = LibOreDict.RUNE[11];
        runeSloth = LibOreDict.RUNE[12];
        runeWrath = LibOreDict.RUNE[13];
        runeEnvy = LibOreDict.RUNE[14];
        runePride = LibOreDict.RUNE[15];
    }
}
