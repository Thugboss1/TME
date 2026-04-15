// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.capabilities;

import java.util.concurrent.Callable;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.common.capabilities.CapabilityManager;
import mekanism.api.IConfigCardAccess;

public class DefaultConfigCardAccess implements IConfigCardAccess
{
    public static void register() {
        CapabilityManager.INSTANCE.register((Class)IConfigCardAccess.class, (Capability.IStorage)new DefaultStorageHelper.NullStorage(), (Callable)DefaultConfigCardAccess::new);
    }
}
