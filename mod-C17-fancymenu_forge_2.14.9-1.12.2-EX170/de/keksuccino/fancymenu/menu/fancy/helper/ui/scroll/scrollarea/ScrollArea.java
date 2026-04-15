// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.fancymenu.menu.fancy.helper.ui.scroll.scrollarea;

import org.apache.logging.log4j.LogManager;
import de.keksuccino.konkrete.input.MouseInput;
import java.util.Iterator;
import java.util.Collection;
import java.util.function.Consumer;
import de.keksuccino.fancymenu.menu.fancy.helper.ui.compat.RenderSystem;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.Minecraft;
import de.keksuccino.fancymenu.menu.fancy.helper.ui.compat.AbstractGui;
import java.util.ArrayList;
import de.keksuccino.fancymenu.menu.fancy.helper.ui.scroll.scrollarea.entry.ScrollAreaEntry;
import java.util.List;
import java.awt.Color;
import de.keksuccino.fancymenu.menu.fancy.helper.ui.scroll.scrollbar.ScrollBar;
import org.apache.logging.log4j.Logger;
import de.keksuccino.fancymenu.menu.fancy.helper.ui.UIBase;

public class ScrollArea extends UIBase
{
    private static final Logger LOGGER;
    public ScrollBar verticalScrollBar;
    public ScrollBar horizontalScrollBar;
    protected int x;
    protected int y;
    protected int width;
    protected int height;
    public Color backgroundColor;
    public Color borderColor;
    protected int borderThickness;
    public boolean makeEntriesWidthOfArea;
    public boolean minimumEntryWidthIsAreaWidth;
    protected List<ScrollAreaEntry> entries;
    public int overriddenTotalScrollWidth;
    public int overriddenTotalScrollHeight;
    public boolean correctYOnAddingRemovingEntries;
    
    public ScrollArea(final int x, final int y, final int width, final int height) {
        this.backgroundColor = ScrollArea.AREA_BACKGROUND_COLOR;
        this.borderColor = ScrollArea.ELEMENT_BORDER_COLOR_IDLE;
        this.borderThickness = 1;
        this.makeEntriesWidthOfArea = false;
        this.minimumEntryWidthIsAreaWidth = true;
        this.entries = new ArrayList<ScrollAreaEntry>();
        this.overriddenTotalScrollWidth = -1;
        this.overriddenTotalScrollHeight = -1;
        this.setX(x, this.correctYOnAddingRemovingEntries = true);
        this.setY(y, true);
        this.setWidth(width, true);
        this.setHeight(height, true);
        (this.verticalScrollBar = new ScrollBar(ScrollBar.ScrollBarDirection.VERTICAL, 5, 40, 0, 0, 0, 0, ScrollArea.SCROLL_GRABBER_IDLE_COLOR, ScrollArea.SCROLL_GRABBER_HOVER_COLOR)).setScrollWheelAllowed(true);
        this.horizontalScrollBar = new ScrollBar(ScrollBar.ScrollBarDirection.HORIZONTAL, 40, 5, 0, 0, 0, 0, ScrollArea.SCROLL_GRABBER_IDLE_COLOR, ScrollArea.SCROLL_GRABBER_HOVER_COLOR);
        this.updateScrollArea();
    }
    
    public void render(final int mouseX, final int mouseY, final float partial) {
        this.updateScrollArea();
        this.updateWheelScrollSpeed();
        this.resetScrollOnFit();
        this.renderBackground(mouseX, mouseY, partial);
        this.renderEntries(mouseX, mouseY, partial);
        this.renderBorder(mouseX, mouseY, partial);
        if (this.verticalScrollBar.active) {
            this.verticalScrollBar.render();
        }
        if (this.horizontalScrollBar.active) {
            this.horizontalScrollBar.render();
        }
    }
    
