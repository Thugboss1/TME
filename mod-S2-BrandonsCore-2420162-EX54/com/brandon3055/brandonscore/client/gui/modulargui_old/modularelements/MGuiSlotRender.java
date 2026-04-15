// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.brandonscore.client.gui.modulargui_old.modularelements;

import net.minecraft.client.renderer.GlStateManager;
import com.brandon3055.brandonscore.client.BCTextures;
import net.minecraft.client.Minecraft;
import com.brandon3055.brandonscore.client.gui.modulargui_old.IModularGui;
import com.brandon3055.brandonscore.client.gui.modulargui_old.MGuiElementBase;

public class MGuiSlotRender extends MGuiElementBase
{
    public int xOffset;
    public int yOffset;
    
    public MGuiSlotRender(final IModularGui modularGui) {
        super(modularGui);
        this.xOffset = 0;
        this.yOffset = 0;
        final int n = 18;
        this.ySize = n;
        this.xSize = n;
    }
    
    public MGuiSlotRender(final IModularGui modularGui, final int xPos, final int yPos) {
        super(modularGui, xPos, yPos);
        this.xOffset = 0;
        this.yOffset = 0;
        final int n = 18;
        this.ySize = n;
        this.xSize = n;
    }
    
    public MGuiSlotRender(final IModularGui modularGui, final int xPos, final int yPos, final int xSize, final int ySize) {
        super(modularGui, xPos, yPos, xSize, ySize);
        this.xOffset = 0;
        this.yOffset = 0;
    }
    
    @Override
    public void renderBackgroundLayer(final Minecraft minecraft, final int mouseX, final int mouseY, final float partialTicks) {
        this.bindTexture(BCTextures.MODULAR_GUI);
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        this.drawScaledCustomSizeModalRect(this.xPos + this.xOffset, this.yPos + this.yOffset, 0.0, 0.0, 18.0, 18.0, this.xSize, this.ySize, 255.0, 255.0);
        super.renderBackgroundLayer(minecraft, mouseX, mouseY, partialTicks);
    }
}
