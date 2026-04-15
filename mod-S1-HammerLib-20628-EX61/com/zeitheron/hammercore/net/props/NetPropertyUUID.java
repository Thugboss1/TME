// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.net.props;

import net.minecraft.nbt.NBTTagCompound;
import java.util.UUID;

public class NetPropertyUUID extends NetPropertyAbstract<UUID>
{
    public NetPropertyUUID(final IPropertyChangeHandler handler) {
        super(handler);
    }
    
    public NetPropertyUUID(final IPropertyChangeHandler handler, final UUID initialValue) {
        super(handler, initialValue);
    }
    
    @Override
    public NBTTagCompound writeToNBT(final NBTTagCompound nbt) {
        if (this.value != null) {
            nbt.func_186854_a("Val", (UUID)this.value);
        }
        return nbt;
    }
    
    @Override
    public void readFromNBT(final NBTTagCompound nbt) {
        if (!nbt.func_74764_b("Val") && nbt.func_74764_b("val")) {
            this.value = (T)nbt.func_186857_a("val");
        }
        else {
            this.value = (T)nbt.func_186857_a("Val");
        }
    }
}
