// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.crafting;

import net.minecraft.util.ResourceLocation;
import net.minecraft.item.Item;
import vazkii.botania.common.Botania;
import net.minecraft.block.Block;
import net.minecraft.init.Items;
import net.minecraft.init.Blocks;
import vazkii.botania.common.block.ModBlocks;
import vazkii.botania.api.BotaniaAPI;
import net.minecraft.item.ItemStack;
import vazkii.botania.common.item.ModItems;
import java.util.ArrayList;
import vazkii.botania.api.recipe.RecipeManaInfusion;
import java.util.List;

public final class ModManaInfusionRecipes
{
    public static List<RecipeManaInfusion> manasteelRecipes;
    public static RecipeManaInfusion manaPearlRecipe;
    public static List<RecipeManaInfusion> manaDiamondRecipes;
    public static List<RecipeManaInfusion> manaPowderRecipes;
    public static RecipeManaInfusion pistonRelayRecipe;
    public static RecipeManaInfusion manaCookieRecipe;
    public static RecipeManaInfusion grassSeedsRecipe;
    public static RecipeManaInfusion podzolSeedsRecipe;
    public static List<RecipeManaInfusion> mycelSeedsRecipes;
    public static RecipeManaInfusion manaQuartzRecipe;
    public static RecipeManaInfusion tinyPotatoRecipe;
    public static RecipeManaInfusion manaInkwellRecipe;
    public static RecipeManaInfusion managlassRecipe;
    public static RecipeManaInfusion manaStringRecipe;
    public static RecipeManaInfusion sugarCaneRecipe;
    
    public static void init() {
        (ModManaInfusionRecipes.manasteelRecipes = new ArrayList<RecipeManaInfusion>()).add(BotaniaAPI.registerManaInfusionRecipe(new ItemStack(ModItems.manaResource, 1, 0), "ingotIron", 3000));
        ModManaInfusionRecipes.manasteelRecipes.add(BotaniaAPI.registerManaInfusionRecipe(new ItemStack(ModBlocks.storage, 1, 0), new ItemStack(Blocks.field_150339_S), 27000));
        ModManaInfusionRecipes.manaPearlRecipe = BotaniaAPI.registerManaInfusionRecipe(new ItemStack(ModItems.manaResource, 1, 1), new ItemStack(Items.field_151079_bi), 6000);
        (ModManaInfusionRecipes.manaDiamondRecipes = new ArrayList<RecipeManaInfusion>()).add(BotaniaAPI.registerManaInfusionRecipe(new ItemStack(ModItems.manaResource, 1, 2), "gemDiamond", 10000));
        ModManaInfusionRecipes.manaDiamondRecipes.add(BotaniaAPI.registerManaInfusionRecipe(new ItemStack(ModBlocks.storage, 1, 3), new ItemStack(Blocks.field_150484_ah), 90000));
        (ModManaInfusionRecipes.manaPowderRecipes = new ArrayList<RecipeManaInfusion>()).add(BotaniaAPI.registerManaInfusionRecipe(new ItemStack(ModItems.manaResource, 1, 23), new ItemStack(Items.field_151016_H), 500));
        ModManaInfusionRecipes.manaPowderRecipes.add(BotaniaAPI.registerManaInfusionRecipe(new ItemStack(ModItems.manaResource, 1, 23), new ItemStack(Items.field_151137_ax), 500));
        ModManaInfusionRecipes.manaPowderRecipes.add(BotaniaAPI.registerManaInfusionRecipe(new ItemStack(ModItems.manaResource, 1, 23), new ItemStack(Items.field_151114_aO), 500));
        ModManaInfusionRecipes.manaPowderRecipes.add(BotaniaAPI.registerManaInfusionRecipe(new ItemStack(ModItems.manaResource, 1, 23), new ItemStack(Items.field_151102_aT), 500));
        for (int i = 0; i < 16; ++i) {
            ModManaInfusionRecipes.manaPowderRecipes.add(BotaniaAPI.registerManaInfusionRecipe(new ItemStack(ModItems.manaResource, 1, 23), new ItemStack(ModItems.dye, 1, i), 400));
        }
        ModManaInfusionRecipes.pistonRelayRecipe = BotaniaAPI.registerManaInfusionRecipe(new ItemStack(ModBlocks.pistonRelay), new ItemStack((Block)Blocks.field_150331_J), 15000);
        ModManaInfusionRecipes.manaCookieRecipe = BotaniaAPI.registerManaInfusionRecipe(new ItemStack(ModItems.manaCookie), new ItemStack(Items.field_151106_aX), 20000);
        ModManaInfusionRecipes.grassSeedsRecipe = BotaniaAPI.registerManaInfusionRecipe(new ItemStack(ModItems.grassSeeds), new ItemStack((Block)Blocks.field_150329_H, 1, 1), 2500);
        ModManaInfusionRecipes.podzolSeedsRecipe = BotaniaAPI.registerManaInfusionRecipe(new ItemStack(ModItems.grassSeeds, 1, 1), new ItemStack((Block)Blocks.field_150330_I), 2500);
        (ModManaInfusionRecipes.mycelSeedsRecipes = new ArrayList<RecipeManaInfusion>()).add(BotaniaAPI.registerManaInfusionRecipe(new ItemStack(ModItems.grassSeeds, 1, 2), new ItemStack((Block)Blocks.field_150337_Q), 6500));
        ModManaInfusionRecipes.mycelSeedsRecipes.add(BotaniaAPI.registerManaInfusionRecipe(new ItemStack(ModItems.grassSeeds, 1, 2), new ItemStack((Block)Blocks.field_150338_P), 6500));
        ModManaInfusionRecipes.manaQuartzRecipe = BotaniaAPI.registerManaInfusionRecipe(new ItemStack(ModItems.quartz, 1, 1), new ItemStack(Items.field_151128_bU), 250);
        ModManaInfusionRecipes.tinyPotatoRecipe = BotaniaAPI.registerManaInfusionRecipe(new ItemStack(ModBlocks.tinyPotato), new ItemStack(Items.field_151174_bG), 1337);
        if (Botania.thaumcraftLoaded) {
            final Item inkwell = (Item)Item.field_150901_e.func_82594_a((Object)new ResourceLocation("thaumcraft", "scribing_tools"));
            ModManaInfusionRecipes.manaInkwellRecipe = BotaniaAPI.registerManaInfusionRecipe(new ItemStack(ModItems.manaInkwell, 1, ModItems.manaInkwell.func_77612_l()), new ItemStack(inkwell), 35000);
        }
        ModManaInfusionRecipes.managlassRecipe = BotaniaAPI.registerManaInfusionRecipe(new ItemStack(ModBlocks.manaGlass), new ItemStack(Blocks.field_150359_w), 150);
        ModManaInfusionRecipes.manaStringRecipe = BotaniaAPI.registerManaInfusionRecipe(new ItemStack(ModItems.manaResource, 1, 16), new ItemStack(Items.field_151007_F), 5000);
        if (Botania.gardenOfGlassLoaded) {
            ModManaInfusionRecipes.sugarCaneRecipe = BotaniaAPI.registerManaInfusionRecipe(new ItemStack(Items.field_151120_aE), new ItemStack(Blocks.field_150407_cf), 2000);
        }
        BotaniaAPI.registerManaInfusionRecipe(new ItemStack(ModItems.manaBottle), new ItemStack(Items.field_151069_bo), 5000);
    }
}
