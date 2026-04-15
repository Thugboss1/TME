// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalexpansion.plugins;

import net.minecraftforge.fluids.Fluid;
import net.minecraft.item.ItemStack;
import cofh.thermalexpansion.util.managers.machine.RefineryManager;
import net.minecraftforge.fluids.FluidStack;
import net.minecraftforge.fluids.FluidRegistry;
import cofh.thermalexpansion.util.managers.machine.CompactorManager;
import cofh.thermalfoundation.item.ItemMaterial;
import cofh.thermalexpansion.util.managers.machine.InsolatorManager;
import cofh.core.util.helpers.ItemHelper;

public class PluginIC2 extends PluginTEBase
{
    public static final String MOD_ID = "ic2";
    public static final String MOD_NAME = "IndustrialCraft 2";
    
    public PluginIC2() {
        super("ic2", "IndustrialCraft 2");
    }
    
    @Override
    public void initializeDelegate() {
        final ItemStack logRubber = this.getItemStack("rubber_wood", 1, 0);
        final ItemStack saplingRubber = this.getItemStack("sapling", 1, 0);
        InsolatorManager.addDefaultTreeRecipe(saplingRubber, ItemHelper.cloneStack(logRubber, 6), saplingRubber);
        final ItemStack coalBall = this.getItemStack("crafting", 1, 16);
        final ItemStack coalBallCompressed = this.getItemStack("crafting", 1, 17);
        final ItemStack coalChunk = this.getItemStack("crafting", 1, 18);
        final int energy = 4000;
        CompactorManager.addRecipe(energy, ItemHelper.cloneStack(ItemMaterial.dustCoal, 8), coalBall, CompactorManager.Mode.ALL);
        CompactorManager.addRecipe(energy, coalBall, coalBallCompressed, CompactorManager.Mode.ALL);
        CompactorManager.addRecipe(energy, ItemHelper.cloneStack(coalBallCompressed, 8), coalChunk, CompactorManager.Mode.ALL);
        CompactorManager.addRecipe(energy, coalChunk, ItemMaterial.gemDiamond, CompactorManager.Mode.ALL);
        final Fluid biomass = FluidRegistry.getFluid("ic2biomass");
        final Fluid biogas = FluidRegistry.getFluid("ic2biogas");
        final int energy2 = 10000;
        if (biomass != null && biogas != null) {
            RefineryManager.addRecipe(energy2, new FluidStack(biomass, 25), new FluidStack(biogas, 500), this.getItemStack("crop_res", 1, 2), 5);
        }
    }
}
