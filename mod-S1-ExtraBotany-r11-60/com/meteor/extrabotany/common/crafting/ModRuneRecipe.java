// 
// Decompiled by Procyon v0.6.0
// 

package com.meteor.extrabotany.common.crafting;

import net.minecraft.block.Block;
import vazkii.botania.common.lib.LibOreDict;
import net.minecraft.init.Blocks;
import net.minecraft.init.Enchantments;
import vazkii.botania.api.BotaniaAPI;
import net.minecraft.init.Items;
import net.minecraft.item.ItemStack;
import com.meteor.extrabotany.common.item.ModItems;
import vazkii.botania.api.recipe.RecipeRuneAltar;

public class ModRuneRecipe
{
    public static RecipeRuneAltar recipeIngotOrichalcos;
    public static RecipeRuneAltar recipeFroststar;
    public static RecipeRuneAltar recipeDeathring;
    public static RecipeRuneAltar recipeGoldpotato;
    public static RecipeRuneAltar recipeUltimatehammer;
    public static RecipeRuneAltar recipeShadowium;
    public static RecipeRuneAltar recipeDarkened;
    public static RecipeRuneAltar recipeOrichalcos;
    public static RecipeRuneAltar recipeWallruning;
    public static RecipeRuneAltar recipeWalljumping;
    public static RecipeRuneAltar recipeElvenking;
    public static RecipeRuneAltar recipeAllforone;
    public static RecipeRuneAltar recipePhotonium;
    public static RecipeRuneAltar recipeFirstFractal;
    
