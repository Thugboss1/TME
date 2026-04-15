// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.backend.save;

import net.minecraft.nbt.NBTTagCompound;

public abstract class SaveModule
{
    String name;
    
    public SaveModule(final String name) {
        this.name = name;
    }
    
    public abstract void readFromNBT(final NBTTagCompound p0);
    
    public abstract void writeToNBT(final NBTTagCompound p0);
    
    public void markDirty() {
        if (SaveManager.manager != null) {
            SaveManager.manager.func_76185_a();
        }
    }
    
    public abstract void reset();
}
