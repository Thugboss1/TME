// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalexpansion.plugins;

import net.minecraft.block.Block;
import net.minecraftforge.fluids.FluidRegistry;
import cofh.thermalexpansion.util.managers.device.TapperManager;
import net.minecraftforge.fluids.FluidStack;
import cofh.thermalfoundation.init.TFFluids;
import net.minecraft.init.Items;
import cofh.core.util.helpers.ItemHelper;
import cofh.thermalexpansion.util.managers.machine.InsolatorManager;
import net.minecraft.item.ItemStack;
import cofh.thermalexpansion.util.managers.machine.SawmillManager;

public class PluginPlants extends PluginTEBase
{
    public static final String MOD_ID = "plants2";
    public static final String MOD_NAME = "Plants";
    
    public PluginPlants() {
        super("plants2", "Plants");
    }
    
    @Override
    public void initializeDelegate() {
        final ItemStack seedAmaranthus = this.getItemStack("amaranthus_h_seeds", 1);
        final ItemStack seedOkra = this.getItemStack("okra_seeds", 1);
        final ItemStack seedPineapple = this.getItemStack("pineapple_seeds", 1);
        final ItemStack cropAmaranthus = this.getItemStack("amaranthus_h", 1);
        final ItemStack cropOkra = this.getItemStack("okra", 1);
        final ItemStack cropPineapple = this.getItemStack("pineapple", 1);
        final ItemStack cropBlackberry = this.getItemStack("blackberry", 1, 0);
        final ItemStack cropBlueberry = this.getItemStack("blueberry", 1, 0);
        final ItemStack cropHuckleberry = this.getItemStack("huckleberry", 1, 0);
        final ItemStack cropRaspberry = this.getItemStack("raspberry", 1, 0);
        final ItemStack bushBlackberry = this.getItemStack("bushling", 1, 0);
        final ItemStack bushBlueberry = this.getItemStack("bushling", 1, 1);
        final ItemStack bushHuckleberry = this.getItemStack("bushling", 1, 4);
        final ItemStack bushRaspberry = this.getItemStack("bushling", 1, 5);
        final ItemStack plantDollsEyes = this.getItemStack("harvest_0", 1, 0);
        final ItemStack plantGalapagos = this.getItemStack("harvest_0", 1, 1);
        final ItemStack plantRagweed = this.getItemStack("harvest_0", 1, 2);
        final ItemStack plantCotton = this.getItemStack("harvest_0", 1, 3);
        final ItemStack plantCarrot = this.getItemStack("harvest_0", 1, 4);
        final ItemStack plantPokeweed = this.getItemStack("harvest_0", 1, 5);
        final ItemStack plantPlantain = this.getItemStack("harvest_0", 1, 6);
        final ItemStack plantBlackRaspberry = this.getItemStack("harvest_0", 1, 7);
        final ItemStack plantWineRaspberry = this.getItemStack("harvest_1", 1, 0);
        final ItemStack plantSaffron = this.getItemStack("harvest_1", 1, 1);
        final ItemStack plantHorsenettle = this.getItemStack("harvest_1", 1, 2);
        final ItemStack plantClimbingNightshade = this.getItemStack("harvest_1", 1, 3);
        final ItemStack plantBlackNightshade = this.getItemStack("harvest_1", 1, 4);
        final ItemStack plantBlazingOrchid = this.getItemStack("nether_harvest", 1, 0);
        final ItemStack plantFloweringMagma = this.getItemStack("nether_harvest", 1, 1);
        final ItemStack plantGoldenFlame = this.getItemStack("nether_harvest", 1, 2);
        final ItemStack plantEmberian = this.getItemStack("nether_harvest", 1, 4);
        final ItemStack plantSmolderingBerry = this.getItemStack("nether_harvest", 1, 5);
        final ItemStack plantDysentery = this.getItemStack("double_harvest_0", 1, 0);
        final ItemStack harvestDollsEyes = this.getItemStack("actaea_p", 1, 0);
        final ItemStack harvestGalapagos = this.getItemStack("alternanthera_f", 1, 0);
        final ItemStack harvestRagweed = this.getItemStack("ambrosia_a", 1, 0);
        final ItemStack harvestCotton = this.getItemStack("generic", 1, 0);
        final ItemStack harvestCarrot = this.getItemStack("daucus_c", 1, 0);
        final ItemStack harvestPokeweed = this.getItemStack("phytolacca_a", 1, 0);
        final ItemStack harvestPlantain = this.getItemStack("plantago_m", 1, 0);
        final ItemStack harvestBlackRaspberry = this.getItemStack("rubus_o", 1, 0);
        final ItemStack harvestWineRaspberry = this.getItemStack("rubus_p", 1, 0);
        final ItemStack harvestSaffron = this.getItemStack("saffron", 1, 0);
        final ItemStack harvestHorsenettle = this.getItemStack("solanum_c", 1, 0);
        final ItemStack harvestClimbingNightshade = this.getItemStack("solanum_d", 1, 0);
        final ItemStack harvestBlackNightshade = this.getItemStack("solanum_n", 1, 0);
        final ItemStack harvestBlazingOrchid = this.getItemStack("generic", 1, 10);
        final ItemStack harvestFloweringMagma = this.getItemStack("generic", 1, 11);
        final ItemStack harvestSmolderingBerry = this.getItemStack("generic", 1, 12);
        final ItemStack harvestEmberian = this.getItemStack("generic", 1, 13);
        final ItemStack harvestDysentery = this.getItemStack("alyxia_b", 1, 0);
        final ItemStack saplingBlackKauri = this.getItemStack("sapling_0", 1, 0);
        final ItemStack saplingBrazilianPine = this.getItemStack("sapling_0", 1, 1);
        final ItemStack saplingIncenseCedar = this.getItemStack("sapling_0", 1, 2);
        final ItemStack saplingMurrayPine = this.getItemStack("sapling_0", 1, 3);
        final ItemStack saplingAshen = this.getItemStack("nether_sapling", 1, 0);
        final ItemStack saplingBlazing = this.getItemStack("nether_sapling", 1, 1);
        final ItemStack saplingCrystal = this.getItemStack("crystal_sapling", 1, 0);
        final ItemStack saplingDarkCrystal = this.getItemStack("crystal_sapling", 1, 1);
        final ItemStack logBlackKauri = this.getItemStack("log_0", 1, 0);
        final ItemStack logBrazilianPine = this.getItemStack("log_0", 1, 1);
        final ItemStack logIncenseCedar = this.getItemStack("log_0", 1, 2);
        final ItemStack logMurrayPine = this.getItemStack("log_0", 1, 3);
        final ItemStack logAshen = this.getItemStack("nether_log", 1, 0);
        final ItemStack logBlazing = this.getItemStack("nether_log", 1, 1);
        final ItemStack logCrystal = this.getItemStack("crystal_log", 1, 0);
        final ItemStack logDarkCrystal = this.getItemStack("crystal_log", 1, 1);
        final ItemStack plankBlackKauri = this.getItemStack("planks", 1, 2);
        final ItemStack plankBrazilianPine = this.getItemStack("planks", 1, 3);
        final ItemStack plankIncenseCedar = this.getItemStack("planks", 1, 4);
        final ItemStack plankMurrayPine = this.getItemStack("planks", 1, 5);
        final ItemStack plankAshen = this.getItemStack("planks", 1, 0);
        final ItemStack plankBlazing = this.getItemStack("planks", 1, 1);
        final ItemStack plankCrystal = this.getItemStack("crystal_planks", 1, 0);
        final ItemStack plankDarkCrystal = this.getItemStack("crystal_planks", 1, 1);
        final ItemStack stairsBlackKauri = this.getItemStack("black_kauri_stairs");
        final ItemStack stairsBrazilianPine = this.getItemStack("brazillian_pine_stairs");
        final ItemStack stairsIncenseCedar = this.getItemStack("incense_cedar_stairs");
        final ItemStack stairsMurrayPine = this.getItemStack("murray_pine_stairs");
        final ItemStack stairsAshen = this.getItemStack("ash_stairs");
        final ItemStack stairsBlazing = this.getItemStack("blaze_stairs");
        final ItemStack stairsCrystal = this.getItemStack("crystal_stairs");
        final ItemStack stairsDarkCrystal = this.getItemStack("dark_crystal_stairs");
        final Block blockLog = this.getBlock("log_0");
        final Block blockLogNether = this.getBlock("nether_log");
        final Block blockLeaves = this.getBlock("leaves_0");
        final Block blockLeavesNether = this.getBlock("nether_leaves");
        SawmillManager.addStairsRecipe(stairsBlackKauri, plankBlackKauri);
        SawmillManager.addStairsRecipe(stairsBrazilianPine, plankBrazilianPine);
        SawmillManager.addStairsRecipe(stairsIncenseCedar, plankIncenseCedar);
        SawmillManager.addStairsRecipe(stairsMurrayPine, plankMurrayPine);
        SawmillManager.addStairsRecipe(stairsAshen, plankAshen);
        SawmillManager.addStairsRecipe(stairsBlazing, plankBlazing);
        SawmillManager.addStairsRecipe(stairsCrystal, plankCrystal);
        SawmillManager.addStairsRecipe(stairsDarkCrystal, plankDarkCrystal);
        String plant = "cosmetic_0";
        for (int i = 0; i < 16; ++i) {
            InsolatorManager.addDefaultRecipe(this.getItemStack(plant, 1, i), this.getItemStack(plant, 3, i), ItemStack.field_190927_a, 0);
        }
        plant = "cosmetic_1";
        for (int i = 0; i < 16; ++i) {
            InsolatorManager.addDefaultRecipe(this.getItemStack(plant, 1, i), this.getItemStack(plant, 3, i), ItemStack.field_190927_a, 0);
        }
        plant = "cosmetic_2";
        for (int i = 0; i < 16; ++i) {
            InsolatorManager.addDefaultRecipe(this.getItemStack(plant, 1, i), this.getItemStack(plant, 3, i), ItemStack.field_190927_a, 0);
        }
        plant = "cosmetic_3";
        for (int i = 0; i < 16; ++i) {
            InsolatorManager.addDefaultRecipe(this.getItemStack(plant, 1, i), this.getItemStack(plant, 3, i), ItemStack.field_190927_a, 0);
        }
        plant = "cosmetic_4";
        for (int i = 0; i < 16; ++i) {
            InsolatorManager.addDefaultRecipe(this.getItemStack(plant, 1, i), this.getItemStack(plant, 3, i), ItemStack.field_190927_a, 0);
        }
        plant = "desert_0";
        for (int i = 0; i < 16; ++i) {
            InsolatorManager.addDefaultRecipe(this.getItemStack(plant, 1, i), this.getItemStack(plant, 3, i), ItemStack.field_190927_a, 0);
        }
        plant = "desert_1";
        for (int i = 0; i < 2; ++i) {
            InsolatorManager.addDefaultRecipe(this.getItemStack(plant, 1, i), this.getItemStack(plant, 3, i), ItemStack.field_190927_a, 0);
        }
        plant = "double_0";
        for (int i = 0; i < 6; ++i) {
            InsolatorManager.addDefaultRecipe(this.getItemStack(plant, 1, i), this.getItemStack(plant, 3, i), ItemStack.field_190927_a, 0);
        }
        InsolatorManager.addDefaultRecipe(seedAmaranthus, cropAmaranthus, seedAmaranthus, 110);
        InsolatorManager.addDefaultRecipe(seedOkra, cropOkra, seedOkra, 110);
        InsolatorManager.addDefaultRecipe(seedPineapple, cropPineapple, seedPineapple, 110);
        InsolatorManager.addDefaultRecipe(bushBlackberry, ItemHelper.cloneStack(cropBlackberry, 2), bushBlackberry, 100);
        InsolatorManager.addDefaultRecipe(bushBlueberry, ItemHelper.cloneStack(cropBlueberry, 2), bushBlueberry, 100);
        InsolatorManager.addDefaultRecipe(bushHuckleberry, ItemHelper.cloneStack(cropHuckleberry, 2), bushHuckleberry, 100);
        InsolatorManager.addDefaultRecipe(bushRaspberry, ItemHelper.cloneStack(cropRaspberry, 2), bushRaspberry, 100);
        InsolatorManager.addDefaultRecipe(plantDollsEyes, ItemHelper.cloneStack(harvestDollsEyes, 2), plantDollsEyes, 100);
        InsolatorManager.addDefaultRecipe(plantGalapagos, ItemHelper.cloneStack(harvestGalapagos, 2), plantGalapagos, 100);
        InsolatorManager.addDefaultRecipe(plantRagweed, ItemHelper.cloneStack(harvestRagweed, 2), plantRagweed, 100);
        InsolatorManager.addDefaultRecipe(plantCotton, ItemHelper.cloneStack(harvestCotton, 2), plantCotton, 100);
        InsolatorManager.addDefaultRecipe(plantCarrot, ItemHelper.cloneStack(harvestCarrot, 2), plantCarrot, 100);
        InsolatorManager.addDefaultRecipe(plantPokeweed, ItemHelper.cloneStack(harvestPokeweed, 2), plantPokeweed, 100);
        InsolatorManager.addDefaultRecipe(plantPlantain, ItemHelper.cloneStack(harvestPlantain, 2), plantPlantain, 100);
        InsolatorManager.addDefaultRecipe(plantBlackRaspberry, ItemHelper.cloneStack(harvestBlackRaspberry, 2), plantBlackRaspberry, 100);
        InsolatorManager.addDefaultRecipe(plantWineRaspberry, ItemHelper.cloneStack(harvestWineRaspberry, 2), plantWineRaspberry, 100);
        InsolatorManager.addDefaultRecipe(plantSaffron, ItemHelper.cloneStack(harvestSaffron, 2), plantSaffron, 100);
        InsolatorManager.addDefaultRecipe(plantHorsenettle, ItemHelper.cloneStack(harvestHorsenettle, 2), plantHorsenettle, 100);
        InsolatorManager.addDefaultRecipe(plantClimbingNightshade, ItemHelper.cloneStack(harvestClimbingNightshade, 2), plantClimbingNightshade, 100);
        InsolatorManager.addDefaultRecipe(plantBlackNightshade, ItemHelper.cloneStack(harvestBlackNightshade, 2), plantBlackNightshade, 100);
        InsolatorManager.addDefaultRecipe(plantBlazingOrchid, ItemHelper.cloneStack(harvestBlazingOrchid, 2), plantBlazingOrchid, 100);
        InsolatorManager.addDefaultRecipe(plantFloweringMagma, ItemHelper.cloneStack(harvestFloweringMagma, 2), plantFloweringMagma, 100);
        InsolatorManager.addDefaultRecipe(plantGoldenFlame, ItemHelper.cloneStack(Items.field_151060_bw, 2), plantGoldenFlame, 100);
        InsolatorManager.addDefaultRecipe(plantEmberian, ItemHelper.cloneStack(harvestEmberian, 2), plantEmberian, 100);
        InsolatorManager.addDefaultRecipe(plantSmolderingBerry, ItemHelper.cloneStack(harvestSmolderingBerry, 2), plantSmolderingBerry, 100);
        InsolatorManager.addDefaultRecipe(plantDysentery, ItemHelper.cloneStack(harvestDysentery, 2), plantDysentery, 100);
        InsolatorManager.addDefaultTreeRecipe(saplingBlackKauri, ItemHelper.cloneStack(logBlackKauri, 6), saplingBlackKauri);
        InsolatorManager.addDefaultTreeRecipe(saplingBrazilianPine, ItemHelper.cloneStack(logBrazilianPine, 6), saplingBrazilianPine);
        InsolatorManager.addDefaultTreeRecipe(saplingIncenseCedar, ItemHelper.cloneStack(logIncenseCedar, 6), saplingIncenseCedar);
        InsolatorManager.addDefaultTreeRecipe(saplingMurrayPine, ItemHelper.cloneStack(logMurrayPine, 6), saplingMurrayPine);
        InsolatorManager.addDefaultTreeRecipe(saplingAshen, ItemHelper.cloneStack(logAshen, 6), saplingAshen);
        InsolatorManager.addDefaultTreeRecipe(saplingBlazing, ItemHelper.cloneStack(logBlazing, 6), saplingBlazing);
        TapperManager.addItemMapping(logBlackKauri, new FluidStack(TFFluids.fluidResin, 10));
        TapperManager.addItemMapping(logBrazilianPine, new FluidStack(TFFluids.fluidResin, 20));
        TapperManager.addItemMapping(logIncenseCedar, new FluidStack(TFFluids.fluidResin, 10));
        TapperManager.addItemMapping(logMurrayPine, new FluidStack(TFFluids.fluidResin, 20));
        TapperManager.addItemMapping(logAshen, new FluidStack(FluidRegistry.LAVA, 5));
        TapperManager.addItemMapping(logBlazing, new FluidStack(FluidRegistry.LAVA, 10));
        TapperManager.addBlockStateMapping(new ItemStack(blockLog, 1, 5), new FluidStack(TFFluids.fluidResin, 50));
        TapperManager.addBlockStateMapping(new ItemStack(blockLog, 1, 6), new FluidStack(TFFluids.fluidResin, 100));
        TapperManager.addBlockStateMapping(new ItemStack(blockLog, 1, 7), new FluidStack(TFFluids.fluidResin, 50));
        TapperManager.addBlockStateMapping(new ItemStack(blockLog, 1, 8), new FluidStack(TFFluids.fluidResin, 100));
        TapperManager.addBlockStateMapping(new ItemStack(blockLogNether, 1, 5), new FluidStack(FluidRegistry.LAVA, 25));
        TapperManager.addBlockStateMapping(new ItemStack(blockLogNether, 1, 6), new FluidStack(FluidRegistry.LAVA, 50));
        this.addLeafMapping(blockLog, 5, blockLeaves, 0);
        this.addLeafMapping(blockLog, 6, blockLeaves, 4);
        this.addLeafMapping(blockLog, 7, blockLeaves, 8);
        this.addLeafMapping(blockLog, 8, blockLeaves, 12);
        this.addLeafMapping(blockLogNether, 5, blockLeavesNether, 0);
        this.addLeafMapping(blockLogNether, 6, blockLeavesNether, 4);
    }
}
