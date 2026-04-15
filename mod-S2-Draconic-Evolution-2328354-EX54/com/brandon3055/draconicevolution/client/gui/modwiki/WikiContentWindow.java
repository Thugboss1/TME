// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.client.gui.modwiki;

import java.io.IOException;
import com.brandon3055.brandonscore.client.gui.modulargui_old.modularelements.MGuiListEntry;
import org.w3c.dom.Element;
import com.brandon3055.draconicevolution.utils.LogHelper;
import java.util.List;
import com.brandon3055.draconicevolution.client.gui.modwiki.moddata.displaycontent.DisplayComponentRegistry;
import java.util.ArrayList;
import com.brandon3055.draconicevolution.client.gui.modwiki.moddata.WikiDocManager;
import org.w3c.dom.Node;
import java.util.Iterator;
import com.brandon3055.brandonscore.client.utils.GuiHelper;
import net.minecraft.client.Minecraft;
import com.brandon3055.brandonscore.client.gui.modulargui_old.lib.IScrollListener;
import com.brandon3055.brandonscore.client.gui.modulargui_old.modularelements.MGuiHoverPopup;
import com.brandon3055.brandonscore.client.gui.modulargui_old.modularelements.MGuiScrollBar;
import com.brandon3055.brandonscore.client.gui.modulargui_old.lib.EnumAlignment;
import codechicken.lib.colour.Colour;
import codechicken.lib.colour.ColourARGB;
import java.util.Collection;
import com.brandon3055.brandonscore.client.gui.modulargui_old.IModularGui;
import com.brandon3055.brandonscore.client.gui.modulargui_old.modularelements.MGuiSelectDialog;
import com.brandon3055.brandonscore.client.gui.modulargui_old.modularelements.MGuiButtonSolid;
import com.brandon3055.brandonscore.client.gui.modulargui_old.MGuiElementBase;
import java.util.LinkedList;
import com.brandon3055.draconicevolution.client.gui.modwiki.moddata.displaycontent.DisplayComponentBase;
import com.brandon3055.brandonscore.client.gui.modulargui_old.modularelements.MGuiLabel;
import com.brandon3055.draconicevolution.client.gui.modwiki.moddata.guidoctree.TreeBranchRoot;
import com.brandon3055.brandonscore.client.gui.modulargui_old.lib.IMGuiListener;
import com.brandon3055.brandonscore.client.gui.modulargui_old.modularelements.MGuiList;

public class WikiContentWindow extends MGuiList implements IMGuiListener
{
    private GuiModWiki guiModWiki;
    public TreeBranchRoot activeBranch;
    public MGuiLabel label;
    private boolean initialized;
    public DisplayComponentBase editingComponent;
    public LinkedList<MGuiElementBase> editControls;
    public MGuiButtonSolid add;
    public MGuiButtonSolid delete;
    public MGuiSelectDialog addSelector;
    
    public WikiContentWindow(final GuiModWiki parentGui) {
        super((IModularGui)parentGui);
        this.initialized = false;
        this.editingComponent = null;
        this.editControls = new LinkedList<MGuiElementBase>();
        this.guiModWiki = parentGui;
        this.topPadding = 12;
        this.rightPadding = 4;
    }
    
    public void initElement() {
        this.toRemove.addAll(this.childElements);
        this.addChild((MGuiElementBase)(this.label = new MGuiLabel(this.guiModWiki, this.xPos, this.yPos + 1, this.xSize, 12, this.activeBranch.branchID.equals("ROOT") ? "Project Intelligence" : this.activeBranch.branchName) {
            public int getTextColour() {
                return WikiConfig.NAV_TEXT;
            }
            
            public boolean getDropShadow() {
                final Colour colour = (Colour)new ColourARGB(WikiConfig.NAV_TEXT);
                final long l = ((colour.r & 0xFF) + (colour.g & 0xFF) + (colour.b & 0xFF)) / 3;
                return l > 80L;
            }
        }.setAlignment(EnumAlignment.LEFT)));
        this.addChild((MGuiElementBase)(this.delete = (MGuiButtonSolid)new MGuiButtonSolid(this.guiModWiki, "DELETE", this.xPos + this.xSize - 12, this.yPos, 12, 12, "X") {
            public int getFillColour(final boolean hovering, final boolean disabled) {
                return disabled ? -8947849 : (hovering ? -1 : -65536);
            }
            
            public int getBorderColour(final boolean hovering, final boolean disabled) {
                return disabled ? -11184811 : (hovering ? -65536 : -1);
            }
        }.setListener((IMGuiListener)this).setToolTip(new String[] { "Delete Selected Display Component" })));
        this.delete.disabled = true;
        this.addChild((MGuiElementBase)(this.add = (MGuiButtonSolid)new MGuiButtonSolid(this.modularGui, "ADD", this.xPos + this.xSize - 38, this.yPos, 25, 12, "Add") {
            public int getBorderColour(final boolean hovering, final boolean disabled) {
                return hovering ? -16711936 : -65536;
            }
        }.setListener((IMGuiListener)this).setToolTip(new String[] { "Add New Display Component" })));
        this.delete.setEnabled(WikiConfig.editMode && this.activeBranch.branchData != null);
        this.add.setEnabled(WikiConfig.editMode && this.activeBranch.branchData != null);
        super.initElement();
        this.initialized = true;
    }
    
