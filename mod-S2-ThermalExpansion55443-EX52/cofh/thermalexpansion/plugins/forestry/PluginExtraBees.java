// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalexpansion.plugins.forestry;

import net.minecraftforge.fluids.Fluid;
import cofh.thermalfoundation.item.ItemMaterial;
import net.minecraft.init.Blocks;
import cofh.core.util.helpers.ItemHelper;
import cofh.thermalexpansion.util.managers.machine.CentrifugeManager;
import java.util.Arrays;
import cofh.thermalexpansion.util.managers.machine.TransposerManager;
import net.minecraftforge.fluids.FluidStack;
import net.minecraftforge.fluids.FluidRegistry;
import net.minecraft.item.ItemStack;
import net.minecraft.init.Items;
import cofh.thermalexpansion.plugins.PluginTEBase;

public class PluginExtraBees extends PluginTEBase
{
    public static final String PARENT_ID = "forestry";
    public static final String MOD_ID = "extrabees";
    public static final String MOD_NAME = "Extra Bees";
    
    public PluginExtraBees() {
        super("extrabees", "Extra Bees");
    }
    
    @Override
    public void initializeDelegate() {
        final ItemStack dropHoney = this.getItemStack("forestry", "honey_drop", 1, 0);
        final ItemStack wax = this.getItemStack("forestry", "beeswax", 1, 0);
        final ItemStack compost = this.getItemStack("forestry", "fertilizer_bio", 1, 0);
        final ItemStack combBarren = this.getItemStack("honey_comb", 1, 0);
        final ItemStack combRotten = this.getItemStack("honey_comb", 1, 1);
        final ItemStack combBone = this.getItemStack("honey_comb", 1, 2);
        final ItemStack combOil = this.getItemStack("honey_comb", 1, 3);
        final ItemStack combCoal = this.getItemStack("honey_comb", 1, 4);
        final ItemStack combFuel = this.getItemStack("honey_comb", 1, 5);
        final ItemStack combWater = this.getItemStack("honey_comb", 1, 6);
        final ItemStack combMilk = this.getItemStack("honey_comb", 1, 7);
        final ItemStack combFruit = this.getItemStack("honey_comb", 1, 8);
        final ItemStack combSeed = this.getItemStack("honey_comb", 1, 9);
        final ItemStack combAlcohol = this.getItemStack("honey_comb", 1, 10);
        final ItemStack combStone = this.getItemStack("honey_comb", 1, 11);
        final ItemStack combRedstone = this.getItemStack("honey_comb", 1, 12);
        final ItemStack combResin = this.getItemStack("honey_comb", 1, 13);
        final ItemStack combIC2Energy = this.getItemStack("honey_comb", 1, 14);
        final ItemStack combIron = this.getItemStack("honey_comb", 1, 15);
        final ItemStack combGold = this.getItemStack("honey_comb", 1, 16);
        final ItemStack combCopper = this.getItemStack("honey_comb", 1, 17);
        final ItemStack combTin = this.getItemStack("honey_comb", 1, 18);
        final ItemStack combSilver = this.getItemStack("honey_comb", 1, 19);
        final ItemStack combUranium = this.getItemStack("honey_comb", 1, 21);
        final ItemStack combClay = this.getItemStack("honey_comb", 1, 22);
        final ItemStack combOld = this.getItemStack("honey_comb", 1, 23);
        final ItemStack combFungal = this.getItemStack("honey_comb", 1, 24);
        final ItemStack combCreosote = this.getItemStack("honey_comb", 1, 25);
        final ItemStack combLatex = this.getItemStack("honey_comb", 1, 26);
        final ItemStack combAcidic = this.getItemStack("honey_comb", 1, 27);
        final ItemStack combVenomous = this.getItemStack("honey_comb", 1, 28);
        final ItemStack combSlime = this.getItemStack("honey_comb", 1, 29);
        final ItemStack combBlaze = this.getItemStack("honey_comb", 1, 30);
        final ItemStack combCoffee = this.getItemStack("honey_comb", 1, 31);
        final ItemStack combGlacial = this.getItemStack("honey_comb", 1, 32);
        final ItemStack combShadow = this.getItemStack("honey_comb", 1, 36);
        final ItemStack combLead = this.getItemStack("honey_comb", 1, 37);
        final ItemStack combZinc = this.getItemStack("honey_comb", 1, 40);
        final ItemStack combTitanium = this.getItemStack("honey_comb", 1, 41);
        final ItemStack combTungsten = this.getItemStack("honey_comb", 1, 42);
        final ItemStack combPlatinum = this.getItemStack("honey_comb", 1, 45);
        final ItemStack combLapis = this.getItemStack("honey_comb", 1, 46);
        final ItemStack combSodalite = this.getItemStack("honey_comb", 1, 47);
        final ItemStack combPyrite = this.getItemStack("honey_comb", 1, 48);
        final ItemStack combBauxite = this.getItemStack("honey_comb", 1, 49);
        final ItemStack combCinnabar = this.getItemStack("honey_comb", 1, 50);
        final ItemStack combSphalerite = this.getItemStack("honey_comb", 1, 51);
        final ItemStack combEmerald = this.getItemStack("honey_comb", 1, 52);
        final ItemStack combRuby = this.getItemStack("honey_comb", 1, 53);
        final ItemStack combSapphire = this.getItemStack("honey_comb", 1, 54);
        final ItemStack combDiamond = this.getItemStack("honey_comb", 1, 56);
        final ItemStack combNickel = this.getItemStack("honey_comb", 1, 73);
        final ItemStack combGlowstone = this.getItemStack("honey_comb", 1, 75);
        final ItemStack combSaltpeter = this.getItemStack("honey_comb", 1, 76);
        final ItemStack combCompost = this.getItemStack("honey_comb", 1, 79);
        final ItemStack combSawdust = this.getItemStack("honey_comb", 1, 80);
        final ItemStack combCertus = this.getItemStack("honey_comb", 1, 81);
        final ItemStack combEnderPearl = this.getItemStack("honey_comb", 1, 82);
        final ItemStack combYellorium = this.getItemStack("honey_comb", 1, 83);
        final ItemStack combCyanite = this.getItemStack("honey_comb", 1, 84);
        final ItemStack combBlutonium = this.getItemStack("honey_comb", 1, 85);
        final ItemStack dropEnergy = this.getItemStack("honey_drop", 1, 0);
        final ItemStack dropAcid = this.getItemStack("honey_drop", 1, 1);
        final ItemStack dropPoison = this.getItemStack("honey_drop", 1, 2);
        final ItemStack dropApple = this.getItemStack("honey_drop", 1, 3);
        final ItemStack dropIce = this.getItemStack("honey_drop", 1, 5);
        final ItemStack dropMilk = this.getItemStack("honey_drop", 1, 6);
        final ItemStack dropSeed = this.getItemStack("honey_drop", 1, 7);
        final ItemStack dropAlcohol = this.getItemStack("honey_drop", 1, 8);
        final ItemStack dustRedstone = new ItemStack(Items.field_151137_ax);
        final ItemStack dustGlowstone = new ItemStack(Items.field_151114_aO);
        final ItemStack gemLapis = new ItemStack(Items.field_151100_aR, 6, 4);
        final ItemStack gemQuartz = new ItemStack(Items.field_151128_bU);
        final ItemStack grainsIron = this.getItemStack("misc", 1, 6);
        final ItemStack grainsGold = this.getItemStack("misc", 1, 7);
        final ItemStack grainsSilver = this.getItemStack("misc", 1, 8);
        final ItemStack grainsPlatinum = this.getItemStack("misc", 1, 9);
        final ItemStack grainsCopper = this.getItemStack("misc", 1, 10);
        final ItemStack grainsTin = this.getItemStack("misc", 1, 11);
        final ItemStack grainsNickel = this.getItemStack("misc", 1, 12);
        final ItemStack grainsLead = this.getItemStack("misc", 1, 13);
        final ItemStack grainsZinc = this.getItemStack("misc", 1, 14);
        final ItemStack grainsTitanium = this.getItemStack("misc", 1, 15);
        final ItemStack grainsTungsten = this.getItemStack("misc", 1, 16);
        final ItemStack grainsCoal = this.getItemStack("misc", 1, 18);
        final ItemStack grainsYellorium = this.getItemStack("misc", 1, 27);
        final ItemStack grainsCyanite = this.getItemStack("misc", 1, 28);
        final ItemStack grainsBlutonium = this.getItemStack("misc", 1, 29);
        final ItemStack propolisWater = this.getItemStack("propolis", 1, 0);
        final ItemStack propolisOil = this.getItemStack("propolis", 1, 1);
        final ItemStack propolisFuel = this.getItemStack("propolis", 1, 2);
        final ItemStack propolisCreosote = this.getItemStack("propolis", 1, 7);
        final ItemStack shardDiamond = this.getItemStack("misc", 1, 1);
        final ItemStack shardEmerald = this.getItemStack("misc", 1, 2);
        final ItemStack shardRuby = this.getItemStack("misc", 1, 3);
        final ItemStack shardSapphire = this.getItemStack("misc", 1, 4);
        final ItemStack[] tintedCombs = new ItemStack[16];
        final ItemStack[] tintedDrops = new ItemStack[16];
        final ItemStack[] dye = new ItemStack[16];
        final int tintedCombStart = 57;
        final int tintedDropStart = 13;
        for (int i = 0; i < 16; ++i) {
            tintedCombs[i] = this.getItemStack("honey_comb", 1, i + tintedCombStart);
            tintedDrops[i] = this.getItemStack("honey_drop", 1, i + tintedDropStart);
        }
        dye[0] = this.getItemStack("misc", 1, 19);
        dye[1] = this.getItemStack("misc", 1, 20);
        dye[2] = this.getItemStack("misc", 1, 21);
        dye[3] = this.getItemStack("misc", 1, 22);
        dye[4] = this.getItemStack("misc", 1, 24);
        dye[5] = this.getItemStack("misc", 1, 23);
        dye[6] = this.getItemStack("misc", 1, 25);
        dye[7] = new ItemStack(Items.field_151100_aR, 1, 14);
        dye[8] = new ItemStack(Items.field_151100_aR, 1, 6);
        dye[9] = new ItemStack(Items.field_151100_aR, 1, 5);
        dye[10] = new ItemStack(Items.field_151100_aR, 1, 8);
        dye[11] = new ItemStack(Items.field_151100_aR, 1, 12);
        dye[12] = new ItemStack(Items.field_151100_aR, 1, 9);
        dye[13] = new ItemStack(Items.field_151100_aR, 1, 10);
        dye[14] = new ItemStack(Items.field_151100_aR, 1, 13);
        dye[15] = new ItemStack(Items.field_151100_aR, 1, 7);
        final Fluid honey = FluidRegistry.getFluid("for.honey");
        int energy = 4000;
        if (honey != null) {
            for (int j = 0; j < 16; ++j) {
                TransposerManager.addExtractRecipe(energy, tintedDrops[j], dye[j], new FluidStack(honey, 200), 100, false);
            }
        }
        energy = 2000;
        CentrifugeManager.addRecipe(energy, combBarren, Arrays.asList(dropHoney, wax), Arrays.asList(50, 100), null);
        CentrifugeManager.addRecipe(energy, combRotten, Arrays.asList(new ItemStack(Items.field_151078_bh), dropHoney, wax), Arrays.asList(80, 20, 20), null);
        CentrifugeManager.addRecipe(energy, combBone, Arrays.asList(new ItemStack(Items.field_151100_aR, 1, 15), dropHoney, wax), Arrays.asList(80, 20, 20), null);
        CentrifugeManager.addRecipe(energy, combOil, Arrays.asList(propolisOil, dropHoney), Arrays.asList(100, 90), null);
        CentrifugeManager.addRecipe(energy, combCoal, Arrays.asList(grainsCoal, dropHoney, wax), Arrays.asList(100, 75, 80), null);
        CentrifugeManager.addRecipe(energy, combFuel, Arrays.asList(propolisFuel, dropHoney), Arrays.asList(100, 90), null);
        CentrifugeManager.addRecipe(energy, combWater, Arrays.asList(propolisWater, dropHoney), Arrays.asList(100, 90), null);
        CentrifugeManager.addRecipe(energy, combMilk, Arrays.asList(dropMilk, dropHoney), Arrays.asList(100, 90), null);
        CentrifugeManager.addRecipe(energy, combFruit, Arrays.asList(dropApple, dropHoney), Arrays.asList(100, 90), null);
        CentrifugeManager.addRecipe(energy, combSeed, Arrays.asList(dropSeed, dropHoney), Arrays.asList(100, 90), null);
        CentrifugeManager.addRecipe(energy, combAlcohol, Arrays.asList(dropAlcohol, dropHoney), Arrays.asList(100, 90), null);
        CentrifugeManager.addRecipe(energy, combStone, Arrays.asList(dropHoney, wax), Arrays.asList(25, 50), null);
        CentrifugeManager.addRecipe(energy, combRedstone, Arrays.asList(dustRedstone, dropHoney, wax), Arrays.asList(100, 50, 80), null);
        CentrifugeManager.addRecipe(energy, combIC2Energy, Arrays.asList(dropEnergy, dustRedstone, wax), Arrays.asList(100, 75, 80), null);
        CentrifugeManager.addRecipe(energy, combIron, Arrays.asList(grainsIron, dropHoney, wax), Arrays.asList(100, 25, 50), null);
        CentrifugeManager.addRecipe(energy, combGold, Arrays.asList(grainsGold, dropHoney, wax), Arrays.asList(100, 25, 50), null);
        CentrifugeManager.addRecipe(energy, combCopper, Arrays.asList(grainsCopper, dropHoney, wax), Arrays.asList(100, 25, 50), null);
        CentrifugeManager.addRecipe(energy, combTin, Arrays.asList(grainsTin, dropHoney, wax), Arrays.asList(100, 25, 50), null);
        CentrifugeManager.addRecipe(energy, combSilver, Arrays.asList(grainsSilver, dropHoney, wax), Arrays.asList(100, 25, 50), null);
        CentrifugeManager.addRecipe(energy, combUranium, Arrays.asList(ItemHelper.getOre("crushedUranium"), dropHoney, wax), Arrays.asList(50, 25, 50), null);
        CentrifugeManager.addRecipe(energy, combClay, Arrays.asList(new ItemStack(Items.field_151119_aD), dropHoney, wax), Arrays.asList(80, 80, 25), null);
        CentrifugeManager.addRecipe(energy, combOld, Arrays.asList(dropHoney, wax), Arrays.asList(90, 100), null);
        CentrifugeManager.addRecipe(energy, combFungal, Arrays.asList(new ItemStack(Blocks.field_150420_aW), new ItemStack(Blocks.field_150419_aX), wax), Arrays.asList(100, 75, 90), null);
        CentrifugeManager.addRecipe(energy, combCreosote, Arrays.asList(propolisCreosote, dropHoney), Arrays.asList(70, 50), null);
        CentrifugeManager.addRecipe(energy, combLatex, Arrays.asList(ItemHelper.getOre("itemRubber"), dropHoney, wax), Arrays.asList(100, 50, 85), null);
        CentrifugeManager.addRecipe(energy, combAcidic, Arrays.asList(ItemMaterial.dustSulfur, dropAcid, wax), Arrays.asList(75, 50, 80), null);
        CentrifugeManager.addRecipe(energy, combVenomous, Arrays.asList(dropPoison, dropHoney), Arrays.asList(80, 80), null);
        CentrifugeManager.addRecipe(energy, combSlime, Arrays.asList(new ItemStack(Items.field_151123_aH), dropHoney, wax), Arrays.asList(75, 75, 100), null);
        CentrifugeManager.addRecipe(energy, combBlaze, Arrays.asList(new ItemStack(Items.field_151065_br), wax), Arrays.asList(100, 75), null);
        CentrifugeManager.addRecipe(energy, combGlacial, Arrays.asList(dropIce, dropHoney), Arrays.asList(80, 75), null);
        CentrifugeManager.addRecipe(energy, combShadow, Arrays.asList(ItemMaterial.dustObsidian, dropHoney), Arrays.asList(75, 50), null);
        CentrifugeManager.addRecipe(energy, combLead, Arrays.asList(grainsLead, dropHoney, wax), Arrays.asList(100, 25, 50), null);
        CentrifugeManager.addRecipe(energy, combZinc, Arrays.asList(grainsZinc, dropHoney, wax), Arrays.asList(100, 25, 50), null);
        CentrifugeManager.addRecipe(energy, combTitanium, Arrays.asList(grainsTitanium, dropHoney, wax), Arrays.asList(100, 25, 50), null);
        CentrifugeManager.addRecipe(energy, combTungsten, Arrays.asList(grainsTungsten, dropHoney, wax), Arrays.asList(100, 25, 50), null);
        CentrifugeManager.addRecipe(energy, combPlatinum, Arrays.asList(grainsPlatinum, dropHoney, wax), Arrays.asList(100, 25, 50), null);
        CentrifugeManager.addRecipe(energy, combLapis, Arrays.asList(gemLapis, dropHoney, wax), Arrays.asList(100, 25, 50), null);
        CentrifugeManager.addRecipe(energy, combSodalite, Arrays.asList(ItemHelper.getOre("dustSmallSodalite"), ItemHelper.getOre("dustSmallAluminum"), dropHoney, wax), Arrays.asList(100, 100, 25, 50), null);
        CentrifugeManager.addRecipe(energy, combPyrite, Arrays.asList(ItemHelper.getOre("dustSmallPyrite"), ItemHelper.getOre("dustSmallIron"), dropHoney, wax), Arrays.asList(100, 100, 25, 50), null);
        CentrifugeManager.addRecipe(energy, combBauxite, Arrays.asList(ItemHelper.getOre("dustSmallBauxite"), ItemHelper.getOre("dustSmallAluminum"), dropHoney, wax), Arrays.asList(100, 100, 25, 50), null);
        CentrifugeManager.addRecipe(energy, combCinnabar, Arrays.asList(ItemHelper.getOre("dustSmallCinnabar"), dustRedstone, dropHoney, wax), Arrays.asList(100, 5, 25, 50), null);
        CentrifugeManager.addRecipe(energy, combSphalerite, Arrays.asList(ItemHelper.getOre("dustSmallSphalerite"), ItemHelper.getOre("dustSmallZinc"), dropHoney, wax), Arrays.asList(100, 100, 25, 50), null);
        CentrifugeManager.addRecipe(energy, combEmerald, Arrays.asList(shardEmerald, dropHoney, wax), Arrays.asList(100, 25, 50), null);
        CentrifugeManager.addRecipe(energy, combRuby, Arrays.asList(shardRuby, dropHoney, wax), Arrays.asList(100, 25, 50), null);
        CentrifugeManager.addRecipe(energy, combSapphire, Arrays.asList(shardSapphire, dropHoney, wax), Arrays.asList(100, 25, 50), null);
        CentrifugeManager.addRecipe(energy, combDiamond, Arrays.asList(shardDiamond, dropHoney, wax), Arrays.asList(100, 25, 50), null);
        CentrifugeManager.addRecipe(energy, combNickel, Arrays.asList(grainsNickel, dropHoney, wax), Arrays.asList(100, 25, 50), null);
        CentrifugeManager.addRecipe(energy, combGlowstone, Arrays.asList(dustGlowstone, dropHoney), Arrays.asList(100, 25), null);
        CentrifugeManager.addRecipe(energy, combSaltpeter, Arrays.asList(ItemMaterial.dustNiter, dropHoney), Arrays.asList(100, 25), null);
        CentrifugeManager.addRecipe(energy, combCompost, Arrays.asList(compost, dropHoney), Arrays.asList(100, 25), null);
        CentrifugeManager.addRecipe(energy, combSawdust, Arrays.asList(ItemMaterial.dustWood, dropHoney), Arrays.asList(100, 25), null);
        CentrifugeManager.addRecipe(energy, combCertus, Arrays.asList(ItemHelper.getOre("dustCertusQuartz"), gemQuartz, dropHoney), Arrays.asList(20, 25, 25), null);
        CentrifugeManager.addRecipe(energy, combEnderPearl, Arrays.asList(ItemHelper.getOre("dustEnderPearl"), dropHoney), Arrays.asList(25, 25), null);
        CentrifugeManager.addRecipe(energy, combYellorium, Arrays.asList(grainsYellorium, dropHoney, wax), Arrays.asList(100, 25, 50), null);
        CentrifugeManager.addRecipe(energy, combCyanite, Arrays.asList(grainsCyanite, dropHoney, wax), Arrays.asList(100, 25, 50), null);
        CentrifugeManager.addRecipe(energy, combBlutonium, Arrays.asList(grainsBlutonium, dropHoney, wax), Arrays.asList(100, 25, 50), null);
        for (int j = 0; j < 16; ++j) {
            CentrifugeManager.addRecipe(energy, tintedCombs[j], Arrays.asList(tintedDrops[j], dropHoney, wax), Arrays.asList(100, 80, 80), null);
        }
    }
}
