// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.gui.backend;

import com.google.common.collect.ImmutableList;
import com.rwtema.extrautils2.utils.Lang;
import com.rwtema.extrautils2.utils.helpers.StringHelper;
import java.util.List;
import com.rwtema.extrautils2.network.XUPacketBuffer;
import net.minecraft.client.renderer.texture.TextureManager;

public abstract class WidgetEnergy extends WidgetBase implements IWidgetServerNetwork
{
    public int level;
    public int currentEnergy;
    public int totalEnergy;
    
    public WidgetEnergy(final int x, final int y) {
        super(x, y, 18, 54);
        this.totalEnergy = -1;
    }
    
    @Override
    public void renderForeground(final TextureManager manager, final DynamicGui gui, final int guiLeft, final int guiTop) {
        final int y2 = 54 - this.level;
        gui.func_73729_b(guiLeft + this.getX(), guiTop + this.getY(), 160, 0, 18, y2);
        gui.func_73729_b(guiLeft + this.getX(), guiTop + this.getY() + y2, 178, y2, 18, this.level);
    }
    
    public abstract int getCurrentEnergy();
    
    public abstract int getTotalEnergy();
    
    @Override
    public void addToDescription(final XUPacketBuffer packet) {
        packet.writeInt(this.getCurrentEnergy());
        packet.writeInt(this.getTotalEnergy());
    }
    
    @Override
    public void handleDescriptionPacket(final XUPacketBuffer packet) {
        this.currentEnergy = packet.readInt();
        this.totalEnergy = packet.readInt();
        if (this.currentEnergy < 0) {
            this.currentEnergy = 0;
        }
        if (this.currentEnergy > this.totalEnergy) {
            this.currentEnergy = this.totalEnergy;
        }
        if (this.totalEnergy < 0) {
            this.totalEnergy = 0;
        }
        if (this.totalEnergy == 0) {
            this.level = 1;
        }
        else {
            this.level = 1 + Math.round(this.currentEnergy * 52.0f / this.totalEnergy);
        }
    }
    
    @Override
    public List<String> getToolTip() {
        if (this.totalEnergy == -1) {
            return null;
        }
        return (List<String>)ImmutableList.of((Object)Lang.translateArgs("%s / %s RF", StringHelper.format(this.currentEnergy), StringHelper.format(this.totalEnergy)));
    }
}
