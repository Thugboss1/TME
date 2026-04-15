// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.client.gui.modwiki.moddata.guidoctree;

import java.awt.Window;
import com.brandon3055.draconicevolution.client.gui.modwiki.swing.SwingHelper;
import com.brandon3055.draconicevolution.client.gui.modwiki.swing.UIAddBranch;
import java.util.Collection;
import java.util.ArrayList;
import com.brandon3055.draconicevolution.client.gui.modwiki.moddata.WikiDocManager;
import org.w3c.dom.NodeList;
import java.util.Comparator;
import java.io.IOException;
import com.brandon3055.draconicevolution.client.gui.modwiki.guielements.PopupEditContent;
import com.brandon3055.draconicevolution.client.gui.modwiki.guielements.PopupEditMod;
import java.util.List;
import java.util.Collections;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.Minecraft;
import com.brandon3055.brandonscore.lib.StackReference;
import com.brandon3055.brandonscore.client.gui.modulargui_old.modularelements.MGuiSlotRender;
import com.brandon3055.brandonscore.client.gui.modulargui_old.modularelements.MGuiStackIcon;
import com.brandon3055.brandonscore.client.gui.modulargui_old.lib.EnumAlignment;
import codechicken.lib.colour.Colour;
import codechicken.lib.colour.ColourARGB;
import com.brandon3055.draconicevolution.client.gui.modwiki.WikiConfig;
import com.brandon3055.brandonscore.client.gui.modulargui_old.IModularGui;
import org.w3c.dom.Element;
import com.brandon3055.draconicevolution.client.gui.modwiki.GuiModWiki;
import com.brandon3055.brandonscore.client.gui.modulargui_old.MGuiElementBase;
import com.brandon3055.brandonscore.client.gui.modulargui_old.modularelements.MGuiLabel;

public class TreeBranchContent extends TreeBranchRoot
{
    private MGuiLabel label;
    private MGuiElementBase icon;
    private MGuiElementBase iconBackground;
    
    public TreeBranchContent(final GuiModWiki guiWiki, final TreeBranchRoot parent, final Element branchData, final String contentName) {
        super(guiWiki, parent, contentName);
        this.branchData = branchData;
        this.xSize = guiWiki.wikiList.getListEntryWidth();
    }
    
    @Override
    public void initBranches() {
        this.removeChild((MGuiElementBase)this.label);
        this.removeChild(this.icon);
        this.addChild((MGuiElementBase)(this.label = new MGuiLabel(this.guiWiki, this.xPos, this.yPos, this.xSize, this.ySize, this.branchName) {
            public int getTextColour() {
                return WikiConfig.NAV_TEXT;
            }
            
            public boolean getDropShadow() {
                final Colour colour = (Colour)new ColourARGB(WikiConfig.NAV_TEXT);
                final long l = ((colour.r & 0xFF) + (colour.g & 0xFF) + (colour.b & 0xFF)) / 3;
                return l > 80L;
            }
        }.setAlignment(EnumAlignment.LEFT).setWrap(true)));
        final StackReference stackReference = this.getDisplayStack();
        if (stackReference != null) {
            final MGuiStackIcon stackIcon = new MGuiStackIcon(this.modularGui, this.xPos, this.yPos, 18, 18, stackReference);
            final MGuiSlotRender back = new MGuiSlotRender(this.modularGui, this.xPos, this.yPos, 18, 18);
            this.addChild(this.icon = (MGuiElementBase)stackIcon);
            this.addChild(this.iconBackground = (MGuiElementBase)back);
            final int line = this.modularGui.getMinecraft().field_71466_p.func_78271_c(this.branchName, this.label.xSize - 28).size();
            this.ySize = Math.max(22, line * this.modularGui.getMinecraft().field_71466_p.field_78288_b + 7);
            this.label.ySize = this.ySize;
            stackIcon.yOffset = (this.ySize - 18) / 2;
            stackIcon.xOffset = 3;
            back.yOffset = (this.ySize - 18) / 2;
            back.xOffset = 3;
        }
        else {
            this.icon = null;
        }
        this.initElement();
        this.positionElements(this.xPos, this.yPos);
        super.initBranches();
    }
    
    @Override
    public void positionElements(final int newXPos, final int newYPos) {
        if (this.icon != null) {
            this.label.xPos = this.icon.xPos + this.icon.xSize;
            this.label.xSize = this.xSize - this.icon.xSize;
            this.icon.yPos = this.yPos;
            if (this.iconBackground != null) {
                this.iconBackground.yPos = this.yPos;
            }
        }
    }
    
