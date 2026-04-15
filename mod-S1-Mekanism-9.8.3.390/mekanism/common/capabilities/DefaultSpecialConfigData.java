// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.capabilities;

import net.minecraft.nbt.NBTTagCompound;
import java.util.concurrent.Callable;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.common.capabilities.CapabilityManager;
import mekanism.api.IConfigCardAccess;

public class DefaultSpecialConfigData extends DefaultConfigCardAccess implements IConfigCardAccess.ISpecialConfigData
{
    public static void register() {
        CapabilityManager.INSTANCE.register((Class)IConfigCardAccess.ISpecialConfigData.class, (Capability.IStorage)new DefaultStorageHelper.NullStorage(), (Callable)DefaultSpecialConfigData::new);
    }
    
    @Override
    public NBTTagCompound getConfigurationData(final NBTTagCompound nbtTags) {
        return null;
    }
    
    @Override
    public void setConfigurationData(final NBTTagCompound nbtTags) {
    }
    
    @Override
    public String getDataType() {
        return null;
    }
}
