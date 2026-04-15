// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.gui.backend;

import com.rwtema.extrautils2.network.XUPacketBuffer;
import javax.annotation.Nonnull;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.gui.GuiButton;

public abstract class WidgetButton extends WidgetBase implements IWidgetClientNetwork
{
    public String text;
    @SideOnly(Side.CLIENT)
    GuiButton button;
    private DynamicContainer container;
    
    public WidgetButton(final int x, final int y, final int w, final int h, final String text) {
        super(x, y, w, h);
        this.text = text;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void addToGui(final DynamicGui gui) {
        super.addToGui(gui);
        final DynamicWindow window = gui.container.getWindowOwner().get(this);
        final int x = this.x + gui.field_147003_i + ((window != null) ? window.x : 0);
        final int y = this.y + gui.field_147009_r + ((window != null) ? window.y : 0);
        gui.addButton(this, this.button = this.createButton(x, y, gui.nextButtonID()));
    }
    
    @Nonnull
    @SideOnly(Side.CLIENT)
    public GuiButton createButton(final int x, final int y, final int id) {
        return new GuiButton(id, x, y, this.w, this.h, this.text);
    }
    
    @SideOnly(Side.CLIENT)
    public void onClientClick() {
        this.sendClickToServer();
    }
    
    public void onClickServer(final XUPacketBuffer buffer) {
    }
    
    @Override
    public void receiveClientPacket(final XUPacketBuffer buffer) {
        this.onClickServer(buffer);
    }
    
    @Override
    public void addToContainer(final DynamicContainer container) {
        this.container = container;
    }
    
    @SideOnly(Side.CLIENT)
    public void sendClickToServer() {
        this.sendClickToServer(null);
    }
    
    @SideOnly(Side.CLIENT)
    public void sendClickToServer(final XUPacketBuffer buffer) {
        this.container.sendInputPacket(this, buffer);
    }
}
