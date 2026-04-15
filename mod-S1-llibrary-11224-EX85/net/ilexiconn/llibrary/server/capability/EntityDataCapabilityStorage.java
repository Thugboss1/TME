// 
// Decompiled by Procyon v0.6.0
// 

package net.ilexiconn.llibrary.server.capability;

import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTBase;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.common.capabilities.Capability;

public class EntityDataCapabilityStorage implements Capability.IStorage<IEntityDataCapability>
{
    public NBTBase writeNBT(final Capability<IEntityDataCapability> capability, final IEntityDataCapability instance, final EnumFacing side) {
        final NBTTagCompound compound = new NBTTagCompound();
        instance.saveToNBT(compound);
        return (NBTBase)compound;
    }
    
    public void readNBT(final Capability<IEntityDataCapability> capability, final IEntityDataCapability instance, final EnumFacing side, final NBTBase nbt) {
        instance.loadFromNBT((NBTTagCompound)nbt);
    }
}
