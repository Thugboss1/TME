// 
// Decompiled by Procyon v0.6.0
// 

package appeng.core.worlddata;

import java.util.Collection;
import net.minecraft.nbt.NBTTagCompound;

public interface IWorldSpawnData
{
    void setGenerated(final int p0, final int p1, final int p2);
    
    boolean hasGenerated(final int p0, final int p1, final int p2);
    
    boolean addNearByMeteorites(final int p0, final int p1, final int p2, final NBTTagCompound p3);
    
    Collection<NBTTagCompound> getNearByMeteorites(final int p0, final int p1, final int p2);
}
