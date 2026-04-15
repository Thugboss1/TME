// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.multiblock;

import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import java.util.HashSet;
import javax.annotation.Nullable;
import mekanism.api.Coord4D;
import java.util.Set;

public abstract class SynchronizedData<T extends SynchronizedData<T>>
{
    public Set<Coord4D> locations;
    public int volLength;
    public int volWidth;
    public int volHeight;
    public int volume;
    public String inventoryID;
    public boolean didTick;
    public boolean hasRenderer;
    @Nullable
    public Coord4D renderLocation;
    public Coord4D minLocation;
    public Coord4D maxLocation;
    public boolean destroyed;
    public Set<Coord4D> internalLocations;
    
    public SynchronizedData() {
        this.locations = new HashSet<Coord4D>();
        this.internalLocations = new HashSet<Coord4D>();
    }
    
    public NonNullList<ItemStack> getInventory() {
        return null;
    }
    
    @Override
    public int hashCode() {
        int code = 1;
        code = 31 * code + this.locations.hashCode();
        code = 31 * code + this.volLength;
        code = 31 * code + this.volWidth;
        code = 31 * code + this.volHeight;
        code = 31 * code + this.volume;
        return code;
    }
    
    @Override
    public boolean equals(final Object obj) {
        if (obj == null || obj.getClass() != this.getClass()) {
            return false;
        }
        final SynchronizedData<T> data = (SynchronizedData<T>)obj;
        return data.locations.equals(this.locations) && data.volLength == this.volLength && data.volWidth == this.volWidth && data.volHeight == this.volHeight && data.volume == this.volume;
    }
}
