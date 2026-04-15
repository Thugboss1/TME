// 
// Decompiled by Procyon v0.6.0
// 

package cofh.api.core;

import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.entity.player.EntityPlayer;

public interface IPortableData
{
    String getDataType();
    
    void readPortableData(final EntityPlayer p0, final NBTTagCompound p1);
    
    void writePortableData(final EntityPlayer p0, final NBTTagCompound p1);
}
