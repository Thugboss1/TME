// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.internal.variables.types;

import net.minecraft.nbt.NBTTagCompound;
import java.util.Objects;
import net.minecraft.util.ResourceLocation;
import com.zeitheron.hammercore.internal.variables.BaseVariable;

public class VariableString extends BaseVariable<String>
{
    public VariableString(final ResourceLocation id) {
        super(id);
    }
    
    @Override
    protected boolean hasChanged(final String old, final String updated) {
        return !Objects.equals(old, updated);
    }
    
    @Override
    public NBTTagCompound writeToNBT(final NBTTagCompound nbt) {
        final String val = (String)this.storage.get();
        if (val != null) {
            nbt.func_74778_a("Var", val);
        }
        return nbt;
    }
    
    @Override
    public void readFromNBT(final NBTTagCompound nbt) {
        if (nbt.func_150297_b("Var", 8)) {
            this.storage.set((T)nbt.func_74779_i("Var"));
        }
        else {
            this.storage.set(null);
        }
    }
}
