// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.capabilities;

import net.minecraft.util.EnumFacing;
import java.util.concurrent.Callable;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.common.capabilities.CapabilityManager;
import mekanism.api.transmitters.IBlockableConnection;

public class DefaultBlockableConnection implements IBlockableConnection
{
    public static void register() {
        CapabilityManager.INSTANCE.register((Class)IBlockableConnection.class, (Capability.IStorage)new DefaultStorageHelper.NullStorage(), (Callable)DefaultBlockableConnection::new);
    }
    
    @Override
    public boolean canConnectMutual(final EnumFacing side) {
        return false;
    }
    
    @Override
    public boolean canConnect(final EnumFacing side) {
        return false;
    }
}
