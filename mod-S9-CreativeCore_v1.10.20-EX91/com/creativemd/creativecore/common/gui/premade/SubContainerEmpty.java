// 
// Decompiled by Procyon v0.6.0
// 

package com.creativemd.creativecore.common.gui.premade;

import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.entity.player.EntityPlayer;
import com.creativemd.creativecore.common.gui.container.SubContainer;

public class SubContainerEmpty extends SubContainer
{
    public SubContainerEmpty(final EntityPlayer player) {
        super("empty", player);
    }
    
    @Override
    public void createControls() {
    }
    
    @Override
    public void onPacketReceive(final NBTTagCompound nbt) {
    }
}
