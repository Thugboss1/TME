// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.capabilities;

import net.minecraft.util.EnumFacing;
import java.util.concurrent.Callable;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.common.capabilities.CapabilityManager;
import mekanism.api.IHeatTransfer;

public class DefaultHeatTransfer implements IHeatTransfer
{
    public static void register() {
        CapabilityManager.INSTANCE.register((Class)IHeatTransfer.class, (Capability.IStorage)new DefaultStorageHelper.NullStorage(), (Callable)DefaultHeatTransfer::new);
    }
    
    @Override
    public double getTemp() {
        return 0.0;
    }
    
    @Override
    public double getInverseConductionCoefficient() {
        return 0.0;
    }
    
    @Override
    public double getInsulationCoefficient(final EnumFacing side) {
        return 0.0;
    }
    
    @Override
    public void transferHeatTo(final double heat) {
    }
    
    @Override
    public double[] simulateHeat() {
        return new double[] { 0.0, 0.0 };
    }
    
    @Override
    public double applyTemperatureChange() {
        return 0.0;
    }
    
    @Override
    public boolean canConnectHeat(final EnumFacing side) {
        return false;
    }
    
    @Override
    public IHeatTransfer getAdjacent(final EnumFacing side) {
        return null;
    }
}
