// 
// Decompiled by Procyon v0.6.0
// 

package com.creativemd.creativecore.common.gui.controls.gui.timeline;

import com.creativemd.creativecore.common.gui.event.gui.GuiControlEvent;
import net.minecraft.util.math.Vec3d;
import java.util.ArrayList;
import net.minecraft.client.renderer.GlStateManager;
import com.creativemd.creativecore.common.gui.client.style.Style;
import com.creativemd.creativecore.common.gui.GuiRenderHelper;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.init.SoundEvents;
import com.creativemd.creativecore.common.gui.event.gui.GuiControlChangedEvent;
import com.creativemd.creativecore.common.gui.event.ControlEvent;
import net.minecraft.util.math.MathHelper;
import java.util.Iterator;
import com.creativemd.creativecore.common.gui.GuiControl;
import com.creativemd.creativecore.common.gui.client.style.ColoredDisplayStyle;
import java.util.List;
import com.creativemd.creativecore.common.gui.client.style.DisplayStyle;
import com.creativemd.creativecore.common.utils.math.SmoothValue;
import com.creativemd.creativecore.common.gui.container.GuiParent;

public class GuiTimeline extends GuiParent
{
    protected double ticksPerPixel;
    protected double basePixelWidth;
    protected static final double maxZoom = 10.0;
    protected SmoothValue zoom;
    protected SmoothValue scrollX;
    protected SmoothValue scrollY;
    protected int duration;
    public DisplayStyle timelineBackground;
    public IAnimationHandler handler;
    public List<TimelineChannel> channels;
    public int sidebarWidth;
    private int channelHeight;
    private int timelineHeight;
    protected KeyControl dragged;
    private KeyControl selected;
    private boolean movedSelected;
    private int movedStart;
    private boolean draggedTimeline;
    private double lastZoom;
    protected double sizeX;
    protected double maxScrollX;
    protected double sizeY;
    protected double maxScrollY;
    
    public GuiTimeline(final String name, final int x, final int y, final int width, final int height, final int duration, final List<TimelineChannel> channels, final IAnimationHandler handler) {
        super(name, x, y, width, height);
        this.zoom = new SmoothValue(100L);
        this.scrollX = new SmoothValue(100L);
        this.scrollY = new SmoothValue(100L);
        this.timelineBackground = new ColoredDisplayStyle(255, 255, 255);
        this.sidebarWidth = 50;
        this.channelHeight = 10;
        this.timelineHeight = 11;
        this.dragged = null;
        this.selected = null;
        this.movedSelected = false;
        this.movedStart = 0;
        this.draggedTimeline = false;
        this.lastZoom = 0.0;
        this.handler = handler;
        this.marginWidth = 0;
        this.channels = channels;
        int i = 0;
        for (final TimelineChannel channel : channels) {
            channel.index = i;
            for (final Object control : channel.controls) {
                this.adjustKeyPositionY((KeyControl)control);
                this.addControl((GuiControl)control);
            }
            ++i;
        }
        this.setDuration(duration);
    }
    
    public GuiTimeline setSidebarWidth(final int width) {
        this.sidebarWidth = width;
        return this;
    }
    
    public void adjustKeyPositionY(final KeyControl control) {
        control.posY = this.timelineHeight + control.height / 2 + this.channelHeight * control.channel.index;
    }
    
    public void adjustKeyPositionX(final KeyControl control) {
        control.posX = (int)(control.tick * this.getTickWidth()) - control.width / 2;
    }
    
    public void adjustKeysPositionX() {
        final double tickWidth = this.getTickWidth();
        for (final TimelineChannel channel : this.channels) {
            for (final Object control : channel.controls) {
                ((KeyControl)control).posX = (int)(((KeyControl)control).tick * tickWidth) - ((KeyControl)control).width / 2;
            }
        }
    }
    
    @Override
    public double getOffsetX() {
        return this.sidebarWidth - this.scrollX.current();
    }
    
