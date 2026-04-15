// 
// Decompiled by Procyon v0.6.0
// 

package binnie.core.gui.controls.scroll;

import binnie.core.api.gui.events.Event;
import binnie.core.api.gui.IPoint;
import binnie.core.gui.geometry.Point;
import binnie.core.gui.events.EventWidget;
import binnie.core.api.gui.IArea;
import binnie.core.gui.geometry.Area;
import binnie.core.gui.events.EventMouse;
import javax.annotation.Nullable;
import binnie.core.gui.controls.core.Control;
import binnie.core.api.gui.IWidget;

public class ControlScrollableContent<T extends IWidget> extends Control implements IControlScrollable
{
    @Nullable
    private T controlChild;
    private final int scrollBarSize;
    private float percentageIndex;
    
    public ControlScrollableContent(final IWidget parent, final int x, final int y, final int w, final int h, final int scrollBarSize) {
        super(parent, x, y, w, h);
        this.percentageIndex = 0.0f;
        if (scrollBarSize != 0) {
            new ControlScroll(this, this.getSize().xPos() - scrollBarSize, 0, scrollBarSize, this.getSize().yPos(), this);
        }
        this.addEventHandler(EventMouse.Wheel.class, event -> {
            if (this.getRelativeMousePosition().xPos() > 0 && this.getRelativeMousePosition().yPos() > 0 && this.getRelativeMousePosition().xPos() < this.getSize().xPos() && this.getRelativeMousePosition().yPos() < this.getSize().yPos()) {
                if (this.getMovementRange() != 0.0f) {
                    final float percentageMove = 0.8f / this.getMovementRange();
                    this.movePercentage(percentageMove * -event.getDWheel());
                }
            }
            return;
        });
        this.scrollBarSize = scrollBarSize;
    }
    
    public void setScrollableContent(@Nullable final T child) {
        this.controlChild = child;
        if (child == null) {
            return;
        }
        child.setCroppedZone(this, new Area(1, 1, this.getSize().xPos() - 2 - this.scrollBarSize, this.getSize().yPos() - 2));
        child.addSelfEventHandler((Class<? super Event>)EventWidget.ChangeSize.class, event -> {
            child.setOffset(new Point(0, Math.round(-this.percentageIndex * this.getMovementRange())));
            if (this.getMovementRange() == 0.0f) {
                this.percentageIndex = 0.0f;
            }
        });
    }
    
    @Nullable
    public T getContent() {
        return this.controlChild;
    }
    
    @Override
    public float getPercentageShown() {
        if (this.controlChild == null || this.controlChild.getSize().yPos() == 0) {
            return 1.0f;
        }
        final float shown = this.getSize().yPos() / (float)this.controlChild.getSize().yPos();
        return Math.min(shown, 1.0f);
    }
    
    @Override
    public float getPercentageIndex() {
        return this.percentageIndex;
    }
    
    @Override
    public void setPercentageIndex(final float index) {
        this.movePercentage(index - this.percentageIndex);
    }
    
    @Override
    public void movePercentage(final float percentage) {
        if (this.controlChild == null) {
            return;
        }
        this.percentageIndex += percentage;
        if (this.percentageIndex > 1.0f) {
            this.percentageIndex = 1.0f;
        }
        else if (this.percentageIndex < 0.0f) {
            this.percentageIndex = 0.0f;
        }
        if (this.getMovementRange() == 0.0f) {
            this.percentageIndex = 0.0f;
        }
        this.controlChild.setOffset(new Point(0, Math.round(-this.percentageIndex * this.getMovementRange())));
    }
    
    @Override
    public float getMovementRange() {
        if (this.controlChild == null) {
            return 0.0f;
        }
        final float range = (float)(this.controlChild.getSize().yPos() - this.getSize().yPos());
        return Math.max(range, 0.0f);
    }
    
    @Override
    public void onUpdateClient() {
        this.setPercentageIndex(this.getPercentageIndex());
    }
    
    public void ensureVisible(float minY, float maxY, final float totalY) {
        minY /= totalY;
        maxY /= totalY;
        final float shownPercentage = this.getPercentageShown();
        final float percentageIndex = this.getPercentageIndex();
        final float minPercent = (1.0f - shownPercentage) * percentageIndex;
        final float maxPercent = minPercent + shownPercentage;
        if (maxY > maxPercent) {
            this.setPercentageIndex((maxY - shownPercentage) / (1.0f - shownPercentage));
        }
        if (minY < minPercent) {
            this.setPercentageIndex(minY / (1.0f - shownPercentage));
        }
    }
    
    public int getScrollBarSize() {
        return this.scrollBarSize;
    }
}