    public void renderBackgroundLayer(final Minecraft minecraft, final int mouseX, final int mouseY, final float partialTicks) {
        final boolean selected = this.isMouseOver(mouseX, mouseY) || this.guiWiki.wikiDataTree.getActiveBranch() == this;
        final int navWindowColour = WikiConfig.NAV_WINDOW;
        if (this.isModBranch) {
            final int back = mixColours(navWindowColour, selected ? 4210752 : 2105376);
            final int pos = mixColours(navWindowColour, 5263440);
            final int neg = mixColours(navWindowColour, 2105376, true);
            this.drawColouredRect((double)(this.xPos + 1), (double)(this.yPos + 1), (double)(this.xSize - 2), (double)(this.ySize - 2), back);
            this.drawColouredRect((double)(this.xPos + 1), (double)(this.yPos + 1), (double)(this.xSize - 2), 0.5, pos);
            this.drawColouredRect((double)(this.xPos + 1), (double)(this.yPos + 1), 0.5, (double)(this.ySize - 2), pos);
            this.drawColouredRect((double)(this.xPos + 1), (double)(this.yPos + this.ySize - 1), (double)(this.xSize - 2), 0.5, neg);
            this.drawColouredRect((double)(this.xPos + this.xSize - 1), (double)(this.yPos + 1), 0.5, (double)(this.ySize - 2), neg);
        }
        else {
            final int back = mixColours(navWindowColour, selected ? 4210752 : 2105376);
            final int pos = mixColours(navWindowColour, 5263440);
            final int neg = mixColours(navWindowColour, 2105376, true);
            this.drawColouredRect((double)(this.xPos + 1), (double)(this.yPos + 1), (double)(this.xSize - 2), (double)(this.ySize - 2), back);
            this.drawColouredRect((double)(this.xPos + 1), (double)(this.yPos + 1), (double)(this.xSize - 2), 0.5, pos);
            this.drawColouredRect((double)(this.xPos + 1), (double)(this.yPos + 1), 0.5, (double)(this.ySize - 2), pos);
            this.drawColouredRect((double)(this.xPos + 1), (double)(this.yPos + this.ySize - 1), (double)(this.xSize - 2), 0.5, neg);
            this.drawColouredRect((double)(this.xPos + this.xSize - 1), (double)(this.yPos + 1), 0.5, (double)(this.ySize - 2), neg);
        }
        if (selected) {
            this.drawBorderedRect((double)(this.xPos + 1), (double)(this.yPos + 1), (double)(this.xSize - 2), (double)(this.ySize - 2), 1.0, 0, -16777216);
        }
        if (WikiConfig.editMode && !this.isModBranch && WikiConfig.drawEditInfo) {
            GlStateManager.func_179094_E();
            GlStateManager.func_179109_b((float)this.xPos, (float)this.yPos, 100.0f);
            GlStateManager.func_179139_a(0.6, 0.6, 1.0);
            final String s = "W:§f" + this.sortingWeight;
            this.drawString(minecraft.field_71466_p, s, 0.0f, 0.0f, 16711680, false);
            this.drawColouredRect(0.0, 0.0, (double)minecraft.field_71466_p.func_78256_a(s), 8.0, -1442840576);
            GlStateManager.func_179121_F();
        }
        super.renderBackgroundLayer(minecraft, mouseX, mouseY, partialTicks);
    }
    
    public boolean renderOverlayLayer(final Minecraft minecraft, final int mouseX, final int mouseY, final float partialTicks) {
        if (WikiConfig.editMode && this.isMouseOver(mouseX, mouseY)) {
            this.drawHoveringText((List)Collections.singletonList(TextFormatting.RED + "[Right click to edit]"), mouseX, mouseY, minecraft.field_71466_p, this.modularGui.screenWidth(), this.modularGui.screenHeight());
            return true;
        }
        return super.renderOverlayLayer(minecraft, mouseX, mouseY, partialTicks);
    }
    
    @Override
    public boolean mouseClicked(final int mouseX, final int mouseY, final int mouseButton) throws IOException {
        if (WikiConfig.editMode && this.isMouseOver(mouseX, mouseY) && mouseButton == 1) {
            if (this.isModBranch) {
                final PopupEditMod editMod = new PopupEditMod(this.modularGui, this.list.xPos + 12, this.list.yPos + 24, this.list.xSize - 12 - this.list.rightPadding, this.list.ySize - 25, this.list, this);
                this.list.addChild((MGuiElementBase)editMod);
                this.list.disableList = true;
                editMod.initElement();
            }
            else {
                final PopupEditContent editContent = new PopupEditContent(this.modularGui, this.list.xPos + 12, this.list.yPos + 24, this.list.xSize - 12 - this.list.rightPadding, this.list.ySize - 25, this.list, this);
                this.list.addChild((MGuiElementBase)editContent);
                this.list.disableList = true;
                editContent.initElement();
            }
            return false;
        }
        return super.mouseClicked(mouseX, mouseY, mouseButton);
    }
    
    public void loadBranchesXML() {
        if (!this.isModBranch) {
            this.loadNonModAttributes();
        }
        this.loadBranchContent();
        final NodeList entryList = this.branchData.getElementsByTagName("entry");
        for (int entryIndex = 0; entryIndex < entryList.getLength(); ++entryIndex) {
            final Element entry = (Element)entryList.item(entryIndex);
            if (entry.getParentNode() == this.branchData) {
                final String name = entry.getAttribute("name");
                final TreeBranchContent contentBranch = new TreeBranchContent(this.guiWiki, this, entry, name);
                this.addSubBranch(contentBranch);
                contentBranch.loadBranchesXML();
            }
        }
        Collections.sort(this.subBranches, TreeBranchContent.BRANCH_SORTER);
    }
    
    public void loadNonModAttributes() {
        if (this.branchData.hasAttribute("branchId")) {
            this.setBranchID(this.branchData.getAttribute("branchId"));
        }
        if (this.branchData.hasAttribute("category")) {
            final String category = this.branchData.getAttribute("category");
            WikiDocManager.loadedCategories.add(category);
        }
    }
    
    public StackReference getDisplayStack() {
        if (!this.isModBranch && this.branchData.hasAttribute("iconType") && this.branchData.getAttribute("iconType").equals("stack") && this.branchData.hasAttribute("icon")) {
            final String stackString = this.branchData.getAttribute("icon");
            StackReference stackRef = StackReference.fromString(stackString);
            if (stackRef == null) {
                stackRef = new StackReference("error");
            }
            return stackRef;
        }
        return null;
    }
    
    @Override
    public void createNewSubBranch() {
        final UIAddBranch frame = new UIAddBranch(this, WikiDocManager.loadedCategories, this.branchID, new ArrayList<String>(this.guiWiki.wikiDataTree.idToBranchMap.keySet()));
        frame.pack();
        frame.setVisible(true);
        SwingHelper.centerOnMinecraftWindow(frame);
    }
}
