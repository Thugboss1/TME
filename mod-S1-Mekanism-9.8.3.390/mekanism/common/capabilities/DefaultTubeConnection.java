// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.capabilities;

import net.minecraft.util.EnumFacing;
import java.util.concurrent.Callable;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.common.capabilities.CapabilityManager;
import mekanism.api.gas.ITubeConnection;

@Deprecated
public class DefaultTubeConnection implements ITubeConnection
{
    public static void register() {
        CapabilityManager.INSTANCE.register((Class)ITubeConnection.class, (Capability.IStorage)new DefaultStorageHelper.NullStorage(), (Callable)DefaultTubeConnection::new);
    }
    
    @Override
    public boolean canTubeConnect(final EnumFacing side) {
        return false;
    }
}
