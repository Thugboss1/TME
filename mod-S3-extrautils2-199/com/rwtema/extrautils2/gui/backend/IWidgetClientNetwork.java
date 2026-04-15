// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.gui.backend;

import com.rwtema.extrautils2.network.XUPacketBuffer;

public interface IWidgetClientNetwork extends IWidget
{
    void receiveClientPacket(final XUPacketBuffer p0);
}
