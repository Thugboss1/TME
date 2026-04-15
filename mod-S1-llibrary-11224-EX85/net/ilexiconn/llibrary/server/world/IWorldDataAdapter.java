// 
// Decompiled by Procyon v0.6.0
// 

package net.ilexiconn.llibrary.server.world;

import net.minecraft.world.World;
import net.minecraft.nbt.NBTTagCompound;

public interface IWorldDataAdapter
{
    String getID();
    
    void loadNBTData(final NBTTagCompound p0, final World p1);
    
    void saveNBTData(final NBTTagCompound p0, final World p1);
}
