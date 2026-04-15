// 
// Decompiled by Procyon v0.6.0
// 

package com.creativemd.creativecore.common.gui.opener;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import com.creativemd.creativecore.common.gui.container.SubGui;
import com.creativemd.creativecore.common.gui.container.SubContainer;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.entity.player.EntityPlayer;

public abstract class CustomGuiHandler
{
    public abstract SubContainer getContainer(final EntityPlayer p0, final NBTTagCompound p1);
    
    @SideOnly(Side.CLIENT)
    public abstract SubGui getGui(final EntityPlayer p0, final NBTTagCompound p1);
}
