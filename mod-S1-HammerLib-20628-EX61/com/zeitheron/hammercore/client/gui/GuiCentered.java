// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.client.gui;

import net.minecraft.client.gui.GuiScreen;

public abstract class GuiCentered extends GuiScreen
{
    protected double xSize;
    protected double ySize;
    protected double guiLeft;
    protected double guiTop;
    
    public void func_73866_w_() {
        super.func_73866_w_();
        this.guiLeft = (this.field_146294_l - this.xSize) / 2.0;
        this.guiTop = (this.field_146295_m - this.ySize) / 2.0;
    }
    
    public void func_73863_a(final int mouseX, final int mouseY, final float partialTicks) {
        this.drawGuiContainerBackgroundLayer(partialTicks, mouseX, mouseY);
        super.func_73863_a(mouseX, mouseY, partialTicks);
    }
    
    public boolean func_73868_f() {
        return false;
    }
    
    protected abstract void drawGuiContainerBackgroundLayer(final float p0, final int p1, final int p2);
}
