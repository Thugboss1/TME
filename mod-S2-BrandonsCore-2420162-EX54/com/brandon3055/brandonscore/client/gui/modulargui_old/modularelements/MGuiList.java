// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.brandonscore.client.gui.modulargui_old.modularelements;

import java.io.IOException;
import java.util.Iterator;
import org.lwjgl.opengl.GL11;
import net.minecraft.client.Minecraft;
import java.util.Collection;
import com.brandon3055.brandonscore.client.gui.modulargui_old.IModularGui;
import java.util.LinkedList;
import com.brandon3055.brandonscore.client.gui.modulargui_old.lib.IScrollListener;
import com.brandon3055.brandonscore.client.gui.modulargui_old.MGuiElementBase;

public class MGuiList extends MGuiElementBase implements IScrollListener
{
    protected boolean scrollBarEnabled;
    protected MGuiScrollBar scrollBar;
    public int leftPadding;
    public int rightPadding;
    public int topPadding;
    public int bottomPadding;
    public boolean disableList;
    protected boolean updateRequired;
    public boolean allowOutsideClicks;
    public boolean lockScrollBar;
    public LinkedList<MGuiListEntry> listEntries;
    public LinkedList<MGuiElementBase> nonListEntries;
    private boolean scrollingEnabled;
    
    public MGuiList(final IModularGui modularGui) {
        super(modularGui);
        this.scrollBarEnabled = true;
        this.leftPadding = 1;
        this.rightPadding = 1;
        this.topPadding = 1;
        this.bottomPadding = 1;
        this.disableList = false;
        this.updateRequired = true;
        this.allowOutsideClicks = false;
        this.lockScrollBar = false;
        this.listEntries = new LinkedList<MGuiListEntry>();
        this.nonListEntries = new LinkedList<MGuiElementBase>();
        this.scrollingEnabled = true;
    }
    
    public MGuiList(final IModularGui modularGui, final int xPos, final int yPos) {
        super(modularGui, xPos, yPos);
        this.scrollBarEnabled = true;
        this.leftPadding = 1;
        this.rightPadding = 1;
        this.topPadding = 1;
        this.bottomPadding = 1;
        this.disableList = false;
        this.updateRequired = true;
        this.allowOutsideClicks = false;
        this.lockScrollBar = false;
        this.listEntries = new LinkedList<MGuiListEntry>();
        this.nonListEntries = new LinkedList<MGuiElementBase>();
        this.scrollingEnabled = true;
    }
    
    public MGuiList(final IModularGui modularGui, final int xPos, final int yPos, final int xSize, final int ySize) {
        super(modularGui, xPos, yPos, xSize, ySize);
        this.scrollBarEnabled = true;
        this.leftPadding = 1;
        this.rightPadding = 1;
        this.topPadding = 1;
        this.bottomPadding = 1;
        this.disableList = false;
        this.updateRequired = true;
        this.allowOutsideClicks = false;
        this.lockScrollBar = false;
        this.listEntries = new LinkedList<MGuiListEntry>();
        this.nonListEntries = new LinkedList<MGuiElementBase>();
        this.scrollingEnabled = true;
    }
    
    @Override
    public void initElement() {
        this.initScrollBar();
        this.updateEntriesAndScrollBar();
        super.initElement();
    }
    
    protected void initScrollBar() {
        if (this.scrollBar != null) {
            this.removeChild(this.scrollBar);
        }
        if (!this.scrollingEnabled) {
            return;
        }
        this.addChild(this.scrollBar = new MGuiScrollBar(this.modularGui, this.xPos + this.xSize - 10, this.yPos + 1, 10, this.ySize - 2));
        this.scrollBar.setListener(this);
        this.scrollBar.parentScrollable = this;
    }
    
    public MGuiList addEntry(final MGuiListEntry entry) {
        this.listEntries.add(entry);
        entry.setList(this);
        super.addChild(entry);
        this.updateRequired = true;
        return this;
    }
    
    @Override
    public MGuiElementBase addChild(final MGuiElementBase element) {
        this.nonListEntries.add(element);
        return super.addChild(element);
    }
    
    public void clear() {
        this.toRemove.addAll(this.listEntries);
        this.listEntries.clear();
    }
    
