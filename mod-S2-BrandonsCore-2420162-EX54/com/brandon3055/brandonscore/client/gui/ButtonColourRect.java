// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.brandonscore.client.gui;

import net.minecraft.client.audio.SoundHandler;
import com.brandon3055.brandonscore.client.utils.GuiHelper;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiButton;

public class ButtonColourRect extends GuiButton
{
    private final int backColour;
    private final int borderColourInactive;
    private final int borderColourActive;
    
    public ButtonColourRect(final int buttonId, final String text, final int x, final int y, final int width, final int height, final int backColour, final int borderColourInactive, final int borderColourActive) {
        super(buttonId, x, y, width, height, text);
        this.backColour = backColour;
        this.borderColourInactive = borderColourInactive;
        this.borderColourActive = borderColourActive;
    }
    
    public void func_191745_a(final Minecraft mc, final int mouseX, final int mouseY, final float pt) {
        if (this.field_146125_m) {
            this.field_146123_n = (mouseX >= this.field_146128_h && mouseY >= this.field_146129_i && mouseX < this.field_146128_h + this.field_146120_f && mouseY < this.field_146129_i + this.field_146121_g);
            GlStateManager.func_179140_f();
            GlStateManager.func_179097_i();
            GlStateManager.func_179135_a(true, true, true, false);
            GuiHelper.drawColouredRect(this.field_146128_h + 1, this.field_146129_i + 1, this.field_146120_f - 2, this.field_146121_g - 2, this.backColour);
            final int border = this.field_146123_n ? this.borderColourActive : this.borderColourInactive;
            GuiHelper.drawColouredRect(this.field_146128_h, this.field_146129_i, this.field_146120_f, 1, border);
            GuiHelper.drawColouredRect(this.field_146128_h, this.field_146129_i + this.field_146121_g - 1, this.field_146120_f, 1, border);
            GuiHelper.drawColouredRect(this.field_146128_h, this.field_146129_i, 1, this.field_146121_g, border);
            GuiHelper.drawColouredRect(this.field_146128_h + this.field_146120_f - 1, this.field_146129_i, 1, this.field_146121_g, border);
            GuiHelper.drawCenteredString(mc.field_71466_p, this.field_146126_j, this.field_146128_h + this.field_146120_f / 2, this.field_146129_i + this.field_146121_g / 2 - mc.field_71466_p.field_78288_b / 2, 16777215, false);
            GlStateManager.func_179135_a(true, true, true, true);
            GlStateManager.func_179145_e();
            GlStateManager.func_179126_j();
        }
    }
    
    public void func_146113_a(final SoundHandler soundHandlerIn) {
        super.func_146113_a(soundHandlerIn);
    }
}
