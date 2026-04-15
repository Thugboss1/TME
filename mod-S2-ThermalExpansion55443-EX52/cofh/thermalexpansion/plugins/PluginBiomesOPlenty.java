// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalexpansion.plugins;

import cofh.thermalfoundation.init.TFFluids;
import cofh.thermalexpansion.util.managers.device.TapperManager;
import cofh.thermalexpansion.util.managers.machine.ExtruderManager;
import net.minecraft.block.Block;
import cofh.thermalexpansion.util.managers.machine.TransposerManager;
import net.minecraftforge.fluids.FluidStack;
import net.minecraftforge.fluids.FluidRegistry;
import cofh.thermalexpansion.util.managers.machine.InsolatorManager;
import cofh.thermalexpansion.util.managers.machine.SawmillManager;
import net.minecraft.init.Items;
import cofh.thermalexpansion.util.managers.machine.PulverizerManager;
import cofh.thermalfoundation.item.ItemMaterial;
import cofh.core.util.helpers.ItemHelper;
import net.minecraft.item.ItemStack;
import net.minecraft.init.Blocks;

public class PluginBiomesOPlenty extends PluginTEBase
{
    public static final String MOD_ID = "biomesoplenty";
    public static final String MOD_NAME = "Biomes O' Plenty";
    
    public PluginBiomesOPlenty() {
        super("biomesoplenty", "Biomes O' Plenty");
    }
    
