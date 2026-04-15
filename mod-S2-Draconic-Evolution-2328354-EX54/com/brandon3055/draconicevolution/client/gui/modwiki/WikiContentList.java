// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.client.gui.modwiki;

import org.w3c.dom.Element;
import org.w3c.dom.Document;
import com.brandon3055.draconicevolution.client.gui.modwiki.moddata.WikiDocManager;
import java.io.File;
import org.w3c.dom.Node;
import net.minecraft.util.StringUtils;
import com.brandon3055.brandonscore.client.gui.modulargui_old.modularelements.MGuiListEntry;
import com.brandon3055.draconicevolution.client.gui.modwiki.moddata.guidoctree.TreeBranchRoot;
import java.io.IOException;
import java.util.Iterator;
import com.brandon3055.brandonscore.client.utils.GuiHelper;
import net.minecraft.client.Minecraft;
import com.brandon3055.brandonscore.client.gui.modulargui_old.lib.IScrollListener;
import com.brandon3055.brandonscore.client.gui.modulargui_old.modularelements.MGuiScrollBar;
import com.brandon3055.brandonscore.client.gui.modulargui_old.lib.EnumAlignment;
import net.minecraft.client.resources.I18n;
import com.brandon3055.brandonscore.client.gui.modulargui_old.MGuiElementBase;
import java.util.Collection;
import java.util.Collections;
import java.util.ArrayList;
import com.brandon3055.brandonscore.client.gui.modulargui_old.IModularGui;
import java.util.List;
import com.brandon3055.draconicevolution.client.gui.modwiki.guielements.WikiTreeButton;
import java.util.LinkedList;
import com.brandon3055.brandonscore.client.gui.modulargui_old.modularelements.MGuiButtonSolid;
import com.brandon3055.brandonscore.client.gui.modulargui_old.modularelements.MGuiLabel;
import com.brandon3055.brandonscore.client.gui.modulargui_old.lib.IMGuiListener;
import com.brandon3055.brandonscore.client.gui.modulargui_old.modularelements.MGuiList;

public class WikiContentList extends MGuiList implements IMGuiListener
{
    private GuiModWiki guiModWiki;
    private MGuiLabel navLabel;
    private MGuiLabel branchLabel;
    private MGuiButtonSolid buttonToggleNav;
    private LinkedList<WikiTreeButton> treeButtons;
    public List<ToAdd> toAddList;
    private MGuiButtonSolid buttonAddBranch;
    private boolean navUpdateRequired;
    public boolean isHidden;
    private int maxXSize;
    
    public WikiContentList(final GuiModWiki parentGui) {
        super((IModularGui)parentGui);
        this.treeButtons = new LinkedList<WikiTreeButton>();
        this.toAddList = Collections.synchronizedList(new ArrayList<ToAdd>());
        this.navUpdateRequired = true;
        this.isHidden = false;
        this.maxXSize = 150;
        this.guiModWiki = parentGui;
        this.topPadding = 24;
        this.leftPadding = 12;
        this.bottomPadding = 2;
    }
    
    public void initElement() {
        this.toRemove.addAll(this.childElements);
        this.addChild((MGuiElementBase)(this.buttonToggleNav = ((MGuiButtonSolid)new MGuiButtonSolid(this.modularGui, "TOGGLE_PANEL", this.xSize - 11, this.yPos + 1, 10, 10, "<") {
            public int getTextColour(final boolean hovered, final boolean disabled) {
                return mixColours(WikiConfig.NAV_WINDOW, hovered ? 6316128 : 4210752);
            }
        }.setListener((IMGuiListener)this).setToolTip(new String[] { "Toggle Navigation Window" })).setColours(0, 0, 0)));
        this.addChild((MGuiElementBase)(this.navLabel = new MGuiLabel(this.modularGui, this.xPos, this.yPos, this.xSize, 12, I18n.func_135052_a("guiwiki.label.navigation", new Object[0])) {
            public int getTextColour() {
                return WikiConfig.TEXT_COLOUR;
            }
        }.setAlignment(EnumAlignment.LEFT).setShadow(false)));
        this.addChild((MGuiElementBase)(this.branchLabel = new MGuiLabel(this.modularGui, this.xPos + 12, this.yPos + 12, this.maxXSize - 12, 12, I18n.func_135052_a("guiwiki.label.mods", new Object[0])) {
            public int getTextColour() {
                return WikiConfig.TEXT_COLOUR;
            }
        }.setShadow(false)));
        this.addChild((MGuiElementBase)(this.buttonAddBranch = (MGuiButtonSolid)new MGuiButtonSolid(this.modularGui, "ADD_BRANCH", this.xPos + this.maxXSize - 40, this.yPos, 28, 12, "[§4add§r]") {
            public int getTextColour(final boolean hovered, final boolean disabled) {
                return hovered ? 16777215 : -16777216;
            }
        }.setColours(0, 0, 0).setShadow(false)));
        this.buttonAddBranch.setListener((IMGuiListener)this).setToolTip(new String[] { "Add new sub-branch to the selected branch", "Adds a new mod branch if on the Mods branch", "Otherwise adds a new sub branch." }).setEnabled(false);
        this.branchLabel.trim = true;
        super.initElement();
        this.updateHiddenState();
        this.updateNavButtons();
    }
    
