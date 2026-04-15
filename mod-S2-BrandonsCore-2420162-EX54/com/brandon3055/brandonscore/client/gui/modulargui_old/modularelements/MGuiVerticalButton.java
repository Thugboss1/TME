// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.brandonscore.client.gui.modulargui_old.modularelements;

import net.minecraft.client.gui.FontRenderer;
import com.brandon3055.brandonscore.client.gui.modulargui_old.lib.EnumAlignment;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.Minecraft;
import com.brandon3055.brandonscore.client.gui.modulargui_old.IModularGui;

public class MGuiVerticalButton extends MGuiButtonSolid
{
    public boolean rotateBottomToTop;
    
    public MGuiVerticalButton(final IModularGui modularGui) {
        super(modularGui);
        this.rotateBottomToTop = true;
    }
    
    public MGuiVerticalButton(final IModularGui gui, final int buttonId, final int xPos, final int yPos, final int xSize, final int ySize, final String buttonText) {
        super(gui, buttonId, xPos, yPos, xSize, ySize, buttonText);
        this.rotateBottomToTop = true;
    }
    
    public MGuiVerticalButton(final IModularGui gui, final String buttonName, final int xPos, final int yPos, final int xSize, final int ySize, final String buttonText) {
        super(gui, buttonName, xPos, yPos, xSize, ySize, buttonText);
        this.rotateBottomToTop = true;
    }
    
    public MGuiVerticalButton(final IModularGui gui, final int xPos, final int yPos, final int xSize, final int ySize, final String buttonText) {
        super(gui, xPos, yPos, xSize, ySize, buttonText);
        this.rotateBottomToTop = true;
    }
    
    @Override
    public void renderBackgroundLayer(final Minecraft mc, final int mouseX, final int mouseY, final float partialTicks) {
        final FontRenderer fontrenderer = mc.field_71466_p;
        final boolean hovered = this.isMouseOver(mouseX, mouseY);
        this.drawBorderedRect(this.xPos, this.yPos, this.xSize, this.ySize, 1.0, this.getFillColour(hovered, this.disabled), this.getBorderColour(hovered, this.disabled));
        GlStateManager.func_179094_E();
        GlStateManager.func_179109_b((float)(this.xPos + this.xSize / 2), (float)(this.yPos + this.ySize / 2 - mc.field_71466_p.field_78288_b / 2), 0.0f);
        GlStateManager.func_179114_b(this.rotateBottomToTop ? -90.0f : 90.0f, 0.0f, 0.0f, 1.0f);
        GlStateManager.func_179109_b((float)(-(this.xPos + this.xSize / 2)), (float)(-(this.yPos + this.ySize / 2 - mc.field_71466_p.field_78288_b / 2)), 0.0f);
        final int translation = mc.field_71466_p.field_78288_b / 2;
        GlStateManager.func_179109_b(this.rotateBottomToTop ? ((float)(-translation)) : ((float)translation), (float)(-translation), 0.0f);
        final int l = this.getTextColour(hovered, this.disabled);
        if (this.alignment == EnumAlignment.CENTER) {
            this.drawCenteredString(mc.field_71466_p, this.displayString, (float)(this.xPos + this.xSize / 2), (float)(this.yPos + this.ySize / 2 - mc.field_71466_p.field_78288_b / 2), l, this.dropShadow);
        }
        else {
            final int buffer = 1 + (this.xSize - fontrenderer.field_78288_b) / 2;
            if (this.alignment == EnumAlignment.LEFT) {
                this.drawString(mc.field_71466_p, this.displayString, (float)(this.xPos + this.xSize / 2 - this.ySize / 2 + buffer), (float)(this.yPos + this.ySize / 2 - mc.field_71466_p.field_78288_b / 2), l, this.dropShadow);
            }
            else {
                this.drawString(mc.field_71466_p, this.displayString, (float)(this.xPos + this.xSize / 2 + this.ySize / 2 - fontrenderer.func_78256_a(this.displayString) - buffer), (float)(this.yPos + this.ySize / 2 - mc.field_71466_p.field_78288_b / 2), l, this.dropShadow);
            }
        }
        GlStateManager.func_179121_F();
    }
}
