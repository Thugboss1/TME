// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.capabilities;

import net.minecraft.nbt.NBTTagByte;
import net.minecraft.nbt.NBTBase;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.common.capabilities.Capability;

public class ShieldStateStorage implements Capability.IStorage<IShieldState>
{
    public NBTBase writeNBT(final Capability capability, final IShieldState instance, final EnumFacing side) {
        return (NBTBase)new NBTTagByte((byte)(instance.getShieldState() ? 1 : 0));
    }
    
    public void readNBT(final Capability capability, final IShieldState instance, final EnumFacing side, final NBTBase nbt) {
        instance.setShieldState(((NBTTagByte)nbt).func_150290_f() > 0);
    }
}
