// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.gui.elements;

import org.lwjgl.input.Mouse;
import forestry.api.gui.IWindowElement;
import net.minecraft.client.renderer.GlStateManager;
import forestry.api.gui.IGuiElement;
import net.minecraft.util.math.MathHelper;
import forestry.core.gui.Drawable;
import javax.annotation.Nullable;
import forestry.core.gui.widgets.IScrollable;
import forestry.core.gui.elements.layouts.ElementGroup;

public class ScrollBarElement extends ElementGroup
{
    private final GuiElement slider;
    private boolean isScrolling;
    private boolean wasClicked;
    private boolean vertical;
    private int currentValue;
    private final ElementGroup interactionField;
    private int initialMouseClick;
    @Nullable
    private IScrollable listener;
    private int minValue;
    private int maxValue;
    private int step;
    private boolean initialised;
    
    public ScrollBarElement(final int xPos, final int yPos, final int width, final int height, final Drawable sliderTexture) {
        super(xPos, yPos, width, height);
        this.vertical = false;
        this.initialised = false;
        this.interactionField = this.add(new ElementGroup(0, 0, width, height));
        this.isScrolling = false;
        this.wasClicked = false;
        this.visible = true;
        this.slider = this.interactionField.drawable(sliderTexture);
    }
    
    public ScrollBarElement(final int xPos, final int yPos, final Drawable backgroundTexture, final boolean hasBorder, final Drawable sliderTexture) {
        super(xPos, yPos, backgroundTexture.uWidth, backgroundTexture.vHeight);
        this.vertical = false;
        this.initialised = false;
        final int offset = hasBorder ? 1 : 0;
        this.interactionField = new ElementGroup(offset, offset, hasBorder ? (this.width - 2) : this.width, hasBorder ? (this.height - 2) : this.height);
        this.isScrolling = false;
        this.wasClicked = false;
        this.visible = true;
        this.drawable(backgroundTexture);
        this.slider = this.interactionField.drawable(sliderTexture);
        this.add(this.interactionField);
    }
    
    public ScrollBarElement setVertical() {
        this.vertical = true;
        return this;
    }
    
    public ScrollBarElement setParameters(final IScrollable listener, final int minValue, final int maxValue, final int step) {
        this.listener = listener;
        this.minValue = minValue;
        this.maxValue = maxValue;
        this.step = step;
        if (this.initialised) {
            this.setValue(this.currentValue);
        }
        return this;
    }
    
    public boolean canMouseOver() {
        return true;
    }
    
    public int getValue() {
        return MathHelper.func_76125_a(this.currentValue, this.minValue, this.maxValue);
    }
    
    public ScrollBarElement setValue(final int value) {
        this.initialised = true;
        this.currentValue = MathHelper.func_76125_a(value, this.minValue, this.maxValue);
        if (this.listener != null) {
            this.listener.onScroll(this.currentValue);
        }
        if (this.vertical) {
            int offset;
            if (value >= this.maxValue) {
                offset = this.interactionField.getWidth() - this.slider.width;
            }
            else if (value <= this.minValue) {
                offset = 0;
            }
            else {
                offset = (int)((this.currentValue - this.minValue) / (float)(this.maxValue - this.minValue) * (this.interactionField.getWidth() - this.slider.width));
            }
            this.slider.setXPosition(offset);
        }
        else {
            int offset;
            if (value >= this.maxValue) {
                offset = this.interactionField.getHeight() - this.slider.height;
            }
            else if (value <= this.minValue) {
                offset = 0;
            }
            else {
                offset = (int)((this.currentValue - this.minValue) / (float)(this.maxValue - this.minValue) * (this.interactionField.getHeight() - this.slider.height));
            }
            this.slider.setYPosition(offset);
        }
        return this;
    }
    
    @Override
    public void drawElement(final int mouseX, final int mouseY) {
        if (!this.isVisible()) {
            return;
        }
        final IWindowElement window = this.getWindow();
        this.updateSlider(window.getRelativeMouseX(this.interactionField), window.getRelativeMouseY(this.interactionField));
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        super.drawElement(mouseX, mouseY);
    }
    
    private void updateSlider(final int mouseX, final int mouseY) {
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
        final int pos = this.vertical ? (mouseX - this.interactionField.getX()) : (mouseY - this.interactionField.getY());
        if (!mouseDown && this.wasClicked) {
            this.wasClicked = false;
        }
        if (!mouseDown && this.isScrolling) {
            this.isScrolling = false;
        }
        if (this.isScrolling) {
            final int range = this.maxValue - this.minValue;
            float value = (pos - this.initialMouseClick) / (float)(this.vertical ? (this.interactionField.getWidth() - this.slider.width) : (this.interactionField.getHeight() - this.slider.height));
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
        else if (this.slider.isMouseOver()) {
            if (mouseDown) {
                this.isScrolling = true;
                this.initialMouseClick = (this.vertical ? (pos - this.slider.getX()) : (pos - this.slider.getY()));
            }
        }
        else if (mouseDown && !this.wasClicked && this.isMouseOver()) {
            final int range = this.maxValue - this.minValue;
            float value = (pos - (this.vertical ? this.slider.width : this.slider.height) / 2.0f) / (this.vertical ? (this.interactionField.getWidth() - this.slider.width) : (this.interactionField.getHeight() - this.slider.height));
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
