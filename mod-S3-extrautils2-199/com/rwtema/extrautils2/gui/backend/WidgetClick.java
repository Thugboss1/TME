// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.gui.backend;

import javax.annotation.Nullable;
import com.rwtema.extrautils2.network.XUPacketBuffer;

public abstract class WidgetClick extends WidgetClickBase
{
    public WidgetClick(final int x, final int y, final int w, final int h) {
        super(x, y, w, h);
    }
    
    @Override
    public void receiveClientPacket(final XUPacketBuffer buffer) {
        final byte b = buffer.readByte();
        this.onClick(b);
    }
    
    public abstract void onClick(final byte p0);
    
    @Nullable
    @Override
    public XUPacketBuffer getPacketToSend(final int mouseButton) {
        final XUPacketBuffer pkt = new XUPacketBuffer();
        pkt.writeByte(mouseButton);
        return pkt;
    }
}
