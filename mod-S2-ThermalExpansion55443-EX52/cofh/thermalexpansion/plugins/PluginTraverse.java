// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalexpansion.plugins;

import net.minecraft.block.Block;
import cofh.thermalexpansion.util.managers.device.TapperManager;
import net.minecraftforge.fluids.FluidStack;
import cofh.thermalfoundation.init.TFFluids;
import cofh.core.util.helpers.ItemHelper;
import cofh.thermalexpansion.util.managers.machine.InsolatorManager;
import net.minecraft.item.ItemStack;
import net.minecraft.init.Blocks;
import cofh.thermalexpansion.util.managers.machine.SawmillManager;

public class PluginTraverse extends PluginTEBase
{
    public static final String MOD_ID = "traverse";
    public static final String MOD_NAME = "Traverse";
    
    public PluginTraverse() {
        super("traverse", "Traverse");
    }
    
    @Override
    public void initializeDelegate() {
        final ItemStack saplingRed = this.getItemStack("red_autumnal_sapling");
        final ItemStack saplingBrown = this.getItemStack("brown_autumnal_sapling");
        final ItemStack saplingOrange = this.getItemStack("orange_autumnal_sapling");
        final ItemStack saplingYellow = this.getItemStack("yellow_autumnal_sapling");
        final ItemStack saplingFir = this.getItemStack("fir_sapling");
        final ItemStack logFir = this.getItemStack("fir_log");
        final ItemStack planksFir = this.getItemStack("fir_planks");
        final Block blockLeavesRed = this.getBlock("red_autumnal_leaves");
        final Block blockLeavesBrown = this.getBlock("brown_autumnal_leaves");
        final Block blockLeavesOrange = this.getBlock("orange_autumnal_leaves");
        final Block blockLeavesYellow = this.getBlock("yellow_autumnal_leaves");
        final Block blockLeavesFir = this.getBlock("fir_leaves");
        SawmillManager.addDoorRecipe(this.getItemStack("fir_door"), planksFir);
        SawmillManager.addFenceRecipe(this.getItemStack("fir_fence"), planksFir);
        SawmillManager.addFenceGateRecipe(this.getItemStack("fir_fence_gate"), planksFir);
        SawmillManager.addStairsRecipe(this.getItemStack("fir_stairs"), planksFir);
        InsolatorManager.addDefaultTreeRecipe(saplingRed, new ItemStack(Blocks.field_150364_r, 6), saplingRed);
        InsolatorManager.addDefaultTreeRecipe(saplingBrown, new ItemStack(Blocks.field_150364_r, 6), saplingBrown);
        InsolatorManager.addDefaultTreeRecipe(saplingOrange, new ItemStack(Blocks.field_150364_r, 6), saplingOrange);
        InsolatorManager.addDefaultTreeRecipe(saplingYellow, new ItemStack(Blocks.field_150364_r, 6), saplingYellow);
        InsolatorManager.addDefaultTreeRecipe(saplingFir, ItemHelper.cloneStack(logFir, 6), saplingFir);
        TapperManager.addItemMapping(logFir, new FluidStack(TFFluids.fluidResin, 20));
        TapperManager.addBlockStateMapping(this.getItemStack("fir_log", 1, 1), new FluidStack(TFFluids.fluidResin, 100));
        this.addLeafMapping(Blocks.field_150364_r, 0, blockLeavesRed, 0);
        this.addLeafMapping(Blocks.field_150364_r, 0, blockLeavesBrown, 0);
        this.addLeafMapping(Blocks.field_150364_r, 0, blockLeavesOrange, 0);
        this.addLeafMapping(Blocks.field_150364_r, 0, blockLeavesYellow, 0);
        this.addLeafMapping(this.getBlock("fir_log"), 1, blockLeavesFir, 0);
    }
}
