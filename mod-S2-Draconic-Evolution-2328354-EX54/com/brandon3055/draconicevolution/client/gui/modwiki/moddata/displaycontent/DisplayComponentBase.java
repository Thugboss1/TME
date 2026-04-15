// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.client.gui.modwiki.moddata.displaycontent;

import com.brandon3055.draconicevolution.utils.LogHelper;
import net.minecraft.client.Minecraft;
import com.brandon3055.brandonscore.client.gui.modulargui_old.modularelements.MGuiButton;
import com.brandon3055.brandonscore.client.gui.modulargui_old.modularelements.MGuiButtonSolid;
import com.brandon3055.brandonscore.client.gui.modulargui_old.MGuiElementBase;
import java.util.LinkedList;
import java.io.IOException;
import com.brandon3055.draconicevolution.client.gui.modwiki.WikiConfig;
import com.brandon3055.brandonscore.client.gui.modulargui_old.IModularGui;
import com.brandon3055.brandonscore.client.gui.modulargui_old.lib.EnumAlignment;
import org.w3c.dom.Element;
import com.brandon3055.draconicevolution.client.gui.modwiki.moddata.guidoctree.TreeBranchRoot;
import com.brandon3055.draconicevolution.client.gui.modwiki.GuiModWiki;
import com.brandon3055.brandonscore.client.gui.modulargui_old.lib.IMGuiListener;
import com.brandon3055.brandonscore.client.gui.modulargui_old.modularelements.MGuiListEntry;

public abstract class DisplayComponentBase extends MGuiListEntry implements IMGuiListener
{
    private GuiModWiki modWiki;
    protected String componentType;
    public TreeBranchRoot branch;
    public Element element;
    public EnumAlignment alignment;
    public boolean shadow;
    private int colour;
    public boolean colourSet;
    public int posIndex;
    public DCSplitContainer container;
    public boolean requiresSave;
    public boolean isBeingEdited;
    public int saveTimer;
    public static final String ATTRIB_ALIGNMENT = "alignment";
    public static final String ATTRIB_SHADOW = "shadow";
    public static final String ATTRIB_COLOUR = "colour";
    
    public DisplayComponentBase(final GuiModWiki modWiki, final String componentType, final TreeBranchRoot branch) {
        super((IModularGui)modWiki);
        this.alignment = EnumAlignment.CENTER;
        this.colour = 16777215;
        this.colourSet = false;
        this.posIndex = 0;
        this.container = null;
        this.requiresSave = false;
        this.isBeingEdited = false;
        this.saveTimer = 0;
        this.modWiki = modWiki;
        this.componentType = componentType;
        this.branch = branch;
    }
    
    public int getEntryHeight() {
        return this.ySize;
    }
    
    public void moveEntry(final int newXPos, final int newYPos) {
        final int moveX = newXPos - this.xPos;
        final int moveY = newYPos - this.yPos;
        this.moveBy(moveX, moveY);
    }
    
    public void setXSize(final int xSize) {
        this.xSize = xSize;
    }
    
    public boolean mouseClicked(final int mouseX, final int mouseY, final int mouseButton) throws IOException {
        if (WikiConfig.editMode && this.isMouseOver(mouseX, mouseY) && this.modWiki.contentWindow.editingComponent != this) {
            this.modWiki.contentWindow.setEditingComponent(this);
            return true;
        }
        return super.mouseClicked(mouseX, mouseY, mouseButton);
    }
    
    public LinkedList<MGuiElementBase> getEditControls() {
        final LinkedList<MGuiElementBase> list = new LinkedList<MGuiElementBase>();
        list.add((MGuiElementBase)new MGuiButtonSolid(this.modularGui, "MOVE_UP", 0, 0, 10, 12, "\u25b2") {
            public int getBorderColour(final boolean hovering, final boolean disabled) {
                return hovering ? -16711936 : -65536;
            }
        }.setListener((IMGuiListener)this).setToolTip(new String[] { "Move Element Up" }));
        list.add((MGuiElementBase)new MGuiButtonSolid(this.modularGui, "MOVE_DOWN", 0, 0, 10, 12, "\u25bc") {
            public int getBorderColour(final boolean hovering, final boolean disabled) {
                return hovering ? -16711936 : -65536;
            }
        }.setListener((IMGuiListener)this).setToolTip(new String[] { "Move Element Down" }));
        return list;
    }
    
    protected boolean keyTyped(final char typedChar, final int keyCode) throws IOException {
        return super.keyTyped(typedChar, keyCode);
    }
    