    @Override
    public void renderBackgroundLayer(final Minecraft minecraft, final int mouseX, final int mouseY, final float partialTicks) {
        for (final MGuiElementBase element : this.nonListEntries) {
            if (element.isEnabled() && !this.listEntries.contains(element)) {
                element.renderBackgroundLayer(minecraft, mouseX, mouseY, partialTicks);
            }
        }
        if (this.disableList) {
            return;
        }
        GL11.glEnable(3089);
        final int xPos = this.xPos + this.leftPadding;
        final int yPos = this.yPos + this.topPadding;
        final int xSize = this.xSize - this.leftPadding - this.rightPadding;
        final int ySize = this.ySize - this.topPadding - this.bottomPadding;
        final double hs = minecraft.field_71440_d / (double)this.modularGui.screenHeight();
        final double ws = minecraft.field_71443_c / (double)this.modularGui.screenWidth();
        final int sx = (int)(xSize * ws);
        final int sy = (int)(ySize * hs);
        GL11.glScissor((int)(xPos * ws), minecraft.field_71440_d - (int)(yPos * hs) - sy, sx, sy);
        for (final MGuiElementBase element2 : this.listEntries) {
            if (element2.isEnabled()) {
                element2.renderBackgroundLayer(minecraft, mouseX, mouseY, partialTicks);
            }
        }
        GL11.glScissor(0, 0, minecraft.field_71443_c, minecraft.field_71440_d);
        GL11.glDisable(3089);
    }
    
    @Override
    public void renderForegroundLayer(final Minecraft minecraft, final int mouseX, final int mouseY, final float partialTicks) {
        for (final MGuiElementBase element : this.nonListEntries) {
            if (element.isEnabled() && !this.listEntries.contains(element)) {
                element.renderForegroundLayer(minecraft, mouseX, mouseY, partialTicks);
            }
        }
        if (this.disableList) {
            return;
        }
        GL11.glEnable(3089);
        final int xPos = this.xPos + this.leftPadding;
        final int yPos = this.yPos + this.topPadding;
        final int xSize = this.xSize - this.leftPadding - this.rightPadding;
        final int ySize = this.ySize - this.topPadding - this.bottomPadding;
        final double hs = minecraft.field_71440_d / (double)this.modularGui.screenHeight();
        final double ws = minecraft.field_71443_c / (double)this.modularGui.screenWidth();
        final int sx = (int)(xSize * ws);
        final int sy = (int)(ySize * hs);
        GL11.glScissor((int)(xPos * ws), minecraft.field_71440_d - (int)(yPos * hs) - sy, sx, sy);
        for (final MGuiElementBase element2 : this.listEntries) {
            if (element2.isEnabled()) {
                element2.renderForegroundLayer(minecraft, mouseX, mouseY, partialTicks);
            }
        }
        GL11.glScissor(0, 0, minecraft.field_71443_c, minecraft.field_71440_d);
        GL11.glDisable(3089);
    }
    
    @Override
    public boolean renderOverlayLayer(final Minecraft minecraft, final int mouseX, final int mouseY, final float partialTicks) {
        for (final MGuiElementBase element : this.nonListEntries) {
            if (element.isEnabled() && !this.listEntries.contains(element) && element.renderOverlayLayer(minecraft, mouseX, mouseY, partialTicks)) {
                return true;
            }
        }
        if (this.disableList) {
            return false;
        }
        for (final MGuiElementBase element : this.listEntries) {
            if (element.isEnabled() && element.renderOverlayLayer(minecraft, mouseX, mouseY, partialTicks)) {
                return true;
            }
        }
        return false;
    }
    
    protected void cullList() {
    }
    
    @Override
    public void scrollBarMoved(final double pos) {
        if (!this.scrollingEnabled) {
            return;
        }
        if (this.scrollBar == null) {
            this.initScrollBar();
        }
        final int maxMove = this.getListHeight() - (this.ySize - 1);
        this.scrollBar.setIncrements(50.0 / maxMove, 0.1);
        this.updateEntriesAndScrollBar();
    }
    
