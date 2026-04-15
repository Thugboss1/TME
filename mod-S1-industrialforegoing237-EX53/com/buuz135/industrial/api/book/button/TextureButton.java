// 
// Decompiled by Procyon v0.6.0
// 

package com.buuz135.industrial.api.book.button;

import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.Minecraft;
import net.minecraft.util.ResourceLocation;
import net.minecraft.client.gui.GuiButton;

public class TextureButton extends GuiButton
{
    private ResourceLocation gui;
    private int textureX;
    private int textureY;
    
    public TextureButton(final int buttonId, final int x, final int y, final ResourceLocation resourceLocation, final int textureX, final int textureY, final String buttonText) {
        super(buttonId, x, y, buttonText);
        this.gui = resourceLocation;
        this.textureX = textureX;
        this.textureY = textureY;
    }
    
    public TextureButton(final int buttonId, final int x, final int y, final int widthIn, final int heightIn, final ResourceLocation resourceLocation, final int textureX, final int textureY, final String buttonText) {
        super(buttonId, x, y, widthIn, heightIn, buttonText);
        this.gui = resourceLocation;
        this.textureX = textureX;
        this.textureY = textureY;
    }
    
    public void func_191745_a(final Minecraft mc, final int mouseX, final int mouseY, final float partialTicks) {
        if (this.field_146125_m) {
            mc.func_110434_K().func_110577_a(this.gui);
            GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
            GlStateManager.func_179147_l();
            GlStateManager.func_179120_a(770, 771, 1, 0);
            GlStateManager.func_179112_b(770, 771);
            this.field_146123_n = (mouseX >= this.field_146128_h && mouseX <= this.field_146128_h + this.field_146120_f && mouseY >= this.field_146129_i && mouseY <= this.field_146129_i + this.field_146121_g);
            this.func_73729_b(this.field_146128_h, this.field_146129_i, this.textureX + 23 * (this.field_146123_n ? 1 : 0), this.textureY, this.field_146120_f, this.field_146121_g);
        }
    }
}
