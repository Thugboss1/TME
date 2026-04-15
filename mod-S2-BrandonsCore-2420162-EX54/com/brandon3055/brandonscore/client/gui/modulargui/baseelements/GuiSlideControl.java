// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.brandonscore.client.gui.modulargui.baseelements;

import net.minecraft.client.Minecraft;
import com.brandon3055.brandonscore.client.gui.modulargui.guielements.GuiBorderedRect;
import codechicken.lib.math.MathHelper;
import com.brandon3055.brandonscore.client.gui.modulargui.lib.GuiEvent;
import org.lwjgl.input.Mouse;
import java.io.IOException;
import java.util.Iterator;
import com.brandon3055.brandonscore.utils.DataUtils;
import javax.annotation.Nullable;
import java.util.ArrayList;
import java.util.function.Consumer;
import com.brandon3055.brandonscore.client.gui.modulargui.lib.IGuiEventListener;
import com.brandon3055.brandonscore.lib.functions.TriPredicate;
import java.util.List;
import com.brandon3055.brandonscore.client.gui.modulargui.lib.IMouseOver;
import com.brandon3055.brandonscore.client.gui.modulargui.lib.IGuiEventDispatcher;
import com.brandon3055.brandonscore.client.gui.modulargui.MGuiElementBase;

public class GuiSlideControl extends MGuiElementBase<GuiSlideControl> implements IGuiEventDispatcher
{
    private int dragStartX;
    private int dragStartY;
    private int dragStartElementX;
    private int dragStartElementY;
    private boolean parentScroll;
    private IMouseOver parentScrollable;
    private List<TriPredicate<GuiSlideControl, Integer, Integer>> scrollChecks;
    public IGuiEventListener listener;
    public Consumer<GuiSlideControl> inputListener;
    protected int sliderSize;
    protected int mouseDragOffset;
    protected int dragOutResetThreshold;
    protected double position;
    protected double scrollSpeed;
    protected double posRangeMin;
    protected double posRangeMax;
    protected double prevPosition;
    protected boolean isHidden;
    protected boolean isDragging;
    protected boolean allowMiddleClickDrag;
    protected boolean isMiddleClickDragging;
    protected boolean lockSliderWidthAndPos;
    protected boolean lockBackgroundWidthAndPos;
    protected SliderRotation rotation;
    protected MGuiElementBase<? extends MGuiElementBase> sliderElement;
    protected MGuiElementBase<? extends MGuiElementBase> backgroundElement;
    
    public GuiSlideControl() {
        this.dragStartX = 0;
        this.dragStartY = 0;
        this.dragStartElementX = 0;
        this.dragStartElementY = 0;
        this.parentScroll = false;
        this.parentScrollable = null;
        this.scrollChecks = new ArrayList<TriPredicate<GuiSlideControl, Integer, Integer>>();
        this.sliderSize = 10;
        this.mouseDragOffset = 0;
        this.dragOutResetThreshold = 100;
        this.position = 0.0;
        this.scrollSpeed = 0.04;
        this.posRangeMin = 0.0;
        this.posRangeMax = 1.0;
        this.prevPosition = 0.0;
        this.isHidden = false;
        this.isDragging = false;
        this.allowMiddleClickDrag = false;
        this.isMiddleClickDragging = false;
        this.lockSliderWidthAndPos = true;
        this.lockBackgroundWidthAndPos = true;
        this.rotation = SliderRotation.HORIZONTAL;
        this.setInsets(1, 1, 1, 1);
    }
    
    public GuiSlideControl(final int xPos, final int yPos) {
        super(xPos, yPos);
        this.dragStartX = 0;
        this.dragStartY = 0;
        this.dragStartElementX = 0;
        this.dragStartElementY = 0;
        this.parentScroll = false;
        this.parentScrollable = null;
        this.scrollChecks = new ArrayList<TriPredicate<GuiSlideControl, Integer, Integer>>();
        this.sliderSize = 10;
        this.mouseDragOffset = 0;
        this.dragOutResetThreshold = 100;
        this.position = 0.0;
        this.scrollSpeed = 0.04;
        this.posRangeMin = 0.0;
        this.posRangeMax = 1.0;
        this.prevPosition = 0.0;
        this.isHidden = false;
        this.isDragging = false;
        this.allowMiddleClickDrag = false;
        this.isMiddleClickDragging = false;
        this.lockSliderWidthAndPos = true;
        this.lockBackgroundWidthAndPos = true;
        this.rotation = SliderRotation.HORIZONTAL;
        this.setInsets(1, 1, 1, 1);
    }
    
