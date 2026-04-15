// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftblib.lib.data;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.entity.player.EntityPlayerMP;

public interface ISyncData
{
    NBTTagCompound writeSyncData(final EntityPlayerMP p0, final ForgePlayer p1);
    
    @SideOnly(Side.CLIENT)
    void readSyncData(final NBTTagCompound p0);
}
