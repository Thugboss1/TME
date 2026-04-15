// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.thaumicadditions.tiles;

import net.minecraft.nbt.NBTTagCompound;
import com.zeitheron.thaumicadditions.api.AspectUtil;
import thaumcraft.api.aspects.AspectList;
import com.zeitheron.hammercore.tile.TileSyncable;

public class TileArcaneCake extends TileSyncable
{
    public final AspectList aspects;
    
    public TileArcaneCake() {
        this.aspects = new AspectList();
    }
    
    public int getRGB() {
        return (this.aspects.visSize() > 0) ? AspectUtil.getColor(this.aspects, true) : 16711680;
    }
    
    public void writeNBT(final NBTTagCompound nbt) {
        this.aspects.writeToNBT(nbt, "Aspects");
    }
    
    public void readNBT(final NBTTagCompound nbt) {
        this.aspects.readFromNBT(nbt, "Aspects");
    }
}