    public GuiSlideControl(final int xPos, final int yPos, final int xSize, final int ySize) {
        super(xPos, yPos, xSize, ySize);
        this.dragStartX = 0;
        this.dragStartY = 0;
        this.dragStartElementX = 0;
        this.dragStartElementY = 0;
        this.parentScroll = false;
        this.parentScrollable = null;
        this.scrollChecks = new ArrayList<TriPredicate<GuiSlideControl, Integer, Integer>>();
        this.sliderSize = 10;
        this.mouseDragOffset = 0;
        this.dragOutResetThreshold = 100;
        this.position = 0.0;
        this.scrollSpeed = 0.04;
        this.posRangeMin = 0.0;
        this.posRangeMax = 1.0;
        this.prevPosition = 0.0;
        this.isHidden = false;
        this.isDragging = false;
        this.allowMiddleClickDrag = false;
        this.isMiddleClickDragging = false;
        this.lockSliderWidthAndPos = true;
        this.lockBackgroundWidthAndPos = true;
        this.rotation = SliderRotation.HORIZONTAL;
        this.setInsets(1, 1, 1, 1);
    }
    
    public GuiSlideControl(final SliderRotation rotation) {
        this.dragStartX = 0;
        this.dragStartY = 0;
        this.dragStartElementX = 0;
        this.dragStartElementY = 0;
        this.parentScroll = false;
        this.parentScrollable = null;
        this.scrollChecks = new ArrayList<TriPredicate<GuiSlideControl, Integer, Integer>>();
        this.sliderSize = 10;
        this.mouseDragOffset = 0;
        this.dragOutResetThreshold = 100;
        this.position = 0.0;
        this.scrollSpeed = 0.04;
        this.posRangeMin = 0.0;
        this.posRangeMax = 1.0;
        this.prevPosition = 0.0;
        this.isHidden = false;
        this.isDragging = false;
        this.allowMiddleClickDrag = false;
        this.isMiddleClickDragging = false;
        this.lockSliderWidthAndPos = true;
        this.lockBackgroundWidthAndPos = true;
        this.rotation = SliderRotation.HORIZONTAL;
        this.rotation = rotation;
        this.setInsets(1, 1, 1, 1);
    }
    
    public GuiSlideControl(final SliderRotation rotation, final int xPos, final int yPos) {
        super(xPos, yPos);
        this.dragStartX = 0;
        this.dragStartY = 0;
        this.dragStartElementX = 0;
        this.dragStartElementY = 0;
        this.parentScroll = false;
        this.parentScrollable = null;
        this.scrollChecks = new ArrayList<TriPredicate<GuiSlideControl, Integer, Integer>>();
        this.sliderSize = 10;
        this.mouseDragOffset = 0;
        this.dragOutResetThreshold = 100;
        this.position = 0.0;
        this.scrollSpeed = 0.04;
        this.posRangeMin = 0.0;
        this.posRangeMax = 1.0;
        this.prevPosition = 0.0;
        this.isHidden = false;
        this.isDragging = false;
        this.allowMiddleClickDrag = false;
        this.isMiddleClickDragging = false;
        this.lockSliderWidthAndPos = true;
        this.lockBackgroundWidthAndPos = true;
        this.rotation = SliderRotation.HORIZONTAL;
        this.rotation = rotation;
        this.setInsets(1, 1, 1, 1);
    }
    
    public GuiSlideControl(final SliderRotation rotation, final int xPos, final int yPos, final int xSize, final int ySize) {
        super(xPos, yPos, xSize, ySize);
        this.dragStartX = 0;
        this.dragStartY = 0;
        this.dragStartElementX = 0;
        this.dragStartElementY = 0;
        this.parentScroll = false;
        this.parentScrollable = null;
        this.scrollChecks = new ArrayList<TriPredicate<GuiSlideControl, Integer, Integer>>();
        this.sliderSize = 10;
        this.mouseDragOffset = 0;
        this.dragOutResetThreshold = 100;
        this.position = 0.0;
        this.scrollSpeed = 0.04;
        this.posRangeMin = 0.0;
        this.posRangeMax = 1.0;
        this.prevPosition = 0.0;
        this.isHidden = false;
        this.isDragging = false;
        this.allowMiddleClickDrag = false;
        this.isMiddleClickDragging = false;
        this.lockSliderWidthAndPos = true;
        this.lockBackgroundWidthAndPos = true;
        this.rotation = SliderRotation.HORIZONTAL;
        this.rotation = rotation;
        this.setInsets(1, 1, 1, 1);
    }
    