    protected void updateEntriesAndScrollBar() {
        if (!this.scrollingEnabled) {
            return;
        }
        if (this.scrollBar == null) {
            this.initScrollBar();
        }
        final double scrollPos = (this.scrollBar == null) ? 0.0 : this.scrollBar.getScrollPos();
        int yOffset = this.topPadding;
        final int maxMove = this.getListHeight() - (this.ySize - 1);
        if (maxMove > 0 && scrollPos > 0.0) {
            yOffset = this.topPadding - (int)(scrollPos * maxMove);
        }
        for (final MGuiListEntry entry : this.listEntries) {
            if (!entry.isEnabled()) {
                continue;
            }
            entry.moveEntry(this.xPos + this.leftPadding, this.yPos + yOffset);
            yOffset += entry.getEntryHeight();
        }
        final boolean canScroll = maxMove > 0;
        if (!canScroll && this.lockScrollBar) {
            this.scrollBar.setEnabled(this.scrollBarEnabled = true);
            this.scrollBar.setBarSizeRatio(0.0);
        }
        else {
            this.scrollBar.setEnabled(this.scrollBarEnabled = canScroll);
            this.scrollBar.setBarSizeRatio((maxMove + this.ySize) / (double)this.ySize);
        }
    }
    
    protected int getListHeight() {
        int height = 0;
        for (final MGuiListEntry entry : this.listEntries) {
            if (!entry.isEnabled()) {
                continue;
            }
            height += entry.getEntryHeight();
        }
        return height + this.topPadding + this.bottomPadding;
    }
    
    protected int getRawListHeight() {
        int height = 0;
        for (final MGuiListEntry entry : this.listEntries) {
            if (!entry.isEnabled()) {
                continue;
            }
            height += entry.getEntryHeight();
        }
        return height;
    }
    
    @Override
    public boolean handleMouseScroll(final int mouseX, final int mouseY, final int scrollDirection) {
        return super.handleMouseScroll(mouseX, mouseY, scrollDirection);
    }
    
    @Override
    public boolean onUpdate() {
        if (!this.toRemove.isEmpty()) {
            this.nonListEntries.removeAll(this.toRemove);
        }
        if (this.updateRequired) {
            this.updateRequired = false;
            this.updateEntriesAndScrollBar();
        }
        return super.onUpdate();
    }
    
    public void schedualUpdate() {
        this.updateRequired = true;
    }
    
    public MGuiList setScrollBarEnabled(final boolean scrollBarEnabled) {
        this.scrollBarEnabled = scrollBarEnabled;
        return this;
    }
    
    @Override
    public boolean mouseClicked(final int mouseX, final int mouseY, final int mouseButton) throws IOException {
        if (!this.isMouseOver(mouseX, mouseY) && !this.allowOutsideClicks) {
            return false;
        }
        for (final MGuiElementBase element : this.nonListEntries) {
            if (element.isEnabled() && element.mouseClicked(mouseX, mouseY, mouseButton)) {
                return true;
            }
        }
        if (this.disableList) {
            return false;
        }
        for (final MGuiElementBase element : this.listEntries) {
            if (element.isEnabled() && element.mouseClicked(mouseX, mouseY, mouseButton)) {
                return true;
            }
        }
        return false;
    }
    
    public MGuiList setScrollingEnabled(final boolean scrollingEnabled) {
        this.scrollingEnabled = scrollingEnabled;
        return this;
    }
    
    public MGuiList sortEvenSpacing(final boolean compress) {
        final int totalEntryHeight = this.getRawListHeight();
        final int remainingSpace = this.ySize - totalEntryHeight;
        double y = this.yPos;
        if (remainingSpace >= 0) {
            for (final MGuiListEntry entry : this.listEntries) {
                entry.setXPos(this.xPos + (this.xSize - entry.xSize) / 2);
                entry.setYPos((int)y);
                y += entry.ySize;
            }
            y = 0.0;
            for (final MGuiListEntry entry : this.listEntries) {
                final double eHeight = entry.getEntryHeight();
                final double scale = eHeight / totalEntryHeight;
                final double offsetShare = scale * remainingSpace / 2.0;
                entry.moveBy(0, (int)(y + offsetShare));
                y += offsetShare * 2.0;
            }
        }
        else {
            final int ySize = compress ? this.ySize : totalEntryHeight;
            int i = 0;
            for (final MGuiListEntry entry2 : this.listEntries) {
                final double eHeight2 = entry2.getEntryHeight();
                double yAllocation = ySize / (double)this.listEntries.size();
                final double overlap = eHeight2 - yAllocation;
                yAllocation = (ySize - overlap) / this.listEntries.size();
                entry2.setXPos(this.xPos + (this.xSize - entry2.xSize) / 2);
                entry2.setYPos(this.yPos + (int)(i * yAllocation));
                ++i;
            }
        }
        return this;
    }
}
