// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalexpansion.plugins;

import net.minecraftforge.fluids.Fluid;
import net.minecraft.block.Block;
import cofh.thermalexpansion.util.managers.device.TapperManager;
import java.util.List;
import java.util.ArrayList;
import net.minecraft.init.Items;
import cofh.thermalexpansion.util.managers.machine.CentrifugeManager;
import java.util.Collections;
import cofh.thermalexpansion.util.managers.machine.TransposerManager;
import net.minecraftforge.fluids.FluidStack;
import cofh.thermalfoundation.init.TFFluids;
import net.minecraft.init.Blocks;
import net.minecraft.item.ItemStack;
import cofh.thermalexpansion.util.managers.machine.InsolatorManager;
import cofh.core.util.helpers.ItemHelper;
import cofh.thermalexpansion.util.managers.machine.SawmillManager;
import net.minecraftforge.fluids.FluidRegistry;

public class PluginRustic extends PluginTEBase
{
    public static final String MOD_ID = "rustic";
    public static final String MOD_NAME = "Rustic";
    
    public PluginRustic() {
        super("rustic", "Rustic");
    }
    
    @Override
    public void initializeDelegate() {
        final ItemStack beeswax = this.getItemStack("beeswax");
        final ItemStack chiliPepper = this.getItemStack("chili_pepper");
        final ItemStack honeycomb = this.getItemStack("honeycomb");
        final ItemStack grapes = this.getItemStack("grapes");
        final ItemStack ironberries = this.getItemStack("ironberries");
        final ItemStack olives = this.getItemStack("olives");
        final ItemStack tomato = this.getItemStack("tomato");
        final ItemStack wildberries = this.getItemStack("wildberries");
        final ItemStack seedApple = this.getItemStack("apple_seeds");
        final ItemStack seedChiliPepper = this.getItemStack("chili_pepper_seeds");
        final ItemStack seedGrape = this.getItemStack("grape_stem");
        final ItemStack seedTomato = this.getItemStack("tomato_seeds");
        final ItemStack aloeVera = this.getItemStack("aloe_vera");
        final ItemStack bloodOrchid = this.getItemStack("blood_orchid");
        final ItemStack chamomile = this.getItemStack("chamomile");
        final ItemStack cloudsbluff = this.getItemStack("cloudsbluff");
        final ItemStack cohosh = this.getItemStack("cohosh");
        final ItemStack coreRoot = this.getItemStack("core_root");
        final ItemStack deathstalkMushroom = this.getItemStack("deathstalk_mushroom");
        final ItemStack ginseng = this.getItemStack("ginseng");
        final ItemStack horsetail = this.getItemStack("horsetail");
        final ItemStack marshMallow = this.getItemStack("marsh_mallow");
        final ItemStack mooncapMushroom = this.getItemStack("mooncap_mushroom");
        final ItemStack windThistle = this.getItemStack("wind_thistle");
        final ItemStack logOlive = this.getItemStack("log", 1, 0);
        final ItemStack logIronwood = this.getItemStack("log", 1, 1);
        final ItemStack plankOlive = this.getItemStack("planks", 1, 0);
        final ItemStack plankIronwood = this.getItemStack("planks", 1, 1);
        final ItemStack saplingOlive = this.getItemStack("sapling", 1, 0);
        final ItemStack saplingIronwood = this.getItemStack("sapling", 1, 1);
        final ItemStack saplingApple = this.getItemStack("sapling_apple", 1, 0);
        final Block blockLog = this.getBlock("log");
        final Block blockLeaves = this.getBlock("leaves");
        final Block blockLeavesApple = this.getBlock("leaves_apple");
        final Fluid honey = FluidRegistry.getFluid("honey");
        final Fluid juiceApple = FluidRegistry.getFluid("applejuice");
        final Fluid juiceGrape = FluidRegistry.getFluid("grapejuice");
        final Fluid juiceIronberry = FluidRegistry.getFluid("ironberryjuice");
        final Fluid juiceWildberry = FluidRegistry.getFluid("wildberryjuice");
        final Fluid oilOlive = FluidRegistry.getFluid("oliveoil");
        SawmillManager.addDoorRecipe(this.getItemStack("olive_door"), plankOlive);
        SawmillManager.addDoorRecipe(this.getItemStack("ironwood_door"), plankIronwood);
        SawmillManager.addFenceRecipe(this.getItemStack("fence_olive"), plankOlive);
        SawmillManager.addFenceRecipe(this.getItemStack("fence_ironwood"), plankIronwood);
        SawmillManager.addFenceGateRecipe(this.getItemStack("fence_gate_olive"), plankOlive);
        SawmillManager.addFenceGateRecipe(this.getItemStack("fence_gate_ironwood"), plankIronwood);
        SawmillManager.addStairsRecipe(this.getItemStack("stairs_olive"), plankOlive);
        SawmillManager.addStairsRecipe(this.getItemStack("stairs_ironwood"), plankIronwood);
        InsolatorManager.addDefaultRecipe(seedChiliPepper, ItemHelper.cloneStack(chiliPepper, 2), seedChiliPepper, 100);
        InsolatorManager.addDefaultRecipe(seedGrape, ItemHelper.cloneStack(grapes, 2), seedGrape, 100);
        InsolatorManager.addDefaultRecipe(seedTomato, ItemHelper.cloneStack(tomato, 2), seedTomato, 100);
        InsolatorManager.addDefaultRecipe(aloeVera, ItemHelper.cloneStack(aloeVera, 3), ItemStack.field_190927_a, 0);
        InsolatorManager.addDefaultRecipe(bloodOrchid, ItemHelper.cloneStack(bloodOrchid, 3), ItemStack.field_190927_a, 0);
        InsolatorManager.addDefaultRecipe(chamomile, ItemHelper.cloneStack(chamomile, 3), ItemStack.field_190927_a, 0);
        InsolatorManager.addDefaultRecipe(cloudsbluff, ItemHelper.cloneStack(cloudsbluff, 3), ItemStack.field_190927_a, 0);
        InsolatorManager.addDefaultRecipe(cohosh, ItemHelper.cloneStack(cohosh, 3), ItemStack.field_190927_a, 0);
        InsolatorManager.addDefaultRecipe(coreRoot, ItemHelper.cloneStack(coreRoot, 3), ItemStack.field_190927_a, 0);
        InsolatorManager.addDefaultRecipe(ginseng, ItemHelper.cloneStack(ginseng, 3), ItemStack.field_190927_a, 0);
        InsolatorManager.addDefaultRecipe(horsetail, ItemHelper.cloneStack(horsetail, 3), ItemStack.field_190927_a, 0);
        InsolatorManager.addDefaultRecipe(marshMallow, ItemHelper.cloneStack(marshMallow, 3), ItemStack.field_190927_a, 0);
        InsolatorManager.addDefaultRecipe(windThistle, ItemHelper.cloneStack(windThistle, 3), ItemStack.field_190927_a, 0);
        InsolatorManager.addDefaultRecipe(deathstalkMushroom, ItemHelper.cloneStack(deathstalkMushroom, 2), ItemStack.field_190927_a, 0);
        InsolatorManager.addDefaultRecipe(mooncapMushroom, ItemHelper.cloneStack(mooncapMushroom, 2), ItemStack.field_190927_a, 0);
        InsolatorManager.addDefaultTreeRecipe(saplingOlive, ItemHelper.cloneStack(logOlive, 6), saplingOlive);
        InsolatorManager.addDefaultTreeRecipe(saplingIronwood, ItemHelper.cloneStack(logIronwood, 6), saplingIronwood);
        InsolatorManager.addDefaultTreeRecipe(saplingApple, new ItemStack(Blocks.field_150364_r, 6), saplingApple);
        int energy = 800;
        TransposerManager.addExtractRecipe(energy, seedApple, ItemStack.field_190927_a, new FluidStack(TFFluids.fluidSeedOil, 50), 0, false);
        TransposerManager.addExtractRecipe(energy, seedChiliPepper, ItemStack.field_190927_a, new FluidStack(TFFluids.fluidSeedOil, 50), 0, false);
        TransposerManager.addExtractRecipe(energy, seedGrape, ItemStack.field_190927_a, new FluidStack(TFFluids.fluidSeedOil, 50), 0, false);
        TransposerManager.addExtractRecipe(energy, seedTomato, ItemStack.field_190927_a, new FluidStack(TFFluids.fluidSeedOil, 50), 0, false);
        energy = 2000;
        if (honey != null) {
            CentrifugeManager.addRecipe(energy, honeycomb, Collections.singletonList(beeswax), new FluidStack(honey, 250));
        }
        if (juiceApple != null) {
            CentrifugeManager.addRecipe(energy, new ItemStack(Items.field_151034_e), Collections.singletonList(seedApple), new FluidStack(juiceApple, 250));
        }
        if (juiceGrape != null) {
            CentrifugeManager.addRecipe(energy, grapes, new ArrayList<ItemStack>(), new FluidStack(juiceGrape, 250));
        }
        if (juiceIronberry != null) {
            CentrifugeManager.addRecipe(energy, ironberries, new ArrayList<ItemStack>(), new FluidStack(juiceIronberry, 250));
        }
        if (juiceWildberry != null) {
            CentrifugeManager.addRecipe(energy, wildberries, new ArrayList<ItemStack>(), new FluidStack(juiceWildberry, 250));
        }
        if (oilOlive != null) {
            CentrifugeManager.addRecipe(energy, olives, new ArrayList<ItemStack>(), new FluidStack(oilOlive, 250));
        }
        TapperManager.addStandardMapping(logOlive, new FluidStack(TFFluids.fluidResin, 50));
        TapperManager.addStandardMapping(logIronwood, new FluidStack(TFFluids.fluidResin, 50));
        this.addLeafMapping(blockLog, 0, blockLeaves, 0);
        this.addLeafMapping(blockLog, 1, blockLeaves, 1);
        this.addLeafMapping(Blocks.field_150364_r, 0, blockLeavesApple, 0);
    }
}
