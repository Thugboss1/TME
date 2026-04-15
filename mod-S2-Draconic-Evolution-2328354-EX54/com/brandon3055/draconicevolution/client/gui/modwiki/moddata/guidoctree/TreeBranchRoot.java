// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.client.gui.modwiki.moddata.guidoctree;

import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import java.util.List;
import java.util.Collections;
import com.brandon3055.draconicevolution.client.gui.modwiki.moddata.displaycontent.DisplayComponentRegistry;
import com.brandon3055.draconicevolution.utils.LogHelper;
import com.brandon3055.draconicevolution.client.gui.modwiki.moddata.WikiDocManager;
import com.brandon3055.draconicevolution.client.gui.modwiki.WikiContentList;
import java.awt.Window;
import com.brandon3055.draconicevolution.client.gui.modwiki.swing.SwingHelper;
import com.brandon3055.draconicevolution.client.gui.modwiki.swing.UIAddModBranch;
import java.io.IOException;
import net.minecraft.client.audio.ISound;
import net.minecraft.client.audio.PositionedSoundRecord;
import net.minecraft.init.SoundEvents;
import com.brandon3055.brandonscore.client.gui.modulargui_old.MGuiElementBase;
import java.util.Iterator;
import com.brandon3055.brandonscore.client.gui.modulargui_old.IModularGui;
import java.util.Comparator;
import com.brandon3055.draconicevolution.client.gui.modwiki.moddata.displaycontent.DisplayComponentBase;
import java.util.LinkedList;
import com.brandon3055.draconicevolution.client.gui.modwiki.GuiModWiki;
import org.w3c.dom.Element;
import com.brandon3055.brandonscore.client.gui.modulargui_old.modularelements.MGuiListEntry;

public class TreeBranchRoot extends MGuiListEntry
{
    public static final String ATTRIB_WEIGHT = "sortingWeight";
    public Element branchData;
    public GuiModWiki guiWiki;
    public LinkedList<TreeBranchRoot> subBranches;
    public LinkedList<DisplayComponentBase> branchContent;
    public TreeBranchRoot parent;
    public String branchName;
    public String branchID;
    public boolean isModBranch;
    public int sortingWeight;
    public static Comparator<DisplayComponentBase> CONTENT_SORTER;
    public static Comparator<TreeBranchRoot> BRANCH_SORTER;
    
    public TreeBranchRoot(final GuiModWiki guiWiki, final TreeBranchRoot parent, final String branchName) {
        super((IModularGui)guiWiki);
        this.subBranches = new LinkedList<TreeBranchRoot>();
        this.branchContent = new LinkedList<DisplayComponentBase>();
        this.branchName = "[Unknown Branch]";
        this.branchID = "ROOT";
        this.isModBranch = false;
        this.sortingWeight = 0;
        this.parent = parent;
        this.branchName = branchName;
        this.guiWiki = guiWiki;
        this.ySize = 20;
        this.xSize = ((guiWiki.wikiList != null) ? guiWiki.wikiList.getListEntryWidth() : 50);
    }
    
    public void initBranches() {
        for (final TreeBranchRoot sub : this.subBranches) {
            sub.initBranches();
        }
    }
    
    public void addSubBranch(final TreeBranchRoot branch) {
        this.subBranches.add(branch);
    }
    
    public int getEntryHeight() {
        return this.ySize;
    }
    
    public void moveEntry(final int newXPos, final int newYPos) {
        this.xPos = newXPos;
        this.yPos = newYPos;
        for (final MGuiElementBase element : this.childElements) {
            element.xPos = newXPos;
            element.yPos = newYPos;
        }
        this.positionElements(newXPos, newYPos);
    }
    
    public void positionElements(final int newXPos, final int newYPos) {
    }
    
    public boolean mouseClicked(final int mouseX, final int mouseY, final int mouseButton) throws IOException {
        if (this.isMouseOver(mouseX, mouseY)) {
            this.guiWiki.wikiDataTree.setActiveBranch(this);
            this.modularGui.getMinecraft().func_147118_V().func_147682_a((ISound)PositionedSoundRecord.func_184371_a(SoundEvents.field_187909_gi, 1.0f));
            return true;
        }
        return super.mouseClicked(mouseX, mouseY, mouseButton);
    }
    
    public void createNewSubBranch() {
        final UIAddModBranch frame = new UIAddModBranch(this);
        frame.pack();
        frame.setVisible(true);
        SwingHelper.centerOnMinecraftWindow(frame);
    }
    
    public void createNewSubBranch(final String name, final String id, final String category, final TreeBranchRoot branch) {
        this.guiWiki.wikiList.toAddList.add(new WikiContentList.ToAdd(name, id, category, branch));
    }
    
    public void setBranchID(final String id) {
        this.branchID = id;
        this.guiWiki.wikiDataTree.idToBranchMap.put(id, this);
    }
    
    public void save() throws Exception {
        WikiDocManager.saveChanges(this.branchData.getOwnerDocument());
    }
    
    public void loadBranchContent() {
        this.branchContent.clear();
        if (this.branchData.hasAttribute("sortingWeight")) {
            try {
                this.sortingWeight = Integer.parseInt(this.branchData.getAttribute("sortingWeight"));
                if (this.sortingWeight < 0) {
                    this.sortingWeight = 0;
                }
            }
            catch (final Exception ex) {}
        }
        final NodeList nodeList = this.branchData.getElementsByTagName("content");
        for (int i = 0; i < nodeList.getLength(); ++i) {
            final Node node = nodeList.item(i);
            if (node.getParentNode() == this.branchData) {
                if (!(node instanceof Element)) {
                    LogHelper.dev((Object)("Node Is Not An Element: " + node));
                }
                else {
                    final Element content = (Element)node;
                    final String type = content.getAttribute("type");
                    final DisplayComponentBase displayComponent = DisplayComponentRegistry.createComponent(this.guiWiki, type, content, this);
                    if (displayComponent != null) {
                        this.branchContent.add(displayComponent);
                    }
                }
            }
        }
        Collections.sort(this.branchContent, TreeBranchRoot.CONTENT_SORTER);
    }
    
    static {
        TreeBranchRoot.CONTENT_SORTER = new Comparator<DisplayComponentBase>() {
            @Override
            public int compare(final DisplayComponentBase o1, final DisplayComponentBase o2) {
                return (o1.posIndex < o2.posIndex) ? -1 : ((o1.posIndex > o2.posIndex) ? 1 : 0);
            }
        };
        TreeBranchRoot.BRANCH_SORTER = new Comparator<TreeBranchRoot>() {
            @Override
            public int compare(final TreeBranchRoot o1, final TreeBranchRoot o2) {
                return (o1.sortingWeight < o2.sortingWeight) ? -1 : ((o1.sortingWeight > o2.sortingWeight) ? 1 : 0);
            }
        };
    }
}
