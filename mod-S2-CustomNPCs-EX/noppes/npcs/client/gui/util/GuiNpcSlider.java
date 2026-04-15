// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.client.gui.util;

import net.minecraft.client.renderer.GlStateManager;
import org.lwjgl.input.Mouse;
import net.minecraft.client.Minecraft;
import noppes.npcs.NoppesStringUtils;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.gui.GuiButton;

public class GuiNpcSlider extends GuiButton
{
    private ISliderListener listener;
    public int field_146127_k;
    public float sliderValue;
    public boolean dragging;
    
    public GuiNpcSlider(final GuiScreen parent, final int id, final int xPos, final int yPos, final String displayString, final float sliderValue) {
        super(id, xPos, yPos, 150, 20, NoppesStringUtils.translate(displayString));
        this.sliderValue = 1.0f;
        this.field_146127_k = id;
        this.sliderValue = sliderValue;
        if (parent instanceof ISliderListener) {
            this.listener = (ISliderListener)parent;
        }
    }
    
    public GuiNpcSlider(final GuiScreen parent, final int id, final int xPos, final int yPos, final float sliderValue) {
        this(parent, id, xPos, yPos, "", sliderValue);
        if (this.listener != null) {
            this.listener.mouseDragged(this);
        }
    }
    
    public GuiNpcSlider(final GuiScreen parent, final int id, final int xPos, final int yPos, final int width, final int height, final float sliderValue) {
        this(parent, id, xPos, yPos, "", sliderValue);
        this.field_146120_f = width;
        this.field_146121_g = height;
        if (this.listener != null) {
            this.listener.mouseDragged(this);
        }
    }
    
    public void func_146119_b(final Minecraft mc, final int par2, final int par3) {
        if (!this.field_146125_m) {
            return;
        }
        mc.func_110434_K().func_110577_a(GuiNpcSlider.field_146122_a);
        if (this.dragging) {
            this.sliderValue = (par2 - (this.field_146128_h + 4)) / (float)(this.field_146120_f - 8);
            if (this.sliderValue < 0.0f) {
                this.sliderValue = 0.0f;
            }
            if (this.sliderValue > 1.0f) {
                this.sliderValue = 1.0f;
            }
            if (this.listener != null) {
                this.listener.mouseDragged(this);
            }
            if (!Mouse.isButtonDown(0)) {
                this.func_146118_a(0, 0);
            }
        }
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        this.func_73729_b(this.field_146128_h + (int)(this.sliderValue * (this.field_146120_f - 8)), this.field_146129_i, 0, 66, 4, 20);
        this.func_73729_b(this.field_146128_h + (int)(this.sliderValue * (this.field_146120_f - 8)) + 4, this.field_146129_i, 196, 66, 4, 20);
    }
    
    public String getDisplayString() {
        return this.field_146126_j;
    }
    
    public void setString(final String str) {
        this.field_146126_j = NoppesStringUtils.translate(str);
    }
    
    public boolean func_146116_c(final Minecraft par1Minecraft, final int par2, final int par3) {
        if (this.field_146124_l && this.field_146125_m && par2 >= this.field_146128_h && par3 >= this.field_146129_i && par2 < this.field_146128_h + this.field_146120_f && par3 < this.field_146129_i + this.field_146121_g) {
            this.sliderValue = (par2 - (this.field_146128_h + 4)) / (float)(this.field_146120_f - 8);
            if (this.sliderValue < 0.0f) {
                this.sliderValue = 0.0f;
            }
            if (this.sliderValue > 1.0f) {
                this.sliderValue = 1.0f;
            }
            if (this.listener != null) {
                this.listener.mousePressed(this);
            }
            return this.dragging = true;
        }
        return false;
    }
    
    public void func_146118_a(final int par1, final int par2) {
        this.dragging = false;
        if (this.listener != null) {
            this.listener.mouseReleased(this);
        }
    }
    
    public int func_146114_a(final boolean par1) {
        return 0;
    }
}
