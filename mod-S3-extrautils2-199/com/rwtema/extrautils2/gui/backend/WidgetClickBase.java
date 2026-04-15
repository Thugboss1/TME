// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.gui.backend;

import javax.annotation.Nullable;
import com.rwtema.extrautils2.network.XUPacketBuffer;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

public abstract class WidgetClickBase extends WidgetBase implements IWidgetMouseInput, IWidgetClientNetwork
{
    @SideOnly(Side.CLIENT)
    protected boolean mouseOver;
    @SideOnly(Side.CLIENT)
    protected boolean hover;
    
    public WidgetClickBase(final int x, final int y, final int w, final int h) {
        super(x, y, w, h);
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void mouseClicked(final int mouseX, final int mouseY, final int mouseButton, final boolean mouseOver) {
        if (mouseOver) {
            this.mouseOver = true;
        }
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void mouseReleased(final int mouseX, final int mouseY, final int mouseButton, final boolean mouseOver) {
        if (this.mouseOver) {
            if (mouseOver) {
                this.sendClick(mouseButton);
            }
            this.mouseOver = false;
        }
    }
    
    @SideOnly(Side.CLIENT)
    public void sendClick(final int mouseButton) {
        final XUPacketBuffer pkt = this.getPacketToSend(mouseButton);
        if (pkt == null) {
            return;
        }
        this.container.sendInputPacket(this, pkt);
    }
    
    @SideOnly(Side.CLIENT)
    @Nullable
    public abstract XUPacketBuffer getPacketToSend(final int p0);
    
    @SideOnly(Side.CLIENT)
    @Override
    public void mouseTick(final int mouseX, final int mouseY, final boolean mouseOver) {
        this.hover = mouseOver;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void mouseClickMove(final int mouseX, final int mouseY, final int mouseButton, final long timeSinceLastMove, final boolean mouseOver) {
    }
    
    @Override
    public void mouseWheelScroll(final int delta, final boolean mouseOver) {
    }
    
    @Override
    public boolean usesMouseWheel() {
        return false;
    }
}
