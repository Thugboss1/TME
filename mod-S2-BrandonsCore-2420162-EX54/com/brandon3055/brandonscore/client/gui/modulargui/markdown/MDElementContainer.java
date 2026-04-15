// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.brandonscore.client.gui.modulargui.markdown;

import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.Minecraft;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import com.brandon3055.brandonscore.client.gui.modulargui.markdown.mdelements.MarkerElement;
import java.util.ArrayList;
import com.brandon3055.brandonscore.client.gui.modulargui.markdown.reader.lib.HAlign;
import java.util.function.BiConsumer;
import com.brandon3055.brandonscore.client.gui.modulargui.markdown.mdelements.MDElementBase;
import java.util.LinkedList;
import com.brandon3055.brandonscore.client.gui.modulargui.MGuiElementBase;

public class MDElementContainer extends MGuiElementBase<MDElementContainer>
{
    private LinkedList<MDElementBase> elements;
    protected BiConsumer<String, Integer> linkClickCallback;
    public MGuiElementBase linkDisplayTarget;
    public int linkDisplayZOffset;
    public MDElementFactory lastFactory;
    public HAlign defaultAlignment;
    private MDElementContainer parentContainer;
    
    public MDElementContainer(final MGuiElementBase initializer) {
        this.elements = new LinkedList<MDElementBase>();
        this.linkClickCallback = null;
        this.linkDisplayTarget = this;
        this.linkDisplayZOffset = 600;
        this.lastFactory = null;
        this.defaultAlignment = HAlign.LEFT;
        this.parentContainer = null;
        this.initializeElementData(initializer);
        this.reportYSizeChange = true;
    }
    
    public MDElementContainer(final MGuiElementBase initializer, final int xPos, final int yPos, final int xSize) {
        super(xPos, yPos);
        this.elements = new LinkedList<MDElementBase>();
        this.linkClickCallback = null;
        this.linkDisplayTarget = this;
        this.linkDisplayZOffset = 600;
        this.lastFactory = null;
        this.defaultAlignment = HAlign.LEFT;
        this.parentContainer = null;
        this.initializeElementData(initializer);
        this.setXSize(xSize);
        this.reportYSizeChange = true;
    }
    
    public MDElementContainer(final MGuiElementBase initializer, final int xSize) {
        this.elements = new LinkedList<MDElementBase>();
        this.linkClickCallback = null;
        this.linkDisplayTarget = this;
        this.linkDisplayZOffset = 600;
        this.lastFactory = null;
        this.defaultAlignment = HAlign.LEFT;
        this.parentContainer = null;
        this.initializeElementData(initializer);
        this.setXSize(xSize);
        this.reportYSizeChange = true;
    }
    
    @Override
    public void reloadElement() {
        super.reloadElement();
    }
    
    public void layoutMarkdownElements() {
        final LayoutHelper layout = new LayoutHelper(this.getInsetRect().x, this.getInsetRect().y, this.getInsetRect().width);
        final List<MDElementBase> currentLine = new ArrayList<MDElementBase>();
        for (final MDElementBase element : this.elements) {
            boolean endOfLine = false;
            if (element instanceof MarkerElement && ((MarkerElement)element).getType() == MarkerElement.Type.NEW_LINE) {
                endOfLine = true;
            }
            element.layoutElement(layout, currentLine);
            if (endOfLine) {
                currentLine.clear();
            }
            else {
                currentLine.add(element);
            }
        }
        currentLine.clear();
        HAlign currentAlignment = this.defaultAlignment;
        final LinkedList<MDElementBase> display = this.getDisplayElements();
        int lineY = this.getInsetRect().y;
        final MDElementBase last = display.isEmpty() ? null : display.getLast();
        for (int i = 0; i < display.size(); ++i) {
            final MDElementBase element2 = display.get(i);
            boolean endOfLine2 = false;
            final boolean newLine = element2 instanceof MarkerElement && ((MarkerElement)element2).getType() == MarkerElement.Type.NEW_LINE;
            if (element2 instanceof MarkerElement && !newLine && element2 != last) {
                if (((MarkerElement)element2).isAlign()) {
                    currentAlignment = ((MarkerElement)element2).getAlign();
                }
            }
            else if (element2.yPos() > lineY || last == element2 || newLine) {
                if (currentAlignment != HAlign.LEFT) {
                    int lineWidth = 0;
                    for (final MDElementBase lineElement : currentLine) {
                        lineWidth += lineElement.xSize();
                    }
                    int offset = layout.getWidth() - lineWidth;
                    if (currentAlignment == HAlign.CENTER) {
                        offset /= 2;
                    }
                    for (final MDElementBase lineElement2 : currentLine) {
                        lineElement2.translate(offset, 0);
                    }
                }
                lineY = element2.yPos();
                endOfLine2 = true;
            }
            if (endOfLine2) {
                currentLine.clear();
            }
            currentLine.add(element2);
        }
        this.setYSize(layout.getContainerHeight() + this.getInsets().bottom + this.getInsets().top);
    }
    
    public void addElement(final MDElementBase element) {
        if (!(element instanceof MarkerElement)) {
            this.addChild(element);
        }
        this.elements.add(element);
    }
    
    public LinkedList<MDElementBase> getElements() {
        return this.elements;
    }
    
    public void clearContainer() {
        this.toRemove.addAll(this.elements);
        this.elements.clear();
    }
    
    public LinkedList<MDElementBase> getDisplayElements() {
        final LinkedList<MDElementBase> displayElements = new LinkedList<MDElementBase>();
        for (final MDElementBase element : this.elements) {
            if (element.hasSubParts) {
                displayElements.addAll(element.subParts);
            }
            else {
                displayElements.add(element);
            }
        }
        return displayElements;
    }
    
    @Override
    public boolean onUpdate() {
        return super.onUpdate();
    }
    
    @Override
    public void renderElement(final Minecraft minecraft, final int mouseX, final int mouseY, final float partialTicks) {
        super.renderElement(minecraft, mouseX, mouseY, partialTicks);
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
    }
    
    @Override
    public void ySizeChanged(final MGuiElementBase elementChanged) {
        if (elementChanged == this) {
            super.ySizeChanged(elementChanged);
        }
    }
    
    public void handleLinkClick(final String linkURL, final int button) {
        if (this.linkClickCallback != null) {
            this.linkClickCallback.accept(linkURL, button);
        }
    }
    
    public void setLinkClickCallback(final BiConsumer<String, Integer> linkClickCallback) {
        this.linkClickCallback = linkClickCallback;
    }
    
    public void inherit(final MDElementContainer parent) {
        this.linkClickCallback = parent.linkClickCallback;
        this.linkDisplayTarget = parent.linkDisplayTarget;
        this.linkDisplayZOffset = parent.linkDisplayZOffset;
        this.parentContainer = parent;
    }
    
    public MDElementContainer getTopLevelContainer() {
        return (this.parentContainer == null) ? this : this.parentContainer.getTopLevelContainer();
    }
}
