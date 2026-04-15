// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalexpansion.plugins;

import net.minecraftforge.fluids.Fluid;
import cofh.thermalexpansion.util.managers.machine.RefineryManager;
import net.minecraft.item.ItemStack;
import cofh.thermalexpansion.util.managers.machine.CrucibleManager;
import net.minecraftforge.fluids.FluidStack;
import cofh.thermalfoundation.init.TFFluids;
import cofh.thermalexpansion.util.managers.machine.PulverizerManager;
import net.minecraftforge.fluids.FluidRegistry;

public class PluginActuallyAdditions extends PluginTEBase
{
    public static final String MOD_ID = "actuallyadditions";
    public static final String MOD_NAME = "Actually Additions";
    
    public PluginActuallyAdditions() {
        super("actuallyadditions", "Actually Additions");
    }
    
    @Override
    public void initializeDelegate() {
        final Fluid canola_oil = FluidRegistry.getFluid("canolaoil");
        final Fluid refined_canola_oil = FluidRegistry.getFluid("refinedcanolaoil");
        int energy = 2000;
        PulverizerManager.addRecipe(energy, this.getItemStack("block_black_lotus"), this.getItemStack("item_misc", 4, 17));
        energy = 8000;
        CrucibleManager.addRecipe(energy / 4, this.getItemStack("item_solidified_experience"), new FluidStack(TFFluids.fluidExperience, 160));
        energy = 5000;
        if (canola_oil != null && refined_canola_oil != null) {
            RefineryManager.addRecipe(energy / 5, new FluidStack(canola_oil, 100), new FluidStack(refined_canola_oil, 100), ItemStack.field_190927_a);
        }
    }
}
