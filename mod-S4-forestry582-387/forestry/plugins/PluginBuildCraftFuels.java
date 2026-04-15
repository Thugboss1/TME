// 
// Decompiled by Procyon v0.6.0
// 

package forestry.plugins;

import net.minecraftforge.fluids.Fluid;
import buildcraft.api.fuels.ICoolant;
import buildcraft.api.fuels.ICoolantManager;
import forestry.api.core.ForestryAPI;
import buildcraft.api.mj.MjAPI;
import forestry.core.fluids.Fluids;
import net.minecraftforge.fluids.FluidStack;
import net.minecraftforge.fluids.FluidRegistry;
import buildcraft.api.fuels.BuildcraftFuelRegistry;
import forestry.core.utils.ModUtil;
import forestry.api.modules.ForestryModule;
import forestry.modules.BlankForestryModule;

@ForestryModule(containerID = "forestry_compat", moduleID = "buildcraft.fuels", name = "BuildCraft 6 Fuels", author = "mezz", url = "http://forestry.sengir.net/", unlocalizedDescription = "for.module.buildcraft6.description")
public class PluginBuildCraftFuels extends BlankForestryModule
{
    public static final String MOD_ID = "buildcraftenergy";
    
    @Override
    public boolean isAvailable() {
        return ModUtil.isModLoaded("buildcraftlib", "[7.99.17,8.0)");
    }
    
    @Override
    public String getFailMessage() {
        return "Compatible BuildCraftAPI|fuels version not found";
    }
    
    @Override
    public void doInit() {
        final ICoolantManager coolantManager = BuildcraftFuelRegistry.coolant;
        if (coolantManager != null) {
            final FluidStack water = new FluidStack(FluidRegistry.WATER, 1);
            final ICoolant waterCoolant = coolantManager.getCoolant(water);
            final Fluid ice = Fluids.ICE.getFluid();
            if (waterCoolant != null && ice != null) {
                final float waterCooling = waterCoolant.getDegreesCoolingPerMB(water, 100.0f);
                coolantManager.addCoolant(ice, 6.0f * waterCooling);
            }
        }
        final Fluid ethanol = Fluids.BIO_ETHANOL.getFluid();
        if (ethanol != null) {
            final long ethanolPower = 4L * MjAPI.MJ;
            final int ethanolBurnTime = Math.round(15000.0f * ForestryAPI.activeMode.getFloatSetting("fuel.ethanol.combustion"));
            BuildcraftFuelRegistry.fuel.addFuel(ethanol, ethanolPower, ethanolBurnTime);
        }
    }
}
