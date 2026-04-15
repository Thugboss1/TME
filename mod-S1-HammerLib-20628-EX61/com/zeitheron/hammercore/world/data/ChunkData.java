// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.world.data;

import java.util.Collection;
import com.zeitheron.hammercore.utils.NBTUtils;
import net.minecraft.nbt.NBTBase;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.nbt.NBTTagCompound;

public class ChunkData implements IChunkData
{
    public NBTTagCompound nbt;
    public final List<String> rgl1;
    public final List<String> rgl2;
    
    public ChunkData() {
        this.nbt = new NBTTagCompound();
        this.rgl1 = new ArrayList<String>();
        this.rgl2 = new ArrayList<String>();
    }
    
    @Override
    public NBTTagCompound getDataTag() {
        return this.nbt;
    }
    
    @Override
    public List<String> getRetrogenList1() {
        return this.rgl1;
    }
    
    @Override
    public List<String> getRetrogenList2() {
        return this.rgl2;
    }
    
    public NBTTagCompound serializeNBT() {
        final NBTTagCompound data = new NBTTagCompound();
        data.func_74782_a("NBT", (NBTBase)this.nbt.func_74737_b());
        NBTUtils.writeStringListToNBT(data, "L1", this.rgl1);
        NBTUtils.writeStringListToNBT(data, "L2", this.rgl2);
        return data;
    }
    
    public void deserializeNBT(final NBTTagCompound nbt) {
        this.rgl1.clear();
        this.rgl2.clear();
        this.nbt = nbt.func_74775_l("NBT").func_74737_b();
        this.rgl1.addAll(NBTUtils.readStringListFromNBT(nbt, "L1"));
        this.rgl2.addAll(NBTUtils.readStringListFromNBT(nbt, "L2"));
    }
}
