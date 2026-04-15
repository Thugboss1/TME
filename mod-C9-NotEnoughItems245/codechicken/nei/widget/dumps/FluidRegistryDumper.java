// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.nei.widget.dumps;

import java.util.Iterator;
import java.util.List;
import net.minecraftforge.fluids.Fluid;
import java.util.Map;
import java.util.LinkedList;
import net.minecraftforge.fluids.FluidRegistry;

public class FluidRegistryDumper extends DataDumper
{
    public FluidRegistryDumper() {
        super("tools.dump.fluid");
    }
    
    @Override
    public String[] header() {
        return new String[] { "Name", "ID", "Unlocalized Name", "Luminosity", "Density", "Temperature", "Viscosity", "Is Gas", "Rarity", "Block", "Still Texture", "Flowing Texture", "Fill Sound", "Empty Sound", "Class" };
    }
    
    @Override
    public Iterable<String[]> dump(final int mode) {
        final Map<String, Fluid> registeredFluids = FluidRegistry.getRegisteredFluids();
        final Map<Fluid, Integer> fluidIDMap = FluidRegistry.getRegisteredFluidIDs();
        final List<String[]> dumps = new LinkedList<String[]>();
        for (final Map.Entry<String, Fluid> fluidEntry : registeredFluids.entrySet()) {
            final Fluid fluid = fluidEntry.getValue();
            final int id = fluidIDMap.get(fluid);
            dumps.add(new String[] { fluidEntry.getKey(), Integer.toString(id), fluid.getUnlocalizedName(), String.valueOf(fluid.getLuminosity()), String.valueOf(fluid.getDensity()), String.valueOf(fluid.getTemperature()), String.valueOf(fluid.getViscosity()), String.valueOf(fluid.isGaseous()), fluid.getRarity().toString(), fluid.canBePlacedInWorld() ? fluid.getBlock().getRegistryName().toString() : "No Block", fluid.getStill().toString(), fluid.getFlowing().toString(), fluid.getFillSound().getRegistryName().toString(), fluid.getEmptySound().getRegistryName().toString(), fluid.getClass().getCanonicalName() });
        }
        return dumps;
    }
    
    @Override
    public int modeCount() {
        return 1;
    }
}