    @Override
    public void initializeDelegate() {
        final ItemStack sandWhite = this.getItemStack("white_sand", 1, 0);
        final ItemStack driedSand = this.getItemStack("dried_sand", 1, 0);
        final ItemStack sandstoneWhite = this.getItemStack("white_sandstone", 1, 0);
        final ItemStack logYellowAutumn = new ItemStack(Blocks.field_150364_r, 1, 2);
        final ItemStack logOrangeAutumn = new ItemStack(Blocks.field_150363_s, 1, 1);
        final ItemStack logBamboo = this.getItemStack("bamboo", 1, 0);
        final ItemStack logMagic = this.getItemStack("log_1", 1, 5);
        final ItemStack logUmbral = this.getItemStack("log_0", 1, 6);
        final ItemStack logFir = this.getItemStack("log_0", 1, 7);
        final ItemStack logOrigin = new ItemStack(Blocks.field_150364_r, 1, 0);
        final ItemStack logCherry = this.getItemStack("log_0", 1, 5);
        final ItemStack logMaple = new ItemStack(Blocks.field_150364_r, 1, 0);
        final ItemStack logHellbark = this.getItemStack("log_2", 1, 7);
        final ItemStack logFloweringOak = new ItemStack(Blocks.field_150364_r, 1, 0);
        final ItemStack logJacaranda = this.getItemStack("log_3", 1, 4);
        final ItemStack logSacredOak = this.getItemStack("log_0", 1, 4);
        final ItemStack logMangrove = this.getItemStack("log_1", 1, 6);
        final ItemStack logPalm = this.getItemStack("log_1", 1, 7);
        final ItemStack logRedwood = this.getItemStack("log_2", 1, 4);
        final ItemStack logWillow = this.getItemStack("log_2", 1, 5);
        final ItemStack logPine = this.getItemStack("log_2", 1, 6);
        final ItemStack logMahogany = this.getItemStack("log_3", 1, 5);
        final ItemStack logEbony = this.getItemStack("log_3", 1, 6);
        final ItemStack logEucalyptus = this.getItemStack("log_3", 1, 7);
        final ItemStack saplingYellowAutumn = this.getItemStack("sapling_0", 1, 0);
        final ItemStack saplingOrangeAutumn = this.getItemStack("sapling_0", 1, 1);
        final ItemStack saplingBamboo = this.getItemStack("sapling_0", 1, 2);
        final ItemStack saplingMagic = this.getItemStack("sapling_0", 1, 3);
        final ItemStack saplingUmbran = this.getItemStack("sapling_0", 1, 4);
        final ItemStack saplingDead = this.getItemStack("sapling_0", 1, 5);
        final ItemStack saplingFir = this.getItemStack("sapling_0", 1, 6);
        final ItemStack saplingEthereal = this.getItemStack("sapling_0", 1, 7);
        final ItemStack saplingOrigin = this.getItemStack("sapling_1", 1, 0);
        final ItemStack saplingPinkCherry = this.getItemStack("sapling_1", 1, 1);
        final ItemStack saplingWhiteCherry = this.getItemStack("sapling_1", 1, 2);
        final ItemStack saplingMaple = this.getItemStack("sapling_1", 1, 3);
        final ItemStack saplingHellback = this.getItemStack("sapling_1", 1, 4);
        final ItemStack saplingFloweringOak = this.getItemStack("sapling_1", 1, 5);
        final ItemStack saplingJacaranda = this.getItemStack("sapling_1", 1, 6);
        final ItemStack saplingSacredOak = this.getItemStack("sapling_1", 1, 7);
        final ItemStack saplingMangrove = this.getItemStack("sapling_2", 1, 0);
        final ItemStack saplingPalm = this.getItemStack("sapling_2", 1, 1);
        final ItemStack saplingRedwood = this.getItemStack("sapling_2", 1, 2);
        final ItemStack saplingWillow = this.getItemStack("sapling_2", 1, 3);
        final ItemStack saplingPine = this.getItemStack("sapling_2", 1, 4);
        final ItemStack saplingMahogany = this.getItemStack("sapling_2", 1, 5);
        final ItemStack saplingEbony = this.getItemStack("sapling_2", 1, 6);
        final ItemStack saplingEucalyptus = this.getItemStack("sapling_2", 1, 7);
        final ItemStack plankSacredOak = this.getItemStack("planks_0", 1, 0);
        final ItemStack plankCherry = this.getItemStack("planks_0", 1, 1);
        final ItemStack plankUmbran = this.getItemStack("planks_0", 1, 2);
        final ItemStack plankFir = this.getItemStack("planks_0", 1, 3);
        final ItemStack plankEthereal = this.getItemStack("planks_0", 1, 4);
        final ItemStack plankMagic = this.getItemStack("planks_0", 1, 5);
        final ItemStack plankMangrove = this.getItemStack("planks_0", 1, 6);
        final ItemStack plankPalm = this.getItemStack("planks_0", 1, 7);
        final ItemStack plankRedwood = this.getItemStack("planks_0", 1, 8);
        final ItemStack plankWillow = this.getItemStack("planks_0", 1, 9);
        final ItemStack plankPine = this.getItemStack("planks_0", 1, 10);
        final ItemStack plankHellbark = this.getItemStack("planks_0", 1, 11);
        final ItemStack plankJacaranda = this.getItemStack("planks_0", 1, 12);
        final ItemStack plankMahogany = this.getItemStack("planks_0", 1, 13);
        final ItemStack plankEbony = this.getItemStack("planks_0", 1, 14);
        final ItemStack plankEucalyptus = this.getItemStack("planks_0", 1, 15);
        final Block bamboo = this.getBlock("bamboo");
        final Block blockLog0 = this.getBlock("log_0");
        final Block blockLog2 = this.getBlock("log_1");
        final Block blockLog3 = this.getBlock("log_2");
        final Block blockLog4 = this.getBlock("log_3");
        final Block blockLeaves0 = this.getBlock("leaves_0");
        final Block blockLeaves2 = this.getBlock("leaves_1");
        final Block blockLeaves3 = this.getBlock("leaves_2");
        final Block blockLeaves4 = this.getBlock("leaves_3");
        final Block blockLeaves5 = this.getBlock("leaves_4");
        final Block blockLeaves6 = this.getBlock("leaves_5");
        int energy = 3000;
        for (int i = 0; i < 3; ++i) {
            PulverizerManager.addRecipe(energy, new ItemStack(this.getBlock("white_sandstone"), 1, i), ItemHelper.cloneStack(sandWhite, 2), ItemMaterial.dustNiter, 40);
        }
        PulverizerManager.addRecipe(energy, new ItemStack(this.getBlock("white_sandstone_stairs")), ItemHelper.cloneStack(sandWhite, 2), ItemMaterial.dustNiter, 20);
        PulverizerManager.addRecipe(energy, new ItemStack(this.getBlock("other_slab"), 1, 1), ItemHelper.cloneStack(sandWhite, 1), ItemMaterial.dustNiter, 20);
        energy = 2000;
        PulverizerManager.addRecipe(energy, this.getItemStack("flower_0", 1, 11), new ItemStack(Items.field_151100_aR, 4, 1));
        PulverizerManager.addRecipe(energy, this.getItemStack("flower_1", 1, 5), new ItemStack(Items.field_151100_aR, 4, 1));
        PulverizerManager.addRecipe(energy, this.getItemStack("flower_0", 1, 8), new ItemStack(Items.field_151100_aR, 4, 5));
        PulverizerManager.addRecipe(energy, this.getItemStack("flower_1", 1, 0), new ItemStack(Items.field_151100_aR, 4, 5));
        PulverizerManager.addRecipe(energy, this.getItemStack("flower_0", 1, 1), new ItemStack(Items.field_151100_aR, 4, 6));
        PulverizerManager.addRecipe(energy, this.getItemStack("flower_0", 1, 3), new ItemStack(Items.field_151100_aR, 4, 6));
        PulverizerManager.addRecipe(energy, this.getItemStack("flower_0", 1, 0), new ItemStack(Items.field_151100_aR, 4, 7));
        PulverizerManager.addRecipe(energy, this.getItemStack("flower_0", 1, 12), new ItemStack(Items.field_151100_aR, 4, 8));
        PulverizerManager.addRecipe(energy, this.getItemStack("flower_0", 1, 6), new ItemStack(Items.field_151100_aR, 4, 9));
        PulverizerManager.addRecipe(energy, this.getItemStack("flower_0", 1, 13), new ItemStack(Items.field_151100_aR, 4, 9));
        PulverizerManager.addRecipe(energy, this.getItemStack("flower_1", 1, 3), new ItemStack(Items.field_151100_aR, 4, 9));
        PulverizerManager.addRecipe(energy, this.getItemStack("mushroom", 1, 3), new ItemStack(Items.field_151100_aR, 4, 10));
        PulverizerManager.addRecipe(energy, this.getItemStack("flower_1", 1, 1), new ItemStack(Items.field_151100_aR, 4, 11));
        PulverizerManager.addRecipe(energy, this.getItemStack("flower_0", 1, 4), new ItemStack(Items.field_151100_aR, 4, 12));
        PulverizerManager.addRecipe(energy, this.getItemStack("flower_1", 1, 4), new ItemStack(Items.field_151100_aR, 4, 12));
        PulverizerManager.addRecipe(energy, this.getItemStack("double_plant", 1, 0), new ItemStack(Items.field_151100_aR, 4, 12));
        PulverizerManager.addRecipe(energy, this.getItemStack("flower_0", 1, 7), new ItemStack(Items.field_151100_aR, 4, 13));
        PulverizerManager.addRecipe(energy, this.getItemStack("flower_0", 1, 5), new ItemStack(Items.field_151100_aR, 4, 14));
        PulverizerManager.addRecipe(energy, this.getItemStack("flower_0", 1, 15), new ItemStack(Items.field_151100_aR, 4, 14));
        PulverizerManager.addRecipe(energy, this.getItemStack("flower_1", 1, 2), this.getItemStack("blue_dye", 4));
        PulverizerManager.addRecipe(energy, this.getItemStack("mushroom", 1, 2), this.getItemStack("blue_dye", 4));
        PulverizerManager.addRecipe(energy, this.getItemStack("plant_1", 1, 4), this.getItemStack("brown_dye", 4));
        PulverizerManager.addRecipe(energy, this.getItemStack("double_plant", 1, 1), this.getItemStack("brown_dye", 4));
        PulverizerManager.addRecipe(energy, this.getItemStack("mushroom", 1, 4), this.getItemStack("brown_dye", 4));
        PulverizerManager.addRecipe(energy, this.getItemStack("pinecone", 1, 0), this.getItemStack("brown_dye", 4));
        PulverizerManager.addRecipe(energy, this.getItemStack("flower_0", 1, 9), this.getItemStack("white_dye", 4));
        PulverizerManager.addRecipe(energy, this.getItemStack("flower_0", 1, 14), this.getItemStack("white_dye", 4));
        PulverizerManager.addRecipe(energy, this.getItemStack("flower_0", 1, 2), this.getItemStack("black_dye", 4));
        PulverizerManager.addRecipe(energy, this.getItemStack("flower_0", 1, 10), this.getItemStack("black_dye", 4));
        SawmillManager.addBoatRecipe(this.getItemStack("boat_sacred_oak"), plankSacredOak);
        SawmillManager.addBoatRecipe(this.getItemStack("boat_cherry"), plankCherry);
        SawmillManager.addBoatRecipe(this.getItemStack("boat_umbran"), plankUmbran);
        SawmillManager.addBoatRecipe(this.getItemStack("boat_fir"), plankFir);
        SawmillManager.addBoatRecipe(this.getItemStack("boat_ethereal"), plankEthereal);
        SawmillManager.addBoatRecipe(this.getItemStack("boat_magic"), plankMagic);
        SawmillManager.addBoatRecipe(this.getItemStack("boat_mangrove"), plankMangrove);
        SawmillManager.addBoatRecipe(this.getItemStack("boat_palm"), plankPalm);
        SawmillManager.addBoatRecipe(this.getItemStack("boat_redwood"), plankRedwood);
        SawmillManager.addBoatRecipe(this.getItemStack("boat_willow"), plankWillow);
        SawmillManager.addBoatRecipe(this.getItemStack("boat_pine"), plankPine);
        SawmillManager.addBoatRecipe(this.getItemStack("boat_hellbark"), plankHellbark);
        SawmillManager.addBoatRecipe(this.getItemStack("boat_jacaranda"), plankJacaranda);
        SawmillManager.addBoatRecipe(this.getItemStack("boat_mahogany"), plankMahogany);
        SawmillManager.addBoatRecipe(this.getItemStack("boat_ebony"), plankEbony);
        SawmillManager.addBoatRecipe(this.getItemStack("boat_eucalyptus"), plankEucalyptus);
        SawmillManager.addDoorRecipe(this.getItemStack("sacred_oak_door"), plankSacredOak);
        SawmillManager.addDoorRecipe(this.getItemStack("cherry_door"), plankCherry);
        SawmillManager.addDoorRecipe(this.getItemStack("umbran_door"), plankUmbran);
        SawmillManager.addDoorRecipe(this.getItemStack("fir_door"), plankFir);
        SawmillManager.addDoorRecipe(this.getItemStack("ethereal_door"), plankEthereal);
        SawmillManager.addDoorRecipe(this.getItemStack("magic_door"), plankMagic);
        SawmillManager.addDoorRecipe(this.getItemStack("mangrove_door"), plankMangrove);
        SawmillManager.addDoorRecipe(this.getItemStack("palm_door"), plankPalm);
        SawmillManager.addDoorRecipe(this.getItemStack("redwood_door"), plankRedwood);
        SawmillManager.addDoorRecipe(this.getItemStack("willow_door"), plankWillow);
        SawmillManager.addDoorRecipe(this.getItemStack("pine_door"), plankPine);
        SawmillManager.addDoorRecipe(this.getItemStack("hellbark_door"), plankHellbark);
        SawmillManager.addDoorRecipe(this.getItemStack("jacaranda_door"), plankJacaranda);
        SawmillManager.addDoorRecipe(this.getItemStack("mahogany_door"), plankMahogany);
        SawmillManager.addDoorRecipe(this.getItemStack("ebony_door"), plankEbony);
        SawmillManager.addDoorRecipe(this.getItemStack("eucalyptus_door"), plankEucalyptus);
        SawmillManager.addFenceRecipe(this.getItemStack("sacred_oak_fence"), plankSacredOak);
        SawmillManager.addFenceRecipe(this.getItemStack("cherry_fence"), plankCherry);
        SawmillManager.addFenceRecipe(this.getItemStack("umbran_fence"), plankUmbran);
        SawmillManager.addFenceRecipe(this.getItemStack("fir_fence"), plankFir);
        SawmillManager.addFenceRecipe(this.getItemStack("ethereal_fence"), plankEthereal);
        SawmillManager.addFenceRecipe(this.getItemStack("magic_fence"), plankMagic);
        SawmillManager.addFenceRecipe(this.getItemStack("mangrove_fence"), plankMangrove);
        SawmillManager.addFenceRecipe(this.getItemStack("palm_fence"), plankPalm);
        SawmillManager.addFenceRecipe(this.getItemStack("redwood_fence"), plankRedwood);
        SawmillManager.addFenceRecipe(this.getItemStack("willow_fence"), plankWillow);
        SawmillManager.addFenceRecipe(this.getItemStack("pine_fence"), plankPine);
        SawmillManager.addFenceRecipe(this.getItemStack("hellbark_fence"), plankHellbark);
        SawmillManager.addFenceRecipe(this.getItemStack("jacaranda_fence"), plankJacaranda);
        SawmillManager.addFenceRecipe(this.getItemStack("mahogany_fence"), plankMahogany);
        SawmillManager.addFenceRecipe(this.getItemStack("ebony_fence"), plankEbony);
        SawmillManager.addFenceRecipe(this.getItemStack("eucalyptus_fence"), plankEucalyptus);
        SawmillManager.addFenceGateRecipe(this.getItemStack("sacred_oak_fence_gate"), plankSacredOak);
        SawmillManager.addFenceGateRecipe(this.getItemStack("cherry_fence_gate"), plankCherry);
        SawmillManager.addFenceGateRecipe(this.getItemStack("umbran_fence_gate"), plankUmbran);
        SawmillManager.addFenceGateRecipe(this.getItemStack("fir_fence_gate"), plankFir);
        SawmillManager.addFenceGateRecipe(this.getItemStack("ethereal_fence_gate"), plankEthereal);
        SawmillManager.addFenceGateRecipe(this.getItemStack("magic_fence_gate"), plankMagic);
        SawmillManager.addFenceGateRecipe(this.getItemStack("mangrove_fence_gate"), plankMangrove);
        SawmillManager.addFenceGateRecipe(this.getItemStack("palm_fence_gate"), plankPalm);
        SawmillManager.addFenceGateRecipe(this.getItemStack("redwood_fence_gate"), plankRedwood);
        SawmillManager.addFenceGateRecipe(this.getItemStack("willow_fence_gate"), plankWillow);
        SawmillManager.addFenceGateRecipe(this.getItemStack("pine_fence_gate"), plankPine);
        SawmillManager.addFenceGateRecipe(this.getItemStack("hellbark_fence_gate"), plankHellbark);
        SawmillManager.addFenceGateRecipe(this.getItemStack("jacaranda_fence_gate"), plankJacaranda);
        SawmillManager.addFenceGateRecipe(this.getItemStack("mahogany_fence_gate"), plankMahogany);
        SawmillManager.addFenceGateRecipe(this.getItemStack("ebony_fence_gate"), plankEbony);
        SawmillManager.addFenceGateRecipe(this.getItemStack("eucalyptus_fence_gate"), plankEucalyptus);
        SawmillManager.addStairsRecipe(this.getItemStack("sacred_oak_stairs"), plankSacredOak);
        SawmillManager.addStairsRecipe(this.getItemStack("cherry_stairs"), plankCherry);
        SawmillManager.addStairsRecipe(this.getItemStack("umbran_stairs"), plankUmbran);
        SawmillManager.addStairsRecipe(this.getItemStack("fir_stairs"), plankFir);
        SawmillManager.addStairsRecipe(this.getItemStack("ethereal_stairs"), plankEthereal);
        SawmillManager.addStairsRecipe(this.getItemStack("magic_stairs"), plankMagic);
        SawmillManager.addStairsRecipe(this.getItemStack("mangrove_stairs"), plankMangrove);
        SawmillManager.addStairsRecipe(this.getItemStack("palm_stairs"), plankPalm);
        SawmillManager.addStairsRecipe(this.getItemStack("redwood_stairs"), plankRedwood);
        SawmillManager.addStairsRecipe(this.getItemStack("willow_stairs"), plankWillow);
        SawmillManager.addStairsRecipe(this.getItemStack("pine_stairs"), plankPine);
        SawmillManager.addStairsRecipe(this.getItemStack("hellbark_stairs"), plankHellbark);
        SawmillManager.addStairsRecipe(this.getItemStack("jacaranda_stairs"), plankJacaranda);
        SawmillManager.addStairsRecipe(this.getItemStack("mahogany_stairs"), plankMahogany);
        SawmillManager.addStairsRecipe(this.getItemStack("ebony_stairs"), plankEbony);
        SawmillManager.addStairsRecipe(this.getItemStack("eucalyptus_stairs"), plankEucalyptus);
        String plant = "waterlily";
        for (int i = 0; i < 4; ++i) {
            InsolatorManager.addDefaultRecipe(this.getItemStack(plant, 1, i), this.getItemStack(plant, 2, i), ItemStack.field_190927_a, 0);
        }
        plant = "plant_0";
        for (int i = 0; i < 16; ++i) {
            InsolatorManager.addDefaultRecipe(this.getItemStack(plant, 1, i), this.getItemStack(plant, 3, i), ItemStack.field_190927_a, 0);
        }
        plant = "plant_1";
        for (int i = 0; i < 11; ++i) {
            InsolatorManager.addDefaultRecipe(this.getItemStack(plant, 1, i), this.getItemStack(plant, 3, i), ItemStack.field_190927_a, 0);
        }
        plant = "double_plant";
        for (int i = 0; i < 3; ++i) {
            InsolatorManager.addDefaultRecipe(this.getItemStack(plant, 1, i), this.getItemStack(plant, 3, i), ItemStack.field_190927_a, 0);
        }
        plant = "mushroom";
        for (int i = 0; i < 6; ++i) {
            InsolatorManager.addDefaultRecipe(this.getItemStack(plant, 1, i), this.getItemStack(plant, 2, i), ItemStack.field_190927_a, 0);
        }
        plant = "flower_0";
        for (int i = 0; i < 16; ++i) {
            InsolatorManager.addDefaultRecipe(this.getItemStack(plant, 1, i), this.getItemStack(plant, 3, i), ItemStack.field_190927_a, 0);
        }
        plant = "flower_1";
        for (int i = 0; i < 6; ++i) {
            InsolatorManager.addDefaultRecipe(this.getItemStack(plant, 1, i), this.getItemStack(plant, 3, i), ItemStack.field_190927_a, 0);
        }
        InsolatorManager.addDefaultRecipe(this.getItemStack("flower_vine"), this.getItemStack("flower_vine", 2), ItemStack.field_190927_a, 0);
        InsolatorManager.addDefaultRecipe(this.getItemStack("ivy"), this.getItemStack("ivy", 2), ItemStack.field_190927_a, 0);
        InsolatorManager.addDefaultRecipe(this.getItemStack("tree_moss"), this.getItemStack("tree_moss", 2), ItemStack.field_190927_a, 0);
        InsolatorManager.addDefaultRecipe(this.getItemStack("willow_vine"), this.getItemStack("willow_vine", 2), ItemStack.field_190927_a, 0);
        InsolatorManager.addDefaultTreeRecipe(saplingYellowAutumn, ItemHelper.cloneStack(logYellowAutumn, 6), saplingYellowAutumn);
        InsolatorManager.addDefaultTreeRecipe(saplingOrangeAutumn, ItemHelper.cloneStack(logOrangeAutumn, 6), saplingOrangeAutumn);
        InsolatorManager.addDefaultTreeRecipe(saplingBamboo, ItemHelper.cloneStack(logBamboo, 6), saplingBamboo);
        InsolatorManager.addDefaultTreeRecipe(saplingMagic, ItemHelper.cloneStack(logMagic, 6), saplingMagic);
        InsolatorManager.addDefaultTreeRecipe(saplingUmbran, ItemHelper.cloneStack(logUmbral, 6), saplingUmbran);
        InsolatorManager.addDefaultTreeRecipe(saplingFir, ItemHelper.cloneStack(logFir, 6), saplingFir);
        InsolatorManager.addDefaultTreeRecipe(saplingOrigin, ItemHelper.cloneStack(logOrigin, 6), saplingOrigin);
        InsolatorManager.addDefaultTreeRecipe(saplingPinkCherry, ItemHelper.cloneStack(logCherry, 6), saplingPinkCherry);
        InsolatorManager.addDefaultTreeRecipe(saplingWhiteCherry, ItemHelper.cloneStack(logCherry, 6), saplingWhiteCherry);
        InsolatorManager.addDefaultTreeRecipe(saplingMaple, ItemHelper.cloneStack(logMaple, 6), saplingMaple);
        InsolatorManager.addDefaultTreeRecipe(saplingHellback, ItemHelper.cloneStack(logHellbark, 2), saplingHellback);
        InsolatorManager.addDefaultTreeRecipe(saplingFloweringOak, ItemHelper.cloneStack(logFloweringOak, 6), saplingFloweringOak);
        InsolatorManager.addDefaultTreeRecipe(saplingJacaranda, ItemHelper.cloneStack(logJacaranda, 6), saplingJacaranda);
        InsolatorManager.addDefaultTreeRecipe(saplingMangrove, ItemHelper.cloneStack(logMangrove, 6), saplingMangrove);
        InsolatorManager.addDefaultTreeRecipe(saplingPalm, ItemHelper.cloneStack(logPalm, 6), saplingPalm);
        InsolatorManager.addDefaultTreeRecipe(saplingWillow, ItemHelper.cloneStack(logWillow, 6), saplingWillow);
        InsolatorManager.addDefaultTreeRecipe(saplingPine, ItemHelper.cloneStack(logPine, 6), saplingPine);
        InsolatorManager.addDefaultTreeRecipe(saplingMahogany, ItemHelper.cloneStack(logMahogany, 6), saplingMahogany);
        InsolatorManager.addDefaultTreeRecipe(saplingEbony, ItemHelper.cloneStack(logEbony, 6), saplingEbony);
        InsolatorManager.addDefaultTreeRecipe(saplingEucalyptus, ItemHelper.cloneStack(logEucalyptus, 6), saplingEucalyptus);
        energy = 400;
        final FluidStack water = new FluidStack(FluidRegistry.WATER, 1000);
        TransposerManager.addFillRecipe(energy, new ItemStack(Blocks.field_150346_d), this.getItemStack("mud"), water, false);
        TransposerManager.addFillRecipe(energy, this.getItemStack("dirt"), this.getItemStack("mud"), water, false);
        TransposerManager.addFillRecipe(energy, this.getItemStack("dried_sand"), new ItemStack((Block)Blocks.field_150354_m), water, false);
        ExtruderManager.addRecipeSedimentary(3200, sandWhite, new FluidStack(FluidRegistry.LAVA, 0), new FluidStack(FluidRegistry.WATER, 1500));
        ExtruderManager.addRecipeSedimentary(6400, sandstoneWhite, new FluidStack(FluidRegistry.LAVA, 0), new FluidStack(FluidRegistry.WATER, 2000));
        TapperManager.addStandardMapping(logBamboo, new FluidStack(FluidRegistry.WATER, 25));
        TapperManager.addStandardMapping(logMagic, new FluidStack(TFFluids.fluidResin, 25));
        TapperManager.addStandardMapping(logUmbral, new FluidStack(TFFluids.fluidResin, 50));
        TapperManager.addStandardMapping(logFir, new FluidStack(TFFluids.fluidResin, 50));
        TapperManager.addStandardMapping(logCherry, new FluidStack(TFFluids.fluidSap, 50));
        TapperManager.addStandardMapping(logJacaranda, new FluidStack(TFFluids.fluidSap, 50));
        TapperManager.addStandardMapping(logMangrove, new FluidStack(TFFluids.fluidResin, 50));
        TapperManager.addStandardMapping(logWillow, new FluidStack(TFFluids.fluidResin, 50));
        TapperManager.addStandardMapping(logPine, new FluidStack(TFFluids.fluidResin, 100));
        TapperManager.addStandardMapping(logMahogany, new FluidStack(TFFluids.fluidResin, 25));
        TapperManager.addStandardMapping(logEbony, new FluidStack(TFFluids.fluidResin, 25));
        TapperManager.addStandardMapping(logEucalyptus, new FluidStack(TFFluids.fluidResin, 50));
        this.addLeafMapping(Blocks.field_150364_r, 2, blockLeaves0, 8);
        this.addLeafMapping(Blocks.field_150363_s, 1, blockLeaves0, 9);
        this.addLeafMapping(bamboo, 0, blockLeaves0, 10);
        this.addLeafMapping(blockLog2, 5, blockLeaves0, 11);
        this.addLeafMapping(blockLog0, 6, blockLeaves2, 0);
        this.addLeafMapping(blockLog0, 7, blockLeaves2, 10);
        this.addLeafMapping(Blocks.field_150364_r, 0, blockLeaves3, 8);
        this.addLeafMapping(blockLog0, 5, blockLeaves3, 9);
        this.addLeafMapping(blockLog0, 5, blockLeaves3, 10);
        this.addLeafMapping(Blocks.field_150364_r, 0, blockLeaves3, 11);
        this.addLeafMapping(Blocks.field_150364_r, 0, blockLeaves4, 9);
        this.addLeafMapping(blockLog4, 4, blockLeaves4, 10);
        this.addLeafMapping(blockLog2, 6, blockLeaves5, 8);
        this.addLeafMapping(blockLog3, 5, blockLeaves5, 11);
        this.addLeafMapping(blockLog3, 6, blockLeaves6, 8);
        this.addLeafMapping(blockLog4, 5, blockLeaves6, 9);
        this.addLeafMapping(blockLog4, 6, blockLeaves6, 10);
        this.addLeafMapping(blockLog4, 7, blockLeaves6, 11);
        ExtruderManager.addRecipeSedimentary(3200, sandWhite, new FluidStack(FluidRegistry.LAVA, 0), new FluidStack(FluidRegistry.WATER, 1500));
        ExtruderManager.addRecipeSedimentary(3200, driedSand, new FluidStack(FluidRegistry.LAVA, 0), new FluidStack(FluidRegistry.WATER, 1000));
        ExtruderManager.addRecipeSedimentary(6400, sandstoneWhite, new FluidStack(FluidRegistry.LAVA, 0), new FluidStack(FluidRegistry.WATER, 2000));
    }
}
