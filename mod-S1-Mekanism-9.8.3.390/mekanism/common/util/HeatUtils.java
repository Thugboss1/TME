// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.util;

import net.minecraftforge.common.capabilities.Capability;
import mekanism.common.capabilities.Capabilities;
import net.minecraftforge.common.capabilities.ICapabilityProvider;
import net.minecraft.util.EnumFacing;
import mekanism.api.IHeatTransfer;

public class HeatUtils
{
    public static double[] simulate(final IHeatTransfer source) {
        final double[] heatTransferred = { 0.0, 0.0 };
        for (final EnumFacing side : EnumFacing.field_82609_l) {
            final IHeatTransfer sink = source.getAdjacent(side);
            if (sink != null) {
                final double invConduction = sink.getInverseConductionCoefficient() + source.getInverseConductionCoefficient();
                final double heatToTransfer = source.getTemp() / invConduction;
                source.transferHeatTo(-heatToTransfer);
                sink.transferHeatTo(heatToTransfer);
                if (!(sink instanceof ICapabilityProvider) || !CapabilityUtils.hasCapability((ICapabilityProvider)sink, Capabilities.GRID_TRANSMITTER_CAPABILITY, side.func_176734_d())) {
                    final double[] array = heatTransferred;
                    final int n = 0;
                    array[n] += heatToTransfer;
                }
            }
            else {
                final double invConduction = 10000.0 + source.getInsulationCoefficient(side) + source.getInverseConductionCoefficient();
                final double heatToTransfer = source.getTemp() / invConduction;
                source.transferHeatTo(-heatToTransfer);
                final double[] array2 = heatTransferred;
                final int n2 = 1;
                array2[n2] += heatToTransfer;
            }
        }
        return heatTransferred;
    }
}