    protected void initScrollBar() {
        if (this.scrollBar != null) {
            this.removeChild((MGuiElementBase)this.scrollBar);
        }
        this.addChild((MGuiElementBase)(this.scrollBar = new MGuiScrollBar(this.modularGui, this.xPos + this.xSize - 5, this.yPos + 23, 6, this.ySize - 24) {
            public int getScrollColour() {
                return mixColours(WikiConfig.NAV_WINDOW, 5263440);
            }
        }));
        this.scrollBar.setListener((IScrollListener)this);
        this.scrollBar.parentScrollable = (MGuiElementBase)this;
        this.scrollBar.borderColour = 0;
        this.scrollBar.backColour = 0;
    }
    
    public void renderBackgroundLayer(final Minecraft minecraft, final int mouseX, final int mouseY, final float partialTicks) {
        final int navWindowColour = WikiConfig.NAV_WINDOW;
        final int neg10 = mixColours(navWindowColour, 1052688, true);
        final int pos10 = mixColours(navWindowColour, 1052688);
        final int pos11 = mixColours(navWindowColour, 1381653);
        final int neg11 = mixColours(navWindowColour, 1381653, true);
        final int pos12 = mixColours(navWindowColour, 2105376);
        this.drawColouredRect((double)this.xPos, (double)this.yPos, (double)this.xSize, (double)this.ySize, navWindowColour);
        this.drawColouredRect((double)(this.xPos + this.xSize), (double)this.yPos, 0.5, (double)this.ySize, neg10);
        this.drawColouredRect((double)this.xPos, (double)this.yPos, (double)this.xSize, 12.0, pos10);
        this.drawColouredRect((double)this.xPos, (double)this.yPos, (double)this.xSize, 0.5, pos12);
        this.drawColouredRect((double)this.xPos, this.yPos + 11.5, (double)this.xSize, 0.5, neg10);
        this.drawColouredRect(this.xPos + 11.5, (double)(this.yPos + 12), 0.5, (double)(this.ySize - 12), neg11);
        this.drawColouredRect((double)(this.xPos + 12), (double)(this.yPos + 12), 0.5, (double)(this.ySize - 12), pos11);
        this.drawColouredRect((double)this.xPos, (double)(this.yPos + 12), (double)this.xSize, 0.5, pos12);
        this.drawColouredRect((double)(this.xPos + 12), this.yPos + 23.5, (double)(this.xSize - 12), 0.5, neg10);
        this.drawColouredRect((double)(this.xPos + 12), (double)(this.yPos + this.ySize - 2), (double)(this.xSize - 12), 2.0, neg11);
        if (!this.isHidden && this.scrollBar.isEnabled() && GuiHelper.isInRect(this.scrollBar.xPos, this.scrollBar.yPos, this.scrollBar.xSize, this.scrollBar.ySize, mouseX, mouseY)) {
            this.drawColouredRect((double)(this.xPos + this.xSize - 4), (double)(this.yPos + 24), 4.0, (double)(this.ySize - 24), mixColours(this.scrollBar.scrollColour, -872415232, true));
        }
        super.renderBackgroundLayer(minecraft, mouseX, mouseY, partialTicks);
    }
    
    public void renderForegroundLayer(final Minecraft minecraft, final int mouseX, final int mouseY, final float partialTicks) {
        super.renderForegroundLayer(minecraft, mouseX, mouseY, partialTicks);
    }
    
    public void onMGuiEvent(final String event, final MGuiElementBase element) {
        if (element == this.buttonToggleNav) {
            this.isHidden = !this.isHidden;
            this.updateHiddenState();
        }
        else if (element == this.buttonAddBranch) {
            this.guiModWiki.wikiDataTree.getActiveBranch().createNewSubBranch();
        }
    }
    
    public boolean mouseClicked(final int mouseX, final int mouseY, final int mouseButton) throws IOException {
        if (!this.isMouseOver(mouseX, mouseY)) {
            return false;
        }
        for (final MGuiElementBase element : this.nonListEntries) {
            if (element.isEnabled() && element.mouseClicked(mouseX, mouseY, mouseButton)) {
                return true;
            }
        }
        for (final MGuiElementBase element : this.listEntries) {
            if (element.isEnabled() && element.mouseClicked(mouseX, mouseY, mouseButton)) {
                return this.navUpdateRequired = true;
            }
        }
        return false;
    }
    
