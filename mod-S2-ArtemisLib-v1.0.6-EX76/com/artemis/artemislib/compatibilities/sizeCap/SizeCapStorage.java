// 
// Decompiled by Procyon v0.6.0
// 

package com.artemis.artemislib.compatibilities.sizeCap;

import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTBase;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.common.capabilities.Capability;

public class SizeCapStorage implements Capability.IStorage<ISizeCap>
{
    public static final SizeCapStorage storage;
    
    public NBTBase writeNBT(final Capability<ISizeCap> capability, final ISizeCap instance, final EnumFacing side) {
        final NBTTagCompound tag = new NBTTagCompound();
        tag.func_74757_a("transformed", instance.getTrans());
        return (NBTBase)tag;
    }
    
    public void readNBT(final Capability<ISizeCap> capability, final ISizeCap instance, final EnumFacing side, final NBTBase nbt) {
        if (nbt instanceof NBTTagCompound) {
            final NBTTagCompound tag = (NBTTagCompound)nbt;
            if (tag.func_74764_b("transformed")) {
                instance.setTrans(tag.func_74767_n("transformed"));
            }
        }
    }
    
    static {
        storage = new SizeCapStorage();
    }
}
