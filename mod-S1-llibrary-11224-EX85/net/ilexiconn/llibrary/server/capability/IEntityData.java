// 
// Decompiled by Procyon v0.6.0
// 

package net.ilexiconn.llibrary.server.capability;

import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.world.World;
import net.minecraft.entity.Entity;

public interface IEntityData<T extends Entity>
{
    void init(final T p0, final World p1);
    
    void saveNBTData(final NBTTagCompound p0);
    
    void loadNBTData(final NBTTagCompound p0);
    
    String getID();
}