    public boolean onUpdate() {
        this.checkAddQue();
        if (this.navUpdateRequired) {
            this.navUpdateRequired = false;
            this.updateNavButtons();
        }
        return super.onUpdate();
    }
    
    private void updateHiddenState() {
        this.scrollBar.setEnabled(!this.isHidden && this.scrollBarEnabled);
        this.scrollBar.xPos = this.xPos + this.maxXSize - 5;
        this.navLabel.setEnabled(!this.isHidden);
        this.branchLabel.setEnabled(!this.isHidden);
        this.buttonAddBranch.setEnabled(!this.isHidden && WikiConfig.editMode);
        this.xSize = (this.isHidden ? 12 : this.maxXSize);
        this.buttonToggleNav.xPos = this.xSize - 11;
        this.buttonToggleNav.displayString = (this.isHidden ? ">" : "<");
        this.disableList = this.isHidden;
        this.guiModWiki.updateWindowPositions();
        this.guiModWiki.contentWindow.setActiveBranch(this.guiModWiki.wikiDataTree.getActiveBranch());
    }
    
    public void updateNavButtons() {
        TreeBranchRoot branch = this.guiModWiki.wikiDataTree.getActiveBranch().parent;
        this.removeChildByGroup("TREE_BUTTON_GROUP");
        this.treeButtons.clear();
        int currentLength = 0;
        while (branch != null) {
            final int height = this.guiModWiki.getMinecraft().field_71466_p.func_78256_a(branch.branchName) + 6;
            if (currentLength + height > this.yPos + this.ySize - this.bottomPadding) {
                break;
            }
            final WikiTreeButton newButton = new WikiTreeButton(this.modularGui, this.xPos, this.yPos + 12, 12, height, branch.branchName, branch);
            newButton.addToGroup("TREE_BUTTON_GROUP");
            this.addChild((MGuiElementBase)newButton);
            for (final WikiTreeButton wikiTreeButton : this.treeButtons) {
                final WikiTreeButton button = wikiTreeButton;
                wikiTreeButton.yPos += height;
                if (button.yPos + button.ySize > currentLength) {
                    currentLength = button.yPos + button.ySize;
                }
            }
            this.treeButtons.add(newButton);
            branch = branch.parent;
        }
    }
    
    public void reloadList() {
        this.clear();
        for (final TreeBranchRoot branch : this.guiModWiki.wikiDataTree.getActiveList()) {
            this.addEntry(branch);
        }
        this.branchLabel.setDisplayString(this.guiModWiki.wikiDataTree.getActiveBranch().branchName);
        this.updateNavButtons();
    }
    
    public MGuiList addEntry(final MGuiListEntry entry) {
        entry.xSize = this.maxXSize - this.leftPadding - this.rightPadding - 4;
        return super.addEntry(entry);
    }
    
    public int getListEntryWidth() {
        return this.maxXSize - this.rightPadding - this.leftPadding;
    }
    
    private void checkAddQue() {
        if (this.toAddList.isEmpty()) {
            return;
        }
        for (final ToAdd toAdd : this.toAddList) {
            final Document doc = toAdd.branch.branchData.getOwnerDocument();
            final Element subBranch = doc.createElement("entry");
            subBranch.setAttribute("name", toAdd.name);
            subBranch.setAttribute("branchId", toAdd.branch.branchID + (toAdd.branch.isModBranch ? ":" : "/") + toAdd.id);
            subBranch.setAttribute("iconType", "off");
            if (!StringUtils.func_151246_b(toAdd.category)) {
                subBranch.setAttribute("category", toAdd.category);
            }
            toAdd.branch.branchData.appendChild(subBranch);
            try {
                WikiDocManager.writeXMLToFile(doc, WikiDocManager.documentToFileMap.get(doc));
            }
            catch (final Exception e) {
                e.printStackTrace();
            }
            WikiDocManager.reload(true, true, true);
            if (this.guiModWiki.wikiDataTree.idToBranchMap.containsKey(toAdd.branch.branchID)) {
                this.guiModWiki.wikiDataTree.setActiveBranch(this.guiModWiki.wikiDataTree.idToBranchMap.get(toAdd.branch.branchID));
            }
        }
        this.toAddList.clear();
    }
    
    public static class ToAdd
    {
        public final String name;
        public final String id;
        public final String category;
        public final TreeBranchRoot branch;
        
        public ToAdd(final String name, final String id, final String category, final TreeBranchRoot branch) {
            this.name = name;
            this.id = id;
            this.category = category;
            this.branch = branch;
        }
    }
}
