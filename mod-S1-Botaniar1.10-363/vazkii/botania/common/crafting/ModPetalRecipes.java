// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.crafting;

import vazkii.botania.common.lib.LibOreDict;
import java.util.Arrays;
import vazkii.botania.common.core.helper.ItemNBTHelper;
import net.minecraft.item.ItemStack;
import net.minecraft.init.Items;
import vazkii.botania.common.core.handler.ConfigHandler;
import vazkii.botania.common.Botania;
import vazkii.botania.api.BotaniaAPI;
import vazkii.botania.common.item.block.ItemBlockSpecialFlower;
import vazkii.botania.api.recipe.RecipePetals;

public final class ModPetalRecipes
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
    public static RecipePetals pureDaisyRecipe;
    public static RecipePetals manastarRecipe;
    public static RecipePetals daybloomRecipe;
    public static RecipePetals nightshadeRecipe;
    public static RecipePetals endoflameRecipe;
    public static RecipePetals hydroangeasRecipe;
    public static RecipePetals thermalilyRecipe;
    public static RecipePetals arcaneRoseRecipe;
    public static RecipePetals munchdewRecipe;
    public static RecipePetals entropinnyumRecipe;
    public static RecipePetals kekimurusRecipe;
    public static RecipePetals gourmaryllisRecipe;
    public static RecipePetals narslimmusRecipe;
    public static RecipePetals spectrolusRecipe;
    public static RecipePetals rafflowsiaRecipe;
    public static RecipePetals shulkMeNotRecipe;
    public static RecipePetals dandelifeonRecipe;
    public static RecipePetals jadedAmaranthusRecipe;
    public static RecipePetals bellethorneRecipe;
    public static RecipePetals dreadthorneRecipe;
    public static RecipePetals heiseiDreamRecipe;
    public static RecipePetals tigerseyeRecipe;
    public static RecipePetals orechidRecipe;
    public static RecipePetals orechidIgnemRecipe;
    public static RecipePetals fallenKanadeRecipe;
    public static RecipePetals exoflameRecipe;
    public static RecipePetals agricarnationRecipe;
    public static RecipePetals hopperhockRecipe;
    public static RecipePetals tangleberrieRecipe;
    public static RecipePetals jiyuuliaRecipe;
    public static RecipePetals rannuncarpusRecipe;
    public static RecipePetals hyacidusRecipe;
    public static RecipePetals pollidisiacRecipe;
    public static RecipePetals clayconiaRecipe;
    public static RecipePetals looniumRecipe;
    public static RecipePetals daffomillRecipe;
    public static RecipePetals vinculotusRecipe;
    public static RecipePetals spectranthemumRecipe;
    public static RecipePetals medumoneRecipe;
    public static RecipePetals marimorphosisRecipe;
    public static RecipePetals bubbellRecipe;
    public static RecipePetals solegnoliaRecipe;
    public static RecipePetals bergamuteRecipe;
    
    public static void init() {
        ModPetalRecipes.pureDaisyRecipe = BotaniaAPI.registerPetalRecipe(ItemBlockSpecialFlower.ofType("puredaisy"), ModPetalRecipes.white, ModPetalRecipes.white, ModPetalRecipes.white, ModPetalRecipes.white);
        ModPetalRecipes.manastarRecipe = BotaniaAPI.registerPetalRecipe(ItemBlockSpecialFlower.ofType("manastar"), ModPetalRecipes.lightBlue, ModPetalRecipes.green, ModPetalRecipes.red, ModPetalRecipes.cyan);
        ModPetalRecipes.endoflameRecipe = BotaniaAPI.registerPetalRecipe(ItemBlockSpecialFlower.ofType("endoflame"), ModPetalRecipes.brown, ModPetalRecipes.brown, ModPetalRecipes.red, ModPetalRecipes.lightGray);
        ModPetalRecipes.hydroangeasRecipe = BotaniaAPI.registerPetalRecipe(ItemBlockSpecialFlower.ofType("hydroangeas"), ModPetalRecipes.blue, ModPetalRecipes.blue, ModPetalRecipes.cyan, ModPetalRecipes.cyan);
        ModPetalRecipes.thermalilyRecipe = BotaniaAPI.registerPetalRecipe(ItemBlockSpecialFlower.ofType("thermalily"), ModPetalRecipes.red, ModPetalRecipes.orange, ModPetalRecipes.orange, ModPetalRecipes.runeEarth, ModPetalRecipes.runeFire);
        ModPetalRecipes.arcaneRoseRecipe = BotaniaAPI.registerPetalRecipe(ItemBlockSpecialFlower.ofType("arcanerose"), ModPetalRecipes.pink, ModPetalRecipes.pink, ModPetalRecipes.purple, ModPetalRecipes.purple, ModPetalRecipes.lime, ModPetalRecipes.runeMana);
        ModPetalRecipes.munchdewRecipe = BotaniaAPI.registerPetalRecipe(ItemBlockSpecialFlower.ofType("munchdew"), ModPetalRecipes.lime, ModPetalRecipes.lime, ModPetalRecipes.red, ModPetalRecipes.red, ModPetalRecipes.green, ModPetalRecipes.runeGluttony);
        ModPetalRecipes.entropinnyumRecipe = BotaniaAPI.registerPetalRecipe(ItemBlockSpecialFlower.ofType("entropinnyum"), ModPetalRecipes.red, ModPetalRecipes.red, ModPetalRecipes.gray, ModPetalRecipes.gray, ModPetalRecipes.white, ModPetalRecipes.white, ModPetalRecipes.runeWrath, ModPetalRecipes.runeFire);
        ModPetalRecipes.kekimurusRecipe = BotaniaAPI.registerPetalRecipe(ItemBlockSpecialFlower.ofType("kekimurus"), ModPetalRecipes.white, ModPetalRecipes.white, ModPetalRecipes.orange, ModPetalRecipes.orange, ModPetalRecipes.brown, ModPetalRecipes.brown, ModPetalRecipes.runeGluttony, "elvenPixieDust");
        ModPetalRecipes.gourmaryllisRecipe = BotaniaAPI.registerPetalRecipe(ItemBlockSpecialFlower.ofType("gourmaryllis"), ModPetalRecipes.lightGray, ModPetalRecipes.lightGray, ModPetalRecipes.yellow, ModPetalRecipes.yellow, ModPetalRecipes.red, ModPetalRecipes.runeFire, ModPetalRecipes.runeSummer);
        ModPetalRecipes.narslimmusRecipe = BotaniaAPI.registerPetalRecipe(ItemBlockSpecialFlower.ofType("narslimmus"), ModPetalRecipes.lime, ModPetalRecipes.lime, ModPetalRecipes.green, ModPetalRecipes.green, ModPetalRecipes.black, ModPetalRecipes.runeSummer, ModPetalRecipes.runeWater);
        ModPetalRecipes.spectrolusRecipe = BotaniaAPI.registerPetalRecipe(ItemBlockSpecialFlower.ofType("spectrolus"), ModPetalRecipes.red, ModPetalRecipes.red, ModPetalRecipes.green, ModPetalRecipes.green, ModPetalRecipes.blue, ModPetalRecipes.blue, ModPetalRecipes.white, ModPetalRecipes.white, ModPetalRecipes.runeWinter, ModPetalRecipes.runeAir, "elvenPixieDust");
        ModPetalRecipes.rafflowsiaRecipe = BotaniaAPI.registerPetalRecipe(ItemBlockSpecialFlower.ofType("rafflowsia"), ModPetalRecipes.purple, ModPetalRecipes.purple, ModPetalRecipes.green, ModPetalRecipes.green, ModPetalRecipes.black, ModPetalRecipes.runeEarth, ModPetalRecipes.runePride, "elvenPixieDust");
        ModPetalRecipes.shulkMeNotRecipe = BotaniaAPI.registerPetalRecipe(ItemBlockSpecialFlower.ofType("shulk_me_not"), ModPetalRecipes.purple, ModPetalRecipes.purple, ModPetalRecipes.magenta, ModPetalRecipes.magenta, ModPetalRecipes.lightGray, "eternalLifeEssence", ModPetalRecipes.runeEnvy, ModPetalRecipes.runeWrath);
        ModPetalRecipes.dandelifeonRecipe = BotaniaAPI.registerPetalRecipe(ItemBlockSpecialFlower.ofType("dandelifeon"), ModPetalRecipes.purple, ModPetalRecipes.purple, ModPetalRecipes.lime, ModPetalRecipes.green, ModPetalRecipes.runeWater, ModPetalRecipes.runeFire, ModPetalRecipes.runeEarth, ModPetalRecipes.runeAir, "eternalLifeEssence");
        ModPetalRecipes.jadedAmaranthusRecipe = BotaniaAPI.registerPetalRecipe(ItemBlockSpecialFlower.ofType("jadedAmaranthus"), ModPetalRecipes.purple, ModPetalRecipes.lime, ModPetalRecipes.green, ModPetalRecipes.runeSpring, "redstoneRoot");
        ModPetalRecipes.bellethorneRecipe = BotaniaAPI.registerPetalRecipe(ItemBlockSpecialFlower.ofType("bellethorn"), ModPetalRecipes.red, ModPetalRecipes.red, ModPetalRecipes.red, ModPetalRecipes.cyan, ModPetalRecipes.cyan, "redstoneRoot");
        ModPetalRecipes.dreadthorneRecipe = BotaniaAPI.registerPetalRecipe(ItemBlockSpecialFlower.ofType("dreadthorn"), ModPetalRecipes.black, ModPetalRecipes.black, ModPetalRecipes.black, ModPetalRecipes.cyan, ModPetalRecipes.cyan, "redstoneRoot");
        ModPetalRecipes.heiseiDreamRecipe = BotaniaAPI.registerPetalRecipe(ItemBlockSpecialFlower.ofType("heiseiDream"), ModPetalRecipes.magenta, ModPetalRecipes.magenta, ModPetalRecipes.purple, ModPetalRecipes.pink, ModPetalRecipes.runeWrath, "elvenPixieDust");
        ModPetalRecipes.tigerseyeRecipe = BotaniaAPI.registerPetalRecipe(ItemBlockSpecialFlower.ofType("tigerseye"), ModPetalRecipes.yellow, ModPetalRecipes.brown, ModPetalRecipes.orange, ModPetalRecipes.lime, ModPetalRecipes.runeAutumn);
        if (Botania.gardenOfGlassLoaded) {
            ModPetalRecipes.orechidRecipe = BotaniaAPI.registerPetalRecipe(ItemBlockSpecialFlower.ofType("orechid"), ModPetalRecipes.gray, ModPetalRecipes.gray, ModPetalRecipes.yellow, ModPetalRecipes.yellow, ModPetalRecipes.green, ModPetalRecipes.green, ModPetalRecipes.red, ModPetalRecipes.red);
        }
        else {
            ModPetalRecipes.orechidRecipe = BotaniaAPI.registerPetalRecipe(ItemBlockSpecialFlower.ofType("orechid"), ModPetalRecipes.gray, ModPetalRecipes.gray, ModPetalRecipes.yellow, ModPetalRecipes.green, ModPetalRecipes.red, ModPetalRecipes.runePride, ModPetalRecipes.runeGreed, "redstoneRoot", "elvenPixieDust");
        }
        ModPetalRecipes.orechidIgnemRecipe = BotaniaAPI.registerPetalRecipe(ItemBlockSpecialFlower.ofType("orechidIgnem"), ModPetalRecipes.red, ModPetalRecipes.red, ModPetalRecipes.white, ModPetalRecipes.white, ModPetalRecipes.pink, ModPetalRecipes.runePride, ModPetalRecipes.runeGreed, "redstoneRoot", "elvenPixieDust");
        if (ConfigHandler.fallenKanadeEnabled) {
            ModPetalRecipes.fallenKanadeRecipe = BotaniaAPI.registerPetalRecipe(ItemBlockSpecialFlower.ofType("fallenKanade"), ModPetalRecipes.white, ModPetalRecipes.white, ModPetalRecipes.yellow, ModPetalRecipes.yellow, ModPetalRecipes.orange, ModPetalRecipes.runeSpring);
        }
        ModPetalRecipes.exoflameRecipe = BotaniaAPI.registerPetalRecipe(ItemBlockSpecialFlower.ofType("exoflame"), ModPetalRecipes.red, ModPetalRecipes.red, ModPetalRecipes.gray, ModPetalRecipes.lightGray, ModPetalRecipes.runeFire, ModPetalRecipes.runeSummer);
        ModPetalRecipes.agricarnationRecipe = BotaniaAPI.registerPetalRecipe(ItemBlockSpecialFlower.ofType("agricarnation"), ModPetalRecipes.lime, ModPetalRecipes.lime, ModPetalRecipes.green, ModPetalRecipes.yellow, ModPetalRecipes.runeSpring, "redstoneRoot");
        ModPetalRecipes.hopperhockRecipe = BotaniaAPI.registerPetalRecipe(ItemBlockSpecialFlower.ofType("hopperhock"), ModPetalRecipes.gray, ModPetalRecipes.gray, ModPetalRecipes.lightGray, ModPetalRecipes.lightGray, ModPetalRecipes.runeAir, "redstoneRoot");
        ModPetalRecipes.tangleberrieRecipe = BotaniaAPI.registerPetalRecipe(ItemBlockSpecialFlower.ofType("tangleberrie"), ModPetalRecipes.cyan, ModPetalRecipes.cyan, ModPetalRecipes.gray, ModPetalRecipes.lightGray, ModPetalRecipes.runeAir, ModPetalRecipes.runeEarth);
        ModPetalRecipes.jiyuuliaRecipe = BotaniaAPI.registerPetalRecipe(ItemBlockSpecialFlower.ofType("jiyuulia"), ModPetalRecipes.pink, ModPetalRecipes.pink, ModPetalRecipes.purple, ModPetalRecipes.lightGray, ModPetalRecipes.runeWater, ModPetalRecipes.runeAir);
        ModPetalRecipes.rannuncarpusRecipe = BotaniaAPI.registerPetalRecipe(ItemBlockSpecialFlower.ofType("rannuncarpus"), ModPetalRecipes.orange, ModPetalRecipes.orange, ModPetalRecipes.yellow, ModPetalRecipes.runeEarth, "redstoneRoot");
        ModPetalRecipes.hyacidusRecipe = BotaniaAPI.registerPetalRecipe(ItemBlockSpecialFlower.ofType("hyacidus"), ModPetalRecipes.purple, ModPetalRecipes.purple, ModPetalRecipes.magenta, ModPetalRecipes.magenta, ModPetalRecipes.green, ModPetalRecipes.runeWater, ModPetalRecipes.runeAutumn, "redstoneRoot");
        ModPetalRecipes.pollidisiacRecipe = BotaniaAPI.registerPetalRecipe(ItemBlockSpecialFlower.ofType("pollidisiac"), ModPetalRecipes.red, ModPetalRecipes.red, ModPetalRecipes.pink, ModPetalRecipes.pink, ModPetalRecipes.orange, ModPetalRecipes.runeLust, ModPetalRecipes.runeFire);
        ModPetalRecipes.clayconiaRecipe = BotaniaAPI.registerPetalRecipe(ItemBlockSpecialFlower.ofType("clayconia"), ModPetalRecipes.lightGray, ModPetalRecipes.lightGray, ModPetalRecipes.gray, ModPetalRecipes.cyan, ModPetalRecipes.runeEarth);
        ModPetalRecipes.looniumRecipe = BotaniaAPI.registerPetalRecipe(ItemBlockSpecialFlower.ofType("loonium"), ModPetalRecipes.green, ModPetalRecipes.green, ModPetalRecipes.green, ModPetalRecipes.green, ModPetalRecipes.gray, ModPetalRecipes.runeSloth, ModPetalRecipes.runeGluttony, ModPetalRecipes.runeEnvy, "redstoneRoot", "elvenPixieDust");
        ModPetalRecipes.daffomillRecipe = BotaniaAPI.registerPetalRecipe(ItemBlockSpecialFlower.ofType("daffomill"), ModPetalRecipes.white, ModPetalRecipes.white, ModPetalRecipes.brown, ModPetalRecipes.yellow, ModPetalRecipes.runeAir, "redstoneRoot");
        ModPetalRecipes.vinculotusRecipe = BotaniaAPI.registerPetalRecipe(ItemBlockSpecialFlower.ofType("vinculotus"), ModPetalRecipes.black, ModPetalRecipes.black, ModPetalRecipes.purple, ModPetalRecipes.purple, ModPetalRecipes.green, ModPetalRecipes.runeWater, ModPetalRecipes.runeSloth, ModPetalRecipes.runeLust, "redstoneRoot");
        ModPetalRecipes.spectranthemumRecipe = BotaniaAPI.registerPetalRecipe(ItemBlockSpecialFlower.ofType("spectranthemum"), ModPetalRecipes.white, ModPetalRecipes.white, ModPetalRecipes.lightGray, ModPetalRecipes.lightGray, ModPetalRecipes.cyan, ModPetalRecipes.runeEnvy, ModPetalRecipes.runeWater, "redstoneRoot", "elvenPixieDust");
        ModPetalRecipes.medumoneRecipe = BotaniaAPI.registerPetalRecipe(ItemBlockSpecialFlower.ofType("medumone"), ModPetalRecipes.brown, ModPetalRecipes.brown, ModPetalRecipes.gray, ModPetalRecipes.gray, ModPetalRecipes.runeEarth, "redstoneRoot");
        ModPetalRecipes.marimorphosisRecipe = BotaniaAPI.registerPetalRecipe(ItemBlockSpecialFlower.ofType("marimorphosis"), ModPetalRecipes.gray, ModPetalRecipes.yellow, ModPetalRecipes.green, ModPetalRecipes.red, ModPetalRecipes.runeEarth, ModPetalRecipes.runeFire, "redstoneRoot");
        ModPetalRecipes.bubbellRecipe = BotaniaAPI.registerPetalRecipe(ItemBlockSpecialFlower.ofType("bubbell"), ModPetalRecipes.cyan, ModPetalRecipes.cyan, ModPetalRecipes.lightBlue, ModPetalRecipes.lightBlue, ModPetalRecipes.blue, ModPetalRecipes.blue, ModPetalRecipes.runeWater, ModPetalRecipes.runeSummer, "elvenPixieDust");
        ModPetalRecipes.solegnoliaRecipe = BotaniaAPI.registerPetalRecipe(ItemBlockSpecialFlower.ofType("solegnolia"), ModPetalRecipes.brown, ModPetalRecipes.brown, ModPetalRecipes.red, ModPetalRecipes.blue, "redstoneRoot");
        ModPetalRecipes.bergamuteRecipe = BotaniaAPI.registerPetalRecipe(ItemBlockSpecialFlower.ofType("bergamute"), ModPetalRecipes.orange, ModPetalRecipes.green, ModPetalRecipes.green, "redstoneRoot");
        final ItemStack stack = new ItemStack(Items.field_151144_bL, 1, 3);
        ItemNBTHelper.setString(stack, "SkullOwner", "Vazkii");
        final Object[] inputs = new Object[16];
        Arrays.fill(inputs, ModPetalRecipes.pink);
        BotaniaAPI.registerPetalRecipe(stack, inputs);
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
