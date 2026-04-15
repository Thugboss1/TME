// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.crafting;

import net.minecraft.util.ResourceLocation;
import net.minecraft.item.Item;
import vazkii.botania.common.item.ModItems;
import net.minecraft.init.Blocks;
import vazkii.botania.api.BotaniaAPI;
import net.minecraft.item.ItemStack;
import net.minecraft.init.Items;
import vazkii.botania.common.brew.ModBrews;
import vazkii.botania.api.recipe.RecipeBrew;

public class ModBrewRecipes
{
    public static RecipeBrew speedBrew;
    public static RecipeBrew strengthBrew;
    public static RecipeBrew hasteBrew;
    public static RecipeBrew healingBrew;
    public static RecipeBrew jumpBoostBrew;
    public static RecipeBrew regenerationBrew;
    public static RecipeBrew weakRegenerationBrew;
    public static RecipeBrew resistanceBrew;
    public static RecipeBrew fireResistanceBrew;
    public static RecipeBrew waterBreathingBrew;
    public static RecipeBrew invisibilityBrew;
    public static RecipeBrew nightVisionBrew;
    public static RecipeBrew absorptionBrew;
    public static RecipeBrew overloadBrew;
    public static RecipeBrew soulCrossBrew;
    public static RecipeBrew featherFeetBrew;
    public static RecipeBrew emptinessBrew;
    public static RecipeBrew bloodthirstBrew;
    public static RecipeBrew allureBrew;
    public static RecipeBrew clearBrew;
    public static RecipeBrew warpWardBrew;
    
