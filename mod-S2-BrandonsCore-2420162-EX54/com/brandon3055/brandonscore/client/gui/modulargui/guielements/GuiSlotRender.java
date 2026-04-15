// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.brandonscore.client.gui.modulargui.guielements;

import net.minecraft.client.renderer.GlStateManager;
import com.brandon3055.brandonscore.client.BCTextures;
import net.minecraft.client.Minecraft;
import com.brandon3055.brandonscore.client.gui.modulargui.MGuiElementBase;

public class GuiSlotRender extends MGuiElementBase<GuiSlotRender>
{
    public GuiSlotRender() {
        this.setSize(18, 18);
    }
    
    public GuiSlotRender(final int xPos, final int yPos) {
        super(xPos, yPos);
        this.setSize(18, 18);
    }
    
    public GuiSlotRender(final int xPos, final int yPos, final int xSize, final int ySize) {
        super(xPos, yPos, xSize, ySize);
    }
    
    @Override
    public void renderElement(final Minecraft minecraft, final int mouseX, final int mouseY, final float partialTicks) {
        this.bindTexture(BCTextures.MODULAR_GUI);
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        this.drawScaledCustomSizeModalRect(this.getInsetRect().x, this.getInsetRect().y, 0.0, 0.0, 18.0, 18.0, this.getInsetRect().width, this.getInsetRect().height, 255.0, 255.0);
        super.renderElement(minecraft, mouseX, mouseY, partialTicks);
    }
}
