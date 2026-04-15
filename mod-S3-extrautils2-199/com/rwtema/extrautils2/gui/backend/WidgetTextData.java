// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.gui.backend;

import net.minecraft.client.renderer.texture.TextureManager;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import com.rwtema.extrautils2.network.XUPacketBuffer;

public abstract class WidgetTextData extends WidgetText implements IWidgetServerNetwork
{
    public WidgetTextData(final int x, final int y, final int w, final int h, final int align, final int color) {
        super(x, y, w, h, align, color, null);
    }
    
    public WidgetTextData(final int x, final int y, final int w) {
        super(x, y, null, w);
    }
    
    public WidgetTextData(final int x, final int y, final int w, final int h) {
        super(x, y, w, h, 1, 4210752, null);
    }
    
    @Override
    public abstract void addToDescription(final XUPacketBuffer p0);
    
    @SideOnly(Side.CLIENT)
    @Override
    public void handleDescriptionPacket(final XUPacketBuffer packet) {
        this.msg = this.constructText(packet);
    }
    
    @SideOnly(Side.CLIENT)
    protected abstract String constructText(final XUPacketBuffer p0);
    
    @SideOnly(Side.CLIENT)
    @Override
    public void renderBackground(final TextureManager manager, final DynamicGui gui, final int guiLeft, final int guiTop) {
        if (this.msg == null) {
            return;
        }
        final int x = this.getX() + (1 - this.align) * (this.getW() - gui.getFontRenderer().func_78256_a(this.getMsgClient())) / 2;
        gui.getFontRenderer().func_78279_b(this.msg, guiLeft + x, guiTop + this.getY(), this.getW(), 4210752);
        manager.func_110577_a(gui.getWidgetTexture());
    }
}
