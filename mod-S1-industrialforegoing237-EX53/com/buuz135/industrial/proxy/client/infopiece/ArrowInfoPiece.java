// 
// Decompiled by Procyon v0.6.0
// 

package com.buuz135.industrial.proxy.client.infopiece;

import java.util.List;
import java.util.Collections;
import net.minecraft.util.text.TextComponentTranslation;
import com.buuz135.industrial.proxy.client.ClientProxy;
import net.ndrei.teslacorelib.inventory.BoundingRectangle;
import net.ndrei.teslacorelib.gui.BasicTeslaGuiContainer;
import net.ndrei.teslacorelib.gui.ButtonPiece;

public abstract class ArrowInfoPiece extends ButtonPiece
{
    private int textureX;
    private int textureY;
    private String display;
    
    public ArrowInfoPiece(final int left, final int top, final int textureX, final int textureY, final String display) {
        super(left, top, 15, 15);
        this.textureX = textureX;
        this.textureY = textureY;
        this.display = display;
    }
    
    protected void renderState(final BasicTeslaGuiContainer<?> basicTeslaGuiContainer, final boolean b, final BoundingRectangle boundingRectangle) {
    }
    
    public void drawBackgroundLayer(final BasicTeslaGuiContainer<?> container, final int guiX, final int guiY, final float partialTicks, final int mouseX, final int mouseY) {
        super.drawBackgroundLayer((BasicTeslaGuiContainer)container, guiX, guiY, partialTicks, mouseX, mouseY);
        container.field_146297_k.func_110434_K().func_110577_a(ClientProxy.GUI);
        container.drawTexturedRect(this.getLeft() - 1, this.getTop() - 1, this.textureX, this.textureY, 15, 15);
    }
    
    public void drawForegroundTopLayer(final BasicTeslaGuiContainer<?> container, final int guiX, final int guiY, final int mouseX, final int mouseY) {
        super.drawForegroundTopLayer((BasicTeslaGuiContainer)container, guiX, guiY, mouseX, mouseY);
        if (this.isInside((BasicTeslaGuiContainer)container, mouseX, mouseY)) {
            container.drawTooltip((List)Collections.singletonList(new TextComponentTranslation(this.display, new Object[0]).func_150254_d()), mouseX - guiX, mouseY - guiY);
        }
    }
}
