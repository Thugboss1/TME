// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.internal.variables.types;

import net.minecraft.nbt.NBTTagCompound;
import java.util.Objects;
import net.minecraft.util.ResourceLocation;
import com.zeitheron.hammercore.internal.variables.BaseVariable;

public class VariableInt extends BaseVariable<Integer>
{
    public VariableInt(final ResourceLocation id) {
        super(id);
    }
    
    @Override
    protected boolean hasChanged(final Integer old, final Integer updated) {
        return !Objects.equals(old, updated);
    }
    
    @Override
    public NBTTagCompound writeToNBT(final NBTTagCompound nbt) {
        final Integer val = (Integer)this.storage.get();
        if (val != null) {
            nbt.func_74768_a("Var", (int)val);
        }
        return nbt;
    }
    
    @Override
    public void readFromNBT(final NBTTagCompound nbt) {
        if (nbt.func_150297_b("Var", 3)) {
            this.storage.set((T)nbt.func_74762_e("Var"));
        }
        else {
            this.storage.set(null);
        }
    }
}
