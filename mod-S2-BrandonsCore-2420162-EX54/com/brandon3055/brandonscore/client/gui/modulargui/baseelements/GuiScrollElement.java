// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.brandonscore.client.gui.modulargui.baseelements;

import com.brandon3055.brandonscore.client.gui.modulargui.lib.IGuiEventDispatcher;
import com.brandon3055.brandonscore.lib.ScissorHelper;
import net.minecraft.client.Minecraft;
import com.brandon3055.brandonscore.client.gui.modulargui.lib.GuiEvent;
import java.io.IOException;
import com.brandon3055.brandonscore.utils.DataUtils;
import java.util.Iterator;
import java.util.Collection;
import com.google.common.collect.ImmutableList;
import net.minecraft.client.gui.GuiScreen;
import java.util.LinkedList;
import java.awt.Rectangle;
import java.awt.Insets;
import com.brandon3055.brandonscore.client.gui.modulargui.lib.IGuiEventListener;
import com.brandon3055.brandonscore.client.gui.modulargui.MGuiElementBase;

public class GuiScrollElement extends MGuiElementBase<GuiScrollElement> implements IGuiEventListener
{
    public static final String DEFAULT_SCROLL_BAR_GROUP = "GuiScrollElement_Default_Scroll_Bars";
    protected int listSpacing;
    protected int verticalScrollPos;
    protected int horizontalScrollPos;
    protected int animSpeed;
    protected Insets defaultInsets;
    protected boolean smoothScroll;
    protected boolean enableVerticalScroll;
    protected boolean useAbsoluteElementSize;
    protected boolean enableHorizontalScroll;
    protected boolean scrollBarExclusionMode;
    protected ListMode listMode;
    protected Rectangle scrollBounds;
    protected MGuiElementBase backgroundElement;
    protected GuiSlideControl verticalScrollBar;
    protected GuiSlideControl horizontalScrollBar;
    protected LinkedList<MGuiElementBase> scrollingElements;
    protected LinkedList<MGuiElementBase> foregroundElements;
    protected LinkedList<MGuiElementBase> backgroundElements;
    
    public GuiScrollElement() {
        this.listSpacing = 0;
        this.verticalScrollPos = 0;
        this.horizontalScrollPos = 0;
        this.animSpeed = 1;
        this.defaultInsets = new Insets(0, 0, 0, 0);
        this.smoothScroll = false;
        this.enableVerticalScroll = true;
        this.useAbsoluteElementSize = false;
        this.enableHorizontalScroll = true;
        this.scrollBarExclusionMode = true;
        this.listMode = ListMode.DISABLED;
        this.scrollBounds = new Rectangle();
        this.backgroundElement = null;
        this.verticalScrollBar = null;
        this.horizontalScrollBar = null;
        this.scrollingElements = new LinkedList<MGuiElementBase>();
        this.foregroundElements = new LinkedList<MGuiElementBase>();
        this.backgroundElements = new LinkedList<MGuiElementBase>();
    }
    
    public GuiScrollElement(final int xPos, final int yPos) {
        super(xPos, yPos);
        this.listSpacing = 0;
        this.verticalScrollPos = 0;
        this.horizontalScrollPos = 0;
        this.animSpeed = 1;
        this.defaultInsets = new Insets(0, 0, 0, 0);
        this.smoothScroll = false;
        this.enableVerticalScroll = true;
        this.useAbsoluteElementSize = false;
        this.enableHorizontalScroll = true;
        this.scrollBarExclusionMode = true;
        this.listMode = ListMode.DISABLED;
        this.scrollBounds = new Rectangle();
        this.backgroundElement = null;
        this.verticalScrollBar = null;
        this.horizontalScrollBar = null;
        this.scrollingElements = new LinkedList<MGuiElementBase>();
        this.foregroundElements = new LinkedList<MGuiElementBase>();
        this.backgroundElements = new LinkedList<MGuiElementBase>();
    }
    
