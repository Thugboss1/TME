// 
// Decompiled by Procyon v0.6.0
// 

package com.zuxelus.zlib.gui.controls;

import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.Minecraft;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.gui.GuiButton;

@SideOnly(Side.CLIENT)
public class GuiButtonGeneral extends GuiButton
{
    private ResourceLocation texture;
    public int textureLeft;
    protected int textureTop;
    public int textureTopOff;
    public int scale;
    public String tooltip;
    private boolean hasGradient;
    
    public GuiButtonGeneral(final int id, final int left, final int top, final int width, final int height, final ResourceLocation texture, final int textureLeft, final int textureTop) {
        this(id, left, top, width, height, "", texture, textureLeft, textureTop, 0, "");
    }
    
    public GuiButtonGeneral(final int id, final int left, final int top, final int width, final int height, final ResourceLocation texture, final int textureLeft, final int textureTop, final int textureTopOff) {
        this(id, left, top, width, height, "", texture, textureLeft, textureTop, textureTopOff, "");
    }
    
    public GuiButtonGeneral(final int id, final int left, final int top, final int width, final int height, final String text) {
        this(id, left, top, width, height, text, null, 0, 0, 0, "");
    }
    
    public GuiButtonGeneral(final int id, final int left, final int top, final int width, final int height, final String text, final ResourceLocation texture, final int textureLeft, final int textureTop, final int textureTopOff, final String tooltip) {
        super(id, left, top, width, height, text);
        this.texture = texture;
        this.textureLeft = textureLeft;
        this.textureTop = textureTop;
        this.textureTopOff = textureTopOff;
        this.tooltip = tooltip;
        this.scale = 1;
    }
    
    public void func_191745_a(final Minecraft mc, final int mouseX, final int mouseY, final float partialTicks) {
        if (!this.field_146125_m) {
            return;
        }
        if (this.texture != null) {
            mc.func_110434_K().func_110577_a(this.texture);
        }
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        this.field_146123_n = (mouseX >= this.field_146128_h && mouseY >= this.field_146129_i && mouseX < this.field_146128_h + this.field_146120_f && mouseY < this.field_146129_i + this.field_146121_g);
        if (this.field_146123_n && this.hasGradient) {
            this.func_73733_a(this.field_146128_h, this.field_146129_i, this.field_146128_h + this.field_146120_f, this.field_146129_i + this.field_146121_g, -2130706433, -2130706433);
        }
        if (this.texture != null) {
            func_146110_a(this.field_146128_h, this.field_146129_i, (float)(this.textureLeft / this.scale), this.field_146123_n ? ((float)((this.textureTop + this.textureTopOff) / this.scale)) : ((float)(this.textureTop / this.scale)), this.field_146120_f, this.field_146121_g, (float)(256 / this.scale), (float)(256 / this.scale));
        }
        this.func_146119_b(mc, mouseX, mouseY);
        if (!this.field_146126_j.equals("")) {
            mc.field_71466_p.func_78276_b(this.field_146126_j, this.field_146128_h + (this.field_146120_f - mc.field_71466_p.func_78256_a(this.field_146126_j)) / 2, this.field_146129_i - 3 + this.field_146121_g / 2, 4210752);
        }
    }
    
    public GuiButtonGeneral setGradient() {
        this.hasGradient = true;
        return this;
    }
    
    public GuiButtonGeneral setScale(final int scale) {
        this.scale = scale;
        return this;
    }
    
    public void setTextureTop(final int y) {
        this.textureTop = y;
    }
    
    public String getActiveTooltip(final int mouseX, final int mouseY) {
        if (mouseX < this.field_146128_h || mouseX >= this.field_146128_h + this.field_146120_f || mouseY < this.field_146129_i || mouseY >= this.field_146129_i + this.field_146121_g) {
            return null;
        }
        return this.tooltip;
    }
}
