// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.crafting;

import vazkii.botania.common.Botania;
import net.minecraft.block.Block;
import vazkii.botania.common.block.ModFluffBlocks;
import vazkii.botania.common.item.ModItems;
import vazkii.botania.common.core.handler.ConfigHandler;
import net.minecraft.init.Blocks;
import java.util.ArrayList;
import vazkii.botania.api.BotaniaAPI;
import net.minecraft.item.ItemStack;
import net.minecraft.init.Items;
import java.util.List;
import vazkii.botania.api.recipe.RecipeManaInfusion;

public final class ModManaAlchemyRecipes
{
    public static RecipeManaInfusion leatherRecipe;
    public static List<RecipeManaInfusion> woodRecipes;
    public static List<RecipeManaInfusion> saplingRecipes;
    public static RecipeManaInfusion glowstoneDustRecipe;
    public static List<RecipeManaInfusion> quartzRecipes;
    public static RecipeManaInfusion chiseledBrickRecipe;
    public static RecipeManaInfusion iceRecipe;
    public static List<RecipeManaInfusion> swampFolliageRecipes;
    public static List<RecipeManaInfusion> fishRecipes;
    public static List<RecipeManaInfusion> cropRecipes;
    public static RecipeManaInfusion potatoRecipe;
    public static RecipeManaInfusion netherWartRecipe;
    public static List<RecipeManaInfusion> gunpowderAndFlintRecipes;
    public static RecipeManaInfusion nameTagRecipe;
    public static List<RecipeManaInfusion> stringRecipes;
    public static List<RecipeManaInfusion> slimeballCactusRecipes;
    public static RecipeManaInfusion enderPearlRecipe;
    public static List<RecipeManaInfusion> redstoneToGlowstoneRecipes;
    public static RecipeManaInfusion sandRecipe;
    public static RecipeManaInfusion redSandRecipe;
    public static List<RecipeManaInfusion> clayBreakdownRecipes;
    public static RecipeManaInfusion coarseDirtRecipe;
    public static List<RecipeManaInfusion> stoneRecipes;
    public static List<RecipeManaInfusion> tallgrassRecipes;
    public static List<RecipeManaInfusion> flowersRecipes;
    public static RecipeManaInfusion chorusRecipe;
    public static List<RecipeManaInfusion> prismarineRecipes;
    
