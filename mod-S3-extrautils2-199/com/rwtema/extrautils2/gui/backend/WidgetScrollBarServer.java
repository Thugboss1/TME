// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.gui.backend;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.util.math.MathHelper;
import com.rwtema.extrautils2.network.XUPacketBuffer;

public abstract class WidgetScrollBarServer extends WidgetScrollBar implements IWidgetServerNetwork, IWidgetClientNetwork
{
    int updateLevel;
    private int minValue;
    private int maxValue;
    
    public WidgetScrollBarServer(final int x, final int y, final int h, final int minValue, final int maxValue) {
        super(x, y, h, minValue, maxValue);
        this.minValue = minValue;
        this.maxValue = maxValue;
    }
    
    @Override
    protected void onChange() {
        ++this.updateLevel;
        final XUPacketBuffer packetBuffer = new XUPacketBuffer();
        packetBuffer.writeInt(this.scrollValue);
        this.container.sendInputPacket(this, packetBuffer);
    }
    
    public abstract int getValueServer();
    
    public abstract void setValueServer(final int p0);
    
    @Override
    public void receiveClientPacket(final XUPacketBuffer buffer) {
        final int newLevel = MathHelper.func_76125_a(buffer.readInt(), this.minValue, this.maxValue);
        if (newLevel != this.getValueServer()) {
            ++this.updateLevel;
            this.setValueServer(newLevel);
        }
    }
    
    @Override
    public void addToDescription(final XUPacketBuffer packet) {
        packet.writeInt(this.getValueServer());
        packet.writeInt(this.updateLevel);
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void handleDescriptionPacket(final XUPacketBuffer packet) {
        final int newLevel = packet.readInt();
        final int newUpdateLevel = packet.readInt();
        if (newUpdateLevel >= this.updateLevel) {
            this.setValue(newLevel);
        }
    }
}
