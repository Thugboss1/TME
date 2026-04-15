// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.gui.backend;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import com.rwtema.extrautils2.network.XUPacketBuffer;

public interface IWidgetServerNetwork extends IWidget
{
    void addToDescription(final XUPacketBuffer p0);
    
    @SideOnly(Side.CLIENT)
    void handleDescriptionPacket(final XUPacketBuffer p0);
}