    public static void init() {
        ModManaAlchemyRecipes.leatherRecipe = BotaniaAPI.registerManaAlchemyRecipe(new ItemStack(Items.field_151116_aA), new ItemStack(Items.field_151078_bh), 600);
        (ModManaAlchemyRecipes.woodRecipes = new ArrayList<RecipeManaInfusion>()).add(BotaniaAPI.registerManaAlchemyRecipe(new ItemStack(Blocks.field_150364_r, 1, 0), new ItemStack(Blocks.field_150363_s, 1, 1), 40));
        ModManaAlchemyRecipes.woodRecipes.add(BotaniaAPI.registerManaAlchemyRecipe(new ItemStack(Blocks.field_150364_r, 1, 1), new ItemStack(Blocks.field_150364_r, 1, 0), 40));
        ModManaAlchemyRecipes.woodRecipes.add(BotaniaAPI.registerManaAlchemyRecipe(new ItemStack(Blocks.field_150364_r, 1, 2), new ItemStack(Blocks.field_150364_r, 1, 1), 40));
        ModManaAlchemyRecipes.woodRecipes.add(BotaniaAPI.registerManaAlchemyRecipe(new ItemStack(Blocks.field_150364_r, 1, 3), new ItemStack(Blocks.field_150364_r, 1, 2), 40));
        ModManaAlchemyRecipes.woodRecipes.add(BotaniaAPI.registerManaAlchemyRecipe(new ItemStack(Blocks.field_150363_s, 1, 0), new ItemStack(Blocks.field_150364_r, 1, 3), 40));
        ModManaAlchemyRecipes.woodRecipes.add(BotaniaAPI.registerManaAlchemyRecipe(new ItemStack(Blocks.field_150363_s, 1, 1), new ItemStack(Blocks.field_150363_s, 1, 0), 40));
        ModManaAlchemyRecipes.saplingRecipes = new ArrayList<RecipeManaInfusion>();
        for (int i = 0; i < 6; ++i) {
            ModManaAlchemyRecipes.saplingRecipes.add(BotaniaAPI.registerManaAlchemyRecipe(new ItemStack(Blocks.field_150345_g, 1, (i == 5) ? 0 : (i + 1)), new ItemStack(Blocks.field_150345_g, 1, i), 120));
        }
        ModManaAlchemyRecipes.glowstoneDustRecipe = BotaniaAPI.registerManaAlchemyRecipe(new ItemStack(Items.field_151114_aO, 4), new ItemStack(Blocks.field_150426_aN), 25);
        (ModManaAlchemyRecipes.quartzRecipes = new ArrayList<RecipeManaInfusion>()).add(BotaniaAPI.registerManaAlchemyRecipe(new ItemStack(Items.field_151128_bU, 4), new ItemStack(Blocks.field_150371_ca, 1, 32767), 25));
        if (ConfigHandler.darkQuartzEnabled) {
            ModManaAlchemyRecipes.quartzRecipes.add(BotaniaAPI.registerManaAlchemyRecipe(new ItemStack(ModItems.quartz, 4, 0), new ItemStack(ModFluffBlocks.darkQuartz, 1, 32767), 25));
        }
        ModManaAlchemyRecipes.quartzRecipes.add(BotaniaAPI.registerManaAlchemyRecipe(new ItemStack(ModItems.quartz, 4, 1), new ItemStack(ModFluffBlocks.manaQuartz, 1, 32767), 25));
        ModManaAlchemyRecipes.quartzRecipes.add(BotaniaAPI.registerManaAlchemyRecipe(new ItemStack(ModItems.quartz, 4, 2), new ItemStack(ModFluffBlocks.blazeQuartz, 1, 32767), 25));
        ModManaAlchemyRecipes.quartzRecipes.add(BotaniaAPI.registerManaAlchemyRecipe(new ItemStack(ModItems.quartz, 4, 3), new ItemStack(ModFluffBlocks.lavenderQuartz, 1, 32767), 25));
        ModManaAlchemyRecipes.quartzRecipes.add(BotaniaAPI.registerManaAlchemyRecipe(new ItemStack(ModItems.quartz, 4, 4), new ItemStack(ModFluffBlocks.redQuartz, 1, 32767), 25));
        ModManaAlchemyRecipes.quartzRecipes.add(BotaniaAPI.registerManaAlchemyRecipe(new ItemStack(ModItems.quartz, 4, 5), new ItemStack(ModFluffBlocks.elfQuartz, 1, 32767), 25));
        ModManaAlchemyRecipes.chiseledBrickRecipe = BotaniaAPI.registerManaAlchemyRecipe(new ItemStack(Blocks.field_150417_aV, 1, 3), new ItemStack(Blocks.field_150417_aV), 150);
        ModManaAlchemyRecipes.iceRecipe = BotaniaAPI.registerManaAlchemyRecipe(new ItemStack(Blocks.field_150432_aD), new ItemStack(Blocks.field_150433_aE), 2250);
        (ModManaAlchemyRecipes.swampFolliageRecipes = new ArrayList<RecipeManaInfusion>()).add(BotaniaAPI.registerManaAlchemyRecipe(new ItemStack(Blocks.field_150392_bi), new ItemStack(Blocks.field_150395_bd), 320));
        ModManaAlchemyRecipes.swampFolliageRecipes.add(BotaniaAPI.registerManaAlchemyRecipe(new ItemStack(Blocks.field_150395_bd), new ItemStack(Blocks.field_150392_bi), 320));
        ModManaAlchemyRecipes.fishRecipes = new ArrayList<RecipeManaInfusion>();
        for (int i = 0; i < 4; ++i) {
            ModManaAlchemyRecipes.fishRecipes.add(BotaniaAPI.registerManaAlchemyRecipe(new ItemStack(Items.field_151115_aP, 1, (i == 3) ? 0 : (i + 1)), new ItemStack(Items.field_151115_aP, 1, i), 200));
        }
        (ModManaAlchemyRecipes.cropRecipes = new ArrayList<RecipeManaInfusion>()).add(BotaniaAPI.registerManaAlchemyRecipe(new ItemStack(Items.field_151014_N), new ItemStack(Items.field_151100_aR, 1, 3), 6000));
        ModManaAlchemyRecipes.cropRecipes.add(BotaniaAPI.registerManaAlchemyRecipe(new ItemStack(Items.field_151174_bG), new ItemStack(Items.field_151015_O), 6000));
        ModManaAlchemyRecipes.cropRecipes.add(BotaniaAPI.registerManaAlchemyRecipe(new ItemStack(Items.field_151172_bF), new ItemStack(Items.field_151174_bG), 6000));
        ModManaAlchemyRecipes.cropRecipes.add(BotaniaAPI.registerManaAlchemyRecipe(new ItemStack(Items.field_185163_cU), new ItemStack(Items.field_151172_bF), 6000));
        ModManaAlchemyRecipes.cropRecipes.add(BotaniaAPI.registerManaAlchemyRecipe(new ItemStack(Items.field_151081_bc), new ItemStack(Items.field_185163_cU), 6000));
        ModManaAlchemyRecipes.cropRecipes.add(BotaniaAPI.registerManaAlchemyRecipe(new ItemStack(Items.field_151080_bb), new ItemStack(Items.field_151081_bc), 6000));
        ModManaAlchemyRecipes.cropRecipes.add(BotaniaAPI.registerManaAlchemyRecipe(new ItemStack(Items.field_151100_aR, 1, 3), new ItemStack(Items.field_151080_bb), 6000));
        ModManaAlchemyRecipes.potatoRecipe = BotaniaAPI.registerManaAlchemyRecipe(new ItemStack(Items.field_151174_bG), new ItemStack(Items.field_151170_bI), 1200);
        ModManaAlchemyRecipes.netherWartRecipe = BotaniaAPI.registerManaAlchemyRecipe(new ItemStack(Items.field_151075_bm), new ItemStack(Items.field_151072_bj), 4000);
        (ModManaAlchemyRecipes.gunpowderAndFlintRecipes = new ArrayList<RecipeManaInfusion>()).add(BotaniaAPI.registerManaAlchemyRecipe(new ItemStack(Items.field_151145_ak), new ItemStack(Items.field_151016_H), 200));
        ModManaAlchemyRecipes.gunpowderAndFlintRecipes.add(BotaniaAPI.registerManaAlchemyRecipe(new ItemStack(Items.field_151016_H), new ItemStack(Items.field_151145_ak), 200));
        ModManaAlchemyRecipes.nameTagRecipe = BotaniaAPI.registerManaAlchemyRecipe(new ItemStack(Items.field_151057_cb), new ItemStack(Items.field_151099_bA), 16000);
        ModManaAlchemyRecipes.stringRecipes = new ArrayList<RecipeManaInfusion>();
        for (int i = 0; i < 16; ++i) {
            ModManaAlchemyRecipes.stringRecipes.add(BotaniaAPI.registerManaAlchemyRecipe(new ItemStack(Items.field_151007_F, 3), new ItemStack(Blocks.field_150325_L, 1, i), 100));
        }
        (ModManaAlchemyRecipes.slimeballCactusRecipes = new ArrayList<RecipeManaInfusion>()).add(BotaniaAPI.registerManaAlchemyRecipe(new ItemStack(Items.field_151123_aH), new ItemStack((Block)Blocks.field_150434_aF), 1200));
        ModManaAlchemyRecipes.slimeballCactusRecipes.add(BotaniaAPI.registerManaAlchemyRecipe(new ItemStack((Block)Blocks.field_150434_aF), new ItemStack(Items.field_151123_aH), 1200));
        ModManaAlchemyRecipes.enderPearlRecipe = BotaniaAPI.registerManaAlchemyRecipe(new ItemStack(Items.field_151079_bi), new ItemStack(Items.field_151073_bk), 28000);
        (ModManaAlchemyRecipes.redstoneToGlowstoneRecipes = new ArrayList<RecipeManaInfusion>()).add(BotaniaAPI.registerManaAlchemyRecipe(new ItemStack(Items.field_151137_ax), new ItemStack(Items.field_151114_aO), 300));
        ModManaAlchemyRecipes.redstoneToGlowstoneRecipes.add(BotaniaAPI.registerManaAlchemyRecipe(new ItemStack(Items.field_151114_aO), new ItemStack(Items.field_151137_ax), 300));
        ModManaAlchemyRecipes.sandRecipe = BotaniaAPI.registerManaAlchemyRecipe(new ItemStack(Block.func_149684_b("sand")), new ItemStack(Blocks.field_150347_e), 50);
        ModManaAlchemyRecipes.redSandRecipe = BotaniaAPI.registerManaAlchemyRecipe(new ItemStack(Block.func_149684_b("sand"), 1, 1), new ItemStack(Blocks.field_150405_ch), 50);
        (ModManaAlchemyRecipes.clayBreakdownRecipes = new ArrayList<RecipeManaInfusion>()).add(BotaniaAPI.registerManaAlchemyRecipe(new ItemStack(Items.field_151119_aD, 4), new ItemStack(Blocks.field_150435_aG), 25));
        ModManaAlchemyRecipes.clayBreakdownRecipes.add(BotaniaAPI.registerManaAlchemyRecipe(new ItemStack(Items.field_151118_aC, 4), new ItemStack(Blocks.field_150336_V), 25));
        ModManaAlchemyRecipes.coarseDirtRecipe = BotaniaAPI.registerManaAlchemyRecipe(new ItemStack(Blocks.field_150346_d, 1, 1), new ItemStack(Blocks.field_150346_d), 120);
        (ModManaAlchemyRecipes.stoneRecipes = new ArrayList<RecipeManaInfusion>()).add(BotaniaAPI.registerManaAlchemyRecipe(new ItemStack(Blocks.field_150348_b, 1, 5), new ItemStack(Blocks.field_150348_b), 200));
        ModManaAlchemyRecipes.stoneRecipes.add(BotaniaAPI.registerManaAlchemyRecipe(new ItemStack(Blocks.field_150348_b, 1, 3), new ItemStack(Blocks.field_150348_b, 1, 5), 200));
        ModManaAlchemyRecipes.stoneRecipes.add(BotaniaAPI.registerManaAlchemyRecipe(new ItemStack(Blocks.field_150348_b, 1, 1), new ItemStack(Blocks.field_150348_b, 1, 3), 200));
        ModManaAlchemyRecipes.stoneRecipes.add(BotaniaAPI.registerManaAlchemyRecipe(new ItemStack(Blocks.field_150348_b, 1, 5), new ItemStack(Blocks.field_150348_b, 1, 1), 200));
        (ModManaAlchemyRecipes.tallgrassRecipes = new ArrayList<RecipeManaInfusion>()).add(BotaniaAPI.registerManaAlchemyRecipe(new ItemStack((Block)Blocks.field_150330_I), new ItemStack((Block)Blocks.field_150329_H, 1, 2), 500));
        ModManaAlchemyRecipes.tallgrassRecipes.add(BotaniaAPI.registerManaAlchemyRecipe(new ItemStack((Block)Blocks.field_150329_H, 1, 1), new ItemStack((Block)Blocks.field_150330_I), 500));
        ModManaAlchemyRecipes.tallgrassRecipes.add(BotaniaAPI.registerManaAlchemyRecipe(new ItemStack((Block)Blocks.field_150329_H, 1, 2), new ItemStack((Block)Blocks.field_150329_H, 1, 1), 500));
        (ModManaAlchemyRecipes.flowersRecipes = new ArrayList<RecipeManaInfusion>()).add(BotaniaAPI.registerManaAlchemyRecipe(new ItemStack((Block)Blocks.field_150328_O), new ItemStack((Block)Blocks.field_150327_N), 400));
        ModManaAlchemyRecipes.flowersRecipes.add(BotaniaAPI.registerManaAlchemyRecipe(new ItemStack((Block)Blocks.field_150328_O, 1, 1), new ItemStack((Block)Blocks.field_150328_O), 400));
        ModManaAlchemyRecipes.flowersRecipes.add(BotaniaAPI.registerManaAlchemyRecipe(new ItemStack((Block)Blocks.field_150328_O, 1, 2), new ItemStack((Block)Blocks.field_150328_O, 1, 1), 400));
        ModManaAlchemyRecipes.flowersRecipes.add(BotaniaAPI.registerManaAlchemyRecipe(new ItemStack((Block)Blocks.field_150328_O, 1, 3), new ItemStack((Block)Blocks.field_150328_O, 1, 2), 400));
        ModManaAlchemyRecipes.flowersRecipes.add(BotaniaAPI.registerManaAlchemyRecipe(new ItemStack((Block)Blocks.field_150328_O, 1, 4), new ItemStack((Block)Blocks.field_150328_O, 1, 3), 400));
        ModManaAlchemyRecipes.flowersRecipes.add(BotaniaAPI.registerManaAlchemyRecipe(new ItemStack((Block)Blocks.field_150328_O, 1, 5), new ItemStack((Block)Blocks.field_150328_O, 1, 4), 400));
        ModManaAlchemyRecipes.flowersRecipes.add(BotaniaAPI.registerManaAlchemyRecipe(new ItemStack((Block)Blocks.field_150328_O, 1, 6), new ItemStack((Block)Blocks.field_150328_O, 1, 5), 400));
        ModManaAlchemyRecipes.flowersRecipes.add(BotaniaAPI.registerManaAlchemyRecipe(new ItemStack((Block)Blocks.field_150328_O, 1, 7), new ItemStack((Block)Blocks.field_150328_O, 1, 6), 400));
        ModManaAlchemyRecipes.flowersRecipes.add(BotaniaAPI.registerManaAlchemyRecipe(new ItemStack((Block)Blocks.field_150328_O, 1, 8), new ItemStack((Block)Blocks.field_150328_O, 1, 7), 400));
        ModManaAlchemyRecipes.flowersRecipes.add(BotaniaAPI.registerManaAlchemyRecipe(new ItemStack((Block)Blocks.field_150398_cm), new ItemStack((Block)Blocks.field_150328_O, 1, 8), 400));
        ModManaAlchemyRecipes.flowersRecipes.add(BotaniaAPI.registerManaAlchemyRecipe(new ItemStack((Block)Blocks.field_150398_cm, 1, 1), new ItemStack((Block)Blocks.field_150398_cm), 400));
        ModManaAlchemyRecipes.flowersRecipes.add(BotaniaAPI.registerManaAlchemyRecipe(new ItemStack((Block)Blocks.field_150398_cm, 1, 4), new ItemStack((Block)Blocks.field_150398_cm, 1, 1), 400));
        ModManaAlchemyRecipes.flowersRecipes.add(BotaniaAPI.registerManaAlchemyRecipe(new ItemStack((Block)Blocks.field_150398_cm, 1, 5), new ItemStack((Block)Blocks.field_150398_cm, 1, 4), 400));
        ModManaAlchemyRecipes.flowersRecipes.add(BotaniaAPI.registerManaAlchemyRecipe(new ItemStack((Block)Blocks.field_150327_N), new ItemStack((Block)Blocks.field_150398_cm, 1, 5), 400));
        ModManaAlchemyRecipes.chorusRecipe = BotaniaAPI.registerManaAlchemyRecipe(new ItemStack(Blocks.field_185766_cS), new ItemStack(Items.field_185162_cT), 10000);
        if (Botania.gardenOfGlassLoaded) {
            (ModManaAlchemyRecipes.prismarineRecipes = new ArrayList<RecipeManaInfusion>()).add(BotaniaAPI.registerManaAlchemyRecipe(new ItemStack(Items.field_179562_cC), new ItemStack(Items.field_151128_bU), 1000));
            ModManaAlchemyRecipes.prismarineRecipes.add(BotaniaAPI.registerManaAlchemyRecipe(new ItemStack(Items.field_179563_cD), new ItemStack(Items.field_179562_cC), 500));
        }
    }
}
