// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.api;

import net.minecraft.util.EnumFacing;

public interface IHeatTransfer
{
    public static final double AMBIENT_TEMP = 300.0;
    public static final double AIR_INVERSE_COEFFICIENT = 10000.0;
    
    double getTemp();
    
    double getInverseConductionCoefficient();
    
    double getInsulationCoefficient(final EnumFacing p0);
    
    void transferHeatTo(final double p0);
    
    double[] simulateHeat();
    
    double applyTemperatureChange();
    
    boolean canConnectHeat(final EnumFacing p0);
    
    IHeatTransfer getAdjacent(final EnumFacing p0);
}
