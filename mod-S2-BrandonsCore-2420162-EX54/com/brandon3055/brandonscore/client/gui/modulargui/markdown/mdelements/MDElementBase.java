// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.brandonscore.client.gui.modulargui.markdown.mdelements;

import com.brandon3055.brandonscore.client.gui.modulargui.lib.BCFontRenderer;
import net.minecraft.client.Minecraft;
import java.awt.Point;
import com.brandon3055.brandonscore.client.gui.modulargui.markdown.LayoutHelper;
import java.util.ArrayList;
import java.util.LinkedList;
import com.brandon3055.brandonscore.client.gui.modulargui.markdown.reader.lib.VAlign;
import com.brandon3055.brandonscore.client.gui.modulargui.markdown.reader.lib.HAlign;
import java.util.List;
import com.brandon3055.brandonscore.client.gui.modulargui.MGuiElementBase;

public abstract class MDElementBase<E extends MGuiElementBase<E>> extends MGuiElementBase<E>
{
    public static final char S = '§';
    public int size;
    public int width;
    public int height;
    public List<String> tooltip;
    public boolean enableTooltip;
    public boolean screenRelativeSize;
    public HAlign hAlign;
    public VAlign vAlign;
    protected int colour;
    protected boolean hasColour;
    protected int colourHover;
    protected boolean hasColourHover;
    protected int colourBorder;
    protected boolean hasColourBorder;
    protected int colourBorderHover;
    protected boolean hasColourBorderHover;
    public int leftPad;
    public int rightPad;
    public int topPad;
    public int bottomPad;
    private String elementError;
    public boolean hasSubParts;
    public LinkedList<MDElementBase> subParts;
    public List<String> invalidProps;
    public List<String> errors;
    
    public MDElementBase() {
        this.size = 0;
        this.width = -1;
        this.height = -1;
        this.tooltip = new ArrayList<String>();
        this.enableTooltip = true;
        this.screenRelativeSize = false;
        this.hAlign = HAlign.LEFT;
        this.vAlign = VAlign.TOP;
        this.colour = 0;
        this.hasColour = false;
        this.colourHover = 0;
        this.hasColourHover = false;
        this.colourBorder = 0;
        this.hasColourBorder = false;
        this.colourBorderHover = 0;
        this.hasColourBorderHover = false;
        this.leftPad = 0;
        this.rightPad = 0;
        this.topPad = 0;
        this.bottomPad = 0;
        this.elementError = "";
        this.hasSubParts = false;
        this.subParts = new LinkedList<MDElementBase>();
        this.invalidProps = new ArrayList<String>();
        this.errors = new ArrayList<String>();
    }
    
    public MDElementBase(final int xSize, final int ySize) {
        this.size = 0;
        this.width = -1;
        this.height = -1;
        this.tooltip = new ArrayList<String>();
        this.enableTooltip = true;
        this.screenRelativeSize = false;
        this.hAlign = HAlign.LEFT;
        this.vAlign = VAlign.TOP;
        this.colour = 0;
        this.hasColour = false;
        this.colourHover = 0;
        this.hasColourHover = false;
        this.colourBorder = 0;
        this.hasColourBorder = false;
        this.colourBorderHover = 0;
        this.hasColourBorderHover = false;
        this.leftPad = 0;
        this.rightPad = 0;
        this.topPad = 0;
        this.bottomPad = 0;
        this.elementError = "";
        this.hasSubParts = false;
        this.subParts = new LinkedList<MDElementBase>();
        this.invalidProps = new ArrayList<String>();
        this.errors = new ArrayList<String>();
        this.setSize(xSize, ySize);
    }
    
    public void layoutElement(final LayoutHelper layout, final List<MDElementBase> lineElement) {
        final Point pos = layout.nextElementPos(this.xSize(), this.ySize());
        this.setPos(pos.x, pos.y);
    }
    
    public void error(final String errorMessage) {
        if (!this.errors.contains(errorMessage)) {
            this.errors.add(errorMessage);
        }
        if (this.elementError.isEmpty()) {
            this.elementError = errorMessage;
        }
        else {
            this.elementError = this.elementError + " and " + errorMessage;
        }
    }
    
    public String getError() {
        return this.elementError;
    }
    
    public void setColour(final int colour) {
        this.colour = colour;
        this.hasColour = true;
    }
    
    public void setColourBorder(final int colourBorder) {
        this.colourBorder = colourBorder;
        this.hasColourBorder = true;
    }
    
    public void setColourHover(final int colourHover) {
        this.colourHover = colourHover;
        this.hasColourHover = true;
    }
    
    public void setColourBorderHover(final int colourBorderHover) {
        this.colourBorderHover = colourBorderHover;
        this.hasColourBorderHover = true;
    }
    
    public int getColour(final boolean mouseOver) {
        if (mouseOver && this.hasColourHover) {
            return this.colourHover;
        }
        return this.colour;
    }
    
    public int getColourBorder(final boolean mouseOver) {
        if (mouseOver && this.hasColourBorderHover) {
            return this.colourBorderHover;
        }
        return this.colourBorder;
    }
    
    @Override
    public boolean renderOverlayLayer(final Minecraft minecraft, final int mouseX, final int mouseY, final float partialTicks) {
        if (!this.invalidProps.isEmpty() && this.yPos() > 0 && this.yPos() < this.screenHeight) {
            final List<String> list = new ArrayList<String>();
            this.invalidProps.forEach(s -> list.add("§cProperty \"" + s + "\" is invalid or not supported by this tag!" + '§' + "c"));
            this.errors.forEach(s -> list.add("§c" + s + '§' + "c"));
            this.zOffset += 100.0;
            BCFontRenderer.setStyleToggleMode(true);
            this.drawHoveringText(list, this.xPos() - 8, this.yPos() + 15, this.fontRenderer, this.screenWidth, this.screenHeight);
            BCFontRenderer.setStyleToggleMode(false);
            this.fontRenderer.func_78265_b();
            this.zOffset -= 100.0;
        }
        return super.renderOverlayLayer(minecraft, mouseX, mouseY, partialTicks);
    }
    
    @Override
    public void renderElement(final Minecraft minecraft, final int mouseX, final int mouseY, final float partialTicks) {
        super.renderElement(minecraft, mouseX, mouseY, partialTicks);
    }
}
