// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalexpansion.plugins;

import net.minecraft.block.Block;
import cofh.thermalexpansion.util.managers.device.TapperManager;
import net.minecraftforge.fluids.FluidStack;
import cofh.thermalfoundation.init.TFFluids;
import cofh.thermalexpansion.util.managers.machine.InsolatorManager;
import cofh.thermalexpansion.util.managers.machine.SawmillManager;
import cofh.thermalexpansion.util.managers.machine.PulverizerManager;
import cofh.core.util.helpers.ItemHelper;
import net.minecraft.init.Items;
import net.minecraft.item.ItemStack;

public class PluginTerraqueous extends PluginTEBase
{
    public static final String MOD_ID = "terraqueous";
    public static final String MOD_NAME = "Terraqueous";
    
    public PluginTerraqueous() {
        super("terraqueous", "Terraqueous");
    }
    
    @Override
    public void initializeDelegate() {
        final ItemStack[] plank = new ItemStack[10];
        final ItemStack[] sapling = new ItemStack[10];
        final ItemStack[] door = new ItemStack[10];
        final ItemStack[] trapdoor = new ItemStack[10];
        final ItemStack[] gate = new ItemStack[10];
        final ItemStack[] fence = new ItemStack[10];
        final ItemStack[] stairs = new ItemStack[10];
        final ItemStack[] slab = new ItemStack[10];
        final ItemStack[] flowersCluster = new ItemStack[16];
        final ItemStack[] flowersSingle = new ItemStack[16];
        final ItemStack[] log = new ItemStack[10];
        final ItemStack[] fruit = new ItemStack[10];
        final Block blockLog1 = this.getBlock("trunk1");
        final Block blockLog2 = this.getBlock("trunk2");
        final Block blockLeaves1 = this.getBlock("foliage1");
        final Block blockLeaves2 = this.getBlock("foliage2");
        final Block blockLeaves3 = this.getBlock("foliage3");
        final Block blockLeaves4 = this.getBlock("foliage4");
        final Block blockLeaves5 = this.getBlock("foliage5");
        for (int i = 0; i < plank.length; ++i) {
            plank[i] = this.getItemStack("planks", 1, i);
            sapling[i] = this.getItemStack("sapling", 1, i);
            door[i] = this.getItemStack("type_earth", 1, i);
            trapdoor[i] = this.getItemStack("type_earth", 1, i + 10);
            gate[i] = this.getItemStack("type_earth", 1, i + 20);
            fence[i] = this.getItemStack("type_earth", 1, i + 30);
            stairs[i] = this.getItemStack("type_earth", 1, i + 40);
            slab[i] = this.getItemStack("type_earth", 1, i + 50);
        }
        for (int i = 0; i < flowersCluster.length; ++i) {
            flowersCluster[i] = this.getItemStack("flowers_cluster", 1, i);
            flowersSingle[i] = this.getItemStack("flowers_single", 1, i);
        }
        for (int i = 0; i < 5; ++i) {
            log[i] = this.getItemStack("trunk1", i);
            log[i + 5] = this.getItemStack("trunk2", i);
        }
        for (int i = 1; i < fruit.length; ++i) {
            fruit[i] = this.getItemStack("multifood", i - 1);
        }
        fruit[0] = new ItemStack(Items.field_151034_e);
        int energy = 4000;
        PulverizerManager.addRecipe(energy, ItemHelper.getOre("gemEndimium"), ItemHelper.getOre("dustEndimium"));
        PulverizerManager.addRecipe(energy, ItemHelper.getOre("oreEndimium"), ItemHelper.getOre("dustEndimium", 4), ItemHelper.getOre("dustTinyEndimium", 3), 40);
        PulverizerManager.addRecipe(energy, ItemHelper.getOre("gemBurnium"), ItemHelper.getOre("dustBurnium"));
        PulverizerManager.addRecipe(energy, ItemHelper.getOre("oreBurnium"), ItemHelper.getOre("dustBurnium", 4), ItemHelper.getOre("dustTinyBurnium", 3), 40);
        energy = 2000;
        for (int j = 0; j < plank.length; ++j) {
            SawmillManager.addDoorRecipe(door[j], plank[j]);
            SawmillManager.addTrapdoorRecipe(trapdoor[j], plank[j]);
            SawmillManager.addFenceGateRecipe(gate[j], plank[j]);
            SawmillManager.addFenceRecipe(fence[j], plank[j]);
            SawmillManager.addStairsRecipe(stairs[j], plank[j]);
        }
        for (int i = 0; i < sapling.length; ++i) {
            InsolatorManager.addDefaultTreeRecipe(sapling[i], ItemHelper.cloneStack(log[i], 6), sapling[i]);
        }
        for (int i = 0; i < flowersCluster.length; ++i) {
            InsolatorManager.addDefaultRecipe(flowersCluster[i], ItemHelper.cloneStack(flowersSingle[i], 6), ItemStack.field_190927_a, 0);
            InsolatorManager.addDefaultRecipe(flowersSingle[i], flowersCluster[i], ItemStack.field_190927_a, 0);
        }
        InsolatorManager.addDefaultRecipe(this.getItemStack("multifood", 1, 9), ItemHelper.cloneStack(this.getItemStack("multifood", 1, 9), 3), ItemStack.field_190927_a, 0);
        InsolatorManager.addDefaultRecipe(this.getItemStack("plants", 1, 3), ItemHelper.cloneStack(this.getItemStack("multifood", 1, 10), 2), ItemStack.field_190927_a, 0);
        TapperManager.addItemMapping(log[0], new FluidStack(TFFluids.fluidResin, 10));
        TapperManager.addItemMapping(log[1], new FluidStack(TFFluids.fluidSap, 10));
        TapperManager.addItemMapping(log[2], new FluidStack(TFFluids.fluidResin, 10));
        TapperManager.addItemMapping(log[3], new FluidStack(TFFluids.fluidResin, 10));
        TapperManager.addItemMapping(log[4], new FluidStack(TFFluids.fluidResin, 10));
        TapperManager.addItemMapping(log[5], new FluidStack(TFFluids.fluidResin, 10));
        TapperManager.addItemMapping(log[6], new FluidStack(TFFluids.fluidResin, 10));
        TapperManager.addItemMapping(log[7], new FluidStack(TFFluids.fluidResin, 10));
        TapperManager.addItemMapping(log[8], new FluidStack(TFFluids.fluidResin, 10));
        TapperManager.addItemMapping(log[9], new FluidStack(TFFluids.fluidResin, 10));
        TapperManager.addBlockStateMapping(new ItemStack(blockLog1, 1, 0), new FluidStack(TFFluids.fluidSap, 50));
        TapperManager.addBlockStateMapping(new ItemStack(blockLog1, 1, 3), new FluidStack(TFFluids.fluidSap, 50));
        TapperManager.addBlockStateMapping(new ItemStack(blockLog1, 1, 6), new FluidStack(TFFluids.fluidSap, 50));
        TapperManager.addBlockStateMapping(new ItemStack(blockLog1, 1, 9), new FluidStack(TFFluids.fluidSap, 50));
        TapperManager.addBlockStateMapping(new ItemStack(blockLog1, 1, 12), new FluidStack(TFFluids.fluidSap, 50));
        TapperManager.addBlockStateMapping(new ItemStack(blockLog2, 1, 0), new FluidStack(TFFluids.fluidSap, 50));
        TapperManager.addBlockStateMapping(new ItemStack(blockLog2, 1, 3), new FluidStack(TFFluids.fluidSap, 50));
        TapperManager.addBlockStateMapping(new ItemStack(blockLog2, 1, 6), new FluidStack(TFFluids.fluidSap, 50));
        TapperManager.addBlockStateMapping(new ItemStack(blockLog2, 1, 9), new FluidStack(TFFluids.fluidSap, 50));
        TapperManager.addBlockStateMapping(new ItemStack(blockLog2, 1, 12), new FluidStack(TFFluids.fluidSap, 50));
        this.addLeafMapping(blockLog1, 0, blockLeaves1, 0);
        this.addLeafMapping(blockLog1, 0, blockLeaves1, 1);
        this.addLeafMapping(blockLog1, 0, blockLeaves1, 2);
        this.addLeafMapping(blockLog1, 3, blockLeaves1, 4);
        this.addLeafMapping(blockLog1, 3, blockLeaves1, 5);
        this.addLeafMapping(blockLog1, 3, blockLeaves1, 6);
        this.addLeafMapping(blockLog1, 6, blockLeaves2, 0);
        this.addLeafMapping(blockLog1, 6, blockLeaves2, 1);
        this.addLeafMapping(blockLog1, 6, blockLeaves2, 2);
        this.addLeafMapping(blockLog1, 9, blockLeaves2, 4);
        this.addLeafMapping(blockLog1, 9, blockLeaves2, 5);
        this.addLeafMapping(blockLog1, 9, blockLeaves2, 6);
        this.addLeafMapping(blockLog1, 12, blockLeaves3, 0);
        this.addLeafMapping(blockLog1, 12, blockLeaves3, 1);
        this.addLeafMapping(blockLog1, 12, blockLeaves3, 2);
        this.addLeafMapping(blockLog2, 0, blockLeaves3, 4);
        this.addLeafMapping(blockLog2, 0, blockLeaves3, 5);
        this.addLeafMapping(blockLog2, 0, blockLeaves3, 6);
        this.addLeafMapping(blockLog2, 3, blockLeaves4, 0);
        this.addLeafMapping(blockLog2, 3, blockLeaves4, 1);
        this.addLeafMapping(blockLog2, 3, blockLeaves4, 2);
        this.addLeafMapping(blockLog2, 6, blockLeaves4, 4);
        this.addLeafMapping(blockLog2, 6, blockLeaves4, 5);
        this.addLeafMapping(blockLog2, 6, blockLeaves4, 6);
        this.addLeafMapping(blockLog2, 9, blockLeaves5, 0);
        this.addLeafMapping(blockLog2, 9, blockLeaves5, 1);
        this.addLeafMapping(blockLog2, 9, blockLeaves5, 2);
        this.addLeafMapping(blockLog2, 12, blockLeaves5, 4);
        this.addLeafMapping(blockLog2, 12, blockLeaves5, 5);
        this.addLeafMapping(blockLog2, 12, blockLeaves5, 6);
    }
}
