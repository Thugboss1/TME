// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.capabilities;

import net.minecraft.util.EnumFacing;
import java.util.concurrent.Callable;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.common.capabilities.CapabilityManager;
import mekanism.api.lasers.ILaserReceptor;

public class DefaultLaserReceptor implements ILaserReceptor
{
    public static void register() {
        CapabilityManager.INSTANCE.register((Class)ILaserReceptor.class, (Capability.IStorage)new DefaultStorageHelper.NullStorage(), (Callable)DefaultLaserReceptor::new);
    }
    
    @Override
    public void receiveLaserEnergy(final double energy, final EnumFacing side) {
    }
    
    @Override
    public boolean canLasersDig() {
        return false;
    }
}