    protected void initScrollBar() {
        (this.scrollBar = new MGuiScrollBar(this.modularGui, this.xPos + this.xSize - 5, this.yPos + 11, 6, this.ySize - 12) {
            public int getScrollColour() {
                return mixColours(WikiConfig.CONTENT_WINDOW, 5263440);
            }
        }).addChild((MGuiElementBase)new MGuiHoverPopup(this.modularGui, new String[] { "Pro Tip.", "Hold shift while scrolling to scroll faster!" }, (MGuiElementBase)this.scrollBar));
        this.scrollBar.borderColour = 0;
        this.scrollBar.backColour = 0;
        this.addChild((MGuiElementBase)this.scrollBar);
        this.scrollBar.setListener((IScrollListener)this);
        this.scrollBar.parentScrollable = (MGuiElementBase)this;
    }
    
    public void renderBackgroundLayer(final Minecraft minecraft, final int mouseX, final int mouseY, final float partialTicks) {
        final int navWindowColour = WikiConfig.CONTENT_WINDOW;
        final int neg15 = mixColours(navWindowColour, 1381653, true);
        final int pos20 = mixColours(navWindowColour, 2105376);
        final int neg16 = mixColours(navWindowColour, 3158064, true);
        this.drawColouredRect((double)this.xPos, (double)this.yPos, (double)this.xSize, (double)this.ySize, navWindowColour);
        this.drawColouredRect((double)this.xPos, (double)this.yPos, (double)this.xSize, 0.5, pos20);
        this.drawColouredRect((double)this.xPos, this.yPos + 0.5, (double)this.xSize, 0.6, neg15);
        this.drawColouredRect((double)this.xPos, (double)(this.yPos + 1), (double)this.xSize, 11.0, mixColours(navWindowColour, 526344, true));
        this.drawColouredRect((double)this.xPos, this.yPos + 11.5, (double)this.xSize, 0.5, neg16);
        this.drawColouredRect((double)this.xPos, (double)(this.yPos + this.ySize - 1), (double)this.xSize, 1.0, neg16);
        this.drawColouredRect((double)this.xPos, (double)this.yPos, 0.6, (double)this.ySize, pos20);
        this.drawColouredRect(this.xPos + 0.6, this.yPos + 0.5, 0.6, (double)(this.ySize - 1), neg15);
        this.drawColouredRect(this.xPos + this.xSize - 0.6, (double)this.yPos, 0.6, 12.0, pos20);
        this.drawColouredRect(this.xPos + this.xSize - 1.2, this.yPos + 0.5, 0.6, 11.0, neg15);
        if (this.scrollBar.isEnabled() && GuiHelper.isInRect(this.scrollBar.xPos, this.scrollBar.yPos, this.scrollBar.xSize, this.scrollBar.ySize, mouseX, mouseY)) {
            this.drawColouredRect((double)(this.xPos + this.xSize - 4), (double)(this.yPos + 12), 4.0, (double)(this.ySize - 12), mixColours(this.scrollBar.scrollColour, -872415232, true));
        }
        if (this.activeBranch.branchData == null) {
            this.drawString(this.fontRenderer, "[Error: Failed to load page content]", (float)(this.xPos + 3), (float)(this.yPos + 15), 16711680);
        }
        super.renderBackgroundLayer(minecraft, mouseX, mouseY, partialTicks);
    }
    
    public void renderForegroundLayer(final Minecraft minecraft, final int mouseX, final int mouseY, final float partialTicks) {
        super.renderForegroundLayer(minecraft, mouseX, mouseY, partialTicks);
    }
    
    public void updatePositions() {
        if (!this.initialized) {
            return;
        }
        this.label.xPos = this.xPos;
        this.label.yPos = this.yPos + 1;
        this.label.xSize = this.xSize;
    }
    
    public void setEditingComponent(final DisplayComponentBase component) {
        this.topPadding = 12;
        if (!this.initialized) {
            return;
        }
        if (this.editingComponent != null) {
            this.editingComponent.isBeingEdited = false;
            if (this.editingComponent.requiresSave) {
                this.editingComponent.requiresSave = false;
                this.editingComponent.save();
            }
        }
        this.editingComponent = component;
        this.toRemove.addAll(this.editControls);
        this.editControls.clear();
        this.delete.disabled = (component == null);
        if (this.editingComponent == null) {
            this.label.setEnabled(true);
            this.updateEntriesAndScrollBar();
            return;
        }
        this.editingComponent.isBeingEdited = true;
        this.label.setEnabled(false);
        this.editControls.addAll(this.editingComponent.getEditControls());
        int offset = 0;
        int yOffset = 0;
        for (final MGuiElementBase element : this.editControls) {
            if (this.xPos + offset + element.xSize > this.xPos + this.xSize - 40) {
                offset = 0;
                yOffset += 12;
                this.topPadding = 12 + yOffset;
            }
            this.addChild(element);
            element.xPos = this.xPos + offset;
            offset += element.xSize + 1;
            element.yPos = this.yPos + yOffset;
        }
        this.updateEntriesAndScrollBar();
    }
    
