// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.capabilities;

import net.minecraft.util.EnumFacing;
import java.util.concurrent.Callable;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.common.capabilities.CapabilityManager;
import mekanism.api.energy.IStrictEnergyOutputter;

public class DefaultCableOutputter implements IStrictEnergyOutputter
{
    public static void register() {
        CapabilityManager.INSTANCE.register((Class)IStrictEnergyOutputter.class, (Capability.IStorage)new DefaultStorageHelper.NullStorage(), (Callable)DefaultCableOutputter::new);
    }
    
    @Override
    public double pullEnergy(final EnumFacing side, final double amount, final boolean simulate) {
        return 0.0;
    }
    
    @Override
    public boolean canOutputEnergy(final EnumFacing side) {
        return true;
    }
}