    public void renderBackground(final int mouseX, final int mouseY, final float partial) {
        AbstractGui.fill(this.getInnerX(), this.getInnerY(), this.getInnerX() + this.getInnerWidth(), this.getInnerY() + this.getInnerHeight(), this.backgroundColor.getRGB());
    }
    
    public void renderBorder(final int mouseX, final int mouseY, final float partial) {
        UIBase.renderBorder(this.getXWithBorder(), this.getYWithBorder(), this.getXWithBorder() + this.getWidthWithBorder(), this.getYWithBorder() + this.getHeightWithBorder(), this.getBorderThickness(), this.borderColor, true, true, true, true);
    }
    
    public void renderEntries(final int mouseX, final int mouseY, final float partial) {
        final Minecraft mc = Minecraft.func_71410_x();
        final ScaledResolution res = new ScaledResolution(mc);
        final double scaleW = mc.field_71443_c / res.func_78327_c();
        final double scaleH = mc.field_71440_d / res.func_78324_d();
        final int sciBottomY = this.getInnerY() + this.getInnerHeight();
        RenderSystem.enableScissor((int)(this.getInnerX() * scaleW), (int)(mc.field_71440_d - sciBottomY * scaleH), (int)(this.getInnerWidth() * scaleW), (int)(this.getInnerHeight() * scaleH));
        this.updateEntries(entry -> {
            int cachedWidth = -1;
            if (this.minimumEntryWidthIsAreaWidth) {
                cachedWidth = entry.getWidth();
                if (cachedWidth < this.getInnerWidth()) {
                    entry.setWidth(this.getInnerWidth());
                }
            }
            entry.render(mouseX, mouseY, partial);
            if (cachedWidth != -1) {
                entry.setWidth(cachedWidth);
            }
            return;
        });
        RenderSystem.disableScissor();
    }
    
    public int getEntryRenderOffsetX() {
        return this.getEntryRenderOffsetX((float)this.getTotalScrollWidth());
    }
    
    public int getEntryRenderOffsetY() {
        return this.getEntryRenderOffsetY((float)this.getTotalScrollHeight());
    }
    
    public int getEntryRenderOffsetX(final float totalScrollWidth) {
        return -(int)(totalScrollWidth / 100.0f * (this.horizontalScrollBar.getScroll() * 100.0f));
    }
    
    public int getEntryRenderOffsetY(final float totalScrollHeight) {
        return -(int)(totalScrollHeight / 100.0f * (this.verticalScrollBar.getScroll() * 100.0f));
    }
    
    public int getTotalScrollWidth() {
        if (this.overriddenTotalScrollWidth != -1) {
            return this.overriddenTotalScrollWidth;
        }
        return Math.max(0, this.getTotalEntryWidth() - this.getInnerWidth());
    }
    
    public int getTotalScrollHeight() {
        if (this.overriddenTotalScrollHeight != -1) {
            return this.overriddenTotalScrollHeight;
        }
        return Math.max(0, this.getTotalEntryHeight() - this.getInnerHeight());
    }
    
    public void updateEntries(final Consumer<ScrollAreaEntry> doAfterEachEntryUpdate) {
        try {
            int index = 0;
            int y = this.getInnerY();
            final List<ScrollAreaEntry> l = new ArrayList<ScrollAreaEntry>(this.entries);
            for (final ScrollAreaEntry e : l) {
                e.index = index;
                e.setX(this.getInnerX() + this.getEntryRenderOffsetX());
                e.setY(y + this.getEntryRenderOffsetY());
                if (this.makeEntriesWidthOfArea) {
                    e.setWidth(this.getInnerWidth());
                }
                if (doAfterEachEntryUpdate != null) {
                    doAfterEachEntryUpdate.accept(e);
                }
                ++index;
                y += e.getHeight();
            }
        }
        catch (final Exception e2) {
            e2.printStackTrace();
        }
    }
    
