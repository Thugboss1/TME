// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalexpansion.plugins;

import net.minecraftforge.fluids.Fluid;
import net.minecraft.block.Block;
import cofh.thermalexpansion.util.managers.device.TapperManager;
import net.minecraft.init.Items;
import cofh.thermalexpansion.util.managers.machine.TransposerManager;
import net.minecraft.item.ItemStack;
import cofh.thermalexpansion.util.managers.machine.CrucibleManager;
import net.minecraftforge.fluids.FluidStack;
import cofh.thermalexpansion.util.managers.machine.InsolatorManager;
import cofh.core.util.helpers.ItemHelper;
import net.minecraftforge.fluids.FluidRegistry;

public class PluginIntegratedDynamics extends PluginTEBase
{
    public static final String MOD_ID = "integrateddynamics";
    public static final String MOD_NAME = "Integrated Dynamics";
    
    public PluginIntegratedDynamics() {
        super("integrateddynamics", "Integrated Dynamics");
    }
    
    @Override
    public void initializeDelegate() {
        final ItemStack blockMenril = this.getItemStack("crystalized_menril_block", 1, 0);
        final ItemStack blockChorus = this.getItemStack("crystalized_chorus_block", 1, 0);
        final ItemStack logMenril = this.getItemStack("menril_log", 1, 0);
        final ItemStack saplingMenril = this.getItemStack("menril_sapling", 1, 0);
        final Block blockLogMenril = this.getBlock("menril_log");
        final Block blockLogMenrilFilled = this.getBlock("menril_log_filled");
        final Block blockLeavesMenril = this.getBlock("menril_leaves");
        final Fluid fluidMenril = FluidRegistry.getFluid("menrilresin");
        final Fluid fluidChorus = FluidRegistry.getFluid("liquidchorus");
        int energy = 4800;
        InsolatorManager.addDefaultTreeRecipe(energy * 2, saplingMenril, ItemHelper.cloneStack(logMenril, 6), saplingMenril, 100);
        energy = 8000;
        if (fluidMenril != null) {
            CrucibleManager.addRecipe(energy / 2, blockMenril, new FluidStack(fluidMenril, 1000));
        }
        if (fluidChorus != null) {
            CrucibleManager.addRecipe(energy / 2, blockChorus, new FluidStack(fluidChorus, 1000));
        }
        energy = 2400;
        if (fluidMenril != null) {
            TransposerManager.addExtractRecipe(energy, logMenril, ItemStack.field_190927_a, new FluidStack(fluidMenril, 1000), 0, false);
        }
        if (fluidChorus != null) {
            TransposerManager.addExtractRecipe(energy, new ItemStack(Items.field_185162_cT), ItemStack.field_190927_a, new FluidStack(fluidChorus, 125), 0, false);
        }
        if (fluidMenril != null) {
            final FluidStack menrilStack = new FluidStack(fluidMenril, 100);
            TapperManager.addItemMapping(logMenril, menrilStack);
            TapperManager.addBlockStateMapping(new ItemStack(blockLogMenril, 1, 1), menrilStack);
            TapperManager.addBlockStateMapping(new ItemStack(blockLogMenrilFilled, 1, 4), menrilStack);
            TapperManager.addBlockStateMapping(new ItemStack(blockLogMenrilFilled, 1, 5), menrilStack);
            TapperManager.addBlockStateMapping(new ItemStack(blockLogMenrilFilled, 1, 6), menrilStack);
            TapperManager.addBlockStateMapping(new ItemStack(blockLogMenrilFilled, 1, 7), menrilStack);
            this.addLeafMapping(blockLogMenril, 1, blockLeavesMenril, 0);
            this.addLeafMapping(blockLogMenrilFilled, 4, blockLeavesMenril, 0);
            this.addLeafMapping(blockLogMenrilFilled, 5, blockLeavesMenril, 0);
            this.addLeafMapping(blockLogMenrilFilled, 6, blockLeavesMenril, 0);
            this.addLeafMapping(blockLogMenrilFilled, 7, blockLeavesMenril, 0);
        }
    }
}
