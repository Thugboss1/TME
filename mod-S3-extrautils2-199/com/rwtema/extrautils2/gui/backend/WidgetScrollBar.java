// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.gui.backend;

import java.util.Iterator;
import net.minecraft.client.renderer.texture.TextureManager;
import net.minecraft.util.math.MathHelper;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

public class WidgetScrollBar extends WidgetBase implements IWidgetMouseInput
{
    public static final int BAR_WIDTH = 14;
    public int minValue;
    public int maxValue;
    public int scrollValue;
    public boolean hideWhenInvalid;
    @SideOnly(Side.CLIENT)
    boolean allowGeneralMouseWheel;
    private float drawValue;
    private boolean isScrolling;
    
    public WidgetScrollBar(final int x, final int y, final int h, final int minValue, final int maxValue) {
        super(x, y, 14, h);
        this.minValue = minValue;
        this.maxValue = maxValue;
        this.scrollValue = minValue;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void mouseClicked(final int mouseX, final int mouseY, final int mouseButton, final boolean mouseOver) {
        if (this.minValue == this.maxValue) {
            return;
        }
        if (mouseOver && mouseButton == 0) {
            this.isScrolling = true;
            this.scroll((float)(mouseY - this.gui.field_147009_r - this.y));
        }
    }
    
    @SideOnly(Side.CLIENT)
    public void setValues(final int minValue, final int maxValue) {
        this.minValue = minValue;
        this.maxValue = maxValue;
        if (minValue == maxValue) {
            this.isScrolling = false;
        }
        this.reScroll();
    }
    
    @SideOnly(Side.CLIENT)
    public void reScroll() {
        this.scrollValue = MathHelper.func_76125_a(this.scrollValue, this.minValue, this.maxValue);
        final float a = (float)(this.scrollValue - this.minValue);
        this.drawValue = MathHelper.func_76131_a(a * (this.h - 7.0f) / (this.maxValue - this.minValue), 0.0f, (float)(this.h - 17));
        this.onChange();
    }
    
    @SideOnly(Side.CLIENT)
    private void scroll(final float y) {
        if (y <= 9.0f) {
            this.drawValue = 0.0f;
            this.scrollValue = this.minValue;
        }
        else if (y > this.h - 8) {
            this.drawValue = (float)(this.h - 17);
            this.scrollValue = this.maxValue;
        }
        else {
            this.drawValue = y - 9.0f;
            final float a = this.drawValue * (this.maxValue - this.minValue) / (this.h - 7);
            final int num = this.minValue + Math.round(a);
            this.scrollValue = MathHelper.func_76125_a(num, this.minValue, this.maxValue);
        }
        this.onChange();
    }
    
    @SideOnly(Side.CLIENT)
    protected void onChange() {
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void mouseReleased(final int mouseX, final int mouseY, final int mouseButton, final boolean mouseOver) {
        this.isScrolling = false;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void mouseClickMove(final int mouseX, final int mouseY, final int mouseButton, final long timeSinceLastMove, final boolean mouseOver) {
        if (this.isScrolling) {
            this.scroll((float)(mouseY - this.gui.field_147009_r - this.y));
        }
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void renderBackground(final TextureManager manager, final DynamicGui gui, final int guiLeft, final int guiTop) {
        if (this.hideWhenInvalid && this.minValue == this.maxValue) {
            return;
        }
        if (this.h == 112) {
            gui.func_73729_b(guiLeft + this.getX(), guiTop + this.getY(), 220, 0, 14, 112);
        }
        else if (this.h < 112) {
            final int h2 = this.h / 2;
            gui.func_73729_b(guiLeft + this.getX(), guiTop + this.getY(), 220, 0, 14, h2);
            gui.func_73729_b(guiLeft + this.getX(), guiTop + this.getY() + this.h - h2 - 1, 220, 112 - h2, 14, h2 + 1);
        }
        else {
            gui.func_73729_b(guiLeft + this.getX(), guiTop + this.getY(), 220, 0, 14, 16);
            int k;
            for (k = 16; k + 80 < this.h; k += 80) {
                gui.func_73729_b(guiLeft + this.getX(), guiTop + this.getY() + k, 220, 16, 14, 80);
            }
            gui.func_73729_b(guiLeft + this.getX(), guiTop + this.getY() + k, 220, 112 - (this.h - k), 14, this.h - k);
        }
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void renderForeground(final TextureManager manager, final DynamicGui gui, final int guiLeft, final int guiTop) {
        if (this.hideWhenInvalid && this.minValue == this.maxValue) {
            return;
        }
        gui.func_175174_a((float)(guiLeft + this.getX() + 1), guiTop + this.getY() + this.drawValue, 196, 0, 12, 15);
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void mouseWheelScroll(int delta, final boolean mouseOver) {
        if (!mouseOver && !this.allowGeneralMouseWheel) {
            return;
        }
        if (delta == 0) {
            return;
        }
        if (delta > 0) {
            delta = -1;
        }
        else if (delta < 0) {
            delta = 1;
        }
        this.setValue(this.scrollValue + delta);
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void mouseTick(final int mouseX, final int mouseY, final boolean mouseOver) {
    }
    
    @Override
    public boolean usesMouseWheel() {
        return true;
    }
    
    public void setValue(int newValue) {
        newValue = MathHelper.func_76125_a(newValue, this.minValue, this.maxValue);
        if (this.scrollValue != newValue) {
            this.scrollValue = newValue;
            this.reScroll();
        }
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void addToGui(final DynamicGui gui) {
        super.addToGui(gui);
        this.allowGeneralMouseWheel = true;
        for (final IWidgetMouseInput input : gui.container.getWidgetMouseInputs()) {
            if (input != this && input.usesMouseWheel()) {
                this.allowGeneralMouseWheel = false;
                break;
            }
        }
    }
}