    public void onMGuiEvent(final String eventString, final MGuiElementBase eventElement) {
        if (eventElement == this.delete && this.editingComponent != null) {
            this.editingComponent.element.getParentNode().removeChild(this.editingComponent.element);
            try {
                this.activeBranch.save();
                WikiDocManager.reload(false, true, true);
                this.guiModWiki.wikiDataTree.reOpenLast();
                this.setEditingComponent(null);
            }
            catch (final Exception e) {
                e.printStackTrace();
            }
        }
        else if (eventElement == this.add) {
            if (this.addSelector != null) {
                this.modularGui.getManager().remove((MGuiElementBase)this.addSelector);
                this.addSelector = null;
                return;
            }
            this.addSelector = new MGuiSelectDialog(this.modularGui, this.xPos, this.yPos, 10, 50);
            final List<MGuiElementBase> list = new ArrayList<MGuiElementBase>();
            int width = 10;
            for (final String option : DisplayComponentRegistry.REGISTRY.keySet()) {
                final int optionWidth = this.fontRenderer.func_78256_a(option) + 4;
                if (optionWidth + 10 > width) {
                    width = optionWidth + 10;
                }
                list.add((MGuiElementBase)new MGuiLabel(this.modularGui, 0, 0, optionWidth, 12, option));
            }
            this.addSelector.xPos = this.xPos + this.xSize - (width + 4);
            this.addSelector.yPos = this.yPos + 12;
            this.addSelector.ySize = Math.min(list.size() * 12 + 4, this.ySize - 12);
            this.addSelector.initElement();
            this.addSelector.setOptions((List)list);
            this.addSelector.setListener((IMGuiListener)this);
            this.modularGui.getManager().add((MGuiElementBase)this.addSelector, 2);
        }
        else if (eventString.equals("SELECTOR_PICK") && eventElement instanceof MGuiLabel) {
            final String type = ((MGuiLabel)eventElement).displayString;
            final Element element = this.activeBranch.branchData.getOwnerDocument().createElement("content");
            final int index = (this.activeBranch.branchContent.size() == 0) ? 0 : (this.activeBranch.branchContent.getLast().posIndex + 1);
            element.setAttribute("index", String.valueOf(index));
            element.setAttribute("type", type);
            final Node node = this.activeBranch.branchData.getFirstChild();
            if (node == null) {
                this.activeBranch.branchData.appendChild(element);
            }
            else {
                this.activeBranch.branchData.insertBefore(element, node);
            }
            final DisplayComponentBase component = DisplayComponentRegistry.createComponent(this.guiModWiki, type, element, this.activeBranch);
            if (component == null) {
                LogHelper.error((Object)"Failed to create display component... This should not happen.");
                return;
            }
            this.modularGui.getManager().remove((MGuiElementBase)this.addSelector);
            this.addSelector = null;
            component.onCreated();
            try {
                this.activeBranch.save();
                WikiDocManager.reload(false, true, true);
                this.guiModWiki.wikiDataTree.reOpenLast();
            }
            catch (final Exception e2) {
                e2.printStackTrace();
            }
        }
    }
    
    public void setActiveBranch(final TreeBranchRoot activeBranch) {
        if (activeBranch != this.activeBranch && this.scrollBar != null) {
            this.scrollBar.setScrollPos(0.0);
        }
        this.activeBranch = activeBranch;
        this.setEditingComponent(null);
        if (this.label != null) {
            this.label.setDisplayString(activeBranch.branchID.equals("ROOT") ? "Project Intelligence" : activeBranch.branchName);
        }
        this.clear();
        for (final DisplayComponentBase entry : activeBranch.branchContent) {
            entry.setXSize(this.xSize - this.leftPadding - this.rightPadding);
            this.addEntry((MGuiListEntry)entry);
            entry.initElement();
        }
    }
    
    public boolean mouseClicked(final int mouseX, final int mouseY, final int mouseButton) throws IOException {
        if (super.mouseClicked(mouseX, mouseY, mouseButton)) {
            return true;
        }
        if (this.editingComponent != null && !this.editingComponent.isMouseOver(mouseX, mouseY)) {
            this.setEditingComponent(null);
        }
        if (this.addSelector != null && !this.addSelector.isMouseOver(mouseX, mouseY)) {
            this.modularGui.getManager().remove((MGuiElementBase)this.addSelector);
            this.addSelector = null;
        }
        return false;
    }
}