    @Override
    public GuiSlideControl setListener(final IGuiEventListener listener) {
        this.listener = listener;
        return this;
    }
    
    public GuiSlideControl setInputListener(final Consumer<GuiSlideControl> inputListener) {
        this.inputListener = inputListener;
        return this;
    }
    
    public Consumer<GuiSlideControl> getInputListener() {
        return this.inputListener;
    }
    
    @Nullable
    @Override
    public IGuiEventListener getListener() {
        return this.listener;
    }
    
    @Override
    public boolean handleMouseScroll(final int mouseX, final int mouseY, final int scrollDirection) {
        for (final TriPredicate<GuiSlideControl, Integer, Integer> check : this.scrollChecks) {
            if (!check.test(this, mouseX, mouseY)) {
                return super.handleMouseScroll(mouseX, mouseY, scrollDirection);
            }
        }
        if (this.isMouseOver(mouseX, mouseY)) {
            this.updateRawPos(this.position + ((scrollDirection > 0) ? (-this.scrollSpeed) : this.scrollSpeed));
            if (this.inputListener != null) {
                this.inputListener.accept(this);
            }
            return true;
        }
        if (!this.parentScroll) {
            return super.handleMouseScroll(mouseX, mouseY, scrollDirection);
        }
        if ((this.parentScrollable == null || !this.parentScrollable.isMouseOver(mouseX, mouseY)) && (this.getParent() == null || !this.getParent().isMouseOver(mouseX, mouseY))) {
            return super.handleMouseScroll(mouseX, mouseY, scrollDirection);
        }
        final List<GuiSlideControl> slidersMouseOver = this.modularGui.getManager().getElementsAtPosition(mouseX, mouseY, GuiSlideControl.class);
        if (DataUtils.firstMatch(slidersMouseOver, slider -> slider != this) != null) {
            return super.handleMouseScroll(mouseX, mouseY, scrollDirection);
        }
        this.updateRawPos(this.position + ((scrollDirection > 0) ? (-this.scrollSpeed) : this.scrollSpeed));
        if (this.inputListener != null) {
            this.inputListener.accept(this);
        }
        return true;
    }
    
    @Override
    public boolean mouseClicked(final int mouseX, final int mouseY, final int mouseButton) throws IOException {
        if (((this.isMouseOver(mouseX, mouseY) && !this.isHidden()) || (mouseButton == 2 && this.allowMiddleClickDrag && this.getParentScrollable() != null && this.getParentScrollable().isMouseOver(mouseX, mouseY))) && this.sliderElement != null && !this.isDragging && !this.isMiddleClickDragging) {
            if (mouseButton == 2 && this.getParent() != null) {
                final List<GuiSlideControl> list = this.getParent().findChildElementsByClass(GuiSlideControl.class, new ArrayList<GuiSlideControl>());
                if (DataUtils.firstMatch(list, e -> e != this && e.isMiddleClickDragging && e.getParentScrollable() != this.getParentScrollable()) != null) {
                    return false;
                }
            }
            this.prevPosition = this.getRawPos();
            if ((this.sliderElement.isMouseOver(mouseX, mouseY) && mouseButton == 0) || mouseButton == 2) {
                if (this.rotation == SliderRotation.HORIZONTAL) {
                    this.mouseDragOffset = mouseX - this.sliderElement.xPos();
                }
                else {
                    this.mouseDragOffset = mouseY - this.sliderElement.yPos();
                }
                if (mouseButton == 2) {
                    this.isMiddleClickDragging = true;
                    this.dragStartX = mouseX;
                    this.dragStartY = mouseY;
                    this.dragStartElementX = this.sliderElement.xPos();
                    this.dragStartElementY = this.sliderElement.yPos();
                    return false;
                }
            }
            else {
                if (mouseButton != 0) {
                    return super.mouseClicked(mouseX, mouseY, mouseButton);
                }
                this.mouseDragOffset = this.sliderSize / 2;
                if (this.rotation == SliderRotation.HORIZONTAL) {
                    this.sliderElement.setXPos(mouseX - this.sliderElement.xSize() / 2);
                    final double maxXOffset = this.getInsetRect().width - this.sliderElement.xSize();
                    final double xOffset = this.sliderElement.xPos() - this.getInsetRect().x;
                    this.updateRawPos(xOffset / maxXOffset);
                    if (this.inputListener != null) {
                        this.inputListener.accept(this);
                    }
                }
                else {
                    this.sliderElement.setYPos(mouseY - this.sliderElement.ySize() / 2);
                    final double maxYOffset = this.getInsetRect().height - this.sliderElement.ySize();
                    final double yOffset = this.sliderElement.yPos() - this.getInsetRect().y;
                    this.updateRawPos(yOffset / maxYOffset);
                    if (this.inputListener != null) {
                        this.inputListener.accept(this);
                    }
                }
            }
            return this.isDragging = true;
        }
        return super.mouseClicked(mouseX, mouseY, mouseButton);
    }
    
