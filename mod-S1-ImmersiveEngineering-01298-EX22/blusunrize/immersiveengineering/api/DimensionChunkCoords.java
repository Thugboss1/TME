// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.api;

import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.math.ChunkPos;

public class DimensionChunkCoords extends ChunkPos
{
    public int dimension;
    
    public DimensionChunkCoords(final int dimension, final int x, final int z) {
        super(x, z);
        this.dimension = dimension;
    }
    
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof DimensionChunkCoords)) {
            return false;
        }
        final DimensionChunkCoords coordPair = (DimensionChunkCoords)o;
        return this.dimension == coordPair.dimension && this.field_77276_a == coordPair.field_77276_a && this.field_77275_b == coordPair.field_77275_b;
    }
    
    public String toString() {
        return "[dim:" + this.dimension + "; " + this.field_77276_a + ", " + this.field_77275_b + "]";
    }
    
    public DimensionChunkCoords withOffset(final int offsetX, final int offsetZ) {
        return new DimensionChunkCoords(this.dimension, this.field_77276_a + offsetX, this.field_77275_b + offsetZ);
    }
    
    public NBTTagCompound writeToNBT() {
        final NBTTagCompound tag = new NBTTagCompound();
        tag.func_74768_a("dim", this.dimension);
        tag.func_74768_a("x", this.field_77276_a);
        tag.func_74768_a("z", this.field_77275_b);
        return tag;
    }
    
    public static DimensionChunkCoords readFromNBT(final NBTTagCompound tag) {
        if (tag.func_150297_b("dim", 3) && tag.func_150297_b("x", 3) && tag.func_150297_b("z", 3)) {
            return new DimensionChunkCoords(tag.func_74762_e("dim"), tag.func_74762_e("x"), tag.func_74762_e("z"));
        }
        return null;
    }
}
