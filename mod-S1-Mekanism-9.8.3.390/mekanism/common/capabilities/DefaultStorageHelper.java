// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.capabilities;

import net.minecraft.nbt.NBTTagCompound;
import net.minecraftforge.common.util.INBTSerializable;
import net.minecraft.nbt.NBTBase;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.common.capabilities.Capability;

public class DefaultStorageHelper
{
    public static class DefaultStorage<T> implements Capability.IStorage<T>
    {
        public NBTBase writeNBT(final Capability<T> capability, final T instance, final EnumFacing side) {
            if (instance instanceof INBTSerializable) {
                return ((INBTSerializable)instance).serializeNBT();
            }
            return (NBTBase)new NBTTagCompound();
        }
        
        public void readNBT(final Capability<T> capability, final T instance, final EnumFacing side, final NBTBase nbt) {
            if (instance instanceof INBTSerializable) {
                final Class<? extends NBTBase> nbtClass = ((INBTSerializable)instance).serializeNBT().getClass();
                if (nbtClass.isInstance(nbt)) {
                    ((INBTSerializable)instance).deserializeNBT((NBTBase)nbtClass.cast(nbt));
                }
            }
        }
    }
    
    public static class NullStorage<T> implements Capability.IStorage<T>
    {
        public NBTBase writeNBT(final Capability<T> capability, final T instance, final EnumFacing side) {
            return (NBTBase)new NBTTagCompound();
        }
        
        public void readNBT(final Capability<T> capability, final T instance, final EnumFacing side, final NBTBase nbt) {
        }
    }
}
