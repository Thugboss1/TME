// 
// Decompiled by Procyon v0.6.0
// 

package net.optifine.shaders.gui;

import net.optifine.shaders.config.ShaderOption;

public class GuiSliderShaderOption extends GuiButtonShaderOption
{
    private float sliderValue;
    public boolean dragging;
    private ShaderOption shaderOption;
    
    public GuiSliderShaderOption(final int buttonId, final int x, final int y, final int w, final int h, final ShaderOption shaderOption, final String text) {
        super(buttonId, x, y, w, h, shaderOption, text);
        this.shaderOption = null;
        this.sliderValue = 1.0f;
        this.shaderOption = shaderOption;
        this.sliderValue = shaderOption.getIndexNormalized();
        this.j = GuiShaderOptions.getButtonText(shaderOption, this.f);
    }
    
    protected int a(final boolean mouseOver) {
        return 0;
    }
    
    protected void a(final bib mc, final int mouseX, final int mouseY) {
        if (this.m) {
            if (this.dragging && !blk.s()) {
                this.sliderValue = (mouseX - (this.h + 4)) / (float)(this.f - 8);
                this.sliderValue = rk.a(this.sliderValue, 0.0f, 1.0f);
                this.shaderOption.setIndexNormalized(this.sliderValue);
                this.sliderValue = this.shaderOption.getIndexNormalized();
                this.j = GuiShaderOptions.getButtonText(this.shaderOption, this.f);
            }
            mc.N().a(GuiSliderShaderOption.a);
            bus.c(1.0f, 1.0f, 1.0f, 1.0f);
            this.b(this.h + (int)(this.sliderValue * (this.f - 8)), this.i, 0, 66, 4, 20);
            this.b(this.h + (int)(this.sliderValue * (this.f - 8)) + 4, this.i, 196, 66, 4, 20);
        }
    }
    
    public boolean b(final bib mc, final int mouseX, final int mouseY) {
        if (super.b(mc, mouseX, mouseY)) {
            this.sliderValue = (mouseX - (this.h + 4)) / (float)(this.f - 8);
            this.sliderValue = rk.a(this.sliderValue, 0.0f, 1.0f);
            this.shaderOption.setIndexNormalized(this.sliderValue);
            this.j = GuiShaderOptions.getButtonText(this.shaderOption, this.f);
            return this.dragging = true;
        }
        return false;
    }
    
    public void a(final int mouseX, final int mouseY) {
        this.dragging = false;
    }
    
    @Override
    public void valueChanged() {
        this.sliderValue = this.shaderOption.getIndexNormalized();
    }
    
    @Override
    public boolean isSwitchable() {
        return false;
    }
}
