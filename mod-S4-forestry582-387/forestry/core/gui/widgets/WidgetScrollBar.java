// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.gui.widgets;

import org.lwjgl.input.Mouse;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.util.math.MathHelper;
import javax.annotation.Nullable;
import forestry.core.gui.Drawable;

public class WidgetScrollBar extends Widget
{
    @Nullable
    private Drawable background;
    private WidgetSlider slider;
    private boolean visible;
    private int minValue;
    private int maxValue;
    private int step;
    private int currentValue;
    @Nullable
    private IScrollable listener;
    private boolean isScrolling;
    private boolean wasClicked;
    private int initialMouseClickY;
    
    public WidgetScrollBar(final WidgetManager manager, final int xPos, final int yPos, final int width, final int height, final Drawable sliderTexture) {
        super(manager, xPos, yPos);
        this.background = null;
        this.width = width;
        this.height = height;
        this.isScrolling = false;
        this.wasClicked = false;
        this.visible = true;
        this.slider = new WidgetSlider(manager, xPos, yPos, sliderTexture);
    }
    
    public WidgetScrollBar(final WidgetManager manager, final int xPos, final int yPos, final Drawable backgroundTexture, final boolean hasBorder, final Drawable sliderTexture) {
        super(manager, xPos, yPos);
        final int offset = hasBorder ? 1 : 0;
        this.background = backgroundTexture;
        this.width = backgroundTexture.uWidth;
        this.height = backgroundTexture.vHeight;
        this.isScrolling = false;
        this.wasClicked = false;
        this.visible = true;
        this.slider = new WidgetSlider(manager, xPos + offset, yPos + offset, sliderTexture);
    }
    
    public void setParameters(final IScrollable listener, final int minValue, final int maxValue, final int step) {
        this.listener = listener;
        this.minValue = minValue;
        this.maxValue = maxValue;
        this.step = step;
        this.setValue(this.currentValue);
    }
    
    public void setVisible(final boolean visible) {
        this.visible = visible;
    }
    
    public boolean isVisible() {
        return this.visible;
    }
    
    public int getValue() {
        return MathHelper.func_76125_a(this.currentValue, this.minValue, this.maxValue);
    }
    
    public int setValue(final int value) {
        this.currentValue = MathHelper.func_76125_a(value, this.minValue, this.maxValue);
        if (this.listener != null) {
            this.listener.onScroll(this.currentValue);
        }
        int offset;
        if (value >= this.maxValue) {
            offset = this.height - this.slider.height;
        }
        else if (value <= this.minValue) {
            offset = 0;
        }
        else {
            offset = (int)((this.currentValue - this.minValue) / (float)(this.maxValue - this.minValue) * (this.height - this.slider.height));
        }
        this.slider.setOffset(0, offset);
        return this.currentValue;
    }
    
    @Override
    public void draw(final int startX, final int startY) {
        if (!this.isVisible()) {
            return;
        }
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        if (this.background != null) {
            this.background.draw(startX + this.xPos, startY + this.yPos);
        }
        this.slider.draw(startX, startY);
    }
    
    @Override
    public void update(final int mouseX, final int mouseY) {
        if (!this.isVisible()) {
            return;
        }
        final boolean mouseDown = Mouse.isButtonDown(0);
        if (this.listener == null || this.listener.isFocused(mouseX, mouseY)) {
            final int wheel = Mouse.getDWheel();
            if (wheel > 0) {
                this.setValue(this.currentValue - this.step);
                return;
            }
            if (wheel < 0) {
                this.setValue(this.currentValue + this.step);
                return;
            }
        }
        final int y = mouseY - this.yPos;
        if (!mouseDown && this.wasClicked) {
            this.wasClicked = false;
        }
        if (!mouseDown && this.isScrolling) {
            this.isScrolling = false;
        }
        if (this.isScrolling) {
            final float range = (float)(this.maxValue - this.minValue);
            float value = (y - this.initialMouseClickY) / (float)(this.height - this.slider.height);
            value *= range;
            if (value < this.step / 2.0f) {
                this.setValue(this.minValue);
            }
            else if (value > this.maxValue - this.step / 2.0f) {
                this.setValue(this.maxValue);
            }
            else {
                this.setValue((int)(this.minValue + this.step * (float)Math.round(value)));
            }
        }
        else if (this.slider.isMouseOver(mouseX, mouseY)) {
            if (mouseDown) {
                this.isScrolling = true;
                this.initialMouseClickY = y - this.slider.getYOffset();
            }
        }
        else if (mouseDown && !this.wasClicked && this.isMouseOver(mouseX, mouseY)) {
            final float range = (float)(this.maxValue - this.minValue);
            float value = (float)(y - this.slider.height / 2.0) / (this.height - this.slider.height);
            value *= range;
            if (value < this.step / 2.0f) {
                this.setValue(this.minValue);
            }
            else if (value > this.maxValue - this.step / 2.0f) {
                this.setValue(this.maxValue);
            }
            else {
                this.setValue((int)(this.minValue + this.step * (float)Math.round(value)));
            }
            this.wasClicked = true;
        }
    }
}
