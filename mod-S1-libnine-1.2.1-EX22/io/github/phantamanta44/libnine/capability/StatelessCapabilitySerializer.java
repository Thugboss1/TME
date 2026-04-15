// 
// Decompiled by Procyon v0.6.0
// 

package io.github.phantamanta44.libnine.capability;

import javax.annotation.Nullable;
import net.minecraft.nbt.NBTBase;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.common.capabilities.Capability;

public class StatelessCapabilitySerializer<T> implements Capability.IStorage<T>
{
    @Nullable
    public NBTBase writeNBT(final Capability<T> capability, final T instance, final EnumFacing side) {
        return null;
    }
    
    public void readNBT(final Capability<T> capability, final T instance, final EnumFacing side, final NBTBase nbt) {
    }
}
