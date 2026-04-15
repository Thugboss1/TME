// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.brandonscore.lib.datamanager;

import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagInt;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.nbt.NBTTagCompound;
import codechicken.lib.data.MCDataInput;
import codechicken.lib.data.MCDataOutput;
import com.brandon3055.brandonscore.lib.Vec3I;

public class ManagedVec3I extends AbstractManagedData
{
    public Vec3I vec;
    private Vec3I lastTickVec;
    
    public ManagedVec3I(final Vec3I value) {
        this.vec = value;
        this.lastTickVec = value.copy();
    }
    
    @Override
    public boolean detectChanges() {
        if (!this.vec.equals(this.lastTickVec)) {
            this.lastTickVec.set(this.vec);
            return true;
        }
        return false;
    }
    
    @Override
    public void toBytes(final MCDataOutput output) {
        output.writeInt(this.vec.x);
        output.writeInt(this.vec.y);
        output.writeInt(this.vec.z);
    }
    
    @Override
    public void fromBytes(final MCDataInput input) {
        this.vec = new Vec3I();
        this.vec.x = input.readInt();
        this.vec.y = input.readInt();
        this.vec.z = input.readInt();
    }
    
    @Override
    public void toNBT(final NBTTagCompound compound) {
        final NBTTagList list = new NBTTagList();
        list.func_74742_a((NBTBase)new NBTTagInt(this.vec.x));
        list.func_74742_a((NBTBase)new NBTTagInt(this.vec.y));
        list.func_74742_a((NBTBase)new NBTTagInt(this.vec.z));
        compound.func_74782_a(this.name, (NBTBase)list);
    }
    
    @Override
    public void fromNBT(final NBTTagCompound compound) {
        this.vec = new Vec3I();
        if (compound.func_150295_c(this.name, 3).func_74745_c() == 3) {
            final NBTTagList list = compound.func_150295_c(this.name, 3);
            this.vec.x = list.func_186858_c(0);
            this.vec.y = list.func_186858_c(1);
            this.vec.z = list.func_186858_c(2);
        }
    }
    
    @Override
    public String toString() {
        return String.valueOf(this.vec);
    }
}