    public GuiScrollElement(final int xPos, final int yPos, final int xSize, final int ySize) {
        super(xPos, yPos, xSize, ySize);
        this.listSpacing = 0;
        this.verticalScrollPos = 0;
        this.horizontalScrollPos = 0;
        this.animSpeed = 1;
        this.defaultInsets = new Insets(0, 0, 0, 0);
        this.smoothScroll = false;
        this.enableVerticalScroll = true;
        this.useAbsoluteElementSize = false;
        this.enableHorizontalScroll = true;
        this.scrollBarExclusionMode = true;
        this.listMode = ListMode.DISABLED;
        this.scrollBounds = new Rectangle();
        this.backgroundElement = null;
        this.verticalScrollBar = null;
        this.horizontalScrollBar = null;
        this.scrollingElements = new LinkedList<MGuiElementBase>();
        this.foregroundElements = new LinkedList<MGuiElementBase>();
        this.backgroundElements = new LinkedList<MGuiElementBase>();
    }
    
    @Override
    public void reloadElement() {
        super.reloadElement();
        this.resetScrollPositions();
        this.updateScrollElement();
        this.resetScrollPositions();
    }
    
    public GuiScrollElement setAllowedScrollAxes(final boolean vertical, final boolean horizontal) {
        this.enableVerticalScroll = vertical;
        this.enableHorizontalScroll = horizontal;
        return this;
    }
    
    public GuiScrollElement setVerticalScrollBar(final GuiSlideControl verticalScrollBar) {
        if (this.verticalScrollBar != null) {
            this.removeChild(this.verticalScrollBar);
        }
        (this.verticalScrollBar = verticalScrollBar).setListener(this);
        this.addChild(this.verticalScrollBar);
        return this;
    }
    
    public GuiSlideControl getVerticalScrollBar() {
        this.validateScrollBarExistence();
        return this.verticalScrollBar;
    }
    
    public GuiScrollElement setHorizontalScrollBar(final GuiSlideControl horizontalScrollBar) {
        if (this.horizontalScrollBar != null) {
            this.removeChild(this.horizontalScrollBar);
        }
        (this.horizontalScrollBar = horizontalScrollBar).setListener(this);
        this.addChild(this.horizontalScrollBar);
        return this;
    }
    
    public GuiSlideControl getHorizontalScrollBar() {
        this.validateScrollBarExistence();
        return this.horizontalScrollBar;
    }
    
    public GuiScrollElement setScrollBarExclusionMode(final boolean scrollBarExclusionMode) {
        this.scrollBarExclusionMode = scrollBarExclusionMode;
        return this;
    }
    
    public GuiScrollElement setSmoothScroll(final boolean smoothScroll, final int speed) {
        this.smoothScroll = smoothScroll;
        this.animSpeed = speed;
        return this;
    }
    
    public GuiScrollElement useAbsoluteElementSize(final boolean useAbsoluteElementSize) {
        this.useAbsoluteElementSize = useAbsoluteElementSize;
        return this;
    }
    
    public GuiScrollElement setStandardScrollBehavior() {
        this.validateScrollBarExistence();
        this.verticalScrollBar.setParentScroll(true);
        this.verticalScrollBar.allowMiddleClickDrag(true);
        this.verticalScrollBar.clearScrollChecks();
        this.verticalScrollBar.addScrollCheck((slider, mouseX, mouseY) -> slider.isMouseOver(mouseX, mouseY) || !GuiScreen.func_146272_n());
        this.horizontalScrollBar.setParentScroll(true);
        this.horizontalScrollBar.allowMiddleClickDrag(true);
        this.horizontalScrollBar.clearScrollChecks();
        this.horizontalScrollBar.addScrollCheck((slider, mouseX, mouseY) -> slider.isMouseOver(mouseX, mouseY) || GuiScreen.func_146272_n());
        return this;
    }
    
    @Override
    public GuiScrollElement setInsets(final int top, final int left, final int bottom, final int right) {
        this.defaultInsets.set(top, left, bottom, right);
        return super.setInsets(top, left, bottom, right);
    }
    
    @Override
    public GuiScrollElement setInsets(final Insets insets) {
        this.defaultInsets = new Insets(insets.top, insets.left, insets.bottom, insets.right);
        return super.setInsets(insets);
    }
    
