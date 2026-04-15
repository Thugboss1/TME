// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.capabilities;

import java.util.concurrent.Callable;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.common.capabilities.CapabilityManager;
import mekanism.api.IEvaporationSolar;

public class DefaultEvaporationSolar implements IEvaporationSolar
{
    public static void register() {
        CapabilityManager.INSTANCE.register((Class)IEvaporationSolar.class, (Capability.IStorage)new DefaultStorageHelper.NullStorage(), (Callable)DefaultEvaporationSolar::new);
    }
    
    @Override
    public boolean canSeeSun() {
        return false;
    }
}
