// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.lib.lib.network;

import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.nbt.NBTTagCompound;

public interface ISyncable
{
    @SideOnly(Side.CLIENT)
    void loadUpdateFromNBT(final NBTTagCompound p0);
    
    void writeFullUpdateToNBT(final NBTTagCompound p0);
    
    public interface ISyncableEntityCapabilityInst extends ISyncable
    {
        ResourceLocation getCapKey();
        
        int getTheEntityID();
    }
}
