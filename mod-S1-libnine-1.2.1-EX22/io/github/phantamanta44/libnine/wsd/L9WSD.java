// 
// Decompiled by Procyon v0.6.0
// 

package io.github.phantamanta44.libnine.wsd;

import net.minecraft.nbt.NBTTagCompound;
import io.github.phantamanta44.libnine.Virtue;
import io.github.phantamanta44.libnine.util.data.INbtSerializable;
import net.minecraft.world.storage.WorldSavedData;

public abstract class L9WSD extends WorldSavedData implements INbtSerializable
{
    public L9WSD(final Virtue virtue, final IWSDIdentity<?> identity) {
        super(String.format("%s:%s_%s", virtue.getModId(), identity.getPrefix(), identity.getIdentifier()));
    }
    
    public void func_76184_a(final NBTTagCompound nbt) {
        this.deserNBT(nbt);
    }
    
    public NBTTagCompound func_189551_b(final NBTTagCompound nbt) {
        this.serNBT(nbt);
        return nbt;
    }
}
