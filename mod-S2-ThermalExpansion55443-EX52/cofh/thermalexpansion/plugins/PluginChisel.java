// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalexpansion.plugins;

import net.minecraft.item.ItemStack;
import cofh.thermalexpansion.util.managers.machine.ExtruderManager;
import net.minecraftforge.fluids.FluidStack;
import net.minecraftforge.fluids.FluidRegistry;

public class PluginChisel extends PluginTEBase
{
    public static final String MOD_ID = "chisel";
    public static final String MOD_NAME = "Chisel";
    
    public PluginChisel() {
        super("chisel", "Chisel");
    }
    
    @Override
    public void initializeDelegate() {
        final ItemStack basalt = this.getItemStack("basalt2", 1, 7);
        final ItemStack limestone = this.getItemStack("limestone2", 1, 7);
        final int energy = 1600;
        ExtruderManager.addRecipeIgneous(energy, basalt, new FluidStack(FluidRegistry.LAVA, 250), new FluidStack(FluidRegistry.WATER, 1000));
        ExtruderManager.addRecipeSedimentary(energy, limestone, new FluidStack(FluidRegistry.LAVA, 0), new FluidStack(FluidRegistry.WATER, 1500));
    }
}
