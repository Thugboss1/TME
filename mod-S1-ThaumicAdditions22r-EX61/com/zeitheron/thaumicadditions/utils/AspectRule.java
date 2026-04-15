// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.thaumicadditions.utils;

import net.minecraft.nbt.NBTTagCompound;

public class AspectRule
{
    public int min;
    public int max;
    public boolean voidExcess;
    
    public NBTTagCompound write(final NBTTagCompound nbt) {
        nbt.func_74768_a("Min", this.min);
        nbt.func_74768_a("Max", this.max);
        nbt.func_74757_a("Void", this.voidExcess);
        return nbt;
    }
    
    public AspectRule read(final NBTTagCompound nbt) {
        this.min = nbt.func_74762_e("Min");
        this.max = nbt.func_74762_e("Max");
        this.voidExcess = nbt.func_74767_n("Void");
        return this;
    }
}