    @Override
    public boolean mouseClickMove(final int mouseX, final int mouseY, final int clickedMouseButton, final long timeSinceLastClick) {
        final double doubleMouseX = Mouse.getEventX() * (double)this.modularGui.xSize() / this.mc.field_71443_c;
        final double doubleMouseY = this.modularGui.ySize() - Mouse.getEventY() * (double)this.modularGui.ySize() / this.mc.field_71440_d - 1.0;
        if (!this.isDragging && !this.isMiddleClickDragging) {
            return super.mouseClickMove(mouseX, mouseY, clickedMouseButton, timeSinceLastClick);
        }
        if (this.distFromElement(mouseX, mouseY) > this.dragOutResetThreshold && this.isDragging) {
            this.updateRawPos(this.prevPosition);
            if (this.inputListener != null) {
                this.inputListener.accept(this);
            }
            return true;
        }
        if (this.rotation == SliderRotation.HORIZONTAL) {
            if (this.isMiddleClickDragging) {
                this.sliderElement.setXPos(this.dragStartElementX - (int)((mouseX - this.dragStartX) * this.scrollSpeed * 2.0));
            }
            else {
                this.sliderElement.setXPos(mouseX - this.mouseDragOffset);
            }
            final double maxXOffset = this.getInsetRect().width - this.sliderElement.xSize();
            final double xOffset = this.sliderElement.xPos() - this.getInsetRect().x;
            this.updateRawPos(xOffset / maxXOffset);
            if (this.inputListener != null) {
                this.inputListener.accept(this);
            }
        }
        else {
            if (this.isMiddleClickDragging) {
                this.sliderElement.setYPos(this.dragStartElementY - (int)((mouseY - this.dragStartY) * this.scrollSpeed * 2.0));
            }
            else {
                this.sliderElement.setYPos(mouseY - this.mouseDragOffset);
            }
            final double maxYOffset = this.getInsetRect().height - this.sliderElement.ySize();
            final double yOffset = this.sliderElement.yPos() - this.getInsetRect().y;
            this.updateRawPos(yOffset / maxYOffset);
            if (this.inputListener != null) {
                this.inputListener.accept(this);
            }
        }
        return !this.isMiddleClickDragging;
    }
    
    @Override
    public boolean mouseReleased(final int mouseX, final int mouseY, final int state) {
        if (this.isDragging || this.isMiddleClickDragging) {
            this.isDragging = false;
            this.isMiddleClickDragging = false;
            if (this.listener != null) {
                this.listener.onMGuiEvent(new GuiEvent.SliderMoveEvent(this, this.getPosition(), this.getPosition(), false), this);
            }
            if (this.inputListener != null) {
                this.inputListener.accept(this);
            }
        }
        return super.mouseReleased(mouseX, mouseY, state);
    }
    
    public GuiSlideControl setRotation(final SliderRotation rotation) {
        this.rotation = rotation;
        return this;
    }
    
    public double getPosition() {
        return MathHelper.map(this.getRawPos(), 0.0, 1.0, this.posRangeMin, this.posRangeMax);
    }
    
    public double getRawPos() {
        return Double.isNaN(this.position) ? 0.0 : this.position;
    }
    
    public GuiSlideControl updateRawPos(final double position, final boolean fireEvent) {
        if (this.position == position) {
            return this;
        }
        final double previousPos = this.getPosition();
        this.position = MathHelper.clip(position, 0.0, 1.0);
        this.updateSliderPos();
        if (fireEvent && this.listener != null) {
            this.listener.onMGuiEvent(new GuiEvent.SliderMoveEvent(this, this.getPosition(), previousPos, this.isDragging), this);
        }
        return this;
    }
    
    public GuiSlideControl updateRawPos(final double position) {
        return this.updateRawPos(position, true);
    }
    
