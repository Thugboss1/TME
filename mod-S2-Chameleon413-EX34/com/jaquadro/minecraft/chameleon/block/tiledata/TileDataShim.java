// 
// Decompiled by Procyon v0.6.0
// 

package com.jaquadro.minecraft.chameleon.block.tiledata;

import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraftforge.common.util.INBTSerializable;

public abstract class TileDataShim implements INBTSerializable<NBTTagCompound>
{
    public abstract void readFromNBT(final NBTTagCompound p0);
    
    public abstract NBTTagCompound writeToNBT(final NBTTagCompound p0);
    
    public NBTTagCompound serializeNBT() {
        final NBTTagCompound tag = new NBTTagCompound();
        return this.writeToNBT(tag);
    }
    
    public void deserializeNBT(final NBTTagCompound nbt) {
        this.readFromNBT(nbt);
    }
}
