// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.crafting;

import vazkii.botania.common.crafting.recipe.HeadRecipe;
import vazkii.botania.common.lib.LibOreDict;
import net.minecraft.block.Block;
import net.minecraft.init.Blocks;
import java.util.ArrayList;
import vazkii.botania.api.BotaniaAPI;
import net.minecraft.item.Item;
import net.minecraft.init.Items;
import net.minecraft.item.ItemStack;
import vazkii.botania.common.item.ModItems;
import java.util.List;
import vazkii.botania.api.recipe.RecipeRuneAltar;

public final class ModRuneRecipes
{
    public static RecipeRuneAltar recipeWaterRune;
    public static RecipeRuneAltar recipeFireRune;
    public static List<RecipeRuneAltar> recipesEarthRune;
    public static List<RecipeRuneAltar> recipesAirRune;
    public static RecipeRuneAltar recipeSpringRune;
    public static RecipeRuneAltar recipeSummerRune;
    public static RecipeRuneAltar recipeAutumnRune;
    public static List<RecipeRuneAltar> recipesWinterRune;
    public static RecipeRuneAltar recipeManaRune;
    public static RecipeRuneAltar recipeLustRune;
    public static RecipeRuneAltar recipeGluttonyRune;
    public static RecipeRuneAltar recipeGreedRune;
    public static RecipeRuneAltar recipeSlothRune;
    public static RecipeRuneAltar recipeWrathRune;
    public static RecipeRuneAltar recipeEnvyRune;
    public static RecipeRuneAltar recipePrideRune;
    public static RecipeRuneAltar recipeHead;
    