    public GuiScrollElement addElement(final MGuiElementBase element) {
        this.scrollingElements.add(element);
        super.addChild(element);
        this.updateScrollElement();
        return this;
    }
    
    public GuiScrollElement removeElement(final MGuiElementBase element) {
        this.removeChild(element);
        this.updateScrollElement();
        return this;
    }
    
    @Override
    public <C extends MGuiElementBase> C removeChild(final C child) {
        this.scrollingElements.remove(child);
        this.backgroundElements.remove(child);
        return super.removeChild(child);
    }
    
    @Override
    public final <C extends MGuiElementBase> C addChild(final C child) {
        this.foregroundElements.add(child);
        return super.addChild(child);
    }
    
    public <C extends MGuiElementBase> C addBackgroundChild(final C child) {
        this.backgroundElements.add(child);
        return super.addChild(child);
    }
    
    public void clearElements() {
        this.scrollingElements.forEach(x$0 -> super.removeChild(x$0));
        this.scrollingElements.clear();
        this.updateScrollElement();
    }
    
    public ImmutableList<MGuiElementBase> getScrollingElements() {
        return (ImmutableList<MGuiElementBase>)ImmutableList.copyOf((Collection)this.scrollingElements);
    }
    
    protected int elementXSize(final MGuiElementBase element) {
        if (this.useAbsoluteElementSize) {
            return element.getEnclosingRect().width;
        }
        return element.xSize();
    }
    
    protected int elementYSize(final MGuiElementBase element) {
        if (this.useAbsoluteElementSize) {
            return element.getEnclosingRect().height;
        }
        return element.ySize();
    }
    
    public void updateScrollElement() {
        if (this.listMode != ListMode.DISABLED) {
            int lastPos = this.listMode.horizontal() ? this.getInsetRect().x : this.getInsetRect().y;
            for (final MGuiElementBase element : this.scrollingElements) {
                if (element.isEnabled()) {
                    if (element == this.backgroundElement) {
                        continue;
                    }
                    if (this.listMode.horizontal()) {
                        if (this.listMode.lockPos()) {
                            element.setYPos(this.getInsetRect().y);
                        }
                        if (this.listMode.lockWidth()) {
                            element.setYSize(this.getInsetRect().height);
                        }
                        element.setXPos(lastPos);
                        lastPos += this.elementXSize(element) + this.listSpacing;
                    }
                    else {
                        if (this.listMode.lockPos()) {
                            element.setXPos(this.getInsetRect().x);
                        }
                        if (this.listMode.lockWidth()) {
                            element.setXSize(this.getInsetRect().width);
                        }
                        element.setYPos(lastPos);
                        lastPos += this.elementYSize(element) + this.listSpacing;
                    }
                }
            }
        }
        this.updateScrollBounds();
        this.updateScrollbars();
        if (this.backgroundElement != null) {
            this.backgroundElement.setPosAndSize(this.scrollBounds);
        }
    }
    
    protected void updateScrollBounds() {
        int xMax;
        int xMin = xMax = this.getInsetRect().x;
        int yMax;
        int yMin = yMax = this.getInsetRect().y;
        if (DataUtils.firstMatch(this.scrollingElements, elementBase -> elementBase.isEnabled() || elementBase != this.backgroundElement) == null) {
            xMin = this.xPos();
            xMax = this.maxXPos();
            yMin = this.yPos();
            yMax = this.maxYPos();
        }
        else {
            for (final MGuiElementBase element : this.scrollingElements) {
                if (element.isEnabled()) {
                    if (element == this.backgroundElement) {
                        continue;
                    }
                    final Rectangle rect = element.getEnclosingRect();
                    if (rect.x < xMin) {
                        xMin = (int)rect.getX();
                    }
                    if (rect.getMaxX() > xMax) {
                        xMax = (int)rect.getMaxX();
                    }
                    if (rect.y < yMin) {
                        yMin = (int)rect.getY();
                    }
                    if (rect.getMaxY() <= yMax) {
                        continue;
                    }
                    yMax = (int)rect.getMaxY();
                }
            }
        }
        this.scrollBounds.setBounds(xMin, yMin, xMax - xMin, yMax - yMin);
    }
    