    public void onMGuiEvent(final String eventString, final MGuiElementBase eventElement) {
        if (eventElement instanceof MGuiButton && ((MGuiButton)eventElement).buttonName.equals("MOVE_UP")) {
            final int listIndex = this.branch.branchContent.indexOf(this);
            if (listIndex <= 0) {
                return;
            }
            final DisplayComponentBase compAbove = this.branch.branchContent.get(listIndex - 1);
            this.element.setAttribute("index", String.valueOf(compAbove.posIndex));
            compAbove.element.setAttribute("index", String.valueOf(this.posIndex));
            try {
                this.branch.save();
                this.branch.loadBranchContent();
                this.modWiki.wikiDataTree.setActiveBranch(this.branch);
                this.modWiki.contentWindow.setEditingComponent(this.branch.branchContent.get(listIndex - 1));
            }
            catch (final Exception e) {
                e.printStackTrace();
            }
        }
        else if (eventElement instanceof MGuiButton && ((MGuiButton)eventElement).buttonName.equals("MOVE_DOWN")) {
            final int listIndex = this.branch.branchContent.indexOf(this);
            if (listIndex + 1 >= this.branch.branchContent.size()) {
                return;
            }
            final DisplayComponentBase compBellow = this.branch.branchContent.get(listIndex + 1);
            this.element.setAttribute("index", String.valueOf(compBellow.posIndex));
            compBellow.element.setAttribute("index", String.valueOf(this.posIndex));
            try {
                this.branch.save();
                this.branch.loadBranchContent();
                this.modWiki.wikiDataTree.setActiveBranch(this.branch);
                this.modWiki.contentWindow.setEditingComponent(this.branch.branchContent.get(listIndex + 1));
            }
            catch (final Exception e) {
                e.printStackTrace();
            }
        }
        else if (eventElement instanceof MGuiButton && ((MGuiButton)eventElement).buttonName.equals("TOGGLE_ALIGN")) {
            this.alignment = ((this.alignment == EnumAlignment.LEFT) ? EnumAlignment.CENTER : ((this.alignment == EnumAlignment.CENTER) ? EnumAlignment.RIGHT : EnumAlignment.LEFT));
            this.element.setAttribute("alignment", this.alignment.name());
            this.save();
        }
    }
    
    public void save() {
        try {
            int index = this.branch.branchContent.indexOf(this);
            if (this.container != null) {
                index = this.branch.branchContent.indexOf(this.container);
            }
            this.branch.save();
            this.branch.loadBranchContent();
            this.modWiki.wikiDataTree.setActiveBranch(this.branch);
            final DisplayComponentBase comp = (index >= 0 && index < this.branch.branchContent.size()) ? this.branch.branchContent.get(index) : null;
            if (comp instanceof DCSplitContainer && this.container != null) {
                final String side = this.element.getAttribute("splitSide");
                this.modWiki.contentWindow.setEditingComponent(side.equals("LEFT") ? ((DCSplitContainer)comp).componentLeft : (side.equals("RIGHT") ? ((DCSplitContainer)comp).componentRight : null));
            }
            else {
                this.modWiki.contentWindow.setEditingComponent(comp);
            }
        }
        catch (final Exception e) {
            e.printStackTrace();
        }
    }
    
    public void renderBackgroundLayer(final Minecraft minecraft, final int mouseX, final int mouseY, final float partialTicks) {
        if (WikiConfig.editMode && WikiConfig.drawEditInfo) {
            this.drawBorderedRect((double)this.xPos, (double)this.yPos, (double)this.xSize, (double)this.ySize, 0.5, 0, (this.modWiki.contentWindow.editingComponent == this) ? -16711936 : -65536);
            if (this.isMouseOver(mouseX, mouseY)) {
                final int x = this.list.xPos;
                final int y = this.list.yPos - 10;
                this.zOffset += 200.0;
                final String s = "Content Type: <" + this.componentType + "> Click to edit";
                this.drawColouredRect((double)x, (double)y, (double)(this.fontRenderer.func_78256_a(s) + 2), 10.0, -16777216);
                this.drawString(this.fontRenderer, s, (float)(x + 1), (float)(y + 1), 16711680);
                this.zOffset -= 200.0;
            }
        }
        super.renderBackgroundLayer(minecraft, mouseX, mouseY, partialTicks);
    }
    
    public void loadFromXML(final Element element) {
        this.element = element;
        try {
            this.posIndex = Integer.parseInt(element.getAttribute("index"));
        }
        catch (final Exception e) {
            LogHelper.error((Object)("Failed to load component index in: " + this.branch.branchID + " Attempting to insert in the correct location based on document order."));
            e.printStackTrace();
            this.posIndex = this.branch.branchContent.size();
        }
        if (element.hasAttribute("alignment")) {
            final String align = element.getAttribute("alignment");
            this.alignment = EnumAlignment.valueOf(align.toUpperCase());
        }
        if (element.hasAttribute("shadow")) {
            this.shadow = Boolean.parseBoolean(element.getAttribute("shadow"));
        }
        if (element.hasAttribute("colour") && element.getAttribute("colour").length() > 0) {
            try {
                this.colour = Integer.parseInt(element.getAttribute("colour"), 16);
                this.colourSet = true;
            }
            catch (final Exception e) {
                LogHelper.error((Object)("Error reading element colour: " + element + " In:" + this.branch.branchID));
                e.printStackTrace();
            }
        }
    }
    
    public abstract void onCreated();
    
    public boolean onUpdate() {
        if (this.saveTimer > 0) {
            --this.saveTimer;
            if (this.saveTimer <= 0) {
                this.requiresSave = false;
                this.save();
                return true;
            }
        }
        return super.onUpdate();
    }
    
    public int getColour() {
        return this.colourSet ? this.colour : WikiConfig.TEXT_COLOUR;
    }
    
    public void setColour(final int colour) {
        this.colour = colour;
        this.colourSet = true;
    }
}
