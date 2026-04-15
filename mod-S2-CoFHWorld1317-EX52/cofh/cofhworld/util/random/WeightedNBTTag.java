// 
// Decompiled by Procyon v0.6.0
// 

package cofh.cofhworld.util.random;

import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTBase;
import net.minecraft.util.WeightedRandom;

public class WeightedNBTTag extends WeightedRandom.Item
{
    public final NBTBase tag;
    
    public WeightedNBTTag(final int weight, final NBTBase tag) {
        super(weight);
        this.tag = tag;
    }
    
    public NBTTagCompound getCompoundTag() {
        return (NBTTagCompound)this.tag;
    }
}