    public static void init() {
        final int costTier1 = 5200;
        final int costTier2 = 8000;
        final int costTier3 = 12000;
        ModRuneRecipes.recipeWaterRune = BotaniaAPI.registerRuneAltarRecipe(new ItemStack(ModItems.rune, 2, 0), 5200, "powderMana", "ingotManasteel", new ItemStack(Items.field_151100_aR, 1, 15), "sugarcane", new ItemStack((Item)Items.field_151112_aM));
        ModRuneRecipes.recipeFireRune = BotaniaAPI.registerRuneAltarRecipe(new ItemStack(ModItems.rune, 2, 1), 5200, "powderMana", "ingotManasteel", "ingotBrickNether", "gunpowder", "cropNetherWart");
        (ModRuneRecipes.recipesEarthRune = new ArrayList<RecipeRuneAltar>()).add(BotaniaAPI.registerRuneAltarRecipe(new ItemStack(ModItems.rune, 2, 2), 5200, "powderMana", "ingotManasteel", "stone", "blockCoal", new ItemStack((Block)Blocks.field_150338_P)));
        ModRuneRecipes.recipesEarthRune.add(BotaniaAPI.registerRuneAltarRecipe(new ItemStack(ModItems.rune, 2, 2), 5200, "powderMana", "ingotManasteel", "stone", "blockCoal", new ItemStack((Block)Blocks.field_150337_Q)));
        ModRuneRecipes.recipesAirRune = new ArrayList<RecipeRuneAltar>();
        for (int i = 0; i < 16; ++i) {
            ModRuneRecipes.recipesAirRune.add(BotaniaAPI.registerRuneAltarRecipe(new ItemStack(ModItems.rune, 2, 3), 5200, "powderMana", "ingotManasteel", new ItemStack(Blocks.field_150404_cg, 1, i), "feather", "string"));
        }
        ModRuneRecipes.recipeSpringRune = BotaniaAPI.registerRuneAltarRecipe(new ItemStack(ModItems.rune, 1, 4), 8000, LibOreDict.RUNE[0], LibOreDict.RUNE[1], "treeSapling", "treeSapling", "treeSapling", "cropWheat");
        ModRuneRecipes.recipeSummerRune = BotaniaAPI.registerRuneAltarRecipe(new ItemStack(ModItems.rune, 1, 5), 8000, LibOreDict.RUNE[2], LibOreDict.RUNE[3], new ItemStack((Block)Blocks.field_150354_m), new ItemStack((Block)Blocks.field_150354_m), "slimeball", new ItemStack(Items.field_151127_ba));
        ModRuneRecipes.recipeAutumnRune = BotaniaAPI.registerRuneAltarRecipe(new ItemStack(ModItems.rune, 1, 6), 8000, LibOreDict.RUNE[1], LibOreDict.RUNE[3], "treeLeaves", "treeLeaves", "treeLeaves", new ItemStack(Items.field_151070_bp));
        ModRuneRecipes.recipesWinterRune = new ArrayList<RecipeRuneAltar>();
        for (int i = 0; i < 16; ++i) {
            ModRuneRecipes.recipesWinterRune.add(BotaniaAPI.registerRuneAltarRecipe(new ItemStack(ModItems.rune, 1, 7), 8000, LibOreDict.RUNE[0], LibOreDict.RUNE[2], new ItemStack(Blocks.field_150433_aE), new ItemStack(Blocks.field_150433_aE), new ItemStack(Blocks.field_150325_L, 1, i), new ItemStack(Items.field_151105_aU)));
        }
        ModRuneRecipes.recipeManaRune = BotaniaAPI.registerRuneAltarRecipe(new ItemStack(ModItems.rune, 1, 8), 8000, "ingotManasteel", "ingotManasteel", "ingotManasteel", "ingotManasteel", "ingotManasteel", "manaPearl");
        ModRuneRecipes.recipeLustRune = BotaniaAPI.registerRuneAltarRecipe(new ItemStack(ModItems.rune, 1, 9), 12000, "manaDiamond", "manaDiamond", LibOreDict.RUNE[5], LibOreDict.RUNE[3]);
        ModRuneRecipes.recipeGluttonyRune = BotaniaAPI.registerRuneAltarRecipe(new ItemStack(ModItems.rune, 1, 10), 12000, "manaDiamond", "manaDiamond", LibOreDict.RUNE[7], LibOreDict.RUNE[1]);
        ModRuneRecipes.recipeGreedRune = BotaniaAPI.registerRuneAltarRecipe(new ItemStack(ModItems.rune, 1, 11), 12000, "manaDiamond", "manaDiamond", LibOreDict.RUNE[4], LibOreDict.RUNE[0]);
        ModRuneRecipes.recipeSlothRune = BotaniaAPI.registerRuneAltarRecipe(new ItemStack(ModItems.rune, 1, 12), 12000, "manaDiamond", "manaDiamond", LibOreDict.RUNE[6], LibOreDict.RUNE[3]);
        ModRuneRecipes.recipeWrathRune = BotaniaAPI.registerRuneAltarRecipe(new ItemStack(ModItems.rune, 1, 13), 12000, "manaDiamond", "manaDiamond", LibOreDict.RUNE[7], LibOreDict.RUNE[2]);
        ModRuneRecipes.recipeEnvyRune = BotaniaAPI.registerRuneAltarRecipe(new ItemStack(ModItems.rune, 1, 14), 12000, "manaDiamond", "manaDiamond", LibOreDict.RUNE[7], LibOreDict.RUNE[0]);
        ModRuneRecipes.recipePrideRune = BotaniaAPI.registerRuneAltarRecipe(new ItemStack(ModItems.rune, 1, 15), 12000, "manaDiamond", "manaDiamond", LibOreDict.RUNE[5], LibOreDict.RUNE[1]);
        ModRuneRecipes.recipeHead = new HeadRecipe(new ItemStack(Items.field_151144_bL, 1, 3), 22500, new Object[] { new ItemStack(Items.field_151144_bL), "elvenPixieDust", "gemPrismarine", new ItemStack(Items.field_151057_cb), new ItemStack(Items.field_151153_ao) });
        BotaniaAPI.runeAltarRecipes.add(ModRuneRecipes.recipeHead);
    }
}
