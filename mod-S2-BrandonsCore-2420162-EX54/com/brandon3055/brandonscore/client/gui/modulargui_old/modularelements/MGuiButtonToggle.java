// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.brandonscore.client.gui.modulargui_old.modularelements;

import java.io.IOException;
import com.brandon3055.brandonscore.client.gui.modulargui_old.MGuiElementBase;
import net.minecraft.client.audio.ISound;
import net.minecraft.client.audio.PositionedSoundRecord;
import net.minecraft.init.SoundEvents;
import net.minecraft.client.gui.FontRenderer;
import com.brandon3055.brandonscore.client.gui.modulargui_old.lib.EnumAlignment;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.Minecraft;
import com.brandon3055.brandonscore.client.gui.modulargui_old.IModularGui;

public class MGuiButtonToggle extends MGuiButton
{
    public boolean isPressed;
    
    public MGuiButtonToggle(final IModularGui modularGui) {
        super(modularGui);
    }
    
    public MGuiButtonToggle(final IModularGui gui, final int buttonId, final int xPos, final int yPos, final int xSize, final int ySize, final String buttonText) {
        super(gui, buttonId, xPos, yPos, xSize, ySize, buttonText);
    }
    
    public MGuiButtonToggle(final IModularGui gui, final String buttonName, final int xPos, final int yPos, final int xSize, final int ySize, final String buttonText) {
        super(gui, buttonName, xPos, yPos, xSize, ySize, buttonText);
    }
    
    public MGuiButtonToggle(final IModularGui gui, final int xPos, final int yPos, final int xSize, final int ySize, final String buttonText) {
        super(gui, xPos, yPos, xSize, ySize, buttonText);
    }
    
    @Override
    public void renderBackgroundLayer(final Minecraft mc, final int mouseX, final int mouseY, final float partialTicks) {
        final String displayString = this.getDisplayString();
        final FontRenderer fontrenderer = mc.field_71466_p;
        mc.func_110434_K().func_110577_a(MGuiButtonToggle.BUTTON_TEXTURES);
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        final boolean hovered = this.isMouseOver(mouseX, mouseY);
        final int k = this.getRenderState(this.isPressed());
        GlStateManager.func_179147_l();
        GlStateManager.func_187428_a(GlStateManager.SourceFactor.SRC_ALPHA, GlStateManager.DestFactor.ONE_MINUS_SRC_ALPHA, GlStateManager.SourceFactor.ONE, GlStateManager.DestFactor.ZERO);
        GlStateManager.func_187401_a(GlStateManager.SourceFactor.SRC_ALPHA, GlStateManager.DestFactor.ONE_MINUS_SRC_ALPHA);
        this.drawTexturedModalRect(this.xPos, this.yPos, 0, 46 + k * 20, this.xSize % 2 + this.xSize / 2, this.ySize);
        this.drawTexturedModalRect(this.xSize % 2 + this.xPos + this.xSize / 2, this.yPos, 200 - this.xSize / 2, 46 + k * 20, this.xSize / 2, this.ySize);
        if (this.ySize < 20) {
            this.drawTexturedModalRect(this.xPos, this.yPos + 3, 0, 46 + k * 20 + 20 - this.ySize + 3, this.xSize % 2 + this.xSize / 2, this.ySize - 3);
            this.drawTexturedModalRect(this.xSize % 2 + this.xPos + this.xSize / 2, this.yPos + 3, 200 - this.xSize / 2, 46 + k * 20 + 20 - this.ySize + 3, this.xSize / 2, this.ySize - 3);
        }
        final int l = this.getTextColour(hovered, this.disabled);
        if (this.alignment == EnumAlignment.CENTER) {
            this.drawCenteredString(fontrenderer, displayString, (float)(this.xPos + this.xSize / 2), (float)(this.yPos + (this.ySize - 8) / 2), l, this.dropShadow);
        }
        else {
            final int buffer = 1 + (this.ySize - fontrenderer.field_78288_b) / 2;
            if (this.alignment == EnumAlignment.LEFT) {
                this.drawString(fontrenderer, displayString, (float)(this.xPos + buffer), (float)(this.yPos + (this.ySize - 8) / 2), l, this.dropShadow);
            }
            else {
                this.drawString(fontrenderer, displayString, (float)(this.xPos + this.xSize - buffer - fontrenderer.func_78256_a(displayString)), (float)(this.yPos + (this.ySize - 8) / 2), l, this.dropShadow);
            }
        }
    }
    
    public MGuiButtonToggle setPressed(final boolean pressed) {
        this.isPressed = pressed;
        return this;
    }
    
    public boolean isPressed() {
        return this.isPressed;
    }
    
    @Override
    public boolean mouseClicked(final int mouseX, final int mouseY, final int mouseButton) throws IOException {
        if (this.isMouseOver(mouseX, mouseY) && !this.disabled) {
            this.isPressed = !this.isPressed();
            this.modularGui.getMinecraft().func_147118_V().func_147682_a((ISound)PositionedSoundRecord.func_184371_a(SoundEvents.field_187909_gi, this.isPressed ? 1.0f : 0.9f));
            if (this.listener != null) {
                this.listener.onMGuiEvent("BUTTON_PRESS", this);
            }
            return true;
        }
        return false;
    }
}
