// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.brandonscore.lib.datamanager;

import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagDouble;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.nbt.NBTTagCompound;
import codechicken.lib.data.MCDataInput;
import codechicken.lib.data.MCDataOutput;
import javax.annotation.Nonnull;
import com.brandon3055.brandonscore.lib.Vec3D;

public class ManagedVec3D extends AbstractManagedData
{
    public Vec3D vec;
    private Vec3D lastTickVec;
    
    public ManagedVec3D(@Nonnull final Vec3D value) {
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
        output.writeDouble(this.vec.x);
        output.writeDouble(this.vec.y);
        output.writeDouble(this.vec.z);
    }
    
    @Override
    public void fromBytes(final MCDataInput input) {
        this.vec = new Vec3D();
        this.vec.x = input.readDouble();
        this.vec.y = input.readDouble();
        this.vec.z = input.readDouble();
    }
    
    @Override
    public void toNBT(final NBTTagCompound compound) {
        final NBTTagList list = new NBTTagList();
        list.func_74742_a((NBTBase)new NBTTagDouble(this.vec.x));
        list.func_74742_a((NBTBase)new NBTTagDouble(this.vec.y));
        list.func_74742_a((NBTBase)new NBTTagDouble(this.vec.z));
        compound.func_74782_a(this.name, (NBTBase)list);
    }
    
    @Override
    public void fromNBT(final NBTTagCompound compound) {
        this.vec = new Vec3D();
        if (compound.func_150297_b(this.name, 9) && compound.func_150295_c(this.name, 9).func_74745_c() == 3) {
            final NBTTagList list = compound.func_150295_c(this.name, 9);
            this.vec.x = list.func_150309_d(0);
            this.vec.x = list.func_150309_d(1);
            this.vec.x = list.func_150309_d(2);
        }
    }
    
    @Override
    public String toString() {
        return String.valueOf(this.vec);
    }
}