    public void updateScrollbars() {
        this.validateScrollBarExistence();
        this.setInsets(this.defaultInsets.top, this.defaultInsets.left, this.defaultInsets.bottom, this.defaultInsets.right);
        double verticalMinScroll = Math.min(0, this.scrollBounds.y - this.getInsetRect().y);
        double verticalMaxScroll = Math.max(0.0, this.scrollBounds.getMaxY() - this.getInsetRect().getMaxY());
        final boolean vertNoExc = Math.abs(verticalMinScroll) + Math.abs(verticalMaxScroll) <= 0.0;
        double horizontalMinScroll = Math.min(0, this.scrollBounds.x - this.getInsetRect().x);
        double horizontalMaxScroll = Math.max(0.0, this.scrollBounds.getMaxX() - this.getInsetRect().getMaxX());
        final boolean hozNoExc = Math.abs(horizontalMinScroll) + Math.abs(horizontalMaxScroll) <= 0.0;
        verticalMinScroll = Math.min(0, this.scrollBounds.y - this.getInsetRect().y);
        verticalMaxScroll = Math.max(0.0, this.scrollBounds.getMaxY() - this.getInsetRect().getMaxY());
        final boolean vertExc = Math.abs(verticalMinScroll) + Math.abs(verticalMaxScroll) <= 0.0;
        horizontalMinScroll = Math.min(0, this.scrollBounds.x - this.getInsetRect().x);
        horizontalMaxScroll = Math.max(0.0, this.scrollBounds.getMaxX() - this.getInsetRect().getMaxX());
        final boolean hozExc = Math.abs(horizontalMinScroll) + Math.abs(horizontalMaxScroll) <= 0.0;
        boolean canDisVert = vertExc || !this.enableVerticalScroll;
        boolean canDisHoz = hozExc || !this.enableHorizontalScroll;
        if (!canDisVert && vertNoExc) {
            canDisVert = (canDisHoz || hozNoExc);
        }
        if (!canDisHoz && hozNoExc) {
            canDisHoz = canDisVert;
        }
        this.verticalScrollBar.setEnabled(!canDisVert);
        this.horizontalScrollBar.setEnabled(!canDisHoz && this.enableHorizontalScroll);
        this.setInsets(this.defaultInsets.top, this.defaultInsets.left, this.defaultInsets.bottom, this.defaultInsets.right);
        this.updateScrollbarExclusion();
        if ((!this.verticalScrollBar.isEnabled() || this.verticalScrollBar.isHidden()) && this.horizontalScrollBar.isEnabled() && this.horizontalScrollBar.isInGroup("GuiScrollElement_Default_Scroll_Bars")) {
            this.horizontalScrollBar.setXSize(this.xSize()).setYPos(this.maxYPos() - this.horizontalScrollBar.ySize()).updateElements();
        }
        else if (this.horizontalScrollBar.isInGroup("GuiScrollElement_Default_Scroll_Bars")) {
            this.horizontalScrollBar.setXSize(this.xSize() - this.verticalScrollBar.xSize()).setYPos(this.maxYPos() - this.horizontalScrollBar.ySize()).updateElements();
        }
        if ((!this.horizontalScrollBar.isEnabled() || this.horizontalScrollBar.isHidden()) && this.verticalScrollBar.isEnabled() && this.verticalScrollBar.isInGroup("GuiScrollElement_Default_Scroll_Bars")) {
            this.verticalScrollBar.setYSize(this.ySize()).setXPos(this.maxXPos() - this.verticalScrollBar.xSize()).updateElements();
        }
        else if (this.verticalScrollBar.isInGroup("GuiScrollElement_Default_Scroll_Bars")) {
            this.verticalScrollBar.setYSize(this.ySize() - this.horizontalScrollBar.ySize()).setXPos(this.maxXPos() - this.verticalScrollBar.xSize()).updateElements();
        }
        final double contentHeight = Math.abs(verticalMinScroll) + this.getInsetRect().height + Math.abs(verticalMaxScroll);
        this.verticalScrollBar.setRange(verticalMinScroll, verticalMaxScroll);
        this.verticalScrollBar.setScaledSliderSize(this.getInsetRect().height / contentHeight);
        this.verticalScrollBar.updatePos(this.verticalScrollPos, false);
        final double contentWidth = Math.abs(horizontalMinScroll) + this.getInsetRect().width + Math.abs(horizontalMaxScroll);
        this.horizontalScrollBar.setRange(horizontalMinScroll, horizontalMaxScroll);
        this.horizontalScrollBar.setScaledSliderSize(this.getInsetRect().width / contentWidth);
        this.horizontalScrollBar.updatePos(this.horizontalScrollPos, false);
    }
    
