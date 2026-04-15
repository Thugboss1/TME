// 
// Decompiled by Procyon v0.6.0
// 

package xaero.common.gui;

import java.io.IOException;
import net.minecraft.util.math.MathHelper;
import org.lwjgl.input.Mouse;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.Minecraft;
import xaero.common.IXaeroMinimap;
import xaero.common.settings.ModOptions;
import net.minecraft.client.gui.GuiButton;

public class MyOptionSlider extends GuiButton
{
    private double sliderValue;
    private boolean dragging;
    private ModOptions options;
    private IXaeroMinimap modMain;
    private int scaledScreenWidth;
    
    public MyOptionSlider(final IXaeroMinimap modMain, final int p_i45016_1_, final int p_i45016_2_, final int p_i45016_3_, final ModOptions p_i45016_4_, final int scaledScreenWidth) {
        this(modMain, p_i45016_1_, p_i45016_2_, p_i45016_3_, 150, 20, p_i45016_4_, scaledScreenWidth);
    }
    
    public MyOptionSlider(final IXaeroMinimap modMain, final int p_i45016_1_, final int p_i45016_2_, final int p_i45016_3_, final int w, final int h, final ModOptions p_i45016_4_, final int scaledScreenWidth) {
        this(modMain, p_i45016_1_, p_i45016_2_, p_i45016_3_, w, h, p_i45016_4_, 0.0f, 1.0f, scaledScreenWidth);
    }
    
    public MyOptionSlider(final IXaeroMinimap modMain, final int p_i45017_1_, final int p_i45017_2_, final int p_i45017_3_, final int w, final int h, final ModOptions p_i45017_4_, final float p_i45017_5_, final float p_i45017_6_, final int scaledScreenWidth) {
        super(p_i45017_1_, p_i45017_2_, p_i45017_3_, w, h, "");
        this.modMain = modMain;
        this.sliderValue = 1.0;
        this.options = p_i45017_4_;
        this.sliderValue = p_i45017_4_.normalizeValue(modMain.getSettings().getOptionFloatValue(p_i45017_4_));
        this.field_146126_j = modMain.getSettings().getKeyBinding(p_i45017_4_);
        this.scaledScreenWidth = scaledScreenWidth;
    }
    
    protected int func_146114_a(final boolean mouseOver) {
        return 0;
    }
    
    protected void func_146119_b(final Minecraft mc, final int mouseX, final int mouseY) {
        if (this.field_146125_m) {
            if (this.dragging) {
                this.updateValue(mc);
            }
            mc.func_110434_K().func_110577_a(MyOptionSlider.field_146122_a);
            GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
            this.func_73729_b(this.field_146128_h + (int)(this.sliderValue * (float)(this.field_146120_f - 8)), this.field_146129_i, 0, 66, 4, 20);
            this.func_73729_b(this.field_146128_h + (int)(this.sliderValue * (float)(this.field_146120_f - 8)) + 4, this.field_146129_i, 196, 66, 4, 20);
        }
    }
    
    public boolean func_146116_c(final Minecraft mc, final int mouseX, final int mouseY) {
        if (super.func_146116_c(mc, mouseX, mouseY)) {
            this.updateValue(mc);
            return this.dragging = true;
        }
        return false;
    }
    
    private void updateValue(final Minecraft mc) {
        final double mouseX = Mouse.getX() / (double)mc.field_71443_c * this.scaledScreenWidth;
        this.sliderValue = (mouseX - (this.field_146128_h + 4)) / (this.field_146120_f - 8);
        this.sliderValue = MathHelper.func_151237_a(this.sliderValue, 0.0, 1.0);
        final double f = this.options.denormalizeValue(this.sliderValue);
        try {
            this.modMain.getSettings().setOptionFloatValue(this.options, f);
        }
        catch (final IOException e) {
            e.printStackTrace();
        }
        this.sliderValue = this.options.normalizeValue(f);
        this.field_146126_j = this.modMain.getSettings().getKeyBinding(this.options);
    }
    
    public void func_146118_a(final int mouseX, final int mouseY) {
        this.dragging = false;
    }
}
