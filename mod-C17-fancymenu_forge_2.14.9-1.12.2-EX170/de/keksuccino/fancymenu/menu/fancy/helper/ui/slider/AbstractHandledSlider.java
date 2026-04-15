// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.fancymenu.menu.fancy.helper.ui.slider;

import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.audio.SoundHandler;
import net.minecraft.util.math.MathHelper;
import de.keksuccino.konkrete.input.MouseInput;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.Minecraft;
import de.keksuccino.konkrete.gui.content.AdvancedButton;

public abstract class AbstractHandledSlider extends AdvancedButton
{
    protected double value;
    
    public AbstractHandledSlider(final int x, final int y, final int width, final int height, final String message, final double defaultValue) {
        super(x, y, width, height, message, press -> {});
        this.press = (press -> this.onPress());
        this.handleClick = true;
        this.value = defaultValue;
    }
    
    protected void renderDefaultBackground() {
        Minecraft.func_71410_x().func_110434_K().func_110577_a(AbstractHandledSlider.field_146122_a);
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        this.func_73729_b(this.field_146128_h, this.field_146129_i, 0, 46, this.field_146120_f / 2, this.field_146121_g);
        this.func_73729_b(this.field_146128_h + this.field_146120_f / 2, this.field_146129_i, 200 - this.field_146120_f / 2, 46, this.field_146120_f / 2, this.field_146121_g);
        this.func_73729_b(this.field_146128_h + (int)(this.value * (this.field_146120_f - 8)), this.field_146129_i, 0, 66, 4, 20);
        this.func_73729_b(this.field_146128_h + (int)(this.value * (this.field_146120_f - 8)) + 4, this.field_146129_i, 196, 66, 4, 20);
        if (this.func_146115_a() && MouseInput.isLeftMouseDown()) {
            this.changeSliderValue(MouseInput.getMouseX());
        }
    }
    
    protected void onPress() {
    }
    
    private void changeSliderValue(final double mouseX) {
        this.setValue((mouseX - (this.field_146128_h + 4)) / (this.field_146120_f - 8));
    }
    
    private void setValue(final double value) {
        final double d0 = this.value;
        this.value = MathHelper.func_151237_a(value, 0.0, 1.0);
        if (d0 != this.value) {
            this.applyValue();
        }
        this.updateMessage();
    }
    
    public void func_146113_a(final SoundHandler soundHandlerIn) {
    }
    
    protected abstract void updateMessage();
    
    protected abstract void applyValue();
}
