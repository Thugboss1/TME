// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.multiblock;

import net.minecraft.nbt.NBTTagCompound;
import java.util.HashSet;
import mekanism.api.Coord4D;
import java.util.Set;

public abstract class MultiblockCache<T extends SynchronizedData<T>>
{
    public Set<Coord4D> locations;
    
    public MultiblockCache() {
        this.locations = new HashSet<Coord4D>();
    }
    
    public abstract void apply(final T p0);
    
    public abstract void sync(final T p0);
    
    public abstract void load(final NBTTagCompound p0);
    
    public abstract void save(final NBTTagCompound p0);
}
