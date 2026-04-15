// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.internal.variables.types;

import java.util.Objects;
import net.minecraft.util.ResourceLocation;
import net.minecraft.nbt.NBTTagCompound;
import com.zeitheron.hammercore.internal.variables.BaseVariable;

public class VariableCompoundNBT extends BaseVariable<NBTTagCompound>
{
    public VariableCompoundNBT(final ResourceLocation id) {
        super(id);
    }
    
    @Override
    protected boolean hasChanged(final NBTTagCompound old, final NBTTagCompound updated) {
        return !Objects.equals(old, updated);
    }
    
    @Override
    public NBTTagCompound writeToNBT(final NBTTagCompound nbt) {
        return (NBTTagCompound)this.storage.get();
    }
    
    @Override
    public void readFromNBT(final NBTTagCompound nbt) {
        this.storage.set((T)nbt);
    }
}
