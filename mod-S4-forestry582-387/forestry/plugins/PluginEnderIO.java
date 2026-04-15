// 
// Decompiled by Procyon v0.6.0
// 

package forestry.plugins;

import net.minecraftforge.fml.common.event.FMLInterModComms;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraftforge.fluids.Fluid;
import forestry.api.core.ForestryAPI;
import forestry.core.fluids.Fluids;
import forestry.core.utils.ModUtil;
import forestry.api.modules.ForestryModule;
import forestry.modules.BlankForestryModule;

@ForestryModule(containerID = "forestry_compat", moduleID = "ender.io", name = "EnderIO", author = "mezz", url = "http://forestry.sengir.net/", unlocalizedDescription = "for.module.enderIO.description")
public class PluginEnderIO extends BlankForestryModule
{
    private static final String EnderIO = "enderio";
    private static final String FLUID_FUEL_ADD = "fluidFuel:add";
    private static final String FLUID_COOLANT_ADD = "fluidCoolant:add";
    private static final String KEY_FLUID_NAME = "fluidName";
    private static final String KEY_POWER_PER_CYCLE = "powerPerCycle";
    private static final String KEY_TOTAL_BURN_TIME = "totalBurnTime";
    private static final String KEY_COOLING_PER_MB = "coolingPerMb";
    private static final float WATER_COOLING_PER_MB = 0.0023f;
    
    @Override
    public boolean isAvailable() {
        return ModUtil.isModLoaded("enderio");
    }
    
    @Override
    public String getFailMessage() {
        return "EnderIO not found";
    }
    
    @Override
    public void doInit() {
        final Fluid ethanol = Fluids.BIO_ETHANOL.getFluid();
        if (ethanol != null) {
            final int ethanolBurnTime = Math.round(15000.0f * ForestryAPI.activeMode.getFloatSetting("fuel.ethanol.combustion"));
            addFuel(ethanol, 40, ethanolBurnTime);
        }
        final Fluid crushedIce = Fluids.ICE.getFluid();
        if (crushedIce != null) {
            addCoolant(crushedIce, 6.0f);
        }
    }
    
    private static void addFuel(final Fluid fluid, final int powerPerCycle, final int totalBurnTime) {
        final NBTTagCompound fuelTag = new NBTTagCompound();
        fuelTag.func_74778_a("fluidName", fluid.getName());
        fuelTag.func_74768_a("powerPerCycle", powerPerCycle);
        fuelTag.func_74768_a("totalBurnTime", totalBurnTime);
        FMLInterModComms.sendMessage("enderio", "fluidFuel:add", fuelTag);
    }
    
    private static void addCoolant(final Fluid fluid, final float coolingMultiplier) {
        final float coolingPerMb = coolingMultiplier * 0.0023f;
        final NBTTagCompound coolantTag = new NBTTagCompound();
        coolantTag.func_74778_a("fluidName", fluid.getName());
        coolantTag.func_74776_a("coolingPerMb", coolingPerMb);
        FMLInterModComms.sendMessage("enderio", "fluidCoolant:add", coolantTag);
    }
}