    public static void init() {
        ModRuneRecipe.recipeGoldpotato = BotaniaAPI.registerRuneAltarRecipe(new ItemStack(ModItems.material, 1, 2), 800, new Object[] { new ItemStack(Items.field_151174_bG), new ItemStack(Items.field_151074_bl) });
        final ItemStack ultimatepotato = new ItemStack(ModItems.material, 1, 2);
        ultimatepotato.func_77966_a(Enchantments.field_77329_d, 5);
        ultimatepotato.func_77966_a(Enchantments.field_180308_g, 5);
        ultimatepotato.func_77966_a(Enchantments.field_185297_d, 5);
        ultimatepotato.func_77966_a(Enchantments.field_180310_c, 5);
        ModRuneRecipe.recipeIngotOrichalcos = BotaniaAPI.registerRuneAltarRecipe(ultimatepotato, 100000, new Object[] { "ingotManasteel", "ingotTerrasteel", "gaiaIngot", "ingotElvenElementium", "manaDiamond", "elvenDragonstone" });
        ModRuneRecipe.recipeFroststar = BotaniaAPI.registerRuneAltarRecipe(new ItemStack(ModItems.froststar), 2000, new Object[] { "ingotManasteel", "ingotManasteel", new ItemStack(Blocks.field_150432_aD), new ItemStack(Blocks.field_150432_aD), LibOreDict.RUNE[8] });
        ModRuneRecipe.recipeDeathring = BotaniaAPI.registerRuneAltarRecipe(new ItemStack(ModItems.deathring), 2000, new Object[] { "ingotManasteel", "ingotManasteel", "manaDiamond", new ItemStack(Items.field_151144_bL, 1, 1), LibOreDict.RUNE[14] });
        ModRuneRecipe.recipeUltimatehammer = BotaniaAPI.registerRuneAltarRecipe(new ItemStack(ModItems.hammerultimate), 100000, new Object[] { new ItemStack(ModItems.hammerterrasteel), new ItemStack(ModItems.gildedmashedpotato), new ItemStack(ModItems.gildedmashedpotato), new ItemStack(ModItems.gildedmashedpotato), new ItemStack(Blocks.field_150340_R) });
        ModRuneRecipe.recipeShadowium = BotaniaAPI.registerRuneAltarRecipe(new ItemStack(ModItems.material, 1, 5), 4200, new Object[] { "ingotElvenElementium", new ItemStack(ModItems.nightmareFuel), new ItemStack(ModItems.nightmareFuel), new ItemStack(ModItems.gildedmashedpotato), new ItemStack(ModItems.nightmareFuel) });
        ModRuneRecipe.recipeDarkened = BotaniaAPI.registerRuneAltarRecipe(new ItemStack(ModItems.cmchestdarkened), 50000, new Object[] { new ItemStack(ModItems.cmchest), new ItemStack(ModItems.swhelm), new ItemStack(ModItems.swchest), new ItemStack(ModItems.swleg), new ItemStack(ModItems.swboot) });
        ModRuneRecipe.recipeOrichalcos = BotaniaAPI.registerRuneAltarRecipe(new ItemStack(ModItems.material, 1, 1), 150000, new Object[] { "gaiaIngot", "gaiaIngot", new ItemStack(ModItems.material, 1, 3), new ItemStack(ModItems.gildedmashedpotato), new ItemStack(vazkii.botania.common.item.ModItems.manaResource, 1, 5), new ItemStack(vazkii.botania.common.item.ModItems.manaResource, 1, 5), new ItemStack(vazkii.botania.common.item.ModItems.manaResource, 1, 5), new ItemStack(vazkii.botania.common.item.ModItems.manaResource, 1, 5) });
        ModRuneRecipe.recipeWalljumping = BotaniaAPI.registerRuneAltarRecipe(new ItemStack(ModItems.walljumping), 2000, new Object[] { "ingotManasteel", "ingotManasteel", new ItemStack(Items.field_151014_N), LibOreDict.RUNE[2], new ItemStack((Block)Blocks.field_150320_F) });
        ModRuneRecipe.recipeWallruning = BotaniaAPI.registerRuneAltarRecipe(new ItemStack(ModItems.wallrunning), 2000, new Object[] { "ingotManasteel", "ingotManasteel", new ItemStack(Items.field_151014_N), LibOreDict.RUNE[2], "stone" });
        ModRuneRecipe.recipeElvenking = BotaniaAPI.registerRuneAltarRecipe(new ItemStack(ModItems.elvenking), 4000, new Object[] { "ingotElvenElementium", "ingotElvenElementium", LibOreDict.QUARTZ[5], LibOreDict.QUARTZ[5], LibOreDict.RUNE[4] });
        ModRuneRecipe.recipeAllforone = BotaniaAPI.registerRuneAltarRecipe(new ItemStack(ModItems.allforone), 50000, new Object[] { new ItemStack(ModItems.elvenking), new ItemStack(ModItems.material, 1, 3), LibOreDict.RUNE[9], LibOreDict.RUNE[10], LibOreDict.RUNE[11], LibOreDict.RUNE[12], LibOreDict.RUNE[13], LibOreDict.RUNE[14], LibOreDict.RUNE[15] });
        ModRuneRecipe.recipePhotonium = BotaniaAPI.registerRuneAltarRecipe(new ItemStack(ModItems.material, 1, 8), 4200, new Object[] { "ingotElvenElementium", new ItemStack(ModItems.material), new ItemStack(ModItems.material), new ItemStack(ModItems.gildedmashedpotato), new ItemStack(ModItems.material) });
        ModRuneRecipe.recipeFirstFractal = BotaniaAPI.registerRuneAltarRecipe(new ItemStack(ModItems.firstfractal), 1000000, new Object[] { new ItemStack(ModItems.gildedmashedpotato), new ItemStack(ModItems.excaliber), new ItemStack(ModItems.relics), new ItemStack(ModItems.shadowkatana), new ItemStack(Items.field_151041_m), new ItemStack(vazkii.botania.common.item.ModItems.terraSword), new ItemStack(vazkii.botania.common.item.ModItems.starSword), new ItemStack(vazkii.botania.common.item.ModItems.elementiumSword), new ItemStack(vazkii.botania.common.item.ModItems.thunderSword), new ItemStack(vazkii.botania.common.item.ModItems.manasteelSword) });
    }
}