    @Override
    public void mouseMove(final int x, final int y, final int button) {
        if (this.dragged != null) {
            if (!this.movedSelected) {
                this.movedSelected = (Math.abs(this.movedStart - x) > 5);
            }
            if (this.movedSelected) {
                final int tick = Math.max(0, this.getTickAt(x));
                if (this.dragged.channel.isSpaceFor(this.dragged, tick)) {
                    this.dragged.tick = tick;
                    this.adjustKeyPositionX(this.dragged);
                }
            }
        }
        else if (this.draggedTimeline) {
            this.handler.set(MathHelper.func_76125_a((int)((x - this.sidebarWidth + this.getTickWidth() / 2.0 + this.scrollX.current()) / this.getTickWidth()), 0, this.duration));
        }
        super.mouseMove(x, y, button);
    }
    
    @Override
    public boolean mousePressed(final int x, final int y, final int button) {
        this.selected = null;
        final boolean result = super.mousePressed(x, y, button);
        for (final GuiControl control : this.controls) {
            if (control instanceof KeyControl && this.selected != control && ((KeyControl)control).selected) {
                ((KeyControl)control).selected = false;
                if (this.selected != null) {
                    continue;
                }
                this.raiseEvent(new KeyDeselectedEvent((KeyControl)control));
            }
        }
        if (!result && this.selected == null) {
            final int channel = this.getChannelAt(y);
            if (channel != -1 && button == 1) {
                final int tick = this.getTickAt(x);
                final KeyControl control2 = this.channels.get(channel).addKey(tick, this.channels.get(channel).getValueAt(tick));
                if (control2 == null) {
                    return result;
                }
                this.adjustKeyPositionX(control2);
                this.adjustKeyPositionY(control2);
                this.addControl(control2);
                this.raiseEvent(new GuiControlChangedEvent(this));
            }
            else if (channel != -1) {
                final int tick = this.getTickAt(x);
                if (tick > 0 && tick < this.duration) {
                    this.handler.set(tick);
                    this.draggedTimeline = true;
                }
            }
        }
        return result;
    }
    
    @Override
    protected void clickControl(final GuiControl control, final int x, final int y, final int button) {
        if (control instanceof KeyControl) {
            if (button == 1) {
                if (!((KeyControl)control).modifiable) {
                    return;
                }
                ((KeyControl)control).removeKey();
                this.selected = null;
                this.raiseEvent(new GuiControlChangedEvent(this));
                return;
            }
            else {
                this.selected = (KeyControl)control;
                this.selected.selected = true;
                if (this.selected.modifiable) {
                    this.dragged = (KeyControl)control;
                    this.movedSelected = false;
                    this.movedStart = x;
                }
                this.raiseEvent(new KeySelectedEvent(this.selected));
                GuiControl.playSound(SoundEvents.field_187909_gi);
            }
        }
        super.clickControl(control, x, y, button);
    }
    
    @Override
    public void mouseReleased(final int x, final int y, final int button) {
        super.mouseReleased(x, y, button);
        if (this.dragged != null) {
            this.dragged.channel.movedKey(this.dragged);
            this.dragged = null;
            this.raiseEvent(new GuiControlChangedEvent(this));
        }
        this.draggedTimeline = false;
    }
    
    public GuiTimeline setDuration(final int duration) {
        final int useableWidth = this.width - this.sidebarWidth - 2 - this.getContentOffset() * 2;
        this.ticksPerPixel = duration / (double)useableWidth;
        this.basePixelWidth = 1.0 / this.ticksPerPixel;
        this.zoom.setStart(0.0);
        this.duration = duration;
        this.scrollX.setStart(0.0);
        this.scrollY.setStart(0.0);
        this.adjustKeysPositionX();
        this.raiseEvent(new GuiControlChangedEvent(this));
        return this;
    }
    
    public int getDuration() {
        return this.duration;
    }
    