    protected void updateScrollbarExclusion() {
        if (this.scrollBarExclusionMode) {
            if (this.verticalScrollBar.isEnabled() && !this.verticalScrollBar.isHidden()) {
                if (this.verticalScrollBar.getRect().getCenterX() > this.getRect().getCenterX()) {
                    if (this.getInsetRect().getMaxX() > this.verticalScrollBar.xPos()) {
                        this.getInsets().right = this.maxXPos() - this.verticalScrollBar.xPos();
                    }
                }
                else if (this.getInsetRect().getX() < this.verticalScrollBar.maxXPos()) {
                    this.getInsets().left = this.verticalScrollBar.maxXPos() - this.xPos();
                }
            }
            if (this.horizontalScrollBar.isEnabled() && !this.horizontalScrollBar.isHidden()) {
                if (this.horizontalScrollBar.getRect().getCenterY() > this.getRect().getCenterY()) {
                    if (this.getInsetRect().getMaxY() > this.horizontalScrollBar.yPos()) {
                        this.getInsets().bottom = this.maxYPos() - this.horizontalScrollBar.yPos();
                    }
                }
                else if (this.getInsetRect().getY() < this.horizontalScrollBar.maxYPos()) {
                    this.getInsets().top = this.horizontalScrollBar.maxYPos() - this.yPos();
                }
            }
        }
    }
    
    private void validateScrollBarExistence() {
        if (this.verticalScrollBar == null) {
            this.setVerticalScrollBar(new GuiSlideControl(GuiSlideControl.SliderRotation.VERTICAL).setPos(this.maxXPos() - 10, this.yPos()).setSize(10, this.ySize() - 10).setDefaultBackground(-16777216, -1).setDefaultSlider(-6250336, -9408400));
            this.verticalScrollBar.addToGroup("GuiScrollElement_Default_Scroll_Bars");
        }
        if (this.horizontalScrollBar == null) {
            this.setHorizontalScrollBar(new GuiSlideControl().setPos(this.xPos(), this.maxYPos() - 10).setSize(this.xSize() - 10, 10).setDefaultBackground(-16777216, -1).setDefaultSlider(-6250336, -9408400));
            this.horizontalScrollBar.addToGroup("GuiScrollElement_Default_Scroll_Bars");
        }
    }
    
    public void resetScrollPositions() {
        this.validateScrollBarExistence();
        this.verticalScrollBar.updatePos(0.0);
        this.horizontalScrollBar.updatePos(0.0);
    }
    
    @Override
    public boolean mouseClicked(final int mouseX, final int mouseY, final int mouseButton) throws IOException {
        if (this.getInsetRect().contains(mouseX, mouseY)) {
            for (final MGuiElementBase element : this.scrollingElements) {
                if (element.isEnabled() && element.mouseClicked(mouseX, mouseY, mouseButton)) {
                    return true;
                }
            }
        }
        for (final MGuiElementBase element : this.foregroundElements) {
            if (element.isEnabled() && !this.scrollingElements.contains(element) && element.mouseClicked(mouseX, mouseY, mouseButton)) {
                return true;
            }
        }
        return false;
    }
    
    @Override
    public boolean mouseClickMove(final int mouseX, final int mouseY, final int clickedMouseButton, final long timeSinceLastClick) {
        for (final MGuiElementBase element : this.scrollingElements) {
            if (element.isEnabled() && element.mouseClickMove(mouseX, mouseY, clickedMouseButton, timeSinceLastClick)) {
                return true;
            }
        }
        for (final MGuiElementBase element : this.foregroundElements) {
            if (element.isEnabled() && !this.scrollingElements.contains(element) && element.mouseClickMove(mouseX, mouseY, clickedMouseButton, timeSinceLastClick)) {
                return true;
            }
        }
        return false;
    }
    