    public GuiSlideControl updatePos(final double position, final boolean fireEvent) {
        final double value = MathHelper.map(position, this.posRangeMin, this.posRangeMax, 0.0, 1.0);
        this.updateRawPos(Double.isNaN(value) ? 0.0 : value, fireEvent);
        return this;
    }
    
    public GuiSlideControl updatePos(final double position) {
        return this.updatePos(position, true);
    }
    
    public void setSliderElement(final MGuiElementBase sliderElement) {
        if (this.sliderElement != null) {
            ((MGuiElementBase<MGuiElementBase>)this).removeChild(this.sliderElement);
        }
        ((MGuiElementBase<MGuiElementBase>)this).addChild(this.sliderElement = sliderElement);
        this.updateElements();
    }
    
    public MGuiElementBase<? extends MGuiElementBase> getSliderElement() {
        return this.sliderElement;
    }
    
    public void setBackgroundElement(final MGuiElementBase backgroundElement) {
        if (this.backgroundElement != null) {
            ((MGuiElementBase<MGuiElementBase>)this).removeChild(this.backgroundElement);
        }
        ((MGuiElementBase<MGuiElementBase>)this).addChild(this.backgroundElement = backgroundElement);
        this.updateElements();
    }
    
    public MGuiElementBase<? extends MGuiElementBase> getBackgroundElement() {
        return this.backgroundElement;
    }
    
    public GuiSlideControl setSliderSize(final int sliderSize) {
        final int maxSize = (this.rotation == SliderRotation.HORIZONTAL) ? this.getInsetRect().width : this.getInsetRect().height;
        this.sliderSize = MathHelper.clip(sliderSize, 0, maxSize);
        this.updateElements();
        return this;
    }
    
    public int getSliderSize() {
        return this.sliderSize;
    }
    
    public GuiSlideControl setScaledSliderSize(final double scaledSize, final boolean updateScrollSpeed) {
        final int maxSize = (this.rotation == SliderRotation.HORIZONTAL) ? this.getInsetRect().width : this.getInsetRect().height;
        this.sliderSize = MathHelper.clip((int)(maxSize * scaledSize), 3, maxSize);
        this.updateSliderPos();
        if (updateScrollSpeed) {
            final double scrollSpeed = scaledSize / 2.0;
            this.setScrollSpeed(scrollSpeed);
        }
        return this;
    }
    
    public GuiSlideControl setScaledSliderSize(final double scaledSize) {
        return this.setScaledSliderSize(scaledSize, true);
    }
    
    public GuiSlideControl lockSliderWidthPos(final boolean lockSliderWidth) {
        this.lockSliderWidthAndPos = lockSliderWidth;
        return this;
    }
    
    public GuiSlideControl lockBackgroundWidthPos(final boolean lockBackgroundWidth) {
        this.lockBackgroundWidthAndPos = lockBackgroundWidth;
        return this;
    }
    
    public GuiSlideControl setDefaultBackground(final int fillColour, final int borderColour) {
        this.lockBackgroundWidthPos(true);
        this.setBackgroundElement(new GuiBorderedRect().setColours(fillColour, borderColour));
        return this;
    }
    
    public GuiSlideControl setDefaultBackground(final int colour) {
        return this.setDefaultBackground(colour, colour);
    }
    
    public GuiSlideControl setDefaultSlider(final int fillColour, final int hoverFillColour, final int borderColour, final int hoverBorderColour) {
        this.lockSliderWidthPos(true);
        this.setSliderElement(new GuiBorderedRect().setColours(fillColour, hoverFillColour, borderColour, hoverBorderColour));
        return this;
    }
    
    public GuiSlideControl setDefaultSlider(final int fillColour, final int borderColour) {
        this.lockSliderWidthPos(true);
        this.setSliderElement(new GuiBorderedRect().setColours(fillColour, borderColour));
        return this;
    }
    
    public GuiSlideControl setDefaultSlider(final int colour) {
        return this.setDefaultSlider(colour, colour);
    }
    
    public GuiSlideControl setDragOutResetThreshold(final int dragOutResetThreshold) {
        this.dragOutResetThreshold = dragOutResetThreshold;
        return this;
    }
    
    public GuiSlideControl addScrollCheck(final TriPredicate<GuiSlideControl, Integer, Integer> predicate) {
        this.scrollChecks.add(predicate);
        return this;
    }
    
    public GuiSlideControl clearScrollChecks() {
        this.scrollChecks.clear();
        return this;
    }
    
