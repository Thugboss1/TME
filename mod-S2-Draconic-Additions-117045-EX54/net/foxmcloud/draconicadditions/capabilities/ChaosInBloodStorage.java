// 
// Decompiled by Procyon v0.6.0
// 

package net.foxmcloud.draconicadditions.capabilities;

import net.minecraft.nbt.NBTTagFloat;
import net.minecraft.nbt.NBTBase;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.common.capabilities.Capability;

public class ChaosInBloodStorage implements Capability.IStorage<IChaosInBlood>
{
    public NBTBase writeNBT(final Capability capability, final IChaosInBlood instance, final EnumFacing side) {
        return (NBTBase)new NBTTagFloat(instance.getChaos());
    }
    
    public void readNBT(final Capability capability, final IChaosInBlood instance, final EnumFacing side, final NBTBase nbt) {
        instance.setChaos(((NBTTagFloat)nbt).func_150288_h());
    }
}