    @Override
    public boolean mouseScrolled(final int x, final int y, final int scrolled) {
        if (GuiScreen.func_146272_n()) {
            this.scrollX.set(MathHelper.func_151237_a(this.scrollX.aimed() - scrolled * 10, 0.0, this.maxScrollX));
        }
        else if (GuiScreen.func_146271_m()) {
            this.scrollY.set(MathHelper.func_151237_a(this.scrollY.aimed() + scrolled, 0.0, this.maxScrollY));
        }
        else {
            final int focusedTick = Math.max(0, this.getTickAtAimed(x));
            this.zoom.set(MathHelper.func_151237_a(this.zoom.aimed() + scrolled * this.basePixelWidth * 2.0 * Math.max(this.basePixelWidth * 2.0, this.zoom.aimed()) / 10.0, 0.0, 10.0));
            final int currentTick = Math.max(0, this.getTickAtAimed(x));
            final double aimedTickWidth = this.getTickWidthAimed();
            final double sizeX = aimedTickWidth * this.duration;
            final double maxScrollX = Math.max(0.0, sizeX - (this.width - this.getContentOffset() * 2));
            this.scrollX.set(MathHelper.func_151237_a(this.scrollX.aimed() + (focusedTick - currentTick) * aimedTickWidth, 0.0, maxScrollX));
        }
        return true;
    }
    
    public int getChannelAt(final int y) {
        final int channel = (y - this.timelineHeight) / this.channelHeight;
        if (channel < 0 || channel >= this.channels.size()) {
            return -1;
        }
        return channel;
    }
    
    public int getTickAt(final int x) {
        if (x <= this.sidebarWidth) {
            return -1;
        }
        return MathHelper.func_76125_a((int)((x - this.sidebarWidth + this.getTickWidth() / 2.0 + this.scrollX.current()) / this.getTickWidth()), 0, this.duration);
    }
    
    public int getTickAtAimed(final int x) {
        if (x <= this.sidebarWidth) {
            return -1;
        }
        return MathHelper.func_76125_a((int)((x - this.sidebarWidth + this.getTickWidth() / 2.0 + this.scrollX.aimed()) / this.getTickWidthAimed()), 0, this.duration);
    }
    
    protected double getTickWidth() {
        return this.basePixelWidth + this.zoom.current();
    }
    
    protected double getTickWidthAimed() {
        return this.basePixelWidth + this.zoom.aimed();
    }
    