    public static void init() {
        ModBrewRecipes.speedBrew = BotaniaAPI.registerBrewRecipe(ModBrews.speed, new ItemStack(Items.field_151075_bm), new ItemStack(Items.field_151102_aT), new ItemStack(Items.field_151137_ax));
        ModBrewRecipes.strengthBrew = BotaniaAPI.registerBrewRecipe(ModBrews.strength, new ItemStack(Items.field_151075_bm), new ItemStack(Items.field_151065_br), new ItemStack(Items.field_151114_aO));
        ModBrewRecipes.hasteBrew = BotaniaAPI.registerBrewRecipe(ModBrews.haste, new ItemStack(Items.field_151075_bm), new ItemStack(Items.field_151102_aT), new ItemStack(Items.field_151074_bl));
        ModBrewRecipes.healingBrew = BotaniaAPI.registerBrewRecipe(ModBrews.healing, new ItemStack(Items.field_151075_bm), new ItemStack(Items.field_151060_bw), new ItemStack(Items.field_151174_bG));
        ModBrewRecipes.jumpBoostBrew = BotaniaAPI.registerBrewRecipe(ModBrews.jumpBoost, new ItemStack(Items.field_151075_bm), new ItemStack(Items.field_151008_G), new ItemStack(Items.field_151172_bF));
        ModBrewRecipes.regenerationBrew = BotaniaAPI.registerBrewRecipe(ModBrews.regen, new ItemStack(Items.field_151075_bm), new ItemStack(Items.field_151073_bk), new ItemStack(Items.field_151114_aO));
        ModBrewRecipes.weakRegenerationBrew = BotaniaAPI.registerBrewRecipe(ModBrews.regenWeak, new ItemStack(Items.field_151075_bm), new ItemStack(Items.field_151073_bk), new ItemStack(Items.field_151137_ax));
        ModBrewRecipes.resistanceBrew = BotaniaAPI.registerBrewRecipe(ModBrews.resistance, new ItemStack(Items.field_151075_bm), new ItemStack(Items.field_151042_j), new ItemStack(Items.field_151116_aA));
        ModBrewRecipes.fireResistanceBrew = BotaniaAPI.registerBrewRecipe(ModBrews.fireResistance, new ItemStack(Items.field_151075_bm), new ItemStack(Items.field_151064_bs), new ItemStack(Blocks.field_150424_aL));
        ModBrewRecipes.waterBreathingBrew = BotaniaAPI.registerBrewRecipe(ModBrews.waterBreathing, new ItemStack(Items.field_151075_bm), "gemPrismarine", new ItemStack(Items.field_151114_aO));
        ModBrewRecipes.invisibilityBrew = BotaniaAPI.registerBrewRecipe(ModBrews.invisibility, new ItemStack(Items.field_151075_bm), new ItemStack(Items.field_151126_ay), new ItemStack(Items.field_151114_aO));
        ModBrewRecipes.nightVisionBrew = BotaniaAPI.registerBrewRecipe(ModBrews.nightVision, new ItemStack(Items.field_151075_bm), new ItemStack(Items.field_151070_bp), new ItemStack(Items.field_151150_bK));
        ModBrewRecipes.absorptionBrew = BotaniaAPI.registerBrewRecipe(ModBrews.absorption, new ItemStack(Items.field_151075_bm), new ItemStack(Items.field_151153_ao), new ItemStack(Items.field_151174_bG));
        ModBrewRecipes.overloadBrew = BotaniaAPI.registerBrewRecipe(ModBrews.overload, new ItemStack(Items.field_151075_bm), new ItemStack(Items.field_151065_br), new ItemStack(Items.field_151102_aT), new ItemStack(Items.field_151114_aO), new ItemStack(ModItems.manaResource), new ItemStack(Items.field_151070_bp));
        ModBrewRecipes.soulCrossBrew = BotaniaAPI.registerBrewRecipe(ModBrews.soulCross, new ItemStack(Items.field_151075_bm), new ItemStack(Blocks.field_150425_aM), new ItemStack(Items.field_151121_aF), new ItemStack(Items.field_151034_e), new ItemStack(Items.field_151103_aS));
        ModBrewRecipes.featherFeetBrew = BotaniaAPI.registerBrewRecipe(ModBrews.featherfeet, new ItemStack(Items.field_151075_bm), new ItemStack(Items.field_151008_G), new ItemStack(Items.field_151116_aA), new ItemStack(Blocks.field_150325_L, 1, -1));
        ModBrewRecipes.emptinessBrew = BotaniaAPI.registerBrewRecipe(ModBrews.emptiness, new ItemStack(Items.field_151075_bm), new ItemStack(Items.field_151016_H), new ItemStack(Items.field_151078_bh), new ItemStack(Items.field_151103_aS), new ItemStack(Items.field_151007_F), new ItemStack(Items.field_151079_bi));
        ModBrewRecipes.bloodthirstBrew = BotaniaAPI.registerBrewRecipe(ModBrews.bloodthirst, new ItemStack(Items.field_151075_bm), new ItemStack(Items.field_151071_bq), new ItemStack(Items.field_151100_aR, 1, 4), new ItemStack(Items.field_151059_bz), new ItemStack(Items.field_151042_j));
        ModBrewRecipes.allureBrew = BotaniaAPI.registerBrewRecipe(ModBrews.allure, new ItemStack(Items.field_151075_bm), new ItemStack(Items.field_151115_aP), new ItemStack(Items.field_151128_bU), new ItemStack(Items.field_151150_bK));
        ModBrewRecipes.clearBrew = BotaniaAPI.registerBrewRecipe(ModBrews.clear, new ItemStack(Items.field_151075_bm), new ItemStack(Items.field_151128_bU), new ItemStack(Items.field_151166_bC), new ItemStack(Items.field_151127_ba));
    }
    
    public static void initTC() {
        final Item salisMundus = (Item)Item.field_150901_e.func_82594_a((Object)new ResourceLocation("thaumcraft", "salis_mundus"));
        final Item bathSalts = (Item)Item.field_150901_e.func_82594_a((Object)new ResourceLocation("thaumcraft", "bath_salts"));
        final Item amber = (Item)Item.field_150901_e.func_82594_a((Object)new ResourceLocation("thaumcraft", "amber"));
        ModBrewRecipes.warpWardBrew = BotaniaAPI.registerBrewRecipe(ModBrews.warpWard, new ItemStack(Items.field_151075_bm), new ItemStack(salisMundus), new ItemStack(bathSalts), new ItemStack(amber));
    }
}
