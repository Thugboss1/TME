// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.thaumicadditions.tiles;

import net.minecraft.nbt.NBTTagCompound;

public class TileSmelterImpl extends TileAbstractSmelter
{
    public float efficiency;
    public int speed;
    public int maxVis;
    
    public TileSmelterImpl(final float efficiency, final int speed, final int maxVis) {
        this.efficiency = efficiency;
        this.speed = speed;
        this.maxVis = maxVis;
    }
    
    public TileSmelterImpl() {
    }
    
    @Override
    public void writeNBT(final NBTTagCompound nbt) {
        super.writeNBT(nbt);
        nbt.func_74768_a("Speed", this.speed);
        nbt.func_74776_a("Efficiency", this.efficiency);
        nbt.func_74768_a("MaxVis", this.maxVis);
    }
    
    @Override
    public void readNBT(final NBTTagCompound nbt) {
        super.readNBT(nbt);
        this.speed = nbt.func_74762_e("Speed");
        this.efficiency = nbt.func_74760_g("Efficiency");
        this.maxVis = nbt.func_74762_e("MaxVis");
    }
    
    @Override
    public float getEfficiency() {
        return this.efficiency;
    }
    
    @Override
    public int getSpeed() {
        return this.speed;
    }
    
    @Override
    public int getCapacity() {
        return this.maxVis;
    }
}
