// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.gui.backend;

import java.util.List;
import com.rwtema.extrautils2.network.XUPacketBuffer;

public abstract class WidgetProgressArrowNetworkBase extends WidgetProgressArrowBase implements IWidgetServerNetwork
{
    public WidgetProgressArrowNetworkBase(final int x, final int y) {
        super(x, y);
    }
    
    public static byte getAdjustedWidth(final float t) {
        final int a = (t <= 0.0f) ? 0 : ((t >= 1.0f) ? 22 : (1 + Math.round(t * 21.0f)));
        return (byte)a;
    }
    
    @Override
    public void handleDescriptionPacket(final XUPacketBuffer packet) {
        this.curWidth = this.readProgressData(packet);
    }
    
    protected abstract byte readProgressData(final XUPacketBuffer p0);
    
    @Override
    public void addToDescription(final XUPacketBuffer packet) {
        this.writeProgressData(packet);
    }
    
    protected abstract void writeProgressData(final XUPacketBuffer p0);
    
    @Override
    public List<String> getToolTip() {
        if (this.curWidth == -1) {
            return this.getErrorMessage();
        }
        return null;
    }
}
