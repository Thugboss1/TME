// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.api;

import net.minecraft.nbt.NBTTagCompound;

public interface IConfigCardAccess
{
    public interface ISpecialConfigData extends IConfigCardAccess
    {
        NBTTagCompound getConfigurationData(final NBTTagCompound p0);
        
        void setConfigurationData(final NBTTagCompound p0);
        
        String getDataType();
    }
}