    public void updateScrollArea() {
        this.verticalScrollBar.scrollAreaStartX = this.getInnerX() + 1;
        this.verticalScrollBar.scrollAreaStartY = this.getInnerY() + 1;
        this.verticalScrollBar.scrollAreaEndX = this.getInnerX() + this.getInnerWidth() - 1;
        this.verticalScrollBar.scrollAreaEndY = this.getInnerY() + this.getInnerHeight() - this.horizontalScrollBar.grabberHeight - 2;
        this.horizontalScrollBar.scrollAreaStartX = this.getInnerX() + 1;
        this.horizontalScrollBar.scrollAreaStartY = this.getInnerY() + 1;
        this.horizontalScrollBar.scrollAreaEndX = this.getInnerX() + this.getInnerWidth() - this.verticalScrollBar.grabberWidth - 2;
        this.horizontalScrollBar.scrollAreaEndY = this.getInnerY() + this.getInnerHeight() - 1;
    }
    
    public void updateWheelScrollSpeed() {
        this.verticalScrollBar.setWheelScrollSpeed(1.0f / (this.getTotalScrollHeight() / 500.0f));
    }
    
    public void resetScrollOnFit() {
        if (this.getTotalEntryWidth() <= this.getInnerWidth()) {
            this.horizontalScrollBar.setScroll(0.0f);
        }
        if (this.getTotalEntryHeight() <= this.getInnerHeight()) {
            this.verticalScrollBar.setScroll(0.0f);
        }
    }
    
    public void correctYScrollAfterAddingOrRemovingEntries(final boolean removed, final ScrollAreaEntry... addedOrRemovedEntries) {
        if (addedOrRemovedEntries != null && addedOrRemovedEntries.length > 0) {
            int totalHeightRemovedAdded = 0;
            for (final ScrollAreaEntry e : addedOrRemovedEntries) {
                totalHeightRemovedAdded += e.getHeight();
            }
            float oldTotalScrollHeight;
            if (!removed) {
                oldTotalScrollHeight = (float)(this.getTotalScrollHeight() - totalHeightRemovedAdded);
            }
            else {
                oldTotalScrollHeight = (float)(this.getTotalScrollHeight() + totalHeightRemovedAdded);
            }
            final int yOld = this.getEntryRenderOffsetY(oldTotalScrollHeight);
            final int yNew = this.getEntryRenderOffsetY();
            final int yDiff = Math.max(yOld, yNew) - Math.min(yOld, yNew);
            if (this.getTotalScrollHeight() <= 0) {
                return;
            }
            float scrollDiff = Math.max(0.0f, Math.min(1.0f, yDiff / (float)this.getTotalScrollHeight()));
            if (!removed) {
                scrollDiff = -scrollDiff;
            }
            this.verticalScrollBar.setScroll(this.verticalScrollBar.getScroll() + scrollDiff);
        }
    }
    
    public boolean isMouseInteractingWithGrabbers() {
        return this.verticalScrollBar.isGrabberGrabbed() || this.verticalScrollBar.isGrabberHovered() || this.horizontalScrollBar.isGrabberGrabbed() || this.horizontalScrollBar.isGrabberHovered();
    }
    
    public void setX(final int x, final boolean respectBorder) {
        this.x = x;
        if (respectBorder) {
            this.x += this.borderThickness;
        }
    }
    
    public void setX(final int x) {
        this.setX(x, true);
    }
    
    public int getInnerX() {
        return this.x;
    }
    
    public int getXWithBorder() {
        return this.x - this.borderThickness;
    }
    
    public void setY(final int y, final boolean respectBorder) {
        this.y = y;
        if (respectBorder) {
            this.y += this.borderThickness;
        }
    }
    
    public void setY(final int y) {
        this.setY(y, true);
    }
    
    public int getInnerY() {
        return this.y;
    }
    
    public int getYWithBorder() {
        return this.y - this.borderThickness;
    }
    
    public void setWidth(final int width, final boolean respectBorder) {
        this.width = width;
        if (respectBorder) {
            this.width -= this.borderThickness * 2;
        }
    }
    
    public void setWidth(final int width) {
        this.setWidth(width, true);
    }
    
