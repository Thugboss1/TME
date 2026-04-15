// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.konkrete.gui.content.scrollarea;

import java.util.Iterator;
import de.keksuccino.konkrete.rendering.RenderUtils;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GlStateManager;
import de.keksuccino.konkrete.input.MouseInput;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.util.ResourceLocation;
import java.awt.Color;
import net.minecraft.client.gui.Gui;

public class ScrollArea extends Gui
{
    public Color backgroundColor;
    public Color grabberColorNormal;
    public Color grabberColorHover;
    public ResourceLocation grabberTextureNormal;
    public ResourceLocation grabberTextureHover;
    public int x;
    public int y;
    public int width;
    public int height;
    public int grabberheight;
    public int grabberwidth;
    public boolean enableScrolling;
    private List<ScrollAreaEntry> entries;
    private boolean grabberHovered;
    private boolean grabberPressed;
    private int scrollpos;
    private int entryheight;
    private int startY;
    private int startPos;
    
    public ScrollArea(final int x, final int y, final int width, final int height) {
        this.backgroundColor = new Color(0, 0, 0, 240);
        this.grabberColorNormal = Color.LIGHT_GRAY;
        this.grabberColorHover = Color.GRAY;
        this.grabberTextureNormal = null;
        this.grabberTextureHover = null;
        this.grabberheight = 20;
        this.grabberwidth = 10;
        this.enableScrolling = true;
        this.entries = new ArrayList<ScrollAreaEntry>();
        this.grabberHovered = false;
        this.grabberPressed = false;
        this.scrollpos = 0;
        this.entryheight = 0;
        this.startY = 0;
        this.startPos = 0;
        this.width = width;
        this.height = height;
        this.x = x;
        this.y = y;
        MouseInput.registerMouseListener(this::onMouseScroll);
    }
    
    public void render() {
        GlStateManager.func_179147_l();
        this.renderBackground();
        this.renderScrollbar();
        final Minecraft mc = Minecraft.func_71410_x();
        final ScaledResolution res = new ScaledResolution(mc);
        final double scaleW = mc.field_71443_c / res.func_78327_c();
        final double scaleH = mc.field_71440_d / res.func_78324_d();
        final int sciBottom = this.height + this.y;
        RenderUtils.enableScissor((int)(this.x * scaleW), (int)(mc.field_71440_d - sciBottom * scaleH), (int)(this.width * scaleW), (int)(this.height * scaleH));
        int i = 0;
        for (final ScrollAreaEntry e : this.entries) {
            int i2 = this.height - this.grabberheight;
            if (i2 == 0) {
                i2 = 1;
            }
            final int scroll = this.scrollpos * (this.entryheight / i2);
            e.x = this.x;
            e.y = this.y + i - scroll;
            e.render();
            i += e.getHeight();
        }
        RenderUtils.disableScissor();
    }
    
    protected void renderScrollbar() {
        if (this.height < this.entryheight) {
            final int mouseX = MouseInput.getMouseX();
            final int mouseY = MouseInput.getMouseY();
            if (this.x + this.width <= mouseX && this.x + this.width + this.grabberwidth >= mouseX && this.y + this.scrollpos <= mouseY && this.y + this.scrollpos + this.grabberheight >= mouseY) {
                this.grabberHovered = true;
            }
            else {
                this.grabberHovered = false;
            }
            if (this.isGrabberHovered() && MouseInput.isLeftMouseDown()) {
                this.grabberPressed = true;
            }
            if (!MouseInput.isLeftMouseDown()) {
                this.grabberPressed = false;
            }
            if (this.enableScrolling) {
                GlStateManager.func_179147_l();
                final int scrollXStart = this.x + this.width;
                final int scrollYStart = this.y + this.scrollpos;
                final int scrollXEnd = this.x + this.width + this.grabberwidth;
                final int scrollYEnd = this.y + this.scrollpos + this.grabberheight;
                if (!this.isGrabberHovered()) {
                    if (this.grabberTextureNormal == null) {
                        func_73734_a(scrollXStart, scrollYStart, scrollXEnd, scrollYEnd, this.grabberColorNormal.getRGB());
                    }
                    else {
                        RenderUtils.bindTexture(this.grabberTextureNormal);
                        func_146110_a(scrollXStart, scrollYStart, 0.0f, 0.0f, this.grabberwidth, this.grabberheight, (float)this.grabberwidth, (float)this.grabberheight);
                    }
                }
                else if (this.grabberTextureHover == null) {
                    func_73734_a(scrollXStart, scrollYStart, scrollXEnd, scrollYEnd, this.grabberColorHover.getRGB());
                }
                else {
                    RenderUtils.bindTexture(this.grabberTextureHover);
                    func_146110_a(scrollXStart, scrollYStart, 0.0f, 0.0f, this.grabberwidth, this.grabberheight, (float)this.grabberwidth, (float)this.grabberheight);
                }
            }
            if (this.enableScrolling) {
                if (this.isGrabberPressed()) {
                    this.handleGrabberScrolling();
                }
                else {
                    this.startY = MouseInput.getMouseY();
                    this.startPos = this.scrollpos;
                }
            }
            else {
                this.scrollpos = 0;
            }
        }
    }
    
    public boolean isAreaHovered() {
        final int mouseX = MouseInput.getMouseX();
        final int mouseY = MouseInput.getMouseY();
        return this.x <= mouseX && this.x + this.width + this.grabberwidth >= mouseX && this.y <= mouseY && this.y + this.height >= mouseY;
    }
    
    protected void handleGrabberScrolling() {
        final int i = this.startY - MouseInput.getMouseY();
        final int scroll = this.startPos - i;
        if (scroll < 0) {
            this.scrollpos = 0;
        }
        else if (scroll > this.height - this.grabberheight) {
            this.scrollpos = this.height - this.grabberheight;
        }
        else {
            this.scrollpos = scroll;
        }
    }
    
    protected void renderBackground() {
        GlStateManager.func_179094_E();
        GlStateManager.func_179118_c();
        func_73734_a(this.x, this.y, this.x + this.width, this.y + this.height, this.backgroundColor.getRGB());
        GlStateManager.func_179121_F();
    }
    
    public void addEntry(final ScrollAreaEntry e) {
        this.entries.add(e);
        this.scrollpos = 0;
        this.entryheight += e.getHeight();
    }
    
    public void removeEntry(final ScrollAreaEntry e) {
        if (this.entries.contains(e)) {
            this.entries.remove(e);
            this.scrollpos = 0;
            this.entryheight -= e.getHeight();
        }
    }
    
    public List<ScrollAreaEntry> getEntries() {
        return this.entries;
    }
    
    public int getStackedEntryHeight() {
        return this.entryheight;
    }
    
    public boolean isGrabberHovered() {
        return this.grabberHovered;
    }
    
    public boolean isGrabberPressed() {
        return this.grabberPressed;
    }
    
    public void onMouseScroll(final MouseInput.MouseData d) {
        if (this.isAreaHovered()) {
            final int i = d.deltaZ / 120;
            final int scroll = this.scrollpos - i * 7;
            if (scroll < 0) {
                this.scrollpos = 0;
            }
            else if (scroll > this.height - this.grabberheight) {
                this.scrollpos = this.height - this.grabberheight;
            }
            else {
                this.scrollpos = scroll;
            }
        }
    }
}