    public GuiSlideControl setParentScroll(final boolean parentScroll) {
        this.parentScroll = parentScroll;
        return this;
    }
    
    public GuiSlideControl setParentScrollable(final IMouseOver parentScrollable) {
        this.parentScrollable = parentScrollable;
        return this.setParentScroll(true);
    }
    
    public GuiSlideControl setRange(final double min, final double max) {
        this.posRangeMin = min;
        this.posRangeMax = max;
        return this;
    }
    
    public GuiSlideControl allowMiddleClickDrag(final boolean allowMiddleClickDrag) {
        this.allowMiddleClickDrag = allowMiddleClickDrag;
        return this;
    }
    
    public GuiSlideControl setHidden(final boolean hidden) {
        this.isHidden = hidden;
        return this;
    }
    
    public boolean isHidden() {
        return this.isHidden;
    }
    
    public GuiSlideControl setBarStyleBackground(final int colour) {
        this.setBackgroundElement(new MGuiElementBase() {
            @Override
            public void renderElement(final Minecraft minecraft, final int mouseX, final int mouseY, final float partialTicks) {
                if (GuiSlideControl.this.rotation == SliderRotation.HORIZONTAL) {
                    this.drawColouredRect(this.xPos(), this.yPos() + this.ySize() / 2, this.xSize(), 1.0, colour);
                    this.drawColouredRect(this.xPos(), this.yPos(), 1.0, this.ySize(), colour);
                    this.drawColouredRect(this.xPos() + this.xSize() - 1, this.yPos(), 1.0, this.ySize(), colour);
                }
                else {
                    this.drawColouredRect(this.xPos() + this.xSize() / 2, this.yPos(), 1.0, this.ySize(), colour);
                    this.drawColouredRect(this.xPos(), this.yPos(), this.xSize(), 1.0, colour);
                    this.drawColouredRect(this.xPos(), this.yPos() + this.ySize() - 1, this.xSize(), 1.0, colour);
                }
            }
        });
        this.lockSliderWidthPos(true);
        this.updateElements();
        return this;
    }
    
    public boolean isDragging() {
        return this.isDragging;
    }
    
    public void updateElements() {
        if (this.backgroundElement != null && this.lockBackgroundWidthAndPos) {
            ((MGuiElementBase<? extends MGuiElementBase<MGuiElementBase>>)this.backgroundElement.setPos(this)).setSize(this);
        }
        if (this.sliderElement != null && this.lockSliderWidthAndPos) {
            if (this.rotation == SliderRotation.HORIZONTAL) {
                this.sliderElement.setYSize(this.getInsetRect().height);
                this.sliderElement.setYPos(this.getInsetRect().y);
            }
            else {
                this.sliderElement.setXSize(this.getInsetRect().width);
                this.sliderElement.setXPos(this.getInsetRect().x);
            }
        }
        this.updateSliderPos();
    }
    
    public void updateSliderPos() {
        if (this.sliderElement != null) {
            if (this.rotation == SliderRotation.HORIZONTAL) {
                this.sliderElement.setXSize(this.sliderSize);
                final int maxMove = this.getInsetRect().width - this.sliderElement.xSize();
                this.sliderElement.setXPos(this.getInsetRect().x + (int)(maxMove * this.getRawPos()));
            }
            else {
                this.sliderElement.setYSize(this.sliderSize);
                final int maxMove = this.getInsetRect().height - this.sliderElement.ySize();
                this.sliderElement.setYPos(this.getInsetRect().y + (int)(maxMove * this.getRawPos()));
            }
        }
    }
    
    public IMouseOver getParentScrollable() {
        return (this.parentScrollable == null) ? this.getParent() : this.parentScrollable;
    }
    
    @Override
    public void renderElement(final Minecraft minecraft, final int mouseX, final int mouseY, final float partialTicks) {
        if (this.isHidden()) {
            return;
        }
        if (this.backgroundElement != null && this.backgroundElement.isEnabled()) {
            this.backgroundElement.renderElement(minecraft, mouseX, mouseY, partialTicks);
        }
        for (final MGuiElementBase element : this.childElements) {
            if (element.isEnabled() && element != this.backgroundElement) {
                element.renderElement(minecraft, mouseX, mouseY, partialTicks);
            }
        }
    }
    
    public GuiSlideControl setScrollSpeed(final double increment) {
        this.scrollSpeed = increment;
        return this;
    }
    
    public enum SliderRotation
    {
        HORIZONTAL, 
        VERTICAL;
    }
}