    public int getInnerWidth() {
        return this.width;
    }
    
    public int getWidthWithBorder() {
        return this.width + this.borderThickness * 2;
    }
    
    public void setHeight(final int height, final boolean respectBorder) {
        this.height = height;
        if (respectBorder) {
            this.height -= this.borderThickness * 2;
        }
    }
    
    public void setHeight(final int height) {
        this.setHeight(height, true);
    }
    
    public int getInnerHeight() {
        return this.height;
    }
    
    public int getHeightWithBorder() {
        return this.height + this.borderThickness * 2;
    }
    
    public void setBorderThickness(final int borderThickness) {
        this.borderThickness = borderThickness;
    }
    
    public int getBorderThickness() {
        return this.borderThickness;
    }
    
    public boolean isMouseInsideArea() {
        final int mX = MouseInput.getMouseX();
        final int mY = MouseInput.getMouseY();
        return mX >= this.getInnerX() && mX <= this.getInnerX() + this.getInnerWidth() && mY >= this.getInnerY() && mY <= this.getInnerY() + this.getInnerHeight();
    }
    
    public int getEntryCount() {
        return this.entries.size();
    }
    
    public int getTotalEntryWidth() {
        int i = this.width;
        for (final ScrollAreaEntry e : this.entries) {
            if (e.getWidth() > i) {
                i = e.getWidth();
            }
        }
        return i;
    }
    
    public int getTotalEntryHeight() {
        int i = 0;
        for (final ScrollAreaEntry e : this.entries) {
            i += e.getHeight();
        }
        return i;
    }
    
    public ScrollAreaEntry getFocusedEntry() {
        for (final ScrollAreaEntry e : this.entries) {
            if (e.isFocused()) {
                return e;
            }
        }
        return null;
    }
    
    public int getFocusedEntryIndex() {
        final ScrollAreaEntry e = this.getFocusedEntry();
        if (e != null) {
            return this.getIndexOfEntry(e);
        }
        return -1;
    }
    
    public List<ScrollAreaEntry> getEntries() {
        return new ArrayList<ScrollAreaEntry>(this.entries);
    }
    
    public ScrollAreaEntry getEntry(final int index) {
        if (index <= this.entries.size() - 1) {
            return this.entries.get(index);
        }
        return null;
    }
    
    public void addEntry(final ScrollAreaEntry entry) {
        if (!this.entries.contains(entry)) {
            this.entries.add(entry);
            if (this.correctYOnAddingRemovingEntries) {
                this.correctYScrollAfterAddingOrRemovingEntries(false, entry);
            }
        }
    }
    
    public void addEntryAtIndex(final ScrollAreaEntry entry, int index) {
        if (index > this.getEntryCount()) {
            index = this.getEntryCount();
        }
        this.entries.add(index, entry);
        if (this.correctYOnAddingRemovingEntries) {
            this.correctYScrollAfterAddingOrRemovingEntries(false, entry);
        }
    }
    
    public void removeEntry(final ScrollAreaEntry entry) {
        this.entries.remove(entry);
        if (this.correctYOnAddingRemovingEntries) {
            this.correctYScrollAfterAddingOrRemovingEntries(true, entry);
        }
    }
    
    public void removeEntryAtIndex(final int index) {
        if (index <= this.getEntryCount() - 1) {
            final ScrollAreaEntry entry = this.entries.remove(index);
            if (entry != null && this.correctYOnAddingRemovingEntries) {
                this.correctYScrollAfterAddingOrRemovingEntries(true, entry);
            }
        }
    }
    
    public void clearEntries() {
        this.entries.clear();
        this.verticalScrollBar.setScroll(0.0f);
        this.horizontalScrollBar.setScroll(0.0f);
    }
    
    public int getIndexOfEntry(final ScrollAreaEntry entry) {
        return this.entries.indexOf(entry);
    }
    
    static {
        LOGGER = LogManager.getLogger();
    }
}
