// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.mantle.client.gui;

import org.lwjgl.input.Mouse;
import net.minecraft.util.math.MathHelper;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public class GuiWidgetSlider extends GuiWidget
{
    public final GuiElement slider;
    public final GuiElement sliderHighlighted;
    public final GuiElement sliderDisabled;
    public final GuiElement slideBarTop;
    public final GuiElement slideBarBottom;
    public final GuiElementScalable slideBar;
    protected int minValue;
    protected int maxValue;
    protected int increment;
    protected int currentValue;
    public int sliderOffset;
    protected boolean enabled;
    protected boolean hidden;
    protected boolean isScrolling;
    protected boolean isHighlighted;
    private int clickX;
    private int clickY;
    private boolean clickedBar;
    
    public GuiWidgetSlider(final GuiElement slider, final GuiElement sliderHighlighted, final GuiElement sliderDisabled, final GuiElement slideBarTop, final GuiElement slideBarBottom, final GuiElementScalable slideBar) {
        this.slider = slider;
        this.sliderHighlighted = sliderHighlighted;
        this.sliderDisabled = sliderDisabled;
        this.slideBar = slideBar;
        this.slideBarTop = slideBarTop;
        this.slideBarBottom = slideBarBottom;
        this.height = slideBar.h;
        this.width = slideBar.w;
        final int n = 0;
        this.minValue = n;
        this.currentValue = n;
        this.maxValue = slideBar.h;
        this.increment = 1;
        this.sliderOffset = MathHelper.func_76130_a(slideBar.w - slider.w) / 2;
        this.isScrolling = false;
        this.isHighlighted = false;
        this.enabled = true;
        this.hidden = false;
    }
    
    public void setSize(final int height) {
        this.height = height;
    }
    
    public void setSliderParameters(final int min, final int max, final int stepsize) {
        this.minValue = min;
        this.maxValue = max;
        this.increment = stepsize;
        this.setSliderValue(this.currentValue);
    }
    
    public int getValue() {
        if (this.isHidden()) {
            return 0;
        }
        return Math.min(this.maxValue, Math.max(this.minValue, this.currentValue));
    }
    
    public void setEnabled(final boolean enabled) {
        this.enabled = enabled;
    }
    
    public void enable() {
        this.enabled = true;
    }
    
    public void disable() {
        this.enabled = false;
    }
    
    public boolean isEnabled() {
        return this.enabled;
    }
    
    public void setHidden(final boolean hidden) {
        this.hidden = hidden;
    }
    
    public void hide() {
        this.hidden = true;
    }
    
    public void show() {
        this.hidden = false;
    }
    
    public boolean isHidden() {
        return this.hidden;
    }
    
    @Override
    public void draw() {
        if (this.hidden) {
            return;
        }
        this.slideBarTop.draw(this.xPos, this.yPos);
        this.slideBar.drawScaledY(this.xPos, this.yPos + this.slideBarTop.h, this.getUsableSlidebarHeight());
        this.slideBarBottom.draw(this.xPos, this.yPos + this.height - this.slideBarBottom.h);
        final int x = this.xPos + this.sliderOffset;
        final int y = this.yPos + this.getSliderTop();
        if (this.enabled) {
            if (this.isScrolling) {
                this.sliderDisabled.draw(x, y);
            }
            else if (this.isHighlighted) {
                this.sliderHighlighted.draw(x, y);
            }
            else {
                this.slider.draw(x, y);
            }
        }
        else {
            this.sliderDisabled.draw(x, y);
        }
    }
    
    public void update(final int mouseX, final int mouseY, final boolean useMouseWheel) {
        if (!this.enabled || this.hidden) {
            return;
        }
        final boolean mouseDown = Mouse.isButtonDown(0);
        final int wheel = Mouse.getDWheel();
        if (useMouseWheel) {
            if (wheel > 0) {
                this.decrement();
                return;
            }
            if (wheel < 0) {
                this.increment();
                return;
            }
        }
        final int x = mouseX - this.xPos;
        final int y = mouseY - this.yPos;
        if (!mouseDown && this.clickedBar) {
            this.clickedBar = false;
        }
        if (!mouseDown && this.isScrolling) {
            this.isScrolling = false;
        }
        else if (this.isScrolling) {
            final float d = (float)(this.maxValue - this.minValue);
            float val = (y - this.clickY) / (float)(this.getUsableSlidebarHeight() - this.slider.h);
            val *= d;
            if (val < this.increment / 2.0f) {
                this.setSliderValue(this.minValue);
            }
            else if (val > this.maxValue - this.increment / 2.0f) {
                this.setSliderValue(this.maxValue);
            }
            else {
                this.setSliderValue((int)(this.minValue + this.increment * (float)Math.round(val)));
            }
        }
        else if (x >= 0 && y >= this.getSliderTop() && x - this.sliderOffset <= this.slider.w && y <= this.getSliderTop() + this.slider.h) {
            this.isHighlighted = true;
            if (mouseDown) {
                this.isScrolling = true;
                this.clickX = x - this.sliderOffset;
                this.clickY = y - this.getSliderTop();
            }
        }
        else if (mouseDown && !this.clickedBar && x >= 0 && y >= 0 && x <= this.slideBar.w && y <= this.height) {
            if (y < this.getSliderTop()) {
                this.decrement();
            }
            else {
                this.increment();
            }
            this.clickedBar = true;
        }
        else {
            this.isHighlighted = false;
        }
    }
    
    public int increment() {
        this.setSliderValue(this.currentValue + this.increment);
        return this.currentValue;
    }
    
    public int decrement() {
        this.setSliderValue(this.currentValue - this.increment);
        return this.currentValue;
    }
    
    public int setSliderValue(int val) {
        if (val > this.maxValue) {
            val = this.maxValue;
        }
        else if (val < this.minValue) {
            val = this.minValue;
        }
        return this.currentValue = val;
    }
    
    private int getSliderTop() {
        float d = (float)(this.maxValue - this.minValue);
        d = (this.currentValue - this.minValue) / d;
        d *= this.getUsableSlidebarHeight() - this.slider.h;
        return (int)d + this.slideBarTop.h;
    }
    
    private int getUsableSlidebarHeight() {
        return this.height - this.slideBarTop.h - this.slideBarBottom.h;
    }
}
