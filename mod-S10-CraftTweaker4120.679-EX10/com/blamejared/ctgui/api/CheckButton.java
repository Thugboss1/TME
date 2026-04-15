// 
// Decompiled by Procyon v0.6.0
// 

package com.blamejared.ctgui.api;

import java.util.Iterator;
import java.awt.Color;
import net.minecraftforge.fml.client.config.GuiUtils;
import org.lwjgl.opengl.GL11;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.Minecraft;
import java.util.ArrayList;
import net.minecraft.client.gui.GuiButton;
import java.util.List;
import net.minecraftforge.fml.client.config.GuiCheckBox;

public class CheckButton extends GuiCheckBox
{
    protected GuiBase parent;
    protected List<GuiButton> incompatible;
    protected int backgroundSize;
    
    public CheckButton(final GuiBase parent, final int id, final int xPos, final int yPos, final String displayString, final boolean isChecked) {
        super(id, xPos, yPos, displayString, isChecked);
        this.incompatible = new ArrayList<GuiButton>();
        this.backgroundSize = 100;
        this.parent = parent;
    }
    
    public int getBackgroundSize() {
        return this.backgroundSize;
    }
    
    public void setBackgroundSize(final int backgroundSize) {
        this.backgroundSize = backgroundSize;
    }
    
    public List<GuiButton> getIncompatible() {
        return this.incompatible;
    }
    
    public void setIncompatible(final List<GuiButton> incompatible) {
        this.incompatible = incompatible;
    }
    
    public void drawButton(final Minecraft mc, final int mouseX, final int mouseY) {
        if (this.field_146125_m) {
            this.field_146123_n = (mouseX >= this.field_146128_h && mouseY >= this.field_146129_i && mouseX < this.field_146128_h + this.func_146117_b() && mouseY < this.field_146129_i + this.field_146121_g);
            GlStateManager.func_179141_d();
            GL11.glColor4d(1.0, 1.0, 1.0, 0.0);
            GuiUtils.drawGradientRect(30, this.field_146128_h - 2, this.field_146129_i - 2, this.field_146128_h + this.getBackgroundSize(), this.field_146129_i + this.field_146121_g + 2, -1626341360, -1626341360);
            GlStateManager.func_179118_c();
            GuiUtils.drawContinuousTexturedBox(CheckButton.field_146122_a, this.field_146128_h, this.field_146129_i, 0, 46, 11, this.field_146121_g, 200, 20, 2, 3, 2, 2, this.field_73735_i);
            this.func_146119_b(mc, mouseX, mouseY);
            int color = 14737632;
            if (this.packedFGColour != 0) {
                color = this.packedFGColour;
            }
            else if (!this.field_146124_l) {
                color = 10526880;
            }
            if (this.isChecked()) {
                this.func_73733_a(this.field_146128_h + 2, this.field_146129_i + 2, this.field_146128_h + 11 - 2, this.field_146129_i + this.field_146121_g - 2, Color.cyan.darker().getRGB(), Color.cyan.darker().getRGB());
            }
            this.func_73731_b(mc.field_71466_p, this.field_146126_j, this.field_146128_h + 11 + 2, this.field_146129_i + 2, color);
        }
    }
    
    public boolean func_146116_c(final Minecraft mc, final int mouseX, final int mouseY) {
        if (this.field_146124_l && this.field_146125_m && mouseX >= this.field_146128_h && mouseY >= this.field_146129_i && mouseX < this.field_146128_h + this.field_146120_f && mouseY < this.field_146129_i + this.field_146121_g) {
            this.setIsChecked(!this.isChecked());
            return true;
        }
        return false;
    }
    
    public void setIsChecked(final boolean isChecked) {
        super.setIsChecked(isChecked);
        if (this.isChecked()) {
            for (final GuiButton but : this.incompatible) {
                but.field_146124_l = false;
                if (but instanceof CheckButton) {
                    ((CheckButton)but).setIsChecked(false);
                }
            }
        }
        else {
            for (final GuiButton but : this.incompatible) {
                but.field_146124_l = true;
            }
        }
    }
}
