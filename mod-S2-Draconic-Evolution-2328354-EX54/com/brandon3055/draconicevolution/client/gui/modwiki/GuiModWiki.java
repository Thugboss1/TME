// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.client.gui.modwiki;

import com.brandon3055.draconicevolution.client.gui.modwiki.moddata.WikiDownloadManager;
import com.brandon3055.brandonscore.client.gui.modulargui_old.modularelements.MGuiButton;
import com.brandon3055.draconicevolution.client.gui.modwiki.moddata.guidoctree.TreeBranchRoot;
import net.minecraft.client.Minecraft;
import com.brandon3055.draconicevolution.client.gui.modwiki.moddata.WikiDocManager;
import com.brandon3055.brandonscore.client.gui.modulargui_old.MGuiElementBase;
import com.brandon3055.draconicevolution.client.gui.modwiki.moddata.guidoctree.GuiDocTree;
import com.brandon3055.brandonscore.client.gui.modulargui_old.lib.IMGuiListener;
import com.brandon3055.brandonscore.client.gui.modulargui_old.ModularGuiScreen;

public class GuiModWiki extends ModularGuiScreen implements IMGuiListener
{
    public static GuiModWiki activeInstance;
    public WikiMenu wikiMenu;
    public WikiContentList wikiList;
    public WikiContentWindow contentWindow;
    public GuiDocTree wikiDataTree;
    public static String activeID;
    public int guiState;
    
    public GuiModWiki() {
        this.wikiDataTree = null;
        this.guiState = 0;
        GuiModWiki.activeInstance = this;
    }
    
    public void func_73866_w_() {
        super.func_73866_w_();
        this.wikiDataTree = new GuiDocTree(this);
        this.field_146292_n.clear();
        this.manager.clear();
        this.manager.add((MGuiElementBase)(this.wikiMenu = new WikiMenu(this)));
        this.manager.add((MGuiElementBase)(this.wikiList = new WikiContentList(this)));
        this.manager.add((MGuiElementBase)(this.contentWindow = new WikiContentWindow(this)));
        this.contentWindow.activeBranch = this.wikiDataTree.getActiveBranch();
        this.updateWindowPositions();
        this.manager.initElements();
        WikiDocManager.reload(true, true, true);
    }
    
    public void updateWindowPositions() {
        this.wikiList.xPos = 0;
        this.wikiList.yPos = this.wikiMenu.ySize;
        this.wikiList.ySize = this.screenHeight() - this.wikiList.yPos;
        this.contentWindow.xPos = this.wikiList.xSize;
        this.contentWindow.xSize = this.screenWidth() - this.wikiList.xSize;
        this.contentWindow.yPos = this.wikiMenu.ySize;
        this.contentWindow.ySize = this.screenHeight() - this.wikiList.yPos;
        this.contentWindow.updatePositions();
    }
    
    public void func_146280_a(final Minecraft mc, final int width, final int height) {
        super.func_146280_a(mc, width, height);
        this.updateWindowPositions();
        this.wikiList.initElement();
        this.contentWindow.initElement();
        this.wikiMenu.initElement();
        if (GuiModWiki.activeID != null && this.wikiDataTree.idToBranchMap.containsKey(GuiModWiki.activeID)) {
            this.wikiDataTree.setActiveBranch(this.wikiDataTree.idToBranchMap.get(GuiModWiki.activeID));
        }
    }
    
    public void renderBackgroundLayer(final int mouseX, final int mouseY, final float partialTicks) {
        super.renderBackgroundLayer(mouseX, mouseY, partialTicks);
    }
    
    public void onMGuiEvent(final String event, final MGuiElementBase element) {
        if (element instanceof MGuiButton && ((MGuiButton)element).buttonName.equals("Reload")) {
            WikiDocManager.initFiles();
            WikiDocManager.loadDocsFromDisk();
            this.wikiDataTree.reloadData();
            this.wikiList.reloadList();
            this.wikiDataTree.reOpenLast();
            WikiConfig.load();
            WikiDownloadManager.downloadManifest();
        }
    }
    
    public int xSize() {
        return this.field_146294_l;
    }
    
    public int ySize() {
        return this.field_146295_m;
    }
    
    public boolean func_73868_f() {
        return true;
    }
    
    static {
        GuiModWiki.activeInstance = null;
        GuiModWiki.activeID = null;
    }
}
