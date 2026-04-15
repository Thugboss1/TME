// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.capabilities;

import net.minecraft.util.EnumFacing;
import java.util.concurrent.Callable;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.common.capabilities.CapabilityManager;
import mekanism.api.energy.IStrictEnergyAcceptor;

public class DefaultStrictEnergyAcceptor implements IStrictEnergyAcceptor
{
    public static void register() {
        CapabilityManager.INSTANCE.register((Class)IStrictEnergyAcceptor.class, (Capability.IStorage)new DefaultStorageHelper.DefaultStorage(), (Callable)DefaultStrictEnergyAcceptor::new);
    }
    
    @Override
    public double acceptEnergy(final EnumFacing side, final double amount, final boolean simulate) {
        return 0.0;
    }
    
    @Override
    public boolean canReceiveEnergy(final EnumFacing side) {
        return true;
    }
}
