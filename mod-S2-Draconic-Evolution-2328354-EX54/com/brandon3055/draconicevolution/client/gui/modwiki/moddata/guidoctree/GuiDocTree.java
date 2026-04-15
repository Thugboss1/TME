// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.client.gui.modwiki.moddata.guidoctree;

import net.minecraft.util.StringUtils;
import java.util.ArrayList;
import java.util.List;
import org.w3c.dom.Element;
import java.util.Iterator;
import com.brandon3055.draconicevolution.client.gui.modwiki.moddata.ModDocContainer;
import com.brandon3055.draconicevolution.client.gui.modwiki.moddata.WikiDocManager;
import net.minecraft.client.resources.I18n;
import java.util.HashMap;
import java.util.Map;
import com.brandon3055.draconicevolution.client.gui.modwiki.GuiModWiki;

public class GuiDocTree
{
    private TreeBranchRoot dataRootBranch;
    private GuiModWiki guiWiki;
    private TreeBranchRoot activeBranch;
    public String filterCategory;
    public String filterText;
    public Map<String, TreeBranchRoot> idToBranchMap;
    
    public GuiDocTree(final GuiModWiki guiWiki) {
        this.filterCategory = null;
        this.filterText = null;
        this.idToBranchMap = new HashMap<String, TreeBranchRoot>();
        this.guiWiki = guiWiki;
        this.dataRootBranch = new TreeBranchRoot(guiWiki, null, "[Not Loaded]");
        this.activeBranch = this.dataRootBranch;
    }
    
    public void reloadData() {
        this.idToBranchMap.clear();
        this.dataRootBranch = new TreeBranchRoot(this.guiWiki, null, I18n.func_135052_a("guiwiki.label.mods", new Object[0]));
        this.activeBranch = this.dataRootBranch;
        if (WikiDocManager.projectIntelContainer != null) {
            this.dataRootBranch.branchData = WikiDocManager.projectIntelContainer.getElement("en_US");
            if (this.dataRootBranch.branchData != null) {
                this.dataRootBranch.loadBranchContent();
            }
        }
        final String lang = this.guiWiki.field_146297_k.func_135016_M().func_135041_c().func_135034_a();
        for (final ModDocContainer modDoc : WikiDocManager.modDocMap.values()) {
            this.generateModBranch(modDoc.getElement(lang), modDoc.modid);
        }
    }
    
    private void generateModBranch(final Element modData, final String modid) {
        final String modName = modData.getAttribute("modName");
        final TreeBranchContent modBranch = new TreeBranchContent(this.guiWiki, this.dataRootBranch, modData, modName);
        modBranch.isModBranch = true;
        modBranch.setBranchID(modid);
        modBranch.loadBranchesXML();
        modBranch.initBranches();
        this.dataRootBranch.addSubBranch(modBranch);
    }
    
    public TreeBranchRoot getActiveBranch() {
        return this.activeBranch;
    }
    
    public List<TreeBranchRoot> getActiveList() {
        if (this.activeBranch.subBranches.size() > 0) {
            return this.activeBranch.subBranches;
        }
        if (this.activeBranch.subBranches.size() == 0 && this.activeBranch.parent != null) {
            return this.activeBranch.parent.subBranches;
        }
        return new ArrayList<TreeBranchRoot>();
    }
    
    public void setActiveBranch(final TreeBranchRoot activeBranch) {
        this.activeBranch = activeBranch;
        this.guiWiki.wikiList.reloadList();
        GuiModWiki.activeID = activeBranch.branchID;
        this.guiWiki.contentWindow.setActiveBranch(activeBranch);
    }
    
    public void reOpenLast() {
        if (!StringUtils.func_151246_b(GuiModWiki.activeID) && this.idToBranchMap.containsKey(GuiModWiki.activeID)) {
            this.setActiveBranch(this.idToBranchMap.get(GuiModWiki.activeID));
        }
    }
    
    public void updateFilter() {
    }
}