    @Override
    protected void renderContent(final GuiRenderHelper helper, final Style style, final int width, final int height) {
        this.zoom.tick();
        this.scrollX.tick();
        this.scrollY.tick();
        final int usuableWidth = width - this.sidebarWidth;
        final double tickWidth = this.getTickWidth();
        if (this.lastZoom != this.zoom.current()) {
            this.sizeX = tickWidth * this.duration;
            this.maxScrollX = Math.max(0.0, this.sizeX - usuableWidth);
            this.lastZoom = this.zoom.current();
            this.adjustKeysPositionX();
        }
        GlStateManager.func_179094_E();
        this.timelineBackground.renderStyle(helper, this.sidebarWidth, height);
        GlStateManager.func_179109_b(0.0f, (float)this.timelineHeight, 0.0f);
        for (int i = 0; i < this.channels.size(); ++i) {
            GuiTimeline.font.func_78276_b(this.channels.get(i).name, 1, 1, -16777216);
            GlStateManager.func_179109_b(0.0f, (float)this.channelHeight, 0.0f);
        }
        GlStateManager.func_179121_F();
        GlStateManager.func_179109_b((float)this.sidebarWidth, 0.0f, 0.0f);
        GlStateManager.func_179094_E();
        this.timelineBackground.renderStyle(helper, width, this.timelineHeight);
        GlStateManager.func_179109_b(0.0f, (float)this.timelineHeight, 0.0f);
        this.getStyle().getBorder(this).renderStyle(helper, width, 1);
        final int ticks = (int)(usuableWidth / tickWidth);
        final int area = 5;
        final int halfArea = 5;
        int smallestStep;
        for (smallestStep = 0; Math.pow(area, smallestStep) * tickWidth < 3.0; ++smallestStep) {}
        smallestStep = (int)Math.pow(area, smallestStep);
        final double stepWidth = tickWidth * smallestStep;
        final int stepOffset = (int)(this.scrollX.current() / stepWidth);
        final int stamps = ticks / smallestStep;
        final int begin = Math.max(0, stepOffset);
        final int end = stepOffset + stamps + 1;
        GlStateManager.func_179094_E();
        final int pointerWidth = Math.max((int)tickWidth, 1);
        GlStateManager.func_179137_b(tickWidth * this.handler.get() - pointerWidth / 2.0 - this.scrollX.current(), (double)(-this.timelineHeight), 0.0);
        new ColoredDisplayStyle(200, 200, 0, 150).renderStyle(helper, pointerWidth, this.timelineHeight);
        GlStateManager.func_179121_F();
        GlStateManager.func_179094_E();
        GlStateManager.func_179137_b(-this.scrollX.current() + begin * stepWidth, -2.0, 0.0);
        for (int j = begin; j < end; ++j) {
            if (j % halfArea == 0) {
                this.getStyle().getBorder(this).renderStyle(helper, 1, 2);
                final String text = "" + j * smallestStep;
                GuiTimeline.font.func_78276_b(text, 0 - GuiTimeline.font.func_78256_a(text) / 2, -8, -16777216);
            }
            else {
                this.getStyle().getBorder(this).renderStyle(helper, 1, 1);
            }
            GlStateManager.func_179137_b(stepWidth, 0.0, 0.0);
        }
        GlStateManager.func_179121_F();
        GlStateManager.func_179121_F();
        GlStateManager.func_179094_E();
        GlStateManager.func_179109_b(0.0f, (float)this.timelineHeight, 0.0f);
        for (int j = 0; j < this.channels.size(); ++j) {
            GlStateManager.func_179109_b(0.0f, (float)this.channelHeight, 0.0f);
            this.getStyle().getBorder(this).renderStyle(helper, usuableWidth, 1);
        }
        GlStateManager.func_179121_F();
        if (this.maxScrollX > 0.0) {
            GlStateManager.func_179094_E();
            GlStateManager.func_179137_b(this.scrollX.current() / this.sizeX * usuableWidth, (double)(height - 2), 0.0);
            this.getStyle().getBorder(this).renderStyle(helper, (int)Math.max(1.0, (1.0 - this.maxScrollX / this.sizeX) * usuableWidth), 1);
            GlStateManager.func_179121_F();
        }
    }
    
    @Override
    public boolean hasMouseOverEffect() {
        return false;
    }
    
    @Override
    public List<String> getTooltip() {
        final Vec3d mouse = this.getMousePos();
        final double x = mouse.field_72450_a + this.getOffsetX();
        final List<String> lines = new ArrayList<String>();
        if (x > this.sidebarWidth && x < this.width - this.getContentOffset() * 2) {
            final int channelId = this.getChannelAt((int)mouse.field_72448_b);
            if (channelId >= 0) {
                final TimelineChannel channel = this.channels.get(channelId);
                final int tick = this.getTickAt((int)x);
                lines.add("" + tick + ". " + channel.name + ": " + channel.getValueAt(tick));
            }
        }
        return lines;
    }
    
    public static class KeySelectedEvent extends GuiControlEvent
    {
        public KeySelectedEvent(final KeyControl source) {
            super(source);
        }
        
        @Override
        public boolean isCancelable() {
            return false;
        }
    }
    
    public static class KeyDeselectedEvent extends GuiControlEvent
    {
        public KeyDeselectedEvent(final KeyControl source) {
            super(source);
        }
        
        @Override
        public boolean isCancelable() {
            return false;
        }
    }
}