    @Override
    public boolean handleMouseScroll(final int mouseX, final int mouseY, final int scrollDirection) {
        for (final MGuiElementBase element : this.scrollingElements) {
            if (element.isEnabled() && element.handleMouseScroll(mouseX, mouseY, scrollDirection)) {
                return true;
            }
        }
        for (final MGuiElementBase element : this.foregroundElements) {
            if (element.isEnabled() && !this.scrollingElements.contains(element) && element.handleMouseScroll(mouseX, mouseY, scrollDirection)) {
                return true;
            }
        }
        return false;
    }
    
    @Override
    public void onMGuiEvent(final GuiEvent event, final MGuiElementBase eventSource) {
        int xAdjustment = 0;
        int yAdjustment = 0;
        if (eventSource == this.verticalScrollBar) {
            yAdjustment = this.verticalScrollPos - (int)this.verticalScrollBar.getPosition();
            this.verticalScrollPos = (int)this.verticalScrollBar.getPosition();
        }
        else if (eventSource == this.horizontalScrollBar) {
            xAdjustment = this.horizontalScrollPos - (int)this.horizontalScrollBar.getPosition();
            this.horizontalScrollPos = (int)this.horizontalScrollBar.getPosition();
        }
        for (final MGuiElementBase scrollableElement : this.scrollingElements) {
            if (this.smoothScroll) {
                scrollableElement.translateAnim(xAdjustment, yAdjustment, this.animSpeed);
            }
            else {
                scrollableElement.translate(xAdjustment, yAdjustment);
            }
        }
    }
    
    public GuiScrollElement setListMode(final ListMode listMode) {
        this.listMode = listMode;
        if (listMode != ListMode.DISABLED) {
            this.setAllowedScrollAxes(!listMode.horizontal(), listMode.horizontal());
        }
        return this;
    }
    
    public GuiScrollElement setListSpacing(final int listSpacing) {
        this.listSpacing = listSpacing;
        return this;
    }
    
    public GuiScrollElement applyBackgroundElement(final MGuiElementBase backgroundElement) {
        if (this.backgroundElement != null) {
            this.removeChild(this.backgroundElement);
        }
        this.addElement(this.backgroundElement = backgroundElement);
        this.updateScrollElement();
        return this;
    }
    
    @Override
    public void renderElement(final Minecraft minecraft, final int mouseX, final int mouseY, final float partialTicks) {
        for (final MGuiElementBase element : this.backgroundElements) {
            if (element.isEnabled()) {
                element.renderElement(minecraft, mouseX, mouseY, partialTicks);
            }
        }
        final double xPos = this.getInsetRect().x;
        final double yPos = this.getInsetRect().y;
        final double xSize = this.getInsetRect().width;
        final double ySize = this.getInsetRect().height;
        final double yResScale = minecraft.field_71440_d / (double)this.screenHeight;
        final double xResScale = minecraft.field_71443_c / (double)this.screenWidth;
        final double scaledWidth = xSize * xResScale;
        final double scaledHeight = ySize * yResScale;
        final int x = (int)(xPos * xResScale);
        final int y = (int)(minecraft.field_71440_d - yPos * yResScale - scaledHeight);
        ScissorHelper.pushScissor(x, y, (int)scaledWidth, (int)scaledHeight);
        if (this.backgroundElement != null) {
            this.backgroundElement.renderElement(minecraft, mouseX, mouseY, partialTicks);
        }
        for (final MGuiElementBase element2 : this.scrollingElements) {
            if (element2.isEnabled() && element2 != this.backgroundElement) {
                element2.renderElement(minecraft, mouseX, mouseY, partialTicks);
            }
        }
        ScissorHelper.popScissor();
        for (final MGuiElementBase element2 : this.foregroundElements) {
            if (element2.isEnabled() && !this.scrollingElements.contains(element2)) {
                element2.renderElement(minecraft, mouseX, mouseY, partialTicks);
            }
        }
    }
    
    @Override
    protected void addDefaultListener(final MGuiElementBase childElement) {
        if (childElement instanceof IGuiEventDispatcher && ((IGuiEventDispatcher)childElement).getListener() == null) {
            if (this.getParent() instanceof IGuiEventListener) {
                ((IGuiEventDispatcher)childElement).setListener((IGuiEventListener)this.getParent());
            }
            else if (this.modularGui instanceof IGuiEventListener) {
                ((IGuiEventDispatcher)childElement).setListener((IGuiEventListener)this.modularGui);
            }
        }
    }
    
    @Override
    public Rectangle addBoundsToRect(final Rectangle enclosingRect) {
        final int enRectMaxX = (int)enclosingRect.getMaxX();
        final int enRectMaxY = (int)enclosingRect.getMaxY();
        if (this.getRect().x < enclosingRect.x) {
            enclosingRect.x = this.getRect().x;
            enclosingRect.width = enRectMaxX - enclosingRect.x;
        }
        if (this.getRect().getMaxX() > enRectMaxX) {
            enclosingRect.width = (int)this.getRect().getMaxX() - enclosingRect.x;
        }
        if (this.getRect().y < enclosingRect.y) {
            enclosingRect.y = this.getRect().y;
            enclosingRect.height = enRectMaxY - enclosingRect.y;
        }
        if (this.getRect().getMaxY() > enRectMaxY) {
            enclosingRect.height = (int)this.getRect().getMaxY() - enclosingRect.y;
        }
        for (final MGuiElementBase element : this.childElements) {
            if (!this.scrollingElements.contains(element)) {
                element.addBoundsToRect(enclosingRect);
            }
        }
        return enclosingRect;
    }
    
    @Override
    public boolean allowMouseOver(final MGuiElementBase elementRequesting, final int mouseX, final int mouseY) {
        if (this.scrollingElements.contains(elementRequesting)) {
            return this.getInsetRect().contains(mouseX, mouseY);
        }
        return super.allowMouseOver(elementRequesting, mouseX, mouseY);
    }
    
    @Override
    public void xSizeChanged(final MGuiElementBase elementChanged) {
        if (this.scrollingElements.contains(elementChanged) && elementChanged.reportXSizeChange) {
            final int vsp = this.verticalScrollPos;
            final int hsp = this.horizontalScrollPos;
            this.resetScrollPositions();
            this.updateScrollElement();
            this.resetScrollPositions();
            this.verticalScrollBar.updatePos(vsp);
            this.horizontalScrollBar.updatePos(hsp);
        }
    }
    
    @Override
    public void ySizeChanged(final MGuiElementBase elementChanged) {
        if (this.scrollingElements.contains(elementChanged) && elementChanged.reportYSizeChange) {
            final int vsp = this.verticalScrollPos;
            final int hsp = this.horizontalScrollPos;
            this.resetScrollPositions();
            this.updateScrollBounds();
            this.updateScrollElement();
            this.resetScrollPositions();
            this.verticalScrollBar.updatePos(vsp);
            this.horizontalScrollBar.updatePos(hsp);
        }
    }
    
    public Rectangle getScrollBounds() {
        return this.scrollBounds;
    }
    
    public enum ListMode
    {
        DISABLED(false, false, false), 
        VERTICAL(false, false, false), 
        VERT_LOCK_POS(false, false, true), 
        VERT_LOCK_POS_WIDTH(false, true, true), 
        HORIZONTAL(true, false, false), 
        HORIZ_LOCK_POS(true, false, true), 
        HORIZ_LOCK_POS_HEIGHT(true, true, true);
        
        private final boolean horizontal;
        private final boolean lockWidth;
        private final boolean lockPos;
        
        private ListMode(final boolean horizontal, final boolean lockWidth, final boolean lockPos) {
            this.horizontal = horizontal;
            this.lockWidth = lockWidth;
            this.lockPos = lockPos;
        }
        
        public boolean horizontal() {
            return this.horizontal;
        }
        
        public boolean lockPos() {
            return this.lockPos;
        }
        
        public boolean lockWidth() {
            return this.lockWidth;
        }
    }
}
